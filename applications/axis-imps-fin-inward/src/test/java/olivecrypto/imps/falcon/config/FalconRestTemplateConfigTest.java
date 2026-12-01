
package olivecrypto.imps.falcon.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.data.service.PropertyService;

@ExtendWith(MockitoExtension.class)
class FalconRestTemplateConfigTest {

	@Mock(answer = Answers.RETURNS_DEEP_STUBS)
	private PropertyService propertyService;

	private FalconRestTemplateConfig config;

	@BeforeEach
	void setUp() {
		config = new FalconRestTemplateConfig(propertyService);
	}

	@Test
	void createInsecureRestTemplate_success() {

		stubProperties("5000", "10000", "TLSv1.2");

		SSLSocketFactory originalSocketFactory = HttpsURLConnection.getDefaultSSLSocketFactory();

		HostnameVerifier originalHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();

		try {
			RestTemplate restTemplate = config.createInsecureRestTemplate();

			assertNotNull(restTemplate);
			assertInstanceOf(SimpleClientHttpRequestFactory.class, restTemplate.getRequestFactory());

			assertNotNull(HttpsURLConnection.getDefaultSSLSocketFactory());
			assertNotNull(HttpsURLConnection.getDefaultHostnameVerifier());

		} finally {
			HttpsURLConnection.setDefaultSSLSocketFactory(originalSocketFactory);
			HttpsURLConnection.setDefaultHostnameVerifier(originalHostnameVerifier);
		}
	}

	@Test
	void createInsecureRestTemplate_invalidConnectionTimeout() {

		when(propertyService.findBySourceAndPropertyName("falcon", "falcon.connection.timeout.millis")
				.getPropertyValue()).thenReturn("INVALID");

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> config.createInsecureRestTemplate());

		assertEquals("Error building insecure RestTemplate", exception.getMessage());
	}

	@Test
	void createInsecureRestTemplate_invalidReadTimeout() {

		when(propertyService.findBySourceAndPropertyName("falcon", "falcon.connection.timeout.millis")
				.getPropertyValue()).thenReturn("5000");

		when(propertyService.findBySourceAndPropertyName("falcon", "falcon.read.timeout.millis").getPropertyValue())
				.thenReturn("INVALID");

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> config.createInsecureRestTemplate());

		assertEquals("Error building insecure RestTemplate", exception.getMessage());
	}

	@Test
	void createInsecureRestTemplate_invalidTlsVersion() {

		stubProperties("5000", "10000", "INVALID_TLS");

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> config.createInsecureRestTemplate());

		assertEquals("Error building insecure RestTemplate", exception.getMessage());
	}

	@Test
	void createInsecureRestTemplate_propertyServiceException() {

		doThrow(new IllegalStateException("Property service error")).when(propertyService)
				.findBySourceAndPropertyName("falcon", "falcon.connection.timeout.millis");

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> config.createInsecureRestTemplate());

		assertEquals("Error building insecure RestTemplate", exception.getMessage());
	}

	private void stubProperties(String connectionTimeout, String readTimeout, String tlsVersion) {

		when(propertyService.findBySourceAndPropertyName("falcon", "falcon.connection.timeout.millis")
				.getPropertyValue()).thenReturn(connectionTimeout);

		when(propertyService.findBySourceAndPropertyName("falcon", "falcon.read.timeout.millis").getPropertyValue())
				.thenReturn(readTimeout);

		when(propertyService.findBySourceAndPropertyName("falcon", "falcon.tls.version").getPropertyValue())
				.thenReturn(tlsVersion);
	}
}
