
package olivecrypto.imps.efkon.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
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
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ReqTraceFields;
import reactor.core.publisher.Mono;

@ExtendWith(MockitoExtension.class)
class VerifyEfkonWalletTest {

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
	private VerifyEfkonWallet verifyEfkonWallet;

	private IMPSReqTrace trace;

	@BeforeEach
	void setup() {
		trace = new IMPSReqTrace();
		trace.txnId = "TXN123";
		trace.apiName = "EFKON_VERIFY";
		trace.contextMap = new HashMap<>();

		TranLog tranLog = new TranLog();
		tranLog.setRrn("432806753867");
		tranLog.setBeneaccountnumber("19000013647613");
		tranLog.setAmount(20000);

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
	}

	// ---------------- SUCCESS ----------------

	@Test
	void efkonWalletValidation_success() throws Exception {
		mockValidationProperties();

		doReturn(successResponseXml()).when(verifyEfkonWallet).requestToHost(nullable(String.class),
				nullable(String.class), nullable(String.class), nullable(IMPSReqTrace.class));

		String rc = verifyEfkonWallet.efkonWalletValidation(trace);

		assertNotNull(rc);

		verify(verifyEfkonWallet, times(1)).requestToHost(nullable(String.class), nullable(String.class),
				nullable(String.class), eq(trace));
	}

	// ---------------- FAILURE RESPONSE CODE ----------------

	@Test
	void efkonWalletValidation_failureCode() throws Exception {
		mockValidationProperties();

		doReturn(failureResponseXml("501")).when(verifyEfkonWallet).requestToHost(nullable(String.class),
				nullable(String.class), nullable(String.class), nullable(IMPSReqTrace.class));

		assertThrows(IMPSException.class, () -> verifyEfkonWallet.efkonWalletValidation(trace));

		verify(verifyEfkonWallet, times(1)).requestToHost(nullable(String.class), nullable(String.class),
				nullable(String.class), eq(trace));
	}

	// ---------------- NULL RESPONSE ----------------

	@Test
	void efkonWalletValidation_nullResponse() throws Exception {
		mockValidationProperties();

		doReturn(null).when(verifyEfkonWallet).requestToHost(nullable(String.class), nullable(String.class),
				nullable(String.class), nullable(IMPSReqTrace.class));

		assertThrows(IMPSException.class, () -> verifyEfkonWallet.efkonWalletValidation(trace));

		verify(verifyEfkonWallet, times(1)).requestToHost(nullable(String.class), nullable(String.class),
				nullable(String.class), eq(trace));
	}

	// ---------------- PROPERTY SERVICE EXCEPTION ----------------

	@Test
	void efkonWalletValidation_exception() throws IMPSException {
		doThrow(new RuntimeException("Connection failure")).when(propertyService)
				.findBySourceAndPropertyName(anyString(), anyString());

		String rc = verifyEfkonWallet.efkonWalletValidation(trace);

		assertNotNull(rc);
	}

	// ---------------- REQUEST TO HOST SUCCESS ----------------

	@Test
	void testRequestToHost_success() {
		ReflectionTestUtils.setField(verifyEfkonWallet, "webClient", webClient);

		mockRequestToHostProperties();

		when(webClient.post()).thenReturn(requestBodyUriSpec);
		when(requestBodyUriSpec.uri(anyString())).thenReturn(requestBodySpec);
		when(requestBodySpec.header(anyString(), anyString())).thenReturn(requestBodySpec);
		when(requestBodySpec.bodyValue(anyString())).thenReturn(requestHeadersSpec);
		when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
		when(responseSpec.bodyToMono(String.class)).thenReturn(Mono.just("<OK/>"));

		String response = verifyEfkonWallet.requestToHost("<request/>", "SOAP_ACTION", "SOAP", trace);

		assertEquals("<OK/>", response);
	}

	// ---------------- PROPERTY CONFIGURATION ----------------

	private void mockValidationProperties() {
		mockProperty("efkon.verification.rc", "91");
		mockProperty("efkon.verification.action.url", "SOAP_ACTION");
		mockProperty("efkon.protocal", "SOAP");
		mockProperty("efkon.verification.channelId", "IMPSIAV");
		mockProperty("efkon.requestId", "AE.MBB.FIN.SDBSP.001");
		mockProperty("efkon.verification.version", "1.0");
	}

	private void mockRequestToHostProperties() {
		mockProperty("efkon.url", "https://efkon.test");
		mockProperty("efkon.response.wait.time", "5000");
		mockProperty("efkon.resttemplate.enabled", "false");
	}

	private void mockProperty(String propertyName, String value) {
		PropertyConfiguration property = new PropertyConfiguration();
		property.setPropertyValue(value);

		when(propertyService.findBySourceAndPropertyName("efkon", propertyName)).thenReturn(property);
	}

	// ---------------- SAMPLE XML RESPONSES ----------------

	private String successResponseXml() {
		return """
				<s:Envelope xmlns:s="http://schemas.xmlsoap.org/soap/envelope/">
				    <s:Body>
				        <AccValidationDetailResponse xmlns="NS3">
				            <AccValidationDetailRecord>
				                <AccountNumber>19000013647613</AccountNumber>
				                <CustomerName>NITESH LALE</CustomerName>
				            </AccValidationDetailRecord>
				            <errCode>000</errCode>
				            <errDesc>Success</errDesc>
				        </AccValidationDetailResponse>
				    </s:Body>
				</s:Envelope>
				""";
	}

	private String failureResponseXml(String code) {
		return """
				<s:Envelope xmlns:s="http://schemas.xmlsoap.org/soap/envelope/">
				    <s:Body>
				        <AccValidationDetailResponse xmlns="NS3">
				            <errCode>%s</errCode>
				            <errDesc>Failure</errDesc>
				        </AccValidationDetailResponse>
				    </s:Body>
				</s:Envelope>
				""".formatted(code);
	}
}
