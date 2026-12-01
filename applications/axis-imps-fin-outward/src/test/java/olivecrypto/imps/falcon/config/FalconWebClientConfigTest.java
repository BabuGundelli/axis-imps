package olivecrypto.imps.falcon.config;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import javax.net.ssl.SSLException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

@ExtendWith(MockitoExtension.class)
class FalconWebClientConfigTest {

    @Mock
    private PropertyService propertyService;

    @InjectMocks
    private FalconWebClientConfig config;

    private PropertyConfiguration connPoolTime;
    private PropertyConfiguration maxConnections;
    private PropertyConfiguration connTimeout;
    private PropertyConfiguration respTimeout;
    private PropertyConfiguration dataByteCount;

    @BeforeEach
    void setup() {
        connPoolTime = prop("60");
        maxConnections = prop("10");
        connTimeout = prop("5000");
        respTimeout = prop("10000");
        dataByteCount = prop("10");
    }

    // ================= SUCCESS CASE =================

    @Test
    void testFalconWebClient_success() throws SSLException {

        when(propertyService.findBySourceAndPropertyName("falcon.outward","falconconnpooltime"))
                .thenReturn(connPoolTime);

        when(propertyService.findBySourceAndPropertyName("falcon.outward","maxConnections"))
                .thenReturn(maxConnections);

        when(propertyService.findBySourceAndPropertyName("falcon.outward","falconconntimeout"))
                .thenReturn(connTimeout);

        when(propertyService.findBySourceAndPropertyName("falcon.outward","falconresptimeout"))
                .thenReturn(respTimeout);

        when(propertyService.findBySourceAndPropertyName("falcon.outward","falcondatabytecount"))
                .thenReturn(dataByteCount);

        WebClient webClient = config.falconWebClient();

        assertNotNull(webClient);

        verify(propertyService).findBySourceAndPropertyName("falcon.outward","falconconnpooltime");
        verify(propertyService).findBySourceAndPropertyName("falcon.outward","maxConnections");
        verify(propertyService).findBySourceAndPropertyName("falcon.outward","falconconntimeout");
        verify(propertyService).findBySourceAndPropertyName("falcon.outward","falconresptimeout");
        verify(propertyService).findBySourceAndPropertyName("falcon.outward","falcondatabytecount");
    }

    // ================= EXCEPTION CASE =================

    @Test
    void testFalconWebClient_exception() {

        when(propertyService.findBySourceAndPropertyName("falcon.outward","falconconnpooltime"))
                .thenThrow(new RuntimeException("DB error"));

        assertThrows(RuntimeException.class,
                () -> config.falconWebClient());
    }

    // helper
    private PropertyConfiguration prop(String value) {
        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue(value);
        return p;
    }
}