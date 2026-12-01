
package olivecrypto.imps.falcon.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.falcon.vo.FalconResponse;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import reactor.core.publisher.Mono;

@ExtendWith(MockitoExtension.class)
class FalconinwardpostingServiceTest {

	private static final String FALCON_URL = "http://falcon/mock";
	private static final String CLIENT_ID = "DT_AXIS_BANK_RT";
	private static final String TXN_ID = "TXN123";
	private static final String REST_ENABLED = "rest.template.enabled";
	private static final String FALCON_SOURCE = "falcon.inward";

	@Mock
	private PropertyService propertyService;

	@Mock
	private RestTemplate restTemplate;

	@Mock
	private WebClient webClient;

	@Mock
	private WebClient.RequestBodyUriSpec requestBodyUriSpec;

	@Mock
	private WebClient.RequestBodySpec requestBodySpec;

	@SuppressWarnings("rawtypes")
	@Mock
	private WebClient.RequestHeadersSpec requestHeadersSpec;
	@Mock
	private WebClient.ResponseSpec responseSpec;

	@Spy
	@InjectMocks
	private FalconinwardpostingService falconService;

	private IMPSReqTrace reqTrace;
	private TranLog tranLog;

	@BeforeEach
	void setup() {
		reqTrace = new IMPSReqTrace();
		reqTrace.txnId = TXN_ID;
		reqTrace.apiName = "FALCON_INWARD";
		reqTrace.contextMap = new HashMap<>();

		tranLog = createTranLog("48");
		reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

		// Provide the required properties for initialization and host calls.
		lenient().when(propertyService.findBySourceAndPropertyName(anyString(), anyString())).thenAnswer(invocation -> {
			String source = invocation.getArgument(0);
			String propertyName = invocation.getArgument(1);

			if ("inwordClientIdFromHeader".equals(source)) {
				return createProperty(CLIENT_ID);
			}
			if ("url".equals(source)) {
				return createProperty(FALCON_URL);
			}
			if (REST_ENABLED.equals(propertyName)) {
				return createProperty("false");
			}
			if ("falconrespblocktime".equals(propertyName)) {
				return createProperty("5000");
			}
			return createProperty("");
		});

		ReflectionTestUtils.setField(falconService, "url", FALCON_URL);
		ReflectionTestUtils.setField(falconService, "clientIdFromHeader", CLIENT_ID);
	}

	private TranLog createTranLog(String transactionType) {
		TranLog log = new TranLog();
		log.setTxnid(TXN_ID);
		log.setTrantype(transactionType);
		log.setAmount(10000);
		log.setMid("UTIB0001");
		log.setRrn("123456789012");
		log.setBeneaccountnumber("1234567890");
		log.setRemittoraccountnumber("9988776655");
		log.setRemittorMobileNumber("919999888877");
		log.setBeneMobileNumber("9887766554");
		log.setRemarks("TEST");
		log.setRemittorname("TEST REMITTER");
		log.setBenemmid("BENEMMID");
		return log;
	}

	private PropertyConfiguration createProperty(String value) {
		PropertyConfiguration property = new PropertyConfiguration();
		property.setPropertyValue(value);
		return property;
	}

	@Test
	void init_shouldLoadProperties() {
		falconService.init();

		verify(propertyService).findBySourceAndPropertyName("inwordClientIdFromHeader", "falcon.inward");
		verify(propertyService).findBySourceAndPropertyName("url", "falcon.inward");

		assertEquals(FALCON_URL, ReflectionTestUtils.getField(falconService, "url"));
		assertEquals(CLIENT_ID, ReflectionTestUtils.getField(falconService, "clientIdFromHeader"));
	}

	@Test
	void init_shouldHandlePropertyLoadingException() {
		when(propertyService.findBySourceAndPropertyName("inwordClientIdFromHeader", "falcon.inward"))
				.thenThrow(new RuntimeException("Property service unavailable"));

		assertDoesNotThrow(() -> falconService.init());
	}

	@Test
	void processInwardFalconposting_success_shouldReturnResponseCode() throws Exception {
		FalconResponse response = new FalconResponse();

		doReturn(response).when(falconService).requestToHost(anyString(), eq(reqTrace));

		String result = falconService.processInwardFalconposting(reqTrace);

		assertNotNull(result);
		verify(falconService).requestToHost(anyString(), eq(reqTrace));
	}

	@Test
	void processInwardFalconposting_nullResponse_shouldReturnApproved() throws Exception {
		doReturn(null).when(falconService).requestToHost(anyString(), eq(reqTrace));

		String result = falconService.processInwardFalconposting(reqTrace);

		assertEquals(ResultCode.APPROVED, result);
		verify(falconService).requestToHost(anyString(), eq(reqTrace));
	}

	@Test
	void processInwardFalconposting_exception_shouldReturnApproved() throws Exception {
		doThrow(new RuntimeException("Falcon unavailable")).when(falconService).requestToHost(anyString(),
				eq(reqTrace));

		String result = falconService.processInwardFalconposting(reqTrace);

		assertEquals(ResultCode.APPROVED, result);
	}

