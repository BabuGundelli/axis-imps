package olivecrypto.imps.css;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.cc.css.CssValidationClient;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.exception.IMPSException;
import reactor.core.publisher.Mono;

@ExtendWith(MockitoExtension.class)
class CssValidationClientTest {

	@Mock
	private PropertyService propertyService;

	@Mock
	private RestTemplate restTemplate;

	@Mock
	private WebClient webClient;

	@InjectMocks
	private CssValidationClient client;

	private IMPSReqTrace trace;

	@BeforeEach
	void setUp() {
		trace = new IMPSReqTrace();
		trace.txnId = "12345678901";
		trace.apiName = "CSS";
	}

	// Configure CSS property
	private void mockProperty(String name, String value) {
		PropertyConfiguration property = mock(PropertyConfiguration.class);

		when(property.getPropertyValue()).thenReturn(value);

		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css", name)).thenReturn(property);
	}

	// Configure standard properties
	private void mockStandardProperties(boolean restTemplateEnabled) {
		mockProperty("url", "http://localhost");
		mockProperty("response.wait.time", "30");
		mockProperty("resttemplate.enabled", String.valueOf(restTemplateEnabled));
	}

	// Create WebClient request mocks
	@SuppressWarnings("rawtypes")
	private WebClientMocks createWebClientMocks() {

		WebClientMocks mocks = new WebClientMocks();

		mocks.requestBodyUriSpec = mock(WebClient.RequestBodyUriSpec.class);

		mocks.requestHeadersSpec = mock(WebClient.RequestHeadersSpec.class);

		mocks.responseSpec = mock(WebClient.ResponseSpec.class);

		when(webClient.post()).thenReturn(mocks.requestBodyUriSpec);

		when(mocks.requestBodyUriSpec.uri(anyString())).thenReturn(mocks.requestBodyUriSpec);

		when(mocks.requestBodyUriSpec.header(anyString(), anyString())).thenReturn(mocks.requestBodyUriSpec);

		when(mocks.requestBodyUriSpec.bodyValue(anyString())).thenReturn(mocks.requestHeadersSpec);

		when(mocks.requestHeadersSpec.retrieve()).thenReturn(mocks.responseSpec);

		return mocks;
	}

	// Hold WebClient mocks
	private static class WebClientMocks {

		WebClient.RequestBodyUriSpec requestBodyUriSpec;

		@SuppressWarnings("rawtypes")
		WebClient.RequestHeadersSpec requestHeadersSpec;

		WebClient.ResponseSpec responseSpec;
	}

	@Test
	void testRequestToHost_RestTemplate_Success() throws IMPSException {

		// Validate RestTemplate success
		mockStandardProperties(true);

		ResponseEntity<String> response = ResponseEntity.ok("SUCCESS");

		when(restTemplate.exchange(eq("http://localhost"), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(String.class))).thenReturn(response);

		String result = client.requestToHost("request", trace);

		assertEquals("SUCCESS", result);

		verify(restTemplate).exchange(eq("http://localhost"), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(String.class));
	}

	@Test
	void testRequestToHost_RestTemplate_Exception() {

		mockStandardProperties(true);

		when(restTemplate.exchange(anyString(), eq(HttpMethod.POST), any(HttpEntity.class), eq(String.class)))
				.thenThrow(new RuntimeException("Connection failed"));

		IMPSException exception = assertThrows(IMPSException.class, () -> client.requestToHost("request", trace));

		assertEquals("CSS Validation API call failed", exception.getDescription());
	}

	@Test
	void testRequestToHost_RestTemplate_NullResponseBody() throws IMPSException {

		// Validate null response body
		mockStandardProperties(true);

		ResponseEntity<String> response = ResponseEntity.ok().body(null);

		when(restTemplate.exchange(anyString(), eq(HttpMethod.POST), any(HttpEntity.class), eq(String.class)))
				.thenReturn(response);

		String result = client.requestToHost("request", trace);

		assertEquals(null, result);
	}

