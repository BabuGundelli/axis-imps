package olivecrypto.imps.eph.config;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

@ExtendWith(MockitoExtension.class)
class EphRestTemplateConfigTest {

    @Mock
    private PropertyService propertyService;

    private EphRestTemplateConfig config;

    @BeforeEach
    void setUp() {
        config = new EphRestTemplateConfig(propertyService);
    }

    @Test
    void test_createInsecureRestTemplate_success() {

        when(propertyService.findBySourceAndPropertyName("eph", "resttemplate.connection.timeout"))
                .thenReturn(mockProperty("5000"));

        when(propertyService.findBySourceAndPropertyName("eph", "resttemplate.read.timeout"))
                .thenReturn(mockProperty("10000"));

        when(propertyService.findBySourceAndPropertyName("eph", "ssl.version"))
                .thenReturn(mockProperty("TLS"));

        RestTemplate restTemplate = config.createInsecureRestTemplate();

        assertNotNull(restTemplate);
        assertTrue(restTemplate.getRequestFactory() instanceof SimpleClientHttpRequestFactory);

        SimpleClientHttpRequestFactory factory =
                (SimpleClientHttpRequestFactory) restTemplate.getRequestFactory();

    }

    @Test
    void test_createInsecureRestTemplate_invalidSSLVersion_shouldThrowException() {

        when(propertyService.findBySourceAndPropertyName("eph", "resttemplate.connection.timeout"))
                .thenReturn(mockProperty("5000"));

        when(propertyService.findBySourceAndPropertyName("eph", "resttemplate.read.timeout"))
                .thenReturn(mockProperty("10000"));

        // Invalid SSL version
        when(propertyService.findBySourceAndPropertyName("eph", "ssl.version"))
                .thenReturn(mockProperty("INVALID_SSL"));

        assertThrows(IllegalArgumentException.class,
                () -> config.createInsecureRestTemplate());
    }

    @Test
    void test_createInsecureRestTemplate_invalidTimeout_shouldThrowException() {

        when(propertyService.findBySourceAndPropertyName("eph", "resttemplate.connection.timeout"))
                .thenReturn(mockProperty("INVALID"));

        lenient().when(propertyService.findBySourceAndPropertyName("eph", "resttemplate.read.timeout"))
                .thenReturn(mockProperty("10000"));

        lenient().when(propertyService.findBySourceAndPropertyName("eph", "ssl.version"))
                .thenReturn(mockProperty("TLS"));

        assertThrows(IllegalArgumentException.class,
                () -> config.createInsecureRestTemplate());
    }

    @Test
    void test_createInsecureRestTemplate_propertyServiceThrowsException() {

        when(propertyService.findBySourceAndPropertyName(anyString(), anyString()))
                .thenThrow(new RuntimeException("DB error"));

        assertThrows(IllegalArgumentException.class,
                () -> config.createInsecureRestTemplate());
    }
    private PropertyConfiguration mockProperty(String value) {
        PropertyConfiguration config = new PropertyConfiguration();
        config.setPropertyValue(value);
        return config;
    }
}