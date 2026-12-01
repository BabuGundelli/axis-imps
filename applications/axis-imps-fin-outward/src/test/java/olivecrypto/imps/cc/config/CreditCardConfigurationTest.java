package olivecrypto.imps.cc.config;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import javax.net.ssl.SSLContext;

import org.apache.http.client.HttpClient;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.env.Environment;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;
import org.springframework.ws.transport.http.HttpComponentsMessageSender;

import olivecrypto.imps.cc.service.CreditClient;

class CreditCardConfigurationTest {

    private CreditCardConfiguration config;
    private Environment env;

    @BeforeEach
    void setUp() throws Exception {
        config = spy(new CreditCardConfiguration());

        env = mock(Environment.class);
        ReflectionTestUtils.setField(config, "env", env);

        when(env.getProperty(eq("credit.readTimeOut"), anyString())).thenReturn("15000");
        when(env.getProperty(eq("credit.connectionTimeOut"), anyString())).thenReturn("15000");
        when(env.getProperty(eq("prime.username"))).thenReturn("testuser");
        when(env.getProperty(eq("prime.password"))).thenReturn("testpass");
        when(env.getProperty(eq("default.creditUrl"), anyString()))
                .thenReturn("http://localhost/test");

        ReflectionTestUtils.setField(config, "trustStore", "dummy.jks");
        ReflectionTestUtils.setField(config, "trustStorePassword", "changeit");
        ReflectionTestUtils.setField(config, "username", "testuser");
        ReflectionTestUtils.setField(config, "password", "testpass");

        // ✅ Return REAL SSLContext instead of mock
        javax.net.ssl.SSLContext realSslContext = javax.net.ssl.SSLContext.getDefault();
        doReturn(realSslContext).when(config).sslContext();
    }


    @Test
    void testMarshaller() {
        Jaxb2Marshaller marshaller = config.marshaller();
        assertNotNull(marshaller);
    }

    @Test
    void testPoolingManager() throws Exception {
        PoolingHttpClientConnectionManager pm = config.poolingManager();
        assertNotNull(pm);
        assertEquals(100, pm.getMaxTotal());
    }

    @Test
    void testHttpClient() throws Exception {
        PoolingHttpClientConnectionManager pm = config.poolingManager();
        HttpClient client = config.httpClient(pm);
        assertNotNull(client);
    }

    @Test
    void testHttpComponentsMessageSender() throws Exception {
        PoolingHttpClientConnectionManager pm = config.poolingManager();
        HttpClient client = config.httpClient(pm);

        HttpComponentsMessageSender sender = config.httpComponentsMessageSender(client);
        assertNotNull(sender);
    }

    @Test
    void testMessageFactory() throws Exception {
        SaajSoapMessageFactory factory = config.messageFactory();
        assertNotNull(factory);
    }

    @Test
    void testMfClient() throws Exception {
        Jaxb2Marshaller marshaller = config.marshaller();

        PoolingHttpClientConnectionManager pm = config.poolingManager();
        HttpClient client = config.httpClient(pm);
        HttpComponentsMessageSender sender = config.httpComponentsMessageSender(client);
        SaajSoapMessageFactory factory = config.messageFactory();

        CreditClient creditClient = config.mfClient(marshaller, sender, factory);

        assertNotNull(creditClient);
        assertNotNull(creditClient.getWebServiceTemplate());
    }
}