	@Test
	void testRequestToHost_RestTemplate_EmptyResponseBody() throws IMPSException {

		// Validate empty response body
		mockStandardProperties(true);

		ResponseEntity<String> response = ResponseEntity.ok("");

		when(restTemplate.exchange(anyString(), eq(HttpMethod.POST), any(HttpEntity.class), eq(String.class)))
				.thenReturn(response);

		String result = client.requestToHost("request", trace);

		assertEquals("", result);
	}

	@Test
	void testRequestToHost_WebClient_Success() throws IMPSException {

		// Validate WebClient success
		mockStandardProperties(false);

		WebClientMocks mocks = createWebClientMocks();

		when(mocks.responseSpec.bodyToMono(String.class)).thenReturn(Mono.just("SUCCESS"));

		String result = client.requestToHost("request", trace);

		assertEquals("SUCCESS", result);

		verify(webClient).post();
		verify(mocks.requestBodyUriSpec).uri("http://localhost");
		verify(mocks.requestBodyUriSpec).header("Content-Type", "application/json");
		verify(mocks.requestBodyUriSpec).bodyValue("request");
	}

	@Test
	void testRequestToHost_WebClient_EmptyResponse() throws IMPSException {

		// Validate empty WebClient response
		mockStandardProperties(false);

		WebClientMocks mocks = createWebClientMocks();

		when(mocks.responseSpec.bodyToMono(String.class)).thenReturn(Mono.just(""));

		String result = client.requestToHost("request", trace);

		assertEquals("", result);
	}

	@Test
	void testRequestToHost_WebClient_NullResponse() throws IMPSException {

		// Validate null WebClient response
		mockStandardProperties(false);

		WebClientMocks mocks = createWebClientMocks();

		when(mocks.responseSpec.bodyToMono(String.class)).thenReturn(Mono.empty());

		String result = client.requestToHost("request", trace);

		assertEquals(null, result);
	}

	@Test
	void testRequestToHost_WebClient_Exception() {

		// Validate WebClient failure
		mockStandardProperties(false);

		WebClient.RequestBodyUriSpec requestBodyUriSpec = mock(WebClient.RequestBodyUriSpec.class);

		when(webClient.post()).thenReturn(requestBodyUriSpec);

		when(requestBodyUriSpec.uri(anyString())).thenThrow(new RuntimeException("Connection failed"));

		IMPSException exception = assertThrows(IMPSException.class, () -> client.requestToHost("request", trace));

		assertEquals("CSS Validation API call failed using WebClient", exception.getDescription());
	}

	@Test
	void testRequestToHost_WebClient_HeaderException() {

		// Validate WebClient header failure
		mockStandardProperties(false);

		WebClient.RequestBodyUriSpec requestBodyUriSpec = mock(WebClient.RequestBodyUriSpec.class);

		when(webClient.post()).thenReturn(requestBodyUriSpec);

		when(requestBodyUriSpec.uri(anyString())).thenReturn(requestBodyUriSpec);

		when(requestBodyUriSpec.header(anyString(), anyString())).thenThrow(new RuntimeException("Header failed"));

		IMPSException exception = assertThrows(IMPSException.class, () -> client.requestToHost("request", trace));

		assertEquals("CSS Validation API call failed using WebClient", exception.getDescription());
	}

	@Test
	void testRequestToHost_WebClient_BodyException() {

		// Validate WebClient retrieve failure
		mockStandardProperties(false);

		WebClient.RequestBodyUriSpec requestBodyUriSpec = mock(WebClient.RequestBodyUriSpec.class);

		@SuppressWarnings("unchecked")
		WebClient.RequestHeadersSpec<?> requestHeadersSpec = mock(WebClient.RequestHeadersSpec.class);

		when(webClient.post()).thenReturn(requestBodyUriSpec);

		when(requestBodyUriSpec.uri(anyString())).thenReturn(requestBodyUriSpec);

		when(requestBodyUriSpec.header(anyString(), anyString())).thenReturn(requestBodyUriSpec);

		doReturn(requestHeadersSpec).when(requestBodyUriSpec).bodyValue(anyString());

		when(requestHeadersSpec.retrieve()).thenThrow(new RuntimeException("Retrieve failed"));

		IMPSException exception = assertThrows(IMPSException.class, () -> client.requestToHost("request", trace));

		assertEquals("CSS Validation API call failed using WebClient", exception.getDescription());
	}

