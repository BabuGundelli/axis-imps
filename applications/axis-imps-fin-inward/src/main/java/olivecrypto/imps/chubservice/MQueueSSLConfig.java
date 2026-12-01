package olivecrypto.imps.chubservice;

import java.io.FileInputStream;
import java.security.KeyStore;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.connection.CachingConnectionFactory;
import org.springframework.jms.core.JmsTemplate;

import com.ibm.mq.jakarta.jms.MQQueueConnectionFactory;
import com.ibm.msg.client.jakarta.wmq.WMQConstants;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.PropertyService;

@Configuration
@RefreshScope
@Slf4j
public class MQueueSSLConfig {

	@Value("${chub.imps.ssl.host}")
	private String host;
	@Value("${chub.imps.ssl.port}")
	private String port;
	@Value("${chub.imps.ssl.channel}")
	private String channel;
	@Value("${chub.imps.ssl.quename}")
	private String quename;
	
	@Value("${chub.ssl.file}")
	public String file;
	@Value("${chub.ssl.password:Axis#1234}")
	public String password;
	@Value("${chub.mq.cipher:TLS_RSA_WITH_AES_128_CBC_SHA256}")
	public String mqCipher;
	@Value("${chub.ssl.timeout.property}")
	public String connTimeOutPropertyName;
	@Value("${chub.ssl.timeout.value}")
	public String connTimeOutValue;
	@Value("${chub.cache.size:5}")
	private Integer cacheSize;
	
	PropertyService propertyService;
	public MQueueSSLConfig(PropertyService propertyService) {
		this.propertyService = propertyService;
	}

	@Bean(name = "sslChubTemplate")
	public JmsTemplate sslJmsTemplate() throws Exception {
	    System.setProperty("com.ibm.mq.cfg.useIBMCipherMappings", "false");
	    log.info(">>>>>>>>>>>>>>>>>>>CHUB SSL MQ CONFIGURATIONS INITIALIZATION STARTED<<<<<<<<<<<<<<<");

	    MQQueueConnectionFactory mqFactory = new MQQueueConnectionFactory();
	    mqFactory.setHostName(propertyService.findBySourceAndPropertyName("chub", "chub.imps.ssl.host").getPropertyValue());
	    mqFactory.setPort(Integer.parseInt(propertyService.findBySourceAndPropertyName("chub", "chub.imps.ssl.port").getPropertyValue()));
	    mqFactory.setQueueManager(propertyService.findBySourceAndPropertyName("chub", "chub.imps.ssl.qmanger.name").getPropertyValue());
	    mqFactory.setChannel(propertyService.findBySourceAndPropertyName("chub", "chub.imps.ssl.channel").getPropertyValue());
	    mqFactory.setTransportType(WMQConstants.WMQ_CM_CLIENT);
	    mqFactory.setSSLCipherSuite(mqCipher);

	    SSLContext sslContext = initializeSSLContext();
	    mqFactory.setSSLSocketFactory(sslContext.getSocketFactory());

	    CachingConnectionFactory cachingFactory = new CachingConnectionFactory(mqFactory);
	    cachingFactory.setSessionCacheSize(cacheSize);
	    cachingFactory.setReconnectOnException(true);

	    JmsTemplate jmsTemplate = new JmsTemplate(cachingFactory);
	    jmsTemplate.setDefaultDestinationName(quename);
	    log.info(">>>>>>>>>>>>>>>>>>>CHUB SSL MQ CONFIGURATIONS INITIALIZED<<<<<<<<<<<<<<<");
	    return jmsTemplate;
	}


	 SSLContext initializeSSLContext() throws Exception {
		char[] keyStorePassword = password.toCharArray();
		KeyStore keyStore = KeyStore.getInstance("JKS");
		
		try (FileInputStream fis = new FileInputStream(file)) {
			keyStore.load(fis, keyStorePassword);
		}

		TrustManagerFactory trustManagerFactory = TrustManagerFactory
				.getInstance(TrustManagerFactory.getDefaultAlgorithm());
		trustManagerFactory.init(keyStore);

		KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
		keyManagerFactory.init(keyStore, keyStorePassword);

		SSLContext sslContext = SSLContext.getInstance("TLSv1.2");
		sslContext.init(keyManagerFactory.getKeyManagers(), trustManagerFactory.getTrustManagers(), null);

		return sslContext;
	}
}