
package olivecrypto.imps.chubservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.springframework.jms.connection.CachingConnectionFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import com.ibm.mq.jakarta.jms.MQQueueConnectionFactory;
import com.ibm.msg.client.jakarta.wmq.WMQConstants;

import jakarta.jms.JMSException;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;

class MQueueConfigTest {

	private MQueueConfig config;
	private PropertyService propertyService;

	@BeforeEach
	void setUp() {

		propertyService = mock(PropertyService.class);
		config = new MQueueConfig(propertyService);

		ReflectionTestUtils.setField(config, "quename", "TEST.QUEUE");
		ReflectionTestUtils.setField(config, "cacheSize", 5);
		ReflectionTestUtils.setField(config, "connTimeOutPropertyName", WMQConstants.WMQ_CHANNEL);
		ReflectionTestUtils.setField(config, "connTimeOutValue", "3000");

		mockProperty("chub.imps.host", "localhost");
		mockProperty("chub.imps.port", "1414");
		mockProperty("chub.imps.qmanger.name", "QM1");
		mockProperty("chub.imps.channel", "TEST.CHANNEL");
	}

	private void mockProperty(String propertyName, String propertyValue) {

		PropertyConfiguration property = mock(PropertyConfiguration.class);

		when(propertyService.findBySourceAndPropertyName("chub", propertyName)).thenReturn(property);

		when(property.getPropertyValue()).thenReturn(propertyValue);
	}

	@Test
	void provideJmsTemplate_shouldReturnConfiguredTemplate() {
		JmsTemplate jmsTemplate = config.provideJmsTemplate();

		assertNotNull(jmsTemplate);
		assertNotNull(jmsTemplate.getConnectionFactory());
		assertInstanceOf(CachingConnectionFactory.class, jmsTemplate.getConnectionFactory());
	}

	@Test
	void connectionFactory_shouldReturnConfiguredCachingFactory() {
		JmsTemplate jmsTemplate = config.provideJmsTemplate();

		CachingConnectionFactory cachingFactory = (CachingConnectionFactory) jmsTemplate.getConnectionFactory();

		assertNotNull(cachingFactory);
		assertEquals(5, cachingFactory.getSessionCacheSize());

		MQQueueConnectionFactory mqFactory = (MQQueueConnectionFactory) cachingFactory.getTargetConnectionFactory();

		assertNotNull(mqFactory);
		assertEquals("localhost", mqFactory.getHostName());
		assertEquals(1414, mqFactory.getPort());
		assertEquals("QM1", mqFactory.getQueueManager());

	}

	@Test
	void provideJmsTemplate_whenMqConfigurationThrowsException_shouldThrowRuntimeException() {
		JMSException jmsException = new JMSException("MQ configuration failed");

		try (MockedConstruction<MQQueueConnectionFactory> mockedConstruction = mockConstruction(
				MQQueueConnectionFactory.class, (mockFactory, context) -> doThrow(jmsException).when(mockFactory)
						.setStringProperty(anyString(), anyString()))) {

			RuntimeException exception = assertThrows(RuntimeException.class, () -> config.provideJmsTemplate());

			assertSame(jmsException, exception.getCause());
			assertEquals(1, mockedConstruction.constructed().size());
		}
	}
}
