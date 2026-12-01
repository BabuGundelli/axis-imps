package olivecrypto.imps.cc.css.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.web.reactive.function.client.WebClient;

import io.netty.handler.ssl.SslContextBuilder;
import olivecrypto.imps.cc.css.config.CSSWebClientConfig;

class CSSWebClientConfigTest {

    private final CSSWebClientConfig config = new CSSWebClientConfig();

    @Test
    void testCreateInsecureWebClient_Success() {

        WebClient webClient = config.createInsecureWebClient();

        assertNotNull(webClient);
    }

    @Test
    void testCreateInsecureWebClient_Exception() {

        try (MockedStatic<SslContextBuilder> sslBuilderMock = Mockito.mockStatic(SslContextBuilder.class)) {

            sslBuilderMock.when(SslContextBuilder::forClient)
                    .thenThrow(new RuntimeException("SSL creation failed"));

            RuntimeException exception = assertThrows(
                    RuntimeException.class,
                    () -> config.createInsecureWebClient());

            org.junit.jupiter.api.Assertions.assertEquals(
                    "Error building CSS WebClient",
                    exception.getMessage());
        }
    }
}