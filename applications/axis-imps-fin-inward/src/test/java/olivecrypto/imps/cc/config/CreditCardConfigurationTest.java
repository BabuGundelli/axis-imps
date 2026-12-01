package olivecrypto.imps.cc.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.when;

import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.util.UUID;

import javax.net.ssl.SSLContext;

import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.core.env.Environment;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;
import org.springframework.ws.transport.http.HttpComponentsMessageSender;

import olivecrypto.imps.cc.service.CreditClient;

class CreditCardConfigurationTest {

	// Random, test-only values generated at runtime (no hard-coded credentials)
	private static final String STORE_SECRET = UUID.randomUUID().toString();
	private static final String SERVICE_SECRET = UUID.randomUUID().toString();

	private CreditCardConfiguration config;

	private Environment env;

	@TempDir
	private Path tempDir;

	@BeforeEach
	void setUp() throws Exception {

		config = spy(new CreditCardConfiguration());
		env = mock(Environment.class);

		ReflectionTestUtils.setField(config, "env", env);

		ReflectionTestUtils.setField(config, "trustStore", "dummy.jks");
		ReflectionTestUtils.setField(config, "trustStorePassword", STORE_SECRET);

		ReflectionTestUtils.setField(config, "username", "testuser");
		ReflectionTestUtils.setField(config, "password", SERVICE_SECRET);

		ReflectionTestUtils.setField(config, "connectionTimeOut", "15000");
		ReflectionTestUtils.setField(config, "readTimeOut", "15000");

		when(env.getProperty("prime.username")).thenReturn("testuser");
		when(env.getProperty("prime.password")).thenReturn(SERVICE_SECRET);

		when(env.getProperty("default.creditUrl"))
        .thenReturn("http://localhost/test");

		SSLContext sslContext = SSLContext.getDefault();
		doReturn(sslContext).when(config).sslContext();
	}

	@Test
	void testMarshaller() {

		Jaxb2Marshaller marshaller = config.marshaller();

		assertNotNull(marshaller);
	}

	@Test
	void testPoolingManager() throws Exception {

		try (PoolingHttpClientConnectionManager manager = config.poolingManager()) {

			assertNotNull(manager);
			assertEquals(100, manager.getMaxTotal());
			assertEquals(100, manager.getDefaultMaxPerRoute());
		}
	}

	@Test
	void testHttpClient() throws Exception {

		try (PoolingHttpClientConnectionManager manager = config.poolingManager();
				CloseableHttpClient client = (CloseableHttpClient) config.httpClient(manager)) {

			assertNotNull(client);
		}
	}

	@Test
	void testHttpComponentsMessageSender() throws Exception {

		try (PoolingHttpClientConnectionManager manager = config.poolingManager();
				CloseableHttpClient client = (CloseableHttpClient) config.httpClient(manager)) {

			HttpComponentsMessageSender sender = config.httpComponentsMessageSender(client);

			assertNotNull(sender);
		}
	}

	@Test
	void testMessageFactory() throws Exception {

		SaajSoapMessageFactory factory = config.messageFactory();

		assertNotNull(factory);
	}

	@Test
	void testMfClient() throws Exception {

		Jaxb2Marshaller marshaller = config.marshaller();

		try (PoolingHttpClientConnectionManager manager = config.poolingManager();
				CloseableHttpClient client = (CloseableHttpClient) config.httpClient(manager)) {

			HttpComponentsMessageSender sender = config.httpComponentsMessageSender(client);

			SaajSoapMessageFactory factory = config.messageFactory();

			CreditClient creditClient = config.mfClient(marshaller, sender, factory);

			assertNotNull(creditClient);
			assertNotNull(creditClient.getWebServiceTemplate());
		}
	}

	@Test
	void testSslContextSuccess() throws Exception {

		char[] secret = STORE_SECRET.toCharArray();
		Path trustStorePath = tempDir.resolve("test-truststore.jks");

		KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
		keyStore.load(null, secret);

		try (OutputStream outputStream = Files.newOutputStream(trustStorePath)) {
			keyStore.store(outputStream, secret);
		}

		CreditCardConfiguration sslConfig = new CreditCardConfiguration();

		ReflectionTestUtils.setField(sslConfig, "trustStore", trustStorePath.toString());
		ReflectionTestUtils.setField(sslConfig, "trustStorePassword", STORE_SECRET);

		SSLContext sslContext = sslConfig.sslContext();

		assertNotNull(sslContext);
		assertEquals("TLS", sslContext.getProtocol());
	}
}