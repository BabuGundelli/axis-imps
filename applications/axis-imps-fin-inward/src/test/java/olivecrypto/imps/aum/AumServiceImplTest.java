
package olivecrypto.imps.aum;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import reactor.core.publisher.Mono;

class AumServiceImplTest {

	private static final String AUM_URL = "https://test-aum";
	private static final String SOAP_ACTION = "ACTION";

	private static final String SUCCESS_XML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" + "<Envelope><Body><return>"
			+ "<Status>SUCCESS</Status>" + "<Response_Code>000</Response_Code>"
			+ "<Account_Number>1234567890</Account_Number>" + "<MobileNumber>9999999999</MobileNumber>"
			+ "</return></Body></Envelope>";

	private static final String FAILURE_XML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" + "<Envelope><Body><return>"
			+ "<Status>FAILURE</Status>" + "<Response_Code>001</Response_Code>" + "</return></Body></Envelope>";

	private static final String FAILURE_STATUS_XML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
			+ "<Envelope><Body><return>" + "<Status>FAILURE</Status>" + "<Response_Code>000</Response_Code>"
			+ "</return></Body></Envelope>";

	private static final String EMPTY_ACCOUNT_XML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
			+ "<Envelope><Body><return>" + "<Status>SUCCESS</Status>" + "<Response_Code>000</Response_Code>"
			+ "<Account_Number></Account_Number>" + "<MobileNumber>9999999999</MobileNumber>"
			+ "</return></Body></Envelope>";

	private PropertyService propertyService;
	private RestTemplate restTemplate;
	private WebClient webClient;
	private AumServiceImpl aumService;

	private WebClient.RequestBodyUriSpec requestBodyUriSpec;
	private WebClient.RequestBodySpec requestBodySpec;
	private WebClient.RequestHeadersSpec<?> requestHeadersSpec;
	private WebClient.ResponseSpec responseSpec;

	private IMPSReqTrace trace;

	@BeforeEach
	void setUp() {
		propertyService = mock(PropertyService.class);
		restTemplate = mock(RestTemplate.class);
		webClient = mock(WebClient.class);
		trace = mock(IMPSReqTrace.class);

		aumService = new AumServiceImpl(propertyService, restTemplate, webClient);

		requestBodyUriSpec = mock(WebClient.RequestBodyUriSpec.class);
		requestBodySpec = mock(WebClient.RequestBodySpec.class);
		requestHeadersSpec = mock(WebClient.RequestHeadersSpec.class);
		responseSpec = mock(WebClient.ResponseSpec.class);
	}

	private PropertyConfiguration createProperty(String value) {
		PropertyConfiguration configuration = new PropertyConfiguration();
		configuration.setPropertyValue(value);
		return configuration;
	}

	private void configureWebClient() {
		when(propertyService.findBySourceAndPropertyName("inward", "aum_response_wait_time"))
				.thenReturn(createProperty("5"));

		when(propertyService.findBySourceAndPropertyName("aum", "resttemplate.enabled"))
				.thenReturn(createProperty("false"));
	}

	private void configureRestTemplate() {
		when(propertyService.findBySourceAndPropertyName("inward", "aum_response_wait_time"))
				.thenReturn(createProperty("5"));

		when(propertyService.findBySourceAndPropertyName("aum", "resttemplate.enabled"))
				.thenReturn(createProperty("true"));
	}

	private void mockWebClientResponse(String response) {

		when(webClient.post()).thenReturn(requestBodyUriSpec);

		when(requestBodyUriSpec.uri(AUM_URL)).thenReturn(requestBodySpec);

		when(requestBodySpec.header(eq("Content-type"), eq("text/xml; charset=ISO-8859-1")))
				.thenReturn(requestBodySpec);

		requestHeadersSpec = mock(WebClient.RequestHeadersSpec.class);

		org.mockito.Mockito.doReturn(requestHeadersSpec).when(requestBodySpec).bodyValue(anyString());

		when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);

