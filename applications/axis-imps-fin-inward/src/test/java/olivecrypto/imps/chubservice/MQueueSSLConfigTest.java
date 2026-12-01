package olivecrypto.imps.chubservice;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.util.UUID;

import javax.net.ssl.SSLContext;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

@ExtendWith(MockitoExtension.class)
class MQueueSSLConfigTest {

	private static final String SOURCE = "chub";
	private static final String HOST_PROPERTY = "chub.imps.ssl.host";
	private static final String PORT_PROPERTY = "chub.imps.ssl.port";
	private static final String QM_PROPERTY = "chub.imps.ssl.qmanger.name";
	private static final String CHANNEL_PROPERTY = "chub.imps.ssl.channel";
	private static final String TEST_HOST = InetAddress.getLoopbackAddress().getHostName();

	// Random, test-only values generated at runtime (no hard-coded credentials)
	private static final String STORE_SECRET = UUID.randomUUID().toString();
	private static final String WRONG_SECRET = UUID.randomUUID().toString();

	@Mock
	private PropertyService propertyService;

	private MQueueSSLConfig config;

	@TempDir
	Path tempDir;

	@BeforeEach
	void setUp() {
		config = spy(new MQueueSSLConfig(propertyService));

		ReflectionTestUtils.setField(config, "host", TEST_HOST);
		ReflectionTestUtils.setField(config, "port", "1414");
		ReflectionTestUtils.setField(config, "channel", "CHANNEL1");
		ReflectionTestUtils.setField(config, "quename", "QUEUE1");
		ReflectionTestUtils.setField(config, "file", "dummy.jks");
		ReflectionTestUtils.setField(config, "password", STORE_SECRET);
		ReflectionTestUtils.setField(config, "mqCipher", "TLS_RSA_WITH_AES_128_CBC_SHA256");
		ReflectionTestUtils.setField(config, "cacheSize", 5);
		ReflectionTestUtils.setField(config, "connTimeOutPropertyName", "XMSC_WMQ_CONNECT_TIMEOUT");
		ReflectionTestUtils.setField(config, "connTimeOutValue", "30000");
	}

	@Test
	void sslJmsTemplateSuccess() throws Exception {
		mockMqProperties();

		SSLContext sslContext = mock(SSLContext.class);
		doReturn(SSLContext.getDefault().getSocketFactory()).when(sslContext).getSocketFactory();
		doReturn(sslContext).when(config).initializeSSLContext();

		JmsTemplate template = config.sslJmsTemplate();

		assertNotNull(template);
	}

	@Test
	void sslJmsTemplateInvalidPort() {
		when(propertyService.findBySourceAndPropertyName(SOURCE, HOST_PROPERTY))
				.thenReturn(createProperty(TEST_HOST));
		when(propertyService.findBySourceAndPropertyName(SOURCE, PORT_PROPERTY))
				.thenReturn(createProperty("INVALID_PORT"));

		assertThrows(NumberFormatException.class, () -> config.sslJmsTemplate());
	}

	@Test
	void sslJmsTemplateSslContextException() throws Exception {
		mockMqProperties();

		doThrow(new IOException("SSL initialization failed")).when(config).initializeSSLContext();

		assertThrows(IOException.class, () -> config.sslJmsTemplate());
	}

	@Test
	void initializeSSLContextSuccess() throws Exception {
		Path keyStorePath = createValidKeyStore();
		ReflectionTestUtils.setField(config, "file", keyStorePath.toString());

		SSLContext sslContext = config.initializeSSLContext();

		assertNotNull(sslContext);
		assertNotNull(sslContext.getSocketFactory());
	}

	@Test
	void initializeSSLContextFileNotFound() {
		Path missingFile = tempDir.resolve("missing.jks");
		ReflectionTestUtils.setField(config, "file", missingFile.toString());

		assertThrows(IOException.class, () -> config.initializeSSLContext());
	}

	@Test
	void initializeSSLContextInvalidPassword() throws Exception {
		Path keyStorePath = createValidKeyStore();
		ReflectionTestUtils.setField(config, "file", keyStorePath.toString());
		ReflectionTestUtils.setField(config, "password", WRONG_SECRET);

		assertThrows(IOException.class, () -> config.initializeSSLContext());
	}

	private void mockMqProperties() {
		when(propertyService.findBySourceAndPropertyName(SOURCE, HOST_PROPERTY))
				.thenReturn(createProperty(TEST_HOST));
		when(propertyService.findBySourceAndPropertyName(SOURCE, PORT_PROPERTY)).thenReturn(createProperty("1414"));
		when(propertyService.findBySourceAndPropertyName(SOURCE, QM_PROPERTY)).thenReturn(createProperty("QM1"));
		when(propertyService.findBySourceAndPropertyName(SOURCE, CHANNEL_PROPERTY))
				.thenReturn(createProperty("CHANNEL1"));
	}

	private PropertyConfiguration createProperty(String value) {
		PropertyConfiguration property = new PropertyConfiguration();
		property.setPropertyValue(value);
		return property;
	}

	private Path createValidKeyStore() throws Exception {
		Path keyStorePath = tempDir.resolve("test-keystore.jks");

		KeyStore keyStore = KeyStore.getInstance("JKS");
		keyStore.load(null, STORE_SECRET.toCharArray());

		try (OutputStream outputStream = Files.newOutputStream(keyStorePath)) {
			keyStore.store(outputStream, STORE_SECRET.toCharArray());
		}
		return keyStorePath;
	}
}