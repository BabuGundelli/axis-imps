package olivecrypto.imps.chub.service;


import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.chubservice.MQueueCustom;
import olivecrypto.imps.chubservice.MQueueDataVal;
import olivecrypto.imps.chubservice.MQueueReq;
import olivecrypto.imps.chubservice.MQueueService;

@ExtendWith(MockitoExtension.class)
class MQueueServiceTest {

    @Mock
    private JmsTemplate chebTemplate;

    @Mock
    private JmsTemplate sslchebTemplate;

    @InjectMocks
    private MQueueService service;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(service, "appid", "1002");
        ReflectionTestUtils.setField(service, "apikey", "IMPSKEY");
        ReflectionTestUtils.setField(service, "system", "IMPS");
        ReflectionTestUtils.setField(service, "channel", "S");
        ReflectionTestUtils.setField(service, "quename", "TEST.QUEUE");
        ReflectionTestUtils.setField(service, "chubAppId", "1132");

        ReflectionTestUtils.setField(service, "chebTemplate", chebTemplate);
        ReflectionTestUtils.setField(service, "sslchebTemplate", sslchebTemplate);
    }

    // ---------------- sendMsgWithMQ ----------------

    @Test
    void sendMsgWithMQ_sslEnabled() {
        ReflectionTestUtils.setField(service, "enable", true);

        service.sendMsgWithMQ("test-message");

        verify(sslchebTemplate).convertAndSend("TEST.QUEUE", "test-message");
        verifyNoInteractions(chebTemplate);
    }

    @Test
    void sendMsgWithMQ_sslDisabled() {
        ReflectionTestUtils.setField(service, "enable", false);

        service.sendMsgWithMQ("test-message");

        verify(chebTemplate).convertAndSend("TEST.QUEUE", "test-message");
        verifyNoInteractions(sslchebTemplate);
    }

    @Test
    void sendMsgWithMQ_exceptionHandled() {
        ReflectionTestUtils.setField(service, "enable", false);

        doThrow(new RuntimeException("MQ down"))
                .when(chebTemplate)
                .convertAndSend(anyString(), anyString());

        assertDoesNotThrow(() -> service.sendMsgWithMQ("test-message"));
    }

    // ---------------- prepareMQueueReq ----------------

    @Test
    void prepareMQueueReq_smsChannel() {
        MQueueReq req = service.prepareMQueueReq(
                "SENDER",
                "TEMP123",
                "S",
                "9999999999",
                "EVENT",
                "DIV001"
        );

        assertNotNull(req);
        assertEquals("1002", req.auth.appId);
        assertEquals("IMPSKEY", req.auth.apiKey);

        assertEquals("IMPS", req.logInfo.system);
        assertNotNull(req.logInfo.msgGenTime);

        assertEquals("SENDER", req.context.senderId);
        assertEquals("TEMP123", req.context.templateId);
        assertTrue(req.context.transId.startsWith("1132"));

        assertEquals(1, req.collection.size());
        MQueueDataVal val = req.collection.get(0).data;

        assertEquals("S", val.custom.CHANNEL);
        assertEquals("IMPS", val.custom.SRC_SYS_NAME);
        assertEquals("DIV001", val.custom.DIVISION_ID);
        assertEquals("EVENT", val.custom.EVENT_NAME);
        assertEquals("9999999999", val.phoneno);
    }

    @Test
    void prepareMQueueReq_emailChannel_setsDebitDate() {
        MQueueReq req = service.prepareMQueueReq(
                "SENDER",
                "TEMP456",
                "E",
                "test@test.com",
                "EMAIL_EVENT",
                "DIV002"
        );

        MQueueCustom custom = req.collection.get(0).data.custom;

        assertEquals("E", custom.CHANNEL);
        assertNotNull(custom.Debit_Date); // branch coverage
    }
}