		when(responseSpec.bodyToMono(String.class)).thenReturn(Mono.just(response));
	}

	@Test
	void createSOAPRequest_shouldCreateValidSoap() throws Exception {
		String result = aumService.createSOAPRequest("IMPS", "9999999999", "9211000");

		assertNotNull(result);
		assertTrue(result.contains("IMPS"));
		assertTrue(result.contains("9999999999"));
		assertTrue(result.contains("9211000"));
		assertTrue(result.contains("Get_AcntDtl"));
	}

	@Test
	void readRespons_success_shouldReturnAccountDetails() {
		AccDetails result = aumService.readRespons(SUCCESS_XML);

		assertNotNull(result);
		assertEquals("1234567890", result.getAccountNumber());
		assertEquals("SUCCESS", result.getStatus());
		assertEquals("9999999999", result.getMobileNumber());
		assertEquals("000", result.getResponseCode());
	}

	@Test
	void readRespons_failureCode_shouldReturnNull() {
		assertNull(aumService.readRespons(FAILURE_XML));
	}

	@Test
	void readRespons_failureStatus_shouldReturnNull() {
		assertNull(aumService.readRespons(FAILURE_STATUS_XML));
	}

	@Test
	void readRespons_emptyAccount_shouldReturnDetails() {
		AccDetails result = aumService.readRespons(EMPTY_ACCOUNT_XML);

		assertNotNull(result);
		assertEquals("", result.getAccountNumber());
	}

	@Test
	void readRespons_invalidXml_shouldReturnNull() {
		assertNull(aumService.readRespons("<Invalid"));
	}

	@Test
	void readRespons_missingReturn_shouldReturnNull() {
		assertNull(aumService.readRespons("<Envelope><Body></Body></Envelope>"));
	}

	@Test
	void getByMobileNoNbinMas_success_shouldReturnAccountNumber() {
		configureWebClient();
		mockWebClientResponse(SUCCESS_XML);

		String result = aumService.getByMobileNoNbinMas("IMPS", AUM_URL, "9999999999", "9211000", SOAP_ACTION, trace);

		assertEquals("1234567890", result);
	}

	@Test
	void getByMobileNoNbinMas_failure_shouldReturnNull() {
		configureWebClient();
		mockWebClientResponse(FAILURE_XML);

		String result = aumService.getByMobileNoNbinMas("IMPS", AUM_URL, "9999999999", "9211000", SOAP_ACTION, trace);

		assertNull(result);
	}

	@Test
	void getByMobileNoNbinMas_emptyAccount_shouldReturnNull() {
		configureWebClient();
		mockWebClientResponse(EMPTY_ACCOUNT_XML);

		String result = aumService.getByMobileNoNbinMas("IMPS", AUM_URL, "9999999999", "9211000", SOAP_ACTION, trace);

		assertNull(result);
	}

	@Test
	void getByMobileNoNbinMas_exception_shouldReturnNull() {
		when(propertyService.findBySourceAndPropertyName("inward", "aum_response_wait_time"))
				.thenThrow(new RuntimeException("Property error"));

		String result = aumService.getByMobileNoNbinMas("IMPS", AUM_URL, "9999999999", "9211000", SOAP_ACTION, trace);

		assertNull(result);
	}

	@Test
	void requestToHost_webClient_shouldReturnResponse() {
		configureWebClient();
		mockWebClientResponse("<Response>\nOK</Response>");

		String result = aumService.requestToHost1("<Request/>", SOAP_ACTION, AUM_URL);

		assertEquals("<Response>OK</Response>", result);
	}

	@Test
	void requestToHost_webClientException_shouldReturnNull() {
		configureWebClient();

		when(webClient.post()).thenThrow(new RuntimeException("Connection error"));

		String result = aumService.requestToHost1("<Request/>", SOAP_ACTION, AUM_URL);

		assertNull(result);
	}

	@Test
	void requestToHost_restTemplate_shouldReturnResponse() {
		configureRestTemplate();

		when(restTemplate.exchange(eq(AUM_URL), eq(HttpMethod.POST), any(HttpEntity.class), eq(String.class)))
				.thenReturn(ResponseEntity.ok("<Response>\nOK</Response>"));

		String result = aumService.requestToHost1("<Request/>", SOAP_ACTION, AUM_URL);

		assertEquals("<Response>OK</Response>", result);
	}

	@Test
	void requestToHost_restTemplateException_shouldReturnNull() {
		configureRestTemplate();

		when(restTemplate.exchange(eq(AUM_URL), eq(HttpMethod.POST), any(HttpEntity.class), eq(String.class)))
				.thenThrow(new RuntimeException("Connection error"));

		String result = aumService.requestToHost1("<Request/>", SOAP_ACTION, AUM_URL);

		assertNull(result);
	}

	@Test
	void requestToHost_restTemplateNullBody_shouldReturnNull() {
		configureRestTemplate();

		when(restTemplate.exchange(eq(AUM_URL), eq(HttpMethod.POST), any(HttpEntity.class), eq(String.class)))
				.thenReturn(ResponseEntity.ok(null));

		String result = aumService.requestToHost1("<Request/>", SOAP_ACTION, AUM_URL);

		assertNull(result);
	}

	@Test
	void requestToHost_invalidTimeout_shouldReturnNull() {
		when(propertyService.findBySourceAndPropertyName("inward", "aum_response_wait_time"))
				.thenReturn(createProperty("invalid"));

		String result = aumService.requestToHost1("<Request/>", SOAP_ACTION, AUM_URL);

		assertNull(result);
	}

	@Test
	void getByMobileNoNbinMas_nonSuccessStatus_shouldReturnNull() {
		String responseXml = "<Envelope><Body><return>" + "<Status>ERROR</Status>"
				+ "<Response_Code>000</Response_Code>" + "<Account_Number>1234567890</Account_Number>"
				+ "<MobileNumber>9999999999</MobileNumber>" + "</return></Body></Envelope>";

		configureWebClient();
		mockWebClientResponse(responseXml);

		String result = aumService.getByMobileNoNbinMas("IMPS", AUM_URL, "9999999999", "9211000", SOAP_ACTION, trace);

		assertNull(result);
	}

	@Test
	void getByMobileNoNbinMas_createSoapRequestException_shouldReturnNull() throws Exception {

		AumServiceImpl service = org.mockito.Mockito.spy(aumService);

		org.mockito.Mockito.doThrow(new RuntimeException("SOAP request creation failed")).when(service)
				.createSOAPRequest(anyString(), anyString(), anyString());

		String result = service.getByMobileNoNbinMas("IMPS", AUM_URL, "9999999999", "9211000", SOAP_ACTION, trace);

		assertNull(result);
	}
}
