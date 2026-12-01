package olivecrypto.imps.css.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.cc.css.config.CSSRestTemplateConfig;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

class CSSRestTemplateConfigTest {

    private PropertyService propertyService;
    private CSSRestTemplateConfig config;

    @BeforeEach
    void setUp() {
        propertyService = mock(PropertyService.class);
        config = new CSSRestTemplateConfig(propertyService);
    }

    private void mockProperty(String name, String value) {
        PropertyConfiguration property = mock(PropertyConfiguration.class);
        when(property.getPropertyValue()).thenReturn(value);
        when(propertyService.findBySourceAndPropertyName("imps.creditcard.css", name))
                .thenReturn(property);
    }

    @Test
    void testCreateInsecureRestTemplate_Success() {

        mockProperty("connection.timeout", "30000");
        mockProperty("read.timeout", "30000");
        mockProperty("ssl.version", "TLSv1.2");

        RestTemplate restTemplate = config.createInsecureRestTemplate();

        assertNotNull(restTemplate);

        SimpleClientHttpRequestFactory factory =
                (SimpleClientHttpRequestFactory) restTemplate.getRequestFactory();

        assertEquals(30000, ReflectionTestUtils.getField(factory, "connectTimeout"));
        assertEquals(30000, ReflectionTestUtils.getField(factory, "readTimeout"));
    }

    @Test
    void testCreateInsecureRestTemplate_InvalidTimeout() {

        mockProperty("connection.timeout", "ABC");
        mockProperty("read.timeout", "30000");
        mockProperty("ssl.version", "TLSv1.2");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> config.createInsecureRestTemplate());

        assertEquals("Error building RestTemplate", exception.getMessage());
    }

    @Test
    void testCreateInsecureRestTemplate_InvalidSslVersion() {

        mockProperty("connection.timeout", "30000");
        mockProperty("read.timeout", "30000");
        mockProperty("ssl.version", "INVALID_TLS");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> config.createInsecureRestTemplate());

        assertEquals("Error building RestTemplate", exception.getMessage());
    }
}