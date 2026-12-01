package olivecrypto.imps.eph.config;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;

import io.netty.channel.ChannelOption;
import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.PropertyService;
import reactor.netty.http.client.HttpClient;

@Slf4j
@Configuration
public class EphWebClientConfig {

	PropertyService propertyService;
	
	EphWebClientConfig(PropertyService propertyService){
		this.propertyService = propertyService;
	}
	@Bean("ephWebClient")
	public WebClient createInsecureWebClient() {
	    try {
	    	int connectionTimeout = Integer.parseInt(propertyService.findBySourceAndPropertyName("eph", "webclient.connection.timeout").getPropertyValue());
	        int readTimeout = Integer.parseInt(propertyService.findBySourceAndPropertyName("eph", "webclient.read.timeout").getPropertyValue());
	        
	        SslContext sslContext = SslContextBuilder.forClient()
	                .trustManager(InsecureTrustManagerFactory.INSTANCE) 
	                .build();

	        HttpClient httpClient = HttpClient.create()
	                .secure(ssl -> ssl.sslContext(sslContext))
	                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, connectionTimeout)        // 20 sec
	                .responseTimeout(Duration.ofSeconds(readTimeout))                     // 20 sec
	                .doOnConnected(conn ->
	                        conn.addHandlerLast(new ReadTimeoutHandler(readTimeout, TimeUnit.MILLISECONDS))
	                            .addHandlerLast(new WriteTimeoutHandler(connectionTimeout, TimeUnit.MILLISECONDS))
	                );

	        return WebClient.builder()
	                .clientConnector(new ReactorClientHttpConnector(httpClient))
	                .defaultHeader(org.springframework.http.HttpHeaders.CONTENT_TYPE, "text/xml; charset=utf-8")
	                .build();

	    } catch (Exception e) {
	    	log.error(" Exception in eph webclient:{}",e);
	        throw new RuntimeException("Failed to create EPH WebClient", e);
	    }
	}

	
}