	@Test
	void processInwardFalconposting_p2p_shouldPrepareRequest() throws Exception {
		reqTrace.contextMap.put(ReqTraceFields.TRANLOG, createTranLog("45"));

		doReturn(null).when(falconService).requestToHost(anyString(), eq(reqTrace));

		String result = falconService.processInwardFalconposting(reqTrace);

		assertEquals(ResultCode.APPROVED, result);
		verify(falconService).requestToHost(anyString(), eq(reqTrace));
	}

	@Test
	void processInwardFalconposting_invalidTransactionData_shouldReturnApproved() throws Exception {
		tranLog.setMid("UT");
		doReturn(null).when(falconService).requestToHost(anyString(), eq(reqTrace));

		String result = falconService.processInwardFalconposting(reqTrace);

		assertEquals(ResultCode.APPROVED, result);
	}

	@Test
	void requestToHost_webClientEnabled_shouldReturnResponse() throws Exception {
		FalconResponse response = new FalconResponse();

		mockWebClientResponse(response);

		FalconResponse result = falconService.requestToHost("{\"type\":\"Falcon\"}", reqTrace);

		assertNotNull(result);
		verify(webClient).post();
	}

	@Test
	void requestToHost_webClientException_shouldReturnNull() throws Exception {
		when(webClient.post()).thenThrow(new RuntimeException("Falcon unavailable"));

		FalconResponse result = falconService.requestToHost("{\"type\":\"Falcon\"}", reqTrace);

		assertNull(result);
	}

	@Test
	void requestToHostWithWebClient_nullResponse_shouldReturnNull() throws Exception {
		mockWebClientResponse(null);

		FalconResponse result = falconService.requestToHostwithWebClient("{\"type\":\"Falcon\"}", reqTrace);

		assertNull(result);
	}

	@Test
	void requestToHostWithRestTemplate_shouldReturnResponse() throws Exception {
		FalconResponse response = new FalconResponse();

		when(restTemplate.exchange(eq(FALCON_URL), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(FalconResponse.class))).thenReturn(ResponseEntity.ok(response));

		FalconResponse result = falconService.requestToHostWithRestTemplate("{\"type\":\"Falcon\"}", FALCON_URL);

		assertNotNull(result);
		verify(restTemplate).exchange(eq(FALCON_URL), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(FalconResponse.class));
	}

	@Test
	void requestToHost_restTemplateEnabled_shouldUseRestTemplate() throws Exception {
		when(propertyService.findBySourceAndPropertyName(FALCON_SOURCE, REST_ENABLED))
				.thenReturn(createProperty("true"));

		FalconResponse response = new FalconResponse();

		when(restTemplate.exchange(eq(FALCON_URL), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(FalconResponse.class))).thenReturn(ResponseEntity.ok(response));

		FalconResponse result = falconService.requestToHost("{\"type\":\"Falcon\"}", reqTrace);

		assertNotNull(result);
		verify(restTemplate).exchange(eq(FALCON_URL), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(FalconResponse.class));
	}

	@Test
	void requestToHostWithRestTemplate_nullBody_shouldReturnNull() throws Exception {
		when(restTemplate.exchange(eq(FALCON_URL), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(FalconResponse.class))).thenReturn(ResponseEntity.ok(null));

		FalconResponse result = falconService.requestToHostWithRestTemplate("{\"type\":\"Falcon\"}", FALCON_URL);

		assertNull(result);
	}

	@Test
	void requestToHostWithWebClient_shouldUseConfiguredTimeout() throws Exception {
		mockWebClientResponse(new FalconResponse());

		when(propertyService.findBySourceAndPropertyName(FALCON_SOURCE, "falconrespblocktime"))
				.thenReturn(createProperty("5000"));

		FalconResponse result = falconService.requestToHostwithWebClient("{\"type\":\"Falcon\"}", reqTrace);

		assertNotNull(result);
		verify(propertyService).findBySourceAndPropertyName(FALCON_SOURCE, "falconrespblocktime");
	}

	@Test
	void requestToHostWithWebClient_invalidTimeout_shouldReturnNull() throws Exception {
		when(propertyService.findBySourceAndPropertyName(FALCON_SOURCE, "falconrespblocktime"))
				.thenReturn(createProperty("invalid"));

		FalconResponse result = falconService.requestToHostwithWebClient("{\"type\":\"Falcon\"}", reqTrace);

		assertNull(result);
	}

	@SuppressWarnings("unchecked")
	private void mockWebClientResponse(FalconResponse response) {

		when(webClient.post()).thenReturn(requestBodyUriSpec);

		when(requestBodyUriSpec.uri(FALCON_URL)).thenReturn(requestBodySpec);

		when(requestBodySpec.contentType(MediaType.APPLICATION_JSON)).thenReturn(requestBodySpec);

		when(requestBodySpec.accept(MediaType.APPLICATION_JSON)).thenReturn(requestBodySpec);

		when(requestBodySpec.bodyValue(any())).thenReturn(requestHeadersSpec);

		when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);

		if (response == null) {
			when(responseSpec.bodyToMono(FalconResponse.class)).thenReturn(Mono.empty());
		} else {
			when(responseSpec.bodyToMono(FalconResponse.class)).thenReturn(Mono.just(response));
		}
	}
}
