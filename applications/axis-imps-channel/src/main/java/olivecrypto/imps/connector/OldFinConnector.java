package olivecrypto.imps.connector;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.async.DeferredResult;
import org.springframework.web.reactive.function.client.ExchangeStrategies;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class OldFinConnector {

	private WebClient webClient;

	@Value("${old.fin.ip.port}")
	String oldFinIpPort;
	
	@Value("${webclient.codec.max-in-memory-size:30}")
	private int webClientMaxInMemorySize;
	
	@PostConstruct
	public void init() {
		final int size = webClientMaxInMemorySize * 1024 * 1024;
		final ExchangeStrategies strategies = ExchangeStrategies.builder()
				.codecs(codecs -> codecs.defaultCodecs().maxInMemorySize(size))
				.build();
		webClient = WebClient.builder()
				.baseUrl(oldFinIpPort)
				.exchangeStrategies(strategies)
				.build();
	}

	@Async
	public void routeOldFinRequests(HttpServletRequest httpclientreq, DeferredResult<String> result, String endPoint) {
		log.info("Processing Fin Request");
	        try {
	            String queryString = httpclientreq.getQueryString();

	            String forwardUrl = oldFinIpPort+endPoint;
	            if (queryString != null) {
	                forwardUrl += "?" + queryString;
	            }
	            System.out.println(forwardUrl);
	            Mono<String> responseMono = webClient
	                    .method(HttpMethod.valueOf(httpclientreq.getMethod()))
	                    .uri(forwardUrl)
	                    .headers(headers -> {
	                        Collections.list(httpclientreq.getHeaderNames())
	                                .forEach(name -> headers.add(name, httpclientreq.getHeader(name)));
	                    })
	                    .retrieve()
	                    .bodyToMono(String.class);

	            responseMono.subscribe(
	                    responseBody -> result.setResult(responseBody),
	                    error -> result.setErrorResult("Forwarding failed: " + error.getMessage())
	            );

	        } catch (Exception e) {
	            result.setErrorResult("Exception while forwarding: " + e.getMessage());
	        }

	    }

}
