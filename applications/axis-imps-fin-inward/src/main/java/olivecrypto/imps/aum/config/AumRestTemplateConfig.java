package olivecrypto.imps.aum.config;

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
@Configuration
@Slf4j
public class AumRestTemplateConfig {
	
	PropertyService propertyService;
	public AumRestTemplateConfig(PropertyService propertyService) {
		this.propertyService = propertyService;
	}

	@SuppressWarnings({
	    "java:S4830", // TrustManager that trusts all certs
	    "java:S5527", // Hostname verification disabled
	    "java:S4423"  // Weak SSL protocol usage
	})
	@Bean("aumRestTemplate")
	public RestTemplate createInsecureRestTemplate() {
	    try {
	    	int connectionTimeOut = Integer.parseInt(
		            propertyService.findBySourceAndPropertyName("aum", "connection.timeout")
		                    .getPropertyValue()
		    );
	    	int readTimeOut = Integer.parseInt(
		            propertyService.findBySourceAndPropertyName("aum", "read.timeout")
		                    .getPropertyValue()
		    );
	    	String tlsVersion = propertyService.findBySourceAndPropertyName("aum", "ssl.version")
					.getPropertyValue();
	        TrustManager[] trustAllCerts = new TrustManager[]{
	                new X509TrustManager() {
	                    public X509Certificate[] getAcceptedIssuers() {
	                        return new X509Certificate[0];
	                    }
	                    public void checkClientTrusted(X509Certificate[] certs, String authType) {}
	                    public void checkServerTrusted(X509Certificate[] certs, String authType) {}
	                }
	        };

	        SSLContext sslContext = SSLContext.getInstance(tlsVersion); //TLS
	        sslContext.init(null, trustAllCerts, new java.security.SecureRandom());

	        HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
	        HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);

	        SimpleClientHttpRequestFactory requestFactory =
	                new SimpleClientHttpRequestFactory();

	        requestFactory.setConnectTimeout(connectionTimeOut);
	        requestFactory.setReadTimeout(readTimeOut);

	        return new RestTemplate(requestFactory);

	    } catch (Exception e) {
	        log.error("Error creating insecure RestTemplate", e);
	        throw new IllegalArgumentException("Error building insecure RestTemplate", e);
	    }
	}
}
