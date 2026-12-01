package olivecrypto.imps.eph.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.JmsException;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import jakarta.jms.BytesMessage;
import lombok.extern.slf4j.Slf4j;


@Component
@Slf4j
public class EventProducer {

    @Autowired
    @Qualifier("sslGpsTemplate")
    private JmsTemplate template;
    
    @Value("${mq.incomingQueue}")
    private String incomingQueue;    
    
    @Value("${mq.outgoingQueue}")
    private String outgoingQueue;
    
    public void sendEvent(String message) {
        log.info(">>>>>>>>>>> SENDING MESSAGE TO MQ >>>>>>>>>>>>>>>>>>>>>>");
        try {
            template.convertAndSend(outgoingQueue, message);
        } catch (JmsException je) {
            log.error("Exception->while sending Message to MQ{}",je);
        }
    }

    public void sendEvent(byte[] message) {
        log.info(">>>>>>>>>>> SENDING MESSAGE TO MQ >>>>>>>>>>>>>>>>>>>>>>");
        try {
            template.send(outgoingQueue, session -> {
                BytesMessage outmessage = session.createBytesMessage();                      
                outmessage.writeBytes(message);           
                return outmessage;
            });
        } catch (JmsException e) {
            log.error("Exception->{}",e);
        }
    }

    public void sendEvent(String queueName, String message) {
        try {
            template.convertAndSend(queueName, message);
        } catch (JmsException e) {
            log.error("Exception->{}",e);
        }
    }
}
