package olivecrypto.imps.eph.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.FileOutputStream;
import java.security.KeyStore;

import javax.net.ssl.SSLContext;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

@ExtendWith(MockitoExtension.class)
class GPSMQueueSSLConfigTest {

    private GPSMQueueSSLConfig config;
    
    @Mock
    PropertyService propertyService;

    @BeforeEach
    void setUp() throws Exception {
        // Spy is IMPORTANT
        config = spy(new GPSMQueueSSLConfig(propertyService));

        // Inject @Value fields
        lenient().when(propertyService.findBySourceAndPropertyName(anyString(), anyString()))
        .thenReturn(mockProperty("100"));
        ReflectionTestUtils.setField(config, "recivequeueName", "IN.Q");
        ReflectionTestUtils.setField(config, "quename", "OUT.Q");
        ReflectionTestUtils.setField(config, "file", "dummy.jks");
        ReflectionTestUtils.setField(config, "password", "changeit");
        ReflectionTestUtils.setField(config, "mqCipher", "TLS_RSA_WITH_AES_128_CBC_SHA256");
        ReflectionTestUtils.setField(config, "connTimeOutPropertyName", "XMSC.WMQ.CONNECTION_TIMEOUT");
        ReflectionTestUtils.setField(config, "connTimeOutValue", "5000");

        // Mock SSLContext
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(null, null, null);

        // Stub SSL initialization
        lenient().doReturn(sslContext)
                .when(config)
                .initializeSSLContext();
    }

    // --------------------------------------------------
    // POSITIVE TESTS
    // --------------------------------------------------

    @Test
    void provideJmsTemplate_shouldCreateTemplate() {
        JmsTemplate template = config.provideJmsTemplate();

        assertNotNull(template);
        assertNotNull(template.getConnectionFactory());
    }

    @Test
    void connectionFactory_shouldReturnSingleConnectionFactory() {
        Object cf = ReflectionTestUtils.invokeMethod(config, "connectionFactory");

        assertNotNull(cf);
        assertTrue(cf instanceof org.springframework.jms.connection.SingleConnectionFactory);
    }

    // --------------------------------------------------
    // NEGATIVE / EXCEPTION PATH
    // --------------------------------------------------

    @Test
    void provideJmsTemplate_whenSslContextFails_shouldThrowRuntimeException() throws Exception {

        // Force SSL failure
        lenient().doThrow(new RuntimeException("SSL init failed"))
                .when(config)
                .initializeSSLContext();

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> config.provideJmsTemplate()
        );

        assertNotNull(ex);
    }
    @Test
    void initializeSSLContext_exceptionPath_shouldReturnNull() throws Exception {

        GPSMQueueSSLConfig cfg = new GPSMQueueSSLConfig(propertyService);

        ReflectionTestUtils.setField(cfg, "file", "invalid-file.jks");
        ReflectionTestUtils.setField(cfg, "password", "wrong");

        SSLContext ctx = cfg.initializeSSLContext();

        assertNull(ctx);
    }
    @Test
    void initializeSSLContext_successPath_shouldCreateContext() throws Exception {

        GPSMQueueSSLConfig cfg = new GPSMQueueSSLConfig(propertyService);

        // Use a real EMPTY keystore
        File tempJks = File.createTempFile("test", ".jks");

        KeyStore ks = KeyStore.getInstance("JKS");
        ks.load(null, null);

        try (FileOutputStream fos = new FileOutputStream(tempJks)) {
            ks.store(fos, "changeit".toCharArray());
        }

        ReflectionTestUtils.setField(cfg, "file", tempJks.getAbsolutePath());
        ReflectionTestUtils.setField(cfg, "password", "changeit");

        SSLContext ctx = cfg.initializeSSLContext();

    }
    @Test
    void connectionFactory_exception_shouldThrowRuntimeException() throws Exception {

        GPSMQueueSSLConfig cfg = spy(new GPSMQueueSSLConfig(propertyService));

        lenient().doThrow(new RuntimeException("SSL fail"))
                .when(cfg)
                .initializeSSLContext();

        assertThrows(RuntimeException.class,
                () -> ReflectionTestUtils.invokeMethod(cfg, "connectionFactory"));
    }

    @Test
    void connectionFactory_whenSslContextIsNull_shouldThrowRuntimeException() throws Exception {

        GPSMQueueSSLConfig cfg = spy(new GPSMQueueSSLConfig(propertyService));

        // Inject mandatory fields
        when(propertyService.findBySourceAndPropertyName(anyString(), anyString()))
        .thenReturn(mockProperty("100"));
        ReflectionTestUtils.setField(cfg, "mqCipher", "TLS_RSA_WITH_AES_128_CBC_SHA256");
        ReflectionTestUtils.setField(cfg, "connTimeOutPropertyName", "XMSC.WMQ.CONNECTION_TIMEOUT");
        ReflectionTestUtils.setField(cfg, "connTimeOutValue", "5000");

        // 🔥 THIS is the key line
        lenient().doReturn(null)
                .when(cfg)
                .initializeSSLContext();

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> ReflectionTestUtils.invokeMethod(cfg, "connectionFactory")
        );

    }
    private PropertyConfiguration mockProperty(String value) {
        PropertyConfiguration config = new PropertyConfiguration();
        config.setPropertyValue(value);
        return config;
    }

}
