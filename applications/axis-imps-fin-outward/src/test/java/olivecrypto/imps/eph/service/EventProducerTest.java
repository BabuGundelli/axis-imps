package olivecrypto.imps.eph.service;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import jakarta.jms.BytesMessage;
import jakarta.jms.JMSException;
import jakarta.jms.Session;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jms.JmsException;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.jms.core.MessageCreator;
import org.springframework.test.util.ReflectionTestUtils;

@ExtendWith(MockitoExtension.class)
class EventProducerTest {

    @Mock
    private JmsTemplate jmsTemplate;

    @InjectMocks
    private EventProducer eventProducer;

    @BeforeEach
    void setup() {
        ReflectionTestUtils.setField(eventProducer, "outgoingQueue", "TEST.OUT.QUEUE");
        ReflectionTestUtils.setField(eventProducer, "incomingQueue", "TEST.IN.QUEUE");
    }

    /**
     * sendEvent(String message) - SUCCESS
     */
    @Test
    void testSendEvent_string_success() {
        eventProducer.sendEvent("TEST_MESSAGE");

        verify(jmsTemplate, times(1))
                .convertAndSend("TEST.OUT.QUEUE", "TEST_MESSAGE");
    }

    /**
     * sendEvent(String message) - JMS EXCEPTION
     */
    @Test
    void testSendEvent_string_exception() {
        doThrow(new JmsException("JMS ERROR") {})
                .when(jmsTemplate)
                .convertAndSend(anyString(), anyString());

        eventProducer.sendEvent("TEST_MESSAGE");

        verify(jmsTemplate, times(1))
                .convertAndSend("TEST.OUT.QUEUE", "TEST_MESSAGE");
    }

    /**
     * sendEvent(byte[]) - SUCCESS
     */
    @Test
    void testSendEvent_bytes_success() throws JMSException {
        byte[] data = "HELLO".getBytes();

        BytesMessage bytesMessage = mock(BytesMessage.class);
        Session session = mock(Session.class);

        when(session.createBytesMessage()).thenReturn(bytesMessage);

        doAnswer(invocation -> {
            MessageCreator creator = invocation.getArgument(1);
            creator.createMessage(session);
            return null;
        }).when(jmsTemplate).send(eq("TEST.OUT.QUEUE"), any(MessageCreator.class));

        eventProducer.sendEvent(data);

        verify(jmsTemplate, times(1))
                .send(eq("TEST.OUT.QUEUE"), any(MessageCreator.class));
        verify(bytesMessage, times(1)).writeBytes(data);
    }

    /**
     * sendEvent(byte[]) - JMS EXCEPTION
     */
    @Test
    void testSendEvent_bytes_exception() {
        doThrow(new JmsException("JMS ERROR") {})
                .when(jmsTemplate)
                .send(anyString(), any(MessageCreator.class));

        eventProducer.sendEvent("FAIL".getBytes());

        verify(jmsTemplate, times(1))
                .send(eq("TEST.OUT.QUEUE"), any(MessageCreator.class));
    }

    /**
     * sendEvent(queueName, message) - SUCCESS
     */
    @Test
    void testSendEvent_withQueue_success() {
        eventProducer.sendEvent("CUSTOM.QUEUE", "CUSTOM_MESSAGE");

        verify(jmsTemplate, times(1))
                .convertAndSend("CUSTOM.QUEUE", "CUSTOM_MESSAGE");
    }

    /**
     * sendEvent(queueName, message) - EXCEPTION
     */
    @Test
    void testSendEvent_withQueue_exception() {
        doThrow(new JmsException("ERROR") {})
                .when(jmsTemplate)
                .convertAndSend(anyString(), anyString());

        eventProducer.sendEvent("CUSTOM.QUEUE", "CUSTOM_MESSAGE");

        verify(jmsTemplate, times(1))
                .convertAndSend("CUSTOM.QUEUE", "CUSTOM_MESSAGE");
    }
}
