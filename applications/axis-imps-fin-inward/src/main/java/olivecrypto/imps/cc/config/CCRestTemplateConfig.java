package olivecrypto.imps.cc.config;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

import javax.net.ssl.SSLContext;

import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactoryBuilder;
import org.apache.hc.core5.http.HttpHeaders;
import org.apache.hc.core5.http.message.BasicHeader;
import org.apache.hc.core5.ssl.SSLContexts;
import org.apache.hc.core5.util.Timeout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.data.service.PropertyService;


@Configuration
public class CCRestTemplateConfig {

	@Value("${virtual.client.ssl.trust-store}")
	private String trustStore;

	@Value("${virtual.client.ssl.trust-store-password}")
	private String trustStorePassword;
	
	@Value("${virtual.prime.username}")
	String username;
	
	@Value("${virtual.prime.password}")
	String password;
	@Autowired
	Environment env;
	
	private PropertyService propertyService;
	CCRestTemplateConfig(PropertyService propertyService){
		this.propertyService = propertyService;
		
	}
	
    @Bean("creditcardRestTemplate")
    public RestTemplate restTemplate() throws Exception {

    	SSLContext sslContext = SSLContexts.custom().setProtocol(propertyService.findBySourceAndPropertyName("cc", "ssl.version").getPropertyValue())
    	        .loadTrustMaterial(
    	                new File(trustStore),
    	                trustStorePassword.toCharArray()
    	        )
    	        .build();

    	SSLConnectionSocketFactory sslSocketFactory =
    	        SSLConnectionSocketFactoryBuilder.create()
    	                .setSslContext(sslContext)
    	                .build();

    	String ccRestMaxConnections = propertyService.findBySourceAndPropertyName("cc", "rest.max.connections").getPropertyValue();
    	String maxConnPerRoute = propertyService.findBySourceAndPropertyName("cc", "rest.max.connections.per.route").getPropertyValue();

    	PoolingHttpClientConnectionManager connectionManager =
    	        PoolingHttpClientConnectionManagerBuilder.create()
    	                .setSSLSocketFactory(sslSocketFactory)  
    	                .setMaxConnTotal(ccRestMaxConnections != null ? Integer.parseInt(ccRestMaxConnections) : 100)
    	                .setMaxConnPerRoute(maxConnPerRoute != null ? Integer.parseInt(maxConnPerRoute) : 20)
    	                .build();


    	RequestConfig requestConfig = RequestConfig.custom()
    	        .setConnectTimeout(Timeout.ofSeconds(Integer.parseInt(this.env.getProperty("credit.connectionTimeOut","10000"))))
    	        .setResponseTimeout(Timeout.ofSeconds(Integer.parseInt(this.env.getProperty("credit.connectionTimeOut", "10000"))))
    	        .build();

    	HttpClient httpClient = HttpClients.custom()
    	        .setConnectionManager(connectionManager)
    	        .setDefaultHeaders(List.of(
    	                new BasicHeader(
    	                        HttpHeaders.AUTHORIZATION,
    	                        basicAuthHeader(username, password)
    	                )
    	        ))
    	        .build();


        HttpComponentsClientHttpRequestFactory factory =
                new HttpComponentsClientHttpRequestFactory();
        factory.setHttpClient(httpClient);   

        return new RestTemplate(factory);
    }

    private String basicAuthHeader(String username, String password) {
        String auth = username + ":" + password;
        return "Basic " + Base64.getEncoder()
                                .encodeToString(auth.getBytes(StandardCharsets.UTF_8));
    }


}
