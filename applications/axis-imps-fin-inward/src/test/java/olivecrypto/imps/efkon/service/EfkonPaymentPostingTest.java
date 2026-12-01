
package olivecrypto.imps.efkon.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.reqpay.service.SMSSenderService;
import olivecrypto.imps.reqpay.service.TestDataUtil;
import olivecrypto.imps.util.ReqTraceFields;
import pdac.ProcessDataCIResponse;
import reactor.core.publisher.Mono;

@ExtendWith(MockitoExtension.class)
class EfkonPaymentPostingTest {

	@Mock
	private PropertyService propertyService;

	@Mock
	private RestTemplate restTemplate;

	@Mock
	private WebClient webClient;

	@Mock
	private PrepareAndSendRespPayService prepareAndSendRespPayService;

	@Mock
	private SMSSenderService senderService;

	private EfkonPaymentPosting efkonPaymentPosting;

	private ReqPayData reqPayData;

	private IMPSReqTrace trace;

	private TranLog tranLog;
	@Mock
	private WebClient.RequestBodyUriSpec requestBodyUriSpec;

	@Mock
	private WebClient.RequestBodySpec requestBodySpec;

	@SuppressWarnings("rawtypes")
	@Mock
	private WebClient.RequestHeadersSpec requestHeadersSpec;

	@Mock
	private WebClient.ResponseSpec responseSpec;

	@BeforeEach
	void setup() {
		efkonPaymentPosting = spy(new EfkonPaymentPosting(propertyService, restTemplate, webClient,
				prepareAndSendRespPayService, senderService));

		trace = new IMPSReqTrace();
		trace.txnId = "432806753867";
		trace.apiName = "EFKON_POSTING";

		tranLog = new TranLog();
		tranLog.setRrn("432806753867");
		tranLog.setAmount(20000);
		tranLog.setRemittorname("NITESH");
		tranLog.setRemittormmid("9211000");
		tranLog.setBeneifsc("UTIB0000ETC");

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

		reqPayData = TestDataUtil.buildReqPayData("ds", "fedwsa");
		reqPayData.impsReqTrace = trace;
	}

	@Test
	void efkonPaymentPosting_success() {
		mockProperties();

		doNothing().when(efkonPaymentPosting).requestToHost(anyString(), anyString(), any(IMPSReqTrace.class));

		int result = efkonPaymentPosting.efkonPaymentPosting("921100012345", reqPayData.impsReqTrace);

		assertEquals(0, result);

		verify(propertyService).findBySourceAndPropertyName("efkon", "efkon.action.url");

		verify(propertyService).findBySourceAndPropertyName("efkon", "efkon.protocal");

		verify(efkonPaymentPosting).requestToHost(anyString(), anyString(), eq(reqPayData.impsReqTrace));
	}

	@Test
	void readResponse_success() throws Exception {
		String responseXml = getValidResponseXml();

		ProcessDataCIResponse response = efkonPaymentPosting.readResponse(responseXml);

		assertNotNull(response);
		assertNotNull(response.getProcessDataCIResult());
		assertEquals("000", response.getProcessDataCIResult().getRESPCODE());
		assertEquals("Payment Success", response.getProcessDataCIResult().getRESPDESC());
	}

	@Test
	void readResponse_noResult() throws Exception {
		ProcessDataCIResponse response = efkonPaymentPosting.readResponse("<root></root>");

		assertNull(response);
	}

	@Test
	void processEfkonResponse_success() {
		efkonPaymentPosting.processEfkonResponse(trace, tranLog, getValidResponseXml());

		// Response parsing should complete without invoking unrelated services.
	}

	@Test
	void requestToHost_restTemplateEnabled() {
		String responseXml = getValidResponseXml();

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.url"))
				.thenReturn(prop("https://test.efkon.com"));

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.resttemplate.enabled"))
				.thenReturn(prop("true"));

		when(restTemplate.exchange(eq("https://test.efkon.com"), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(String.class))).thenReturn(ResponseEntity.ok(responseXml));

		efkonPaymentPosting.requestToHost("<Request/>", "TEST_ACTION", trace);

		verify(restTemplate).exchange(eq("https://test.efkon.com"), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(String.class));
	}

	@Test
	void callByWebClient_success() throws Exception {

		String responseXml = getValidResponseXml();

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.response.wait.time")).thenReturn(prop("5"));

		when(webClient.post()).thenReturn(requestBodyUriSpec);
		when(requestBodyUriSpec.uri("https://test.efkon.com")).thenReturn(requestBodySpec);

		when(requestBodySpec.header(anyString(), anyString())).thenReturn(requestBodySpec);

		when(requestBodySpec.bodyValue(anyString())).thenReturn(requestHeadersSpec);

		when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);

		when(responseSpec.bodyToMono(String.class)).thenReturn(Mono.just(responseXml));

