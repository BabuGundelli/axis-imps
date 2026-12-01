
package olivecrypto.imps.cc.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.core.env.Environment;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

class CCRestTemplateConfigTest {

	private PropertyService propertyService;
	private Environment env;
	private CCRestTemplateConfig config;

	@TempDir
	Path tempDir;

	@BeforeEach
	void setUp() {
		propertyService = mock(PropertyService.class);
		env = mock(Environment.class);

		config = new CCRestTemplateConfig(propertyService);

		ReflectionTestUtils.setField(config, "env", env);
		ReflectionTestUtils.setField(config, "username", "testUser");
		ReflectionTestUtils.setField(config, "password", "testPassword");
		when(env.getProperty("credit.connectionTimeOut", "10000")).thenReturn("10");
	}

	@Test
	void restTemplate_validConfiguration_shouldCreateRestTemplate() throws Exception {
		Path trustStore = createTrustStoreFile();

		setSslProperties(trustStore);
		mockConnectionProperties("100", "20");

		RestTemplate restTemplate = config.restTemplate();

		assertNotNull(restTemplate);
		assertTrue(restTemplate.getRequestFactory() instanceof HttpComponentsClientHttpRequestFactory);
	}

	@Test
	void restTemplate_nullConnectionLimits_shouldUseDefaultValues() throws Exception {
		Path trustStore = createTrustStoreFile();

		setSslProperties(trustStore);
		mockConnectionProperties(null, null);

		RestTemplate restTemplate = config.restTemplate();

		assertNotNull(restTemplate);
		assertTrue(restTemplate.getRequestFactory() instanceof HttpComponentsClientHttpRequestFactory);
	}

	@Test
	void restTemplate_invalidTimeout_shouldThrowException() throws Exception {
		Path trustStore = createTrustStoreFile();

		setSslProperties(trustStore);
		mockConnectionProperties("100", "20");

		when(env.getProperty("credit.connectionTimeOut", "10000")).thenReturn("invalid");

		assertThrows(NumberFormatException.class, () -> config.restTemplate());
	}

	@Test
	void restTemplate_invalidSslProtocol_shouldThrowException() throws Exception {
		Path trustStore = createTrustStoreFile();

		ReflectionTestUtils.setField(config, "trustStore", trustStore.toString());
		ReflectionTestUtils.setField(config, "trustStorePassword", "password");

		mockProperty("invalid-protocol", "ssl.version");
		mockConnectionProperties("100", "20");

		assertThrows(Exception.class, () -> config.restTemplate());
	}

	@Test
	void restTemplate_propertyServiceException_shouldPropagateException() {
		when(propertyService.findBySourceAndPropertyName("cc", "ssl.version"))
				.thenThrow(new RuntimeException("Property service error"));

		assertThrows(RuntimeException.class, () -> config.restTemplate());
	}

	private void setSslProperties(Path trustStore) {
		ReflectionTestUtils.setField(config, "trustStore", trustStore.toString());
		ReflectionTestUtils.setField(config, "trustStorePassword", "password");

		mockProperty("TLS", "ssl.version");
	}

	private void mockConnectionProperties(String maxConnections, String maxConnectionsPerRoute) {
		mockProperty(maxConnections, "rest.max.connections");
		mockProperty(maxConnectionsPerRoute, "rest.max.connections.per.route");
	}

	private void mockProperty(String value, String propertyName) {
		PropertyConfiguration property = mock(PropertyConfiguration.class);

		when(propertyService.findBySourceAndPropertyName("cc", propertyName)).thenReturn(property);
		when(property.getPropertyValue()).thenReturn(value);
	}

	private Path createTrustStoreFile() throws Exception {
		Path trustStore = tempDir.resolve("test-truststore.p12");

		KeyStore keyStore = KeyStore.getInstance("PKCS12");
		keyStore.load(null, "password".toCharArray());

		try (OutputStream outputStream = Files.newOutputStream(trustStore)) {
			keyStore.store(outputStream, "password".toCharArray());
		}

		return trustStore;
	}
}
