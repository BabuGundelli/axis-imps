package olivecrypto.imps.efkon.config;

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
class EfkonRestTemplateConfigTest {

    @Mock
    private PropertyService propertyService;

    @InjectMocks
    private EfkonRestTemplateConfig config;

    private PropertyConfiguration connectionTimeoutProp;
    private PropertyConfiguration readTimeoutProp;
    private PropertyConfiguration sslVersionProp;

    @BeforeEach
    void setup() {

        connectionTimeoutProp = new PropertyConfiguration();
        connectionTimeoutProp.setPropertyValue("5000");

        readTimeoutProp = new PropertyConfiguration();
        readTimeoutProp.setPropertyValue("6000");

        sslVersionProp = new PropertyConfiguration();
        sslVersionProp.setPropertyValue("TLS");
    }

    // ================= SUCCESS CASE =================

    @Test
    void testCreateInsecureRestTemplate_success() {

        when(propertyService.findBySourceAndPropertyName("efkon", "connection.timeout"))
                .thenReturn(connectionTimeoutProp);

        when(propertyService.findBySourceAndPropertyName("efkon", "read.timeout"))
                .thenReturn(readTimeoutProp);

        when(propertyService.findBySourceAndPropertyName("efkon", "efkon.ssl.version"))
                .thenReturn(sslVersionProp);

        RestTemplate restTemplate = config.createInsecureRestTemplate();

        assertNotNull(restTemplate);
        verify(propertyService, times(1))
                .findBySourceAndPropertyName("efkon", "connection.timeout");
        verify(propertyService, times(1))
                .findBySourceAndPropertyName("efkon", "read.timeout");
        verify(propertyService, times(1))
                .findBySourceAndPropertyName("efkon", "efkon.ssl.version");
    }

    // ================= EXCEPTION CASE =================

    @Test
    void testCreateInsecureRestTemplate_exception() {

        when(propertyService.findBySourceAndPropertyName("efkon", "connection.timeout"))
                .thenThrow(new RuntimeException("DB error"));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> config.createInsecureRestTemplate()
        );

        assertTrue(ex.getMessage().contains("Error building RestTemplate"));
        verify(propertyService, times(1))
                .findBySourceAndPropertyName("efkon", "connection.timeout");
    }
}