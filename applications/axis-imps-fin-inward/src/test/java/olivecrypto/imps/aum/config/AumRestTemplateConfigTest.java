
package olivecrypto.imps.aum.config;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.doThrow;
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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.data.service.PropertyService;

@ExtendWith(MockitoExtension.class)
class AumRestTemplateConfigTest {

	@Mock(answer = Answers.RETURNS_DEEP_STUBS)
	private PropertyService propertyService;

	private AumRestTemplateConfig config;

	@BeforeEach
	void setUp() {
		config = new AumRestTemplateConfig(propertyService);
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

		} finally {
			HttpsURLConnection.setDefaultSSLSocketFactory(originalSocketFactory);
			HttpsURLConnection.setDefaultHostnameVerifier(originalHostnameVerifier);
		}
	}

	@Test
	void createInsecureRestTemplate_invalidConnectionTimeout() {

		when(propertyService.findBySourceAndPropertyName("aum", "connection.timeout").getPropertyValue())
				.thenReturn("INVALID");

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> config.createInsecureRestTemplate());

		assertEquals("Error building insecure RestTemplate", exception.getMessage());
	}

	@Test
	void createInsecureRestTemplate_invalidReadTimeout() {

		when(propertyService.findBySourceAndPropertyName("aum", "connection.timeout").getPropertyValue())
				.thenReturn("5000");

		when(propertyService.findBySourceAndPropertyName("aum", "read.timeout").getPropertyValue())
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
				.findBySourceAndPropertyName("aum", "connection.timeout");

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
				() -> config.createInsecureRestTemplate());

		assertEquals("Error building insecure RestTemplate", exception.getMessage());
	}

	private void stubProperties(String connectionTimeout, String readTimeout, String tlsVersion) {

		when(propertyService.findBySourceAndPropertyName("aum", "connection.timeout").getPropertyValue())
				.thenReturn(connectionTimeout);

		when(propertyService.findBySourceAndPropertyName("aum", "read.timeout").getPropertyValue())
				.thenReturn(readTimeout);

		when(propertyService.findBySourceAndPropertyName("aum", "ssl.version").getPropertyValue())
				.thenReturn(tlsVersion);
	}

	@Test
	void createInsecureRestTemplate_trustManagerAndHostnameVerifier() throws Exception {

		stubProperties("5000", "10000", "TLSv1.2");

		SSLSocketFactory originalSocketFactory = HttpsURLConnection.getDefaultSSLSocketFactory();
		HostnameVerifier originalHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();

		SSLContext mockContext = mock(SSLContext.class);
		when(mockContext.getSocketFactory()).thenReturn(mock(SSLSocketFactory.class));

		try (MockedStatic<SSLContext> sslStatic = mockStatic(SSLContext.class)) {
			sslStatic.when(() -> SSLContext.getInstance("TLSv1.2")).thenReturn(mockContext);

			config.createInsecureRestTemplate();

			// Capture the real TrustManager[] created inside AumRestTemplateConfig
			ArgumentCaptor<TrustManager[]> captor = ArgumentCaptor.forClass(TrustManager[].class);
			verify(mockContext).init(isNull(), captor.capture(), any(SecureRandom.class));

			X509TrustManager trustManager = (X509TrustManager) captor.getValue()[0];

			assertEquals(0, trustManager.getAcceptedIssuers().length);
			assertDoesNotThrow(() -> trustManager.checkClientTrusted(new X509Certificate[0], "RSA"));
			assertDoesNotThrow(() -> trustManager.checkServerTrusted(new X509Certificate[0], "RSA"));

			// Covers the (hostname, session) -> true lambda
			assertTrue(HttpsURLConnection.getDefaultHostnameVerifier().verify("localhost", null));

		} finally {
			HttpsURLConnection.setDefaultSSLSocketFactory(originalSocketFactory);
			HttpsURLConnection.setDefaultHostnameVerifier(originalHostnameVerifier);
		}
	}
}