		efkonPaymentPosting.callByWebClient("<Request/>", "TEST_ACTION", "https://test.efkon.com", trace);

		verify(webClient).post();

		verify(responseSpec).bodyToMono(String.class);

		verify(efkonPaymentPosting).processEfkonResponse(eq(trace), eq(tranLog), eq(responseXml));
	}

	@Test
	void efkonPaymentPosting_whenPropertyServiceThrowsException() {

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.action.url"))
				.thenThrow(new IllegalStateException("Property service error"));

		int result = efkonPaymentPosting.efkonPaymentPosting("921100012345", trace);

		assertEquals(0, result);

		assertEquals("Property service error", trace.contextMap.get("FAILUREMSG"));

		verify(propertyService).findBySourceAndPropertyName("efkon", "efkon.action.url");

		verify(efkonPaymentPosting, never()).requestToHost(anyString(), anyString(), any(IMPSReqTrace.class));
	}

	@Test
	void callByWebClient_whenInvalidResponseWaitTime() throws Exception {

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.response.wait.time"))
				.thenReturn(prop("INVALID"));

		efkonPaymentPosting.callByWebClient("<Request/>", "TEST_ACTION", "https://test.efkon.com", trace);

		assertNotNull(trace.contextMap.get("FAILUREMSG"));

		verifyNoInteractions(webClient);
	}

	@Test
	void requestToHost_webClientEnabled() throws Exception {

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.url"))
				.thenReturn(prop("https://test.efkon.com"));

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.resttemplate.enabled"))
				.thenReturn(prop("false"));

		doNothing().when(efkonPaymentPosting).callByWebClient(anyString(), anyString(), anyString(),
				any(IMPSReqTrace.class));

		efkonPaymentPosting.requestToHost("<Request/>", "TEST_ACTION", trace);

		verify(efkonPaymentPosting).callByWebClient("<Request/>", "TEST_ACTION", "https://test.efkon.com", trace);
	}

	@Test
	void requestToHost_whenNumberFormatException() {

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.url"))
				.thenReturn(prop("https://test.efkon.com"));

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.resttemplate.enabled"))
				.thenThrow(new NumberFormatException("Invalid property"));

		assertDoesNotThrow(() -> efkonPaymentPosting.requestToHost("<Request/>", "TEST_ACTION", trace));
	}

	@Test
	void requestToHost_whenPropertyServiceThrowsException() {

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.url"))
				.thenThrow(new IllegalStateException("Property service error"));

		assertDoesNotThrow(() -> efkonPaymentPosting.requestToHost("<Request/>", "TEST_ACTION", trace));
	}

	@Test
	void callByRestTemplate_whenExchangeThrowsException() {

		when(restTemplate.exchange(eq("https://test.efkon.com"), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(String.class))).thenThrow(new IllegalStateException("Connection failed"));

		RuntimeException exception = assertThrows(RuntimeException.class, () -> efkonPaymentPosting
				.callByRestTemplate("<Request/>", "https://test.efkon.com", "TEST_ACTION", trace));

		assertEquals("EFKON RestTemplate call failed", exception.getMessage());

		assertNotNull(exception.getCause());

		assertEquals("Connection failed", exception.getCause().getMessage());
	}

	@Test
	void requestToHost_whenRestTemplateThrowsException() {

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.url"))
				.thenReturn(prop("https://test.efkon.com"));

		when(propertyService.findBySourceAndPropertyName("efkon", "efkon.resttemplate.enabled"))
				.thenReturn(prop("true"));

		when(restTemplate.exchange(eq("https://test.efkon.com"), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(String.class))).thenThrow(new IllegalStateException("Connection failed"));

		assertDoesNotThrow(() -> efkonPaymentPosting.requestToHost("<Request/>", "TEST_ACTION", trace));

		verify(restTemplate).exchange(eq("https://test.efkon.com"), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(String.class));
	}

	private void mockProperties() {
		when(propertyService.findBySourceAndPropertyName(anyString(), anyString()))
				.thenAnswer(invocation -> prop("DUMMY"));
	}

	private PropertyConfiguration prop(String value) {
		PropertyConfiguration configuration = new PropertyConfiguration();
		configuration.setPropertyValue(value);
		return configuration;
	}

	private String getValidResponseXml() {
		return "<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\">" + "<s:Body>"
				+ "<ProcessDataCIResponse xmlns=\"urn:efkon\">" + "<ProcessDataCIResult>" + "<BANK_ID>001</BANK_ID>"
				+ "<CHANNEL_ID>IMPS</CHANNEL_ID>" + "<RESP_CODE>000</RESP_CODE>"
				+ "<RESP_DESC>Payment Success</RESP_DESC>" + "<TXN_REF_NO>432806753867</TXN_REF_NO>"
				+ "</ProcessDataCIResult>" + "</ProcessDataCIResponse>" + "</s:Body>" + "</s:Envelope>";
	}
}
