package olivecrypto.imps.eph.config;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.connection.SingleConnectionFactory;
import org.springframework.jms.core.JmsTemplate;

import com.ibm.mq.jakarta.jms.MQQueueConnectionFactory;
import com.ibm.msg.client.jakarta.wmq.WMQConstants;

import jakarta.jms.ConnectionFactory;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.PropertyService;

/*
 * This configuration class sets up a JMS connection factory for secure communication with an IBM MQ server using SSL/TLS. 
 * It loads SSL certificates from a specified keystore file and configures the connection factory with the necessary SSL settings, including the cipher suite and connection timeout. 
 * The resulting JmsTemplate bean can be used for sending messages to the MQ server securely.
 */
@Slf4j
@Configuration
public class GPSMQueueSSLConfig {
	@Value("${acmq.receiving.queue.name}")
	public String recivequeueName;
	@Value("${acmq.posting.queue.name}")
	public String quename;
	@Value("${acmq.file}")
	public String file;
	@Value("${acmq.file.password:Axis@1234}")
	public String password;
	@Value("${gps.mq.cipher:TLS_RSA_WITH_AES_128_CBC_SHA256}")
	public String mqCipher;
	@Value("${gps.ssl.timeout.property}")
	public String connTimeOutPropertyName;
	@Value("${gps.ssl.timeout.value}")
	public String connTimeOutValue;
	
	PropertyService propertyService;
	public GPSMQueueSSLConfig(PropertyService propertyService) {
		this.propertyService = propertyService;
	}
	
	@Bean(name = "sslGpsTemplate")
	@RefreshScope
	public JmsTemplate provideJmsTemplate() {
		JmsTemplate jmsTemplate = new JmsTemplate(connectionFactory());
		log.info(" SSL GPSTemplete :::{} ",jmsTemplate);
		log.info(" GPS queue name imps :::{}",quename);
		return jmsTemplate;
	}
	
	private ConnectionFactory connectionFactory() {
		
		MQQueueConnectionFactory factory = null;
		try {
			System.setProperty("com.ibm.mq.cfg.useIBMCipherMappings", "false");
			log.info("Loading GPS SSL Connection for Fin");
			factory = new MQQueueConnectionFactory();
			factory.setHostName(propertyService.findBySourceAndPropertyName("gps", "acmq.server.host").getPropertyValue());
			factory.setPort(Integer.parseInt(propertyService.findBySourceAndPropertyName("gps", "acmq.server.port").getPropertyValue()));
			factory.setQueueManager(propertyService.findBySourceAndPropertyName("gps", "acmq.queuemanager.name").getPropertyValue());
			factory.setChannel(propertyService.findBySourceAndPropertyName("gps", "acmq.server.channel").getPropertyValue());
			SSLContext sslContext = initializeSSLContext();
			factory.setSSLSocketFactory(sslContext.getSocketFactory());
			factory.setSSLFipsRequired(false);
			factory.setSSLCipherSuite(mqCipher);
			factory.setTransportType(WMQConstants.WMQ_CM_CLIENT);
			factory.setStringProperty(connTimeOutPropertyName, connTimeOutValue);
			MQConnectionFactoryAdapter adapter = new MQConnectionFactoryAdapter(factory);
			SingleConnectionFactory singleConnectionFactory = new SingleConnectionFactory(adapter);
			return singleConnectionFactory;
		} catch (Exception e) {
			log.error("EXCEPTION WHILE MQ CONNCETION CONFIGUARATION:{}", e);
			throw new RuntimeException(e);
		}
	}
	
	public SSLContext initializeSSLContext() throws Exception {
		try {
			char[] keyStorePassword = password.toCharArray();
			KeyStore keyStore = KeyStore.getInstance("JKS");
			keyStore.load(new FileInputStream(file), keyStorePassword);
			TrustManagerFactory trustManagerFactory = TrustManagerFactory
					.getInstance(TrustManagerFactory.getDefaultAlgorithm());
			trustManagerFactory.init(keyStore);
			KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
			keyManagerFactory.init(keyStore, keyStorePassword);
			SSLContext sslContext = SSLContext.getInstance("TLSv1.2");
			sslContext.init(keyManagerFactory.getKeyManagers(), trustManagerFactory.getTrustManagers(), null);
			return sslContext;
		} catch (UnrecoverableKeyException |KeyManagementException | KeyStoreException | NoSuchAlgorithmException | CertificateException | IOException e) {
			log.error("{}::{} EXCEPTION WHILE EPH MQ CONFIGUEATION {}", e);
			return null;
		} 
	}
}