package olivecrypto.imps.cc.config;

import java.io.File;
import java.util.Base64;
import java.util.List;

import javax.net.ssl.SSLContext;

import org.apache.http.HttpHeaders;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.protocol.RequestDefaultHeaders;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.message.BasicHeader;
import org.apache.http.ssl.SSLContextBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.core.env.Environment;
import org.springframework.oxm.Marshaller;
import org.springframework.oxm.Unmarshaller;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.WebServiceMessageFactory;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;
import org.springframework.ws.transport.WebServiceMessageSender;
import org.springframework.ws.transport.http.HttpComponentsMessageSender;

import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPException;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cc.service.CreditClient;

@Configuration
@Slf4j
public class CreditCardConfiguration {
	@Value("${client.ssl.trust-store}")
	private String trustStore;

	@Value("${client.ssl.trust-store-password}")
	private String trustStorePassword;
	
	@Value("${prime.username}")
	String username;
	
	@Value("${prime.password}")
	String password;
	
	@Value("${credit.connectionTimeOut}")
	String connectionTimeOut;
	@Value("${credit.readTimeOut}")
	String readTimeOut;
	
	@Autowired
	private Environment env;

	@Bean(name = { "jaxb2MarshallerCreditCard" })
	public Jaxb2Marshaller marshaller() {
		Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
		marshaller.setPackagesToScan(new String[] {
			    "olivecrypto.imps.webservices.prime.services.com.ctl.primeservices",
			    "olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices"
			});
		return marshaller;
	}

	
	@Bean(destroyMethod = "close")
	public PoolingHttpClientConnectionManager poolingManager() throws Exception {
	    PoolingHttpClientConnectionManager pm =
	            new PoolingHttpClientConnectionManager(
	                RegistryBuilder.<ConnectionSocketFactory>create()
	                    .register("http", PlainConnectionSocketFactory.INSTANCE)
	                    .register("https",
	                        new SSLConnectionSocketFactory(
	                            sslContext(), NoopHostnameVerifier.INSTANCE))
	                    .build()
	            );
	    
	    pm.setDefaultMaxPerRoute(100);
	    pm.setMaxTotal(100);

	    return pm;
	}
	
	@Bean(name = "httpClient", destroyMethod = "close")
	public HttpClient httpClient(PoolingHttpClientConnectionManager pm) throws Exception {

	    int connectionTimeout = Integer.parseInt(connectionTimeOut);

	    int readTimeout = Integer.parseInt(readTimeOut);
	    RequestConfig requestConfig = RequestConfig.custom()
	            .setConnectTimeout(connectionTimeout)
	            .setConnectionRequestTimeout(connectionTimeout)
	            .setSocketTimeout(readTimeout)
	            .build();
	    log.info("Credit Card RequestConfig: {}", requestConfig);
	    String encodedAuthorization = base64authUserPassword(username, password);
	    String authHeader1 = "Basic " + encodedAuthorization;
	    return HttpClientBuilder.create()
	            .setConnectionManager(pm)
	            .setSSLSocketFactory(
	                    new SSLConnectionSocketFactory(sslContext(), NoopHostnameVerifier.INSTANCE))
	            .setDefaultRequestConfig(requestConfig)
	            .setDefaultHeaders(List.of(new BasicHeader(HttpHeaders.AUTHORIZATION, authHeader1)))
	            .addInterceptorFirst(new HttpComponentsMessageSender.RemoveSoapHeadersInterceptor())
	            .addInterceptorLast(new RequestDefaultHeaders(
	                    List.of(new BasicHeader(HttpHeaders.AUTHORIZATION, authHeader1))))
	            .build();
	}
	    
	private String base64authUserPassword(String username, String password) {
		String userpassword = username + ":" + password;
		String encodedAuthorization = new String(Base64.getEncoder().encode(userpassword.getBytes()));
		System.out.println(">>>>>>>>>>>>.USERNAME: " + encodedAuthorization);

		return encodedAuthorization;
	}

	public SSLContext sslContext() throws Exception {
		return SSLContextBuilder.create().loadTrustMaterial(new File(trustStore), this.trustStorePassword.toCharArray())
				.build();
	}

	@DependsOn({ "httpClient" })
	@Bean(name = "httpComponentsMessageSender")
	public HttpComponentsMessageSender httpComponentsMessageSender(
			@Qualifier(value = "httpClient") HttpClient httpClient) throws Exception {
		HttpComponentsMessageSender httpComponentsMessageSender = new HttpComponentsMessageSender();
		 log.info("Credit Connection Timeout : {} ms", connectionTimeOut);
		    log.info("Credit Read Timeout : {} ms", readTimeOut);
		httpComponentsMessageSender
				.setReadTimeout(Integer.parseInt(readTimeOut));
		httpComponentsMessageSender
				.setConnectionTimeout(Integer.parseInt(connectionTimeOut));
		httpComponentsMessageSender.setHttpClient(httpClient);
		return httpComponentsMessageSender;
	}

	@DependsOn({ "httpComponentsMessageSender" })
	@Bean(name = "messageFactory")
	public SaajSoapMessageFactory messageFactory() throws SOAPException {
		SaajSoapMessageFactory messageFactory = new SaajSoapMessageFactory(
				MessageFactory.newInstance("SOAP 1.2 Protocol"));
		return messageFactory;
	}

	@DependsOn({ "jaxb2MarshallerCreditCard", "httpComponentsMessageSender", "messageFactory" })
	@Bean
	@Order(Ordered.LOWEST_PRECEDENCE)
	public CreditClient mfClient(
			@Qualifier(value = "jaxb2MarshallerCreditCard") Jaxb2Marshaller jaxb2MarshallerCreditCard,
			@Qualifier(value = "httpComponentsMessageSender") HttpComponentsMessageSender httpComponentsMessageSender,
			@Qualifier(value = "messageFactory") SaajSoapMessageFactory messageFactory) throws Exception {
		String headerKey = "Authorization";
		String headerValue = "Basic " + base64authUserPassword(this.env.getProperty("prime.username"),
				this.env.getProperty("prime.password"));
		CreditClient client = new CreditClient();
		client.setDefaultUri(this.env.getProperty("default.creditUrl"));
		client.setMarshaller((Marshaller) jaxb2MarshallerCreditCard);
		client.setUnmarshaller((Unmarshaller) jaxb2MarshallerCreditCard);
		client.setMessageSender((WebServiceMessageSender) httpComponentsMessageSender);
		client.getWebServiceTemplate().setMessageFactory((WebServiceMessageFactory) messageFactory());
		client.setHeaderKey(headerKey);
		client.setHeaderValue(headerValue);
		return client;
	}

}
