package olivecrypto.imps.eph.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Answers.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.when;
import java.nio.file.Path;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileOutputStream;
import java.security.KeyStore;
import java.util.UUID;

import javax.net.ssl.SSLContext;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jms.connection.SingleConnectionFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.data.service.PropertyService;

@ExtendWith(MockitoExtension.class)
class GPSMQueueSSLConfigTest {

	// Random test-only value (avoids hard-coded credential findings)
	private static final String STORE_SECRET = UUID.randomUUID().toString();

	@Mock(answer = RETURNS_DEEP_STUBS)
	private PropertyService propertyService;

	private GPSMQueueSSLConfig config;
	@TempDir
	Path tempDir;


	@BeforeEach
	void setUp() {
		config = spy(new GPSMQueueSSLConfig(propertyService));

		ReflectionTestUtils.setField(config, "recivequeueName", "IN.Q");
		ReflectionTestUtils.setField(config, "quename", "OUT.Q");
		ReflectionTestUtils.setField(config, "file", "dummy.jks");
		ReflectionTestUtils.setField(config, "password", STORE_SECRET);
		ReflectionTestUtils.setField(config, "mqCipher", "TLS_RSA_WITH_AES_128_CBC_SHA256");
		ReflectionTestUtils.setField(config, "connTimeOutPropertyName", "XMSC.WMQ.CONNECTION_TIMEOUT");
		ReflectionTestUtils.setField(config, "connTimeOutValue", "5000");
	}

	@Test
	void provideJmsTemplateShouldCreateTemplate() throws Exception {
		mockConnectionProperties();

		doReturn(createSSLContext()).when(config).initializeSSLContext();

		JmsTemplate template = config.provideJmsTemplate();

		assertNotNull(template);
		assertNotNull(template.getConnectionFactory());
		assertTrue(template.getConnectionFactory() instanceof SingleConnectionFactory);
	}

	@Test
	void connectionFactoryShouldReturnSingleConnectionFactory() throws Exception {
		mockConnectionProperties();

		doReturn(createSSLContext()).when(config).initializeSSLContext();

		Object connectionFactory = ReflectionTestUtils.invokeMethod(config, "connectionFactory");

		assertNotNull(connectionFactory);
		assertTrue(connectionFactory instanceof SingleConnectionFactory);
	}

	@Test
	void provideJmsTemplateWhenSslContextIsNullShouldThrowRuntimeException() throws Exception {

		mockConnectionProperties();

		doReturn(null).when(config).initializeSSLContext();

		assertThrows(RuntimeException.class, () -> config.provideJmsTemplate());
	}

	@Test
	void provideJmsTemplateWhenSslInitializationThrowsExceptionShouldThrowRuntimeException() throws Exception {

		mockConnectionProperties();

		doThrow(new RuntimeException("SSL initialization failed")).when(config).initializeSSLContext();

		assertThrows(RuntimeException.class, () -> config.provideJmsTemplate());
	}

	@Test
	void connectionFactoryWhenPortIsInvalidShouldThrowRuntimeException() {
		mockProperty("acmq.server.host", "localhost");
		mockProperty("acmq.server.port", "INVALID_PORT");

		assertThrows(RuntimeException.class, () -> ReflectionTestUtils.invokeMethod(config, "connectionFactory"));
	}

	@Test
	void initializeSSLContextWhenFileIsInvalidShouldReturnNull() throws Exception {
		GPSMQueueSSLConfig testConfig = new GPSMQueueSSLConfig(propertyService);

		ReflectionTestUtils.setField(testConfig, "file", "invalid-file.jks");
		ReflectionTestUtils.setField(testConfig, "password", STORE_SECRET);

		SSLContext sslContext = testConfig.initializeSSLContext();

		assertNull(sslContext);
	}


	@Test
	void initializeSSLContextWhenValidKeyStoreProvidedShouldReturnSSLContext() throws Exception {

	    File tempJks = tempDir.resolve("gps-test.jks").toFile();

	    KeyStore keyStore = KeyStore.getInstance("JKS");
	    keyStore.load(null, null);

	    try (FileOutputStream outputStream = new FileOutputStream(tempJks)) {
	        keyStore.store(outputStream, STORE_SECRET.toCharArray());
	    }

	    GPSMQueueSSLConfig testConfig = new GPSMQueueSSLConfig(propertyService);

	    ReflectionTestUtils.setField(testConfig, "file", tempJks.getAbsolutePath());
	    ReflectionTestUtils.setField(testConfig, "password", STORE_SECRET);

	    SSLContext sslContext = testConfig.initializeSSLContext();

	    assertNotNull(sslContext);
	}

	private SSLContext createSSLContext() throws Exception {
		SSLContext sslContext = SSLContext.getInstance("TLS");
		sslContext.init(null, null, null);
		return sslContext;
	}

	private void mockConnectionProperties() {
		mockProperty("acmq.server.host", "localhost");
		mockProperty("acmq.server.port", "1414");
		mockProperty("acmq.queuemanager.name", "QM1");
		mockProperty("acmq.server.channel", "DEV.APP.SVRCONN");
	}

	private void mockProperty(String propertyName, String propertyValue) {
		when(propertyService.findBySourceAndPropertyName("gps", propertyName).getPropertyValue())
				.thenReturn(propertyValue);
	}
}