package olivecrypto.imps.aum.config;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

class AumRestTemplateConfigTest {

    private PropertyService propertyService;
    private AumRestTemplateConfig config;

    @BeforeEach
    void setup() {
        propertyService = mock(PropertyService.class);
        config = new AumRestTemplateConfig(propertyService);
    }

    // ✅ SUCCESS CASE
    @Test
    void testCreateInsecureRestTemplate_success() {

        when(propertyService.findBySourceAndPropertyName("aum", "connection.timeout"))
                .thenReturn(mockProperty("5000"));

        when(propertyService.findBySourceAndPropertyName("aum", "read.timeout"))
                .thenReturn(mockProperty("6000"));

        when(propertyService.findBySourceAndPropertyName("aum", "ssl.version"))
                .thenReturn(mockProperty("TLS"));

        RestTemplate restTemplate = config.createInsecureRestTemplate();

        assertNotNull(restTemplate);
        assertNotNull(restTemplate.getRequestFactory());
    }

    // ✅ EXCEPTION CASE (Invalid TLS)
    @Test
    void testCreateInsecureRestTemplate_exception() {

        when(propertyService.findBySourceAndPropertyName("aum", "connection.timeout"))
                .thenReturn(mockProperty("5000"));

        when(propertyService.findBySourceAndPropertyName("aum", "read.timeout"))
                .thenReturn(mockProperty("6000"));

        // Invalid TLS version to force exception
        when(propertyService.findBySourceAndPropertyName("aum", "ssl.version"))
                .thenReturn(mockProperty("INVALID_TLS"));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> config.createInsecureRestTemplate()
        );

        assertTrue(ex.getMessage().contains("Error building insecure RestTemplate"));
    }

    // ------------------ Helper ------------------

    private PropertyConfiguration mockProperty(String value) {
        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue(value);
        return p;
    }
}