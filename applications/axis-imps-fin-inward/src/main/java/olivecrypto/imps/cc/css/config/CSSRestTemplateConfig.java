package olivecrypto.imps.cc.css.config;

import java.security.cert.X509Certificate;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.PropertyService;

/*
 * This configuration class is responsible for creating a RestTemplate bean that can be used to make HTTP requests to external services.
 */
@Configuration
@Slf4j
public class CSSRestTemplateConfig {
	
	 static final String PROPERTY_SOURCE = "imps.creditcard.css";


	PropertyService propertyService;
	
	CSSRestTemplateConfig(PropertyService propertyService) {
		this.propertyService = propertyService;	
	}
	@SuppressWarnings({
	    "java:S4830", // TrustManager that trusts all certs
	    "java:S5527", // Hostname verification disabled
	    "java:S4423"  // Weak SSL protocol usage
	})
	@Bean("CSSRestTemplate")
	public RestTemplate createInsecureRestTemplate() {
	    try {
	    	int connectionTimeOut = Integer.parseInt(propertyService.findBySourceAndPropertyName(PROPERTY_SOURCE, "connection.timeout").getPropertyValue());
			int readTimeOut = Integer.parseInt(propertyService.findBySourceAndPropertyName(PROPERTY_SOURCE, "read.timeout").getPropertyValue());
	        SSLContext sslContext = SSLContext.getInstance(propertyService.findBySourceAndPropertyName(PROPERTY_SOURCE, "ssl.version").getPropertyValue());
			TrustManager[] trustAllCerts = new TrustManager[]{
	                new X509TrustManager() {
	                    public X509Certificate[] getAcceptedIssuers() {
	                        return new X509Certificate[0];
	                    }
	                    public void checkClientTrusted(X509Certificate[] certs, String authType) {}
	                    public void checkServerTrusted(X509Certificate[] certs, String authType) {}
	                }
	        };

	        sslContext.init(null, trustAllCerts, new java.security.SecureRandom());
	        
	        HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
	        HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
	        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
	        
	        requestFactory.setConnectTimeout(connectionTimeOut);
	        requestFactory.setReadTimeout(readTimeOut);
	        return new RestTemplate(requestFactory);
	    } catch (Exception e) {
	    	log.error("Error creating CSS RestTemplate.", e);
	    	throw new IllegalArgumentException("Error building RestTemplate", e);
	    }
	}
}
