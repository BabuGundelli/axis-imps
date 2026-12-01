//package olivecrypto.imps.filter;
//import java.nio.charset.StandardCharsets;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.core.io.buffer.DataBufferUtils;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.MediaType;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import org.springframework.web.server.WebFilter;
//import org.springframework.web.server.WebFilterChain;
//
//import reactor.core.publisher.Mono;
//
//
//@Component
//public class RequestLoggingFilter implements WebFilter {
//
//	private Logger log=LoggerFactory.getLogger(RequestLoggingFilter.class);
//	
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
//        ServerHttpRequest request = exchange.getRequest();
//
//        String path = request.getURI().getPath();
//        HttpMethod method = request.getMethod();
//        String contentType = request.getHeaders().getContentType() != null ?
//                request.getHeaders().getContentType().toString() : "";
//
//        log.info("Incoming request: [{}] {}", method, path);
//
//        // Log query parameters
//        request.getQueryParams().forEach((key, values) ->
//                log.info("Query param: {} = {}", key, values));
//
//       
//        if (method == HttpMethod.POST && contentType.contains(MediaType.APPLICATION_JSON_VALUE)) {
//            return DataBufferUtils.join(exchange.getRequest().getBody())
//                    .flatMap(dataBuffer -> {
//                        byte[] bytes = new byte[dataBuffer.readableByteCount()];
//                        dataBuffer.read(bytes);
//                        DataBufferUtils.release(dataBuffer); // release memory
//
//                        String body = new String(bytes, StandardCharsets.UTF_8);
//                        log.info("Request Body: {}", body);
//                        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
//                               // .header("X-Request-Body-Logged", "true") 
//                                .build();
//
//                        ServerWebExchange mutatedExchange = exchange.mutate().request(mutatedRequest).build();
//
//                        return chain.filter(mutatedExchange);
//                    });
//        }
//
//        return chain.filter(exchange);
//    }
//
//}
