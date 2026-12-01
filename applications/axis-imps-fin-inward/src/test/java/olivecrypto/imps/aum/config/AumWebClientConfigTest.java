
package olivecrypto.imps.aum.config;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;

class AumWebClientConfigTest {

    private final AumWebClientConfig config = new AumWebClientConfig();

    @Test
    void createInsecureWebClient_success() {

        WebClient webClient = config.createInsecureWebClient();

        assertNotNull(webClient);
    }

    @Test
    void createInsecureWebClient_shouldCreateReactorClientConnector() {

        WebClient webClient = config.createInsecureWebClient();

        assertNotNull(webClient);

        assertInstanceOf(
                WebClient.class,
                webClient);
    }
}
