package olivecrypto.imps.efkon.config;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import io.netty.handler.ssl.SslContextBuilder;
import reactor.netty.http.client.HttpClient;
import org.springframework.web.reactive.function.client.WebClient;

class EfkonWebClientConfigTest {

    // ================= SUCCESS PATH =================
    @Test
    void testCreateInsecureWebClient_success() {
        EfkonWebClientConfig config = new EfkonWebClientConfig();

        WebClient webClient = config.createInsecureWebClient();

        assertNotNull(webClient);
    }

    // ================= EXCEPTION PATH =================
    @Test
    void testCreateInsecureWebClient_exception() {

        try (MockedStatic<SslContextBuilder> mockedStatic =
                     Mockito.mockStatic(SslContextBuilder.class)) {

            mockedStatic.when(SslContextBuilder::forClient)
                        .thenThrow(new RuntimeException("SSL error"));

            EfkonWebClientConfig config = new EfkonWebClientConfig();

            RuntimeException ex = assertThrows(RuntimeException.class,
                    config::createInsecureWebClient);

            assertEquals("Error building insecure WebClient", ex.getMessage());
        }
    }
}