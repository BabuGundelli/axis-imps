package olivecrypto.imps.eph.config;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

@ExtendWith(MockitoExtension.class)
class EphWebClientConfigTest {

    @Mock
    private PropertyService propertyService;

    private EphWebClientConfig config;

    @BeforeEach
    void setUp() {
        config = new EphWebClientConfig(propertyService);
    }

    private PropertyConfiguration mockProperty(String value) {
        PropertyConfiguration config = new PropertyConfiguration();
        config.setPropertyValue(value);
        return config;
    }

    @Test
    void test_createInsecureWebClient_success() {

        when(propertyService.findBySourceAndPropertyName("eph", "webclient.connection.timeout"))
                .thenReturn(mockProperty("5000"));

        when(propertyService.findBySourceAndPropertyName("eph", "webclient.read.timeout"))
                .thenReturn(mockProperty("10")); // seconds for responseTimeout

        WebClient webClient = config.createInsecureWebClient();

        assertNotNull(webClient);
        assertNotNull(webClient.mutate()); // ensures object created properly
    }

    @Test
    void test_createInsecureWebClient_invalidTimeout_shouldThrowException() {

        when(propertyService.findBySourceAndPropertyName("eph", "webclient.connection.timeout"))
                .thenReturn(mockProperty("INVALID"));

       lenient(). when(propertyService.findBySourceAndPropertyName("eph", "webclient.read.timeout"))
                .thenReturn(mockProperty("10"));

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> config.createInsecureWebClient());

        assertTrue(ex.getMessage().contains("Failed to create EPH WebClient"));
    }

    @Test
    void test_createInsecureWebClient_propertyServiceThrowsException() {

        when(propertyService.findBySourceAndPropertyName(anyString(), anyString()))
                .thenThrow(new RuntimeException("DB failure"));

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> config.createInsecureWebClient());

        assertTrue(ex.getMessage().contains("Failed to create EPH WebClient"));
    }

    @Test
    void test_createInsecureWebClient_nullProperty_shouldThrowException() {

        when(propertyService.findBySourceAndPropertyName("eph", "webclient.connection.timeout"))
                .thenReturn(null);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> config.createInsecureWebClient());

        assertTrue(ex.getMessage().contains("Failed to create EPH WebClient"));
    }
}