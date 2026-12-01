package olivecrypto.imps.aum.config;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.web.reactive.function.client.WebClient;

import io.netty.handler.ssl.SslContextBuilder;

class AumWebClientConfigTest {

    private final AumWebClientConfig config = new AumWebClientConfig();

    // ✅ SUCCESS CASE
    @Test
    void testCreateInsecureWebClient_success() {

        WebClient webClient = config.createInsecureWebClient();

        assertNotNull(webClient);
    }

    // ✅ EXCEPTION CASE (Force SslContextBuilder failure)
    @Test
    void testCreateInsecureWebClient_exception() {

        try (MockedStatic<SslContextBuilder> mocked =
                     mockStatic(SslContextBuilder.class)) {

            mocked.when(SslContextBuilder::forClient)
                    .thenThrow(new RuntimeException("SSL error"));

            IllegalArgumentException ex = assertThrows(
                    IllegalArgumentException.class,
                    () -> config.createInsecureWebClient()
            );

            assertTrue(ex.getMessage().contains("Error building insecure WebClient"));
        }
    }
}