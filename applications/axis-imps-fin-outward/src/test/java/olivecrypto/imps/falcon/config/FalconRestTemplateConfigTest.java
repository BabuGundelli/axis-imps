package olivecrypto.imps.falcon.config;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

@ExtendWith(MockitoExtension.class)
class FalconRestTemplateConfigTest {

    @Mock
    private PropertyService propertyService;

    @InjectMocks
    private FalconRestTemplateConfig config;

    private PropertyConfiguration connectionProp;
    private PropertyConfiguration readProp;
    private PropertyConfiguration tlsProp;

    @BeforeEach
    void setup() {
        connectionProp = new PropertyConfiguration();
        connectionProp.setPropertyValue("5000");

        readProp = new PropertyConfiguration();
        readProp.setPropertyValue("6000");

        tlsProp = new PropertyConfiguration();
        tlsProp.setPropertyValue("TLS");
    }

    // ================= SUCCESS CASE =================

    @Test
    void testCreateInsecureRestTemplate_success() {

        when(propertyService.findBySourceAndPropertyName("falcon", "falcon.connection.timeout.millis"))
                .thenReturn(connectionProp);

        when(propertyService.findBySourceAndPropertyName("falcon", "falcon.read.timeout.millis"))
                .thenReturn(readProp);

        when(propertyService.findBySourceAndPropertyName("falcon", "falcon.tls.version"))
                .thenReturn(tlsProp);

        RestTemplate restTemplate = config.createInsecureRestTemplate();

        assertNotNull(restTemplate);

        verify(propertyService).findBySourceAndPropertyName("falcon", "falcon.connection.timeout.millis");
        verify(propertyService).findBySourceAndPropertyName("falcon", "falcon.read.timeout.millis");
        verify(propertyService).findBySourceAndPropertyName("falcon", "falcon.tls.version");
    }

    // ================= EXCEPTION CASE =================

    @Test
    void testCreateInsecureRestTemplate_exception() {

        when(propertyService.findBySourceAndPropertyName("falcon", "falcon.connection.timeout.millis"))
                .thenThrow(new RuntimeException("DB failure"));

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> config.createInsecureRestTemplate()
        );

        assertTrue(exception.getMessage().contains("Error building insecure RestTemplate"));

        verify(propertyService).findBySourceAndPropertyName("falcon", "falcon.connection.timeout.millis");
    }
}