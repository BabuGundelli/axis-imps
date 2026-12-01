package olivecrypto.imps.chub.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.spy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.springframework.jms.core.JmsTemplate;

import com.ibm.mq.jakarta.jms.MQQueueConnectionFactory;

import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSException;
import olivecrypto.imps.chubservice.MQueueConfig;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class MQueueConfigTest {

    private MQueueConfig config;
    @Mock
    PropertyService propertyService;

    @BeforeEach
    void setup() {
        config = spy(new MQueueConfig(propertyService));
        PropertyConfiguration mockProperty = new PropertyConfiguration();
        mockProperty.setPropertyValue("3000");
        lenient().when(propertyService.findBySourceAndPropertyName(anyString(), anyString()))
				.thenReturn(mockProperty);
        // Set the @Value properties
//        setField(config, "host", "localhost");
//        setField(config, "port", "1414");
//        setField(config, "channel", "TEST.CHANNEL");
        setField(config, "quename", "TEST.QUEUE");
//        setField(config, "qmangerName", "QM1");
        setField(config, "cacheSize", 5);
        setField(config, "connTimeOutPropertyName", "WMQConstants.WMQ_CLIENT_RECONNECT_TIMEOUT");
        setField(config, "connTimeOutValue", "3000");
    }

    @Test
    void provideJmsTemplate_shouldReturnJmsTemplate() {
        // Act
        JmsTemplate jmsTemplate = config.provideJmsTemplate();

        // Assert
        assertNotNull(jmsTemplate);
        assertNotNull(jmsTemplate.getConnectionFactory());
    }

    @Test
    void connectionFactory_shouldReturnCachingConnectionFactory() throws JMSException {
        ConnectionFactory factory = invokeConnectionFactory(config);
        assertNotNull(factory);
        assertTrue(factory instanceof org.springframework.jms.connection.CachingConnectionFactory);

        org.springframework.jms.connection.CachingConnectionFactory cachingFactory =
                (org.springframework.jms.connection.CachingConnectionFactory) factory;

        assertEquals(5, cachingFactory.getSessionCacheSize());

        MQQueueConnectionFactory mqFactory = (MQQueueConnectionFactory) cachingFactory.getTargetConnectionFactory();
    }

    // Helper method to call the private connectionFactory() method using reflection
    private ConnectionFactory invokeConnectionFactory(MQueueConfig config) {
        try {
            var method = MQueueConfig.class.getDeclaredMethod("connectionFactory");
            method.setAccessible(true);
            return (ConnectionFactory) method.invoke(config);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Helper method to set private fields
    private void setField(Object target, String fieldName, Object value) {
        try {
            var field = MQueueConfig.class.getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(target, value);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
