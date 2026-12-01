package olivecrypto.imps.falcon.config;

import java.time.Duration;
import javax.net.ssl.SSLException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;
import io.netty.channel.ChannelOption;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.PropertyService;
import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.ConnectionProvider;
/*
 * Configuration class for Falcon WebClient with custom settings for connection pool, timeouts, SSL context, and response size.
 */
@Slf4j
@Configuration
public class FalconWebClientConfig {

	PropertyService propertyService;
	FalconWebClientConfig(PropertyService propertyService){
		this.propertyService = propertyService;
	}
	
	@Bean(name = "falconWebClient")
	public WebClient falconWebClient() throws SSLException {
		long falconConnPoolTime = Long.parseLong(propertyService.findBySourceAndPropertyName("falcon.outward","falconconnpooltime").getPropertyValue());//60 sec
		int faclonMaxConnections = Integer.parseInt(propertyService.findBySourceAndPropertyName("falcon.outward", "maxConnections").getPropertyValue());
		int falconConnTimeOut = Integer.parseInt(propertyService.findBySourceAndPropertyName("falcon.outward","falconconntimeout").getPropertyValue());//5000
	    int falconRespTimeOut = Integer.parseInt(propertyService.findBySourceAndPropertyName("falcon.outward", "falconresptimeout").getPropertyValue());//10000
	    int falconDataByteCount = Integer.parseInt(propertyService.findBySourceAndPropertyName("falcon.outward", "falcondatabytecount").getPropertyValue());//10

		ConnectionProvider provider = ConnectionProvider
				.builder("falcon-conn-pool")
                .maxConnections(faclonMaxConnections)
                .pendingAcquireTimeout(Duration.ofSeconds(falconConnPoolTime))
                .build();

		io.netty.handler.ssl.SslContext sslContext = SslContextBuilder
				 .forClient()
	             .trustManager(InsecureTrustManagerFactory.INSTANCE) // disable SSL validation
                 .build();
        
              HttpClient httpClient = HttpClient.create(provider)
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, falconConnTimeOut)
                .responseTimeout(Duration.ofMillis(falconRespTimeOut))
                .secure(spec -> spec.sslContext(sslContext)) 
                .compress(true);

        ExchangeStrategies strategies = ExchangeStrategies.builder()
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(falconDataByteCount * 1024 * 1024)) 
                .build();

        return WebClient.builder()
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .exchangeStrategies(strategies)
                .build();
    }
}