	@Test
	void testRequestToHost_InvalidTimeout() {

		mockProperty("url", "http://localhost");
		mockProperty("response.wait.time", "ABC");

		IMPSException exception = assertThrows(IMPSException.class, () -> client.requestToHost("request", trace));

		assertEquals("Failed to invoke CSS Validation API", exception.getDescription());
	}

	@Test
	void testRequestToHost_NegativeTimeout() throws IMPSException {

		// Validate negative timeout
		mockProperty("url", "http://localhost");
		mockProperty("response.wait.time", "-10");
		mockProperty("resttemplate.enabled", "false");

		WebClientMocks mocks = createWebClientMocks();

		when(mocks.responseSpec.bodyToMono(String.class)).thenReturn(Mono.just("SUCCESS"));

		String result = client.requestToHost("request", trace);

		assertEquals("SUCCESS", result);
	}

	@Test
	void testRequestToHost_PropertyServiceException() {

		// Validate property service failure
		when(propertyService.findBySourceAndPropertyName(anyString(), anyString()))
				.thenThrow(new RuntimeException("DB Error"));

		IMPSException exception = assertThrows(IMPSException.class, () -> client.requestToHost("request", trace));

		assertEquals("Failed to invoke CSS Validation API", exception.getDescription());
	}

	@Test
	void testRequestToHost_NullUrlProperty() {

		// Validate null URL property
		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css", "url")).thenReturn(null);

		IMPSException exception = assertThrows(IMPSException.class, () -> client.requestToHost("request", trace));

		assertEquals("Failed to invoke CSS Validation API", exception.getDescription());
	}

	@Test
	void testRequestToHost_NullTimeoutProperty() {

		// Validate null timeout property
		mockProperty("url", "http://localhost");

		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css", "response.wait.time")).thenReturn(null);

		IMPSException exception = assertThrows(IMPSException.class, () -> client.requestToHost("request", trace));

		assertEquals("Failed to invoke CSS Validation API", exception.getDescription());
	}

	@Test
	void testRequestToHost_NullEnabledProperty() {

		// Validate null enabled property
		mockProperty("url", "http://localhost");
		mockProperty("response.wait.time", "30");

		when(propertyService.findBySourceAndPropertyName("imps.creditcard.css", "resttemplate.enabled"))
				.thenReturn(null);

		IMPSException exception = assertThrows(IMPSException.class, () -> client.requestToHost("request", trace));

		assertEquals("Failed to invoke CSS Validation API", exception.getDescription());
	}

	@Test
	void testRequestToHost_HeadersContentType() throws IMPSException {

		// Validate JSON content type
		mockStandardProperties(true);

		ResponseEntity<String> response = ResponseEntity.ok("SUCCESS");

		when(restTemplate.exchange(eq("http://localhost"), eq(HttpMethod.POST), any(HttpEntity.class),
				eq(String.class))).thenAnswer(invocation -> {

					HttpEntity<?> entity = invocation.getArgument(2);

					assertEquals("application/json", entity.getHeaders().getFirst("Content-Type"));

					assertEquals("request", entity.getBody());

					return response;
				});

		String result = client.requestToHost("request", trace);

		assertEquals("SUCCESS", result);
	}

	@Test
	void testRequestToHost_WebClient_ResponseError() {
		mockStandardProperties(false);

		WebClientMocks mocks = createWebClientMocks();
		when(mocks.responseSpec.bodyToMono(String.class))
				.thenReturn(Mono.error(new RuntimeException("Response error")));

		IMPSException exception = assertThrows(IMPSException.class, () -> client.requestToHost("request", trace));

		assertEquals("CSS Validation API call failed using WebClient", exception.getDescription());
	}

	@Test
	void testRequestToHost_RestTemplate_Timeout() {

		mockStandardProperties(true);

		when(restTemplate.exchange(anyString(), eq(HttpMethod.POST), any(HttpEntity.class), eq(String.class)))
				.thenThrow(new ResourceAccessException("Read timed out"));

		IMPSException exception = assertThrows(IMPSException.class, () -> client.requestToHost("request", trace));

		assertEquals("CSS Prime API timeout", exception.getDescription());
	}
}