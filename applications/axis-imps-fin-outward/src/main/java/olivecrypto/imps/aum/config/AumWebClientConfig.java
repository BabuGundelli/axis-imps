package olivecrypto.imps.aum.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;

import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import lombok.extern.slf4j.Slf4j;
import reactor.netty.http.client.HttpClient;

@Configuration
@Slf4j
public class AumWebClientConfig {
	
	@Bean("aumWebClient")
	public WebClient createInsecureWebClient() {
		try {
			SslContext sslContext = SslContextBuilder.forClient().trustManager(InsecureTrustManagerFactory.INSTANCE).build();
			HttpClient httpClient = HttpClient.create().secure(sslSpec -> sslSpec.sslContext(sslContext));
			return WebClient.builder()
					.clientConnector(new ReactorClientHttpConnector(httpClient))
					.build();		
		} catch (Exception e) {
			log.error("{}:connection failure for aum service",e);
			throw new IllegalArgumentException("Error building insecure WebClient");
		}
	}
}
