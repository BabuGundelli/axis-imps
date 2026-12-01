package olivecrypto.imps.chub.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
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

import olivecrypto.imps.chubservice.MQueueSSLConfig;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

@ExtendWith(MockitoExtension.class)
class MQueueSSLConfigTest {

    private MQueueSSLConfig config;
    @Mock
	private PropertyService propertyService;

    @BeforeEach
    void setUp() {
    	config = spy(new MQueueSSLConfig(propertyService));
    	PropertyConfiguration mockProperty = new PropertyConfiguration();
        mockProperty.setPropertyValue("3000");
        lenient().when(propertyService.findBySourceAndPropertyName(anyString(), anyString()))
				.thenReturn(mockProperty);
        ReflectionTestUtils.setField(config, "quename", "QM1");
        ReflectionTestUtils.setField(config, "file", "dummy.jks");
        ReflectionTestUtils.setField(config, "password", "password");
        ReflectionTestUtils.setField(config, "mqCipher", "TLS_RSA_WITH_AES_128_CBC_SHA256");
        ReflectionTestUtils.setField(config, "connTimeOutPropertyName", "XMSC_WMQ_CONNECT_TIMEOUT");
        ReflectionTestUtils.setField(config, "cacheSize", 5);
    }

    // ---------- sslJmsTemplate ----------
    @Test
    void sslJmsTemplate_success() throws Exception {
        SSLContext mockSslContext = mock(SSLContext.class);
        when(mockSslContext.getSocketFactory()).thenReturn(null);

        doReturn(mockSslContext).when(config).initializeSSLContext();

        JmsTemplate template = config.sslJmsTemplate();

        assertNotNull(template);
    }

    // ---------- connectionFactory1 ----------
    @Test
    void initializeSSLContext_successPath_shouldCreateContext() throws Exception {

    	MQueueSSLConfig cfg = new MQueueSSLConfig(propertyService);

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

    // ---------- connectionFactory1 exception ----------
    @Test
    void initializeSSLContext_fileNotFound() {
        ReflectionTestUtils.setField(config, "file", "invalid-file.jks");

        assertThrows(Exception.class, () -> config.initializeSSLContext());
    }
}
