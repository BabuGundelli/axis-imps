package olivecrypto.imps.chubservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.connection.CachingConnectionFactory;
import org.springframework.jms.core.JmsTemplate;

import com.ibm.mq.jakarta.jms.MQQueueConnectionFactory;
import com.ibm.msg.client.jakarta.wmq.WMQConstants;

import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSException;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.PropertyService;

@Slf4j
@Configuration
public class MQueueConfig {
	
	@Value("${chub.imps.quename}")
	private String quename;
	
	@Value("${chub.cache.size:5}")
	private Integer cacheSize;
	@Value("${chub.timeOutPropertyName}")
	private String connTimeOutPropertyName;
	
	@Value("${chub.timeOutValue}")
	private String connTimeOutValue;
	
	PropertyService propertyService;
	public MQueueConfig(PropertyService propertyService) {
		this.propertyService = propertyService;
	}
	
	@Bean(name = "chubTemplate")
	@RefreshScope
	public JmsTemplate provideJmsTemplate() {
		JmsTemplate jmsTemplate = new JmsTemplate(connectionFactory());
		log.info(" ChubTemplete connected .......................................",jmsTemplate);
		return jmsTemplate;
	}
	
	
	private ConnectionFactory connectionFactory() {

		MQQueueConnectionFactory factory = null;
		try {
			factory = new MQQueueConnectionFactory();
			factory.setHostName(propertyService.findBySourceAndPropertyName("chub", "chub.imps.host").getPropertyValue());
			factory.setPort(Integer.parseInt(propertyService.findBySourceAndPropertyName("chub", "chub.imps.port").getPropertyValue()));
			factory.setQueueManager(propertyService.findBySourceAndPropertyName("chub", "chub.imps.qmanger.name").getPropertyValue());
			factory.setChannel(propertyService.findBySourceAndPropertyName("chub", "chub.imps.channel").getPropertyValue());
			factory.setTransportType(WMQConstants.WMQ_CM_CLIENT);
			factory.setStringProperty(connTimeOutPropertyName, connTimeOutValue);
			
			 CachingConnectionFactory cc = new CachingConnectionFactory(factory);
			 cc.setReconnectOnException(true);
			 cc.setSessionCacheSize(cacheSize);
 			return cc;
		} catch (JMSException e) {
			throw new RuntimeException(e);
		}

	}
}