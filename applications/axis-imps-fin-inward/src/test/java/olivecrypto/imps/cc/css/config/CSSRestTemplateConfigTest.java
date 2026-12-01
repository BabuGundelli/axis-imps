package olivecrypto.imps.cc.css.config;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.security.SecureRandom;
import java.security.cert.X509Certificate;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.MockedStatic;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

class CSSRestTemplateConfigTest {

	private PropertyService propertyService;
	private CSSRestTemplateConfig config;

	private SSLSocketFactory originalSocketFactory;
	private HostnameVerifier originalHostnameVerifier;

	@BeforeEach
	void setUp() {
		propertyService = mock(PropertyService.class);
		config = new CSSRestTemplateConfig(propertyService);

		originalSocketFactory = HttpsURLConnection.getDefaultSSLSocketFactory();
		originalHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
	}

	@AfterEach
	void restoreSslDefaults() {
		HttpsURLConnection.setDefaultSSLSocketFactory(originalSocketFactory);
		HttpsURLConnection.setDefaultHostnameVerifier(originalHostnameVerifier);
	}

	private void mockProperty(String name, String value) {
		PropertyConfiguration property = mock(PropertyConfiguration.class);

		when(property.getPropertyValue()).thenReturn(value);
		when(propertyService.findBySourceAndPropertyName(CSSRestTemplateConfig.PROPERTY_SOURCE, name))
				.thenReturn(property);
	}

	@Test
	void createInsecureRestTemplate_shouldReturnConfiguredRestTemplate() {
		mockProperty("connection.timeout", "30000");
		mockProperty("read.timeout", "30000");
		mockProperty("ssl.version", "TLSv1.2");

		RestTemplate restTemplate = config.createInsecureRestTemplate();

		assertNotNull(restTemplate);
		assertInstanceOf(SimpleClientHttpRequestFactory.class, restTemplate.getRequestFactory());

		SimpleClientHttpRequestFactory factory = (SimpleClientHttpRequestFactory) restTemplate.getRequestFactory();

		assertEquals(30000, ReflectionTestUtils.getField(factory, "connectTimeout"));
		assertEquals(30000, ReflectionTestUtils.getField(factory, "readTimeout"));

		assertNotNull(HttpsURLConnection.getDefaultSSLSocketFactory());
		assertNotNull(HttpsURLConnection.getDefaultHostnameVerifier());
	}

	@Test
	void createInsecureRestTemplate_whenConnectionTimeoutIsInvalid_shouldThrowException() {
		mockProperty("connection.timeout", "ABC");
		mockProperty("read.timeout", "30000");
		mockProperty("ssl.version", "TLSv1.2");

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> config.createInsecureRestTemplate());

		assertEquals("Error building RestTemplate", exception.getMessage());
		assertInstanceOf(NumberFormatException.class, exception.getCause());
	}

	@Test
	void createInsecureRestTemplate_whenSslVersionIsInvalid_shouldThrowException() {
		mockProperty("connection.timeout", "30000");
		mockProperty("read.timeout", "30000");
		mockProperty("ssl.version", "INVALID_TLS");

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> config.createInsecureRestTemplate());

		assertEquals("Error building RestTemplate", exception.getMessage());
		assertNotNull(exception.getCause());
	}

	@Test
	void createInsecureRestTemplate_whenReadTimeoutIsInvalid_shouldThrowException() {
		mockProperty("connection.timeout", "30000");
		mockProperty("read.timeout", "INVALID");
		mockProperty("ssl.version", "TLSv1.2");

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> config.createInsecureRestTemplate());

		assertEquals("Error building RestTemplate", exception.getMessage());
		assertInstanceOf(NumberFormatException.class, exception.getCause());
	}

	@Test
	void createInsecureRestTemplate_shouldCoverTrustManagerAndHostnameVerifier() throws Exception {
		mockProperty("connection.timeout", "30000");
		mockProperty("read.timeout", "30000");
		mockProperty("ssl.version", "TLSv1.2");

		SSLContext mockContext = mock(SSLContext.class);
		when(mockContext.getSocketFactory()).thenReturn(mock(SSLSocketFactory.class));

		try (MockedStatic<SSLContext> sslStatic = mockStatic(SSLContext.class)) {
			sslStatic.when(() -> SSLContext.getInstance("TLSv1.2")).thenReturn(mockContext);

			RestTemplate restTemplate = config.createInsecureRestTemplate();
			assertNotNull(restTemplate);

			// Capture the real TrustManager[] created inside CSSRestTemplateConfig
			ArgumentCaptor<TrustManager[]> captor = ArgumentCaptor.forClass(TrustManager[].class);
			verify(mockContext).init(isNull(), captor.capture(), any(SecureRandom.class));

			X509TrustManager trustManager = (X509TrustManager) captor.getValue()[0];

			// Covers getAcceptedIssuers, checkClientTrusted, checkServerTrusted
			assertEquals(0, trustManager.getAcceptedIssuers().length);
			assertDoesNotThrow(() -> trustManager.checkClientTrusted(new X509Certificate[0], "RSA"));
			assertDoesNotThrow(() -> trustManager.checkServerTrusted(new X509Certificate[0], "RSA"));

			// Covers the (hostname, session) -> true lambda
			assertTrue(HttpsURLConnection.getDefaultHostnameVerifier().verify("localhost", null));
		}
		// JVM-wide SSL defaults are restored by @AfterEach
	}
}