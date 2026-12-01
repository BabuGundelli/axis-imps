package olivecrypto.imps.eph.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.MerchantPaymentStatusService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class PostEPHPaymentTest {

    @Mock
    private MerchantPaymentStatusService merchantPaymentStatusService;

    @Mock
    private EventProducer eventProducer;

    @Mock
    private TranLogService tranlogService;

    @Mock
    private JmsTemplate jmsTemplate;

    @InjectMocks
    private PostEPHPayment postEPHPayment;

    private IMPSReqTrace impsReqTrace;
    private TranLog tranLog;

    @BeforeEach
    void setup() {
        // Inject @Value fields
        ReflectionTestUtils.setField(postEPHPayment, "quename", "TEST.EPH.QUEUE");

        impsReqTrace = new IMPSReqTrace();
        impsReqTrace.apiName = "EPH_API";
        impsReqTrace.txnId = "TXN123";
        impsReqTrace.contextMap = new HashMap<>();

        tranLog = new TranLog();
        tranLog.setAmount(10000); // ₹100
        tranLog.setRrn("123456789012");
        tranLog.setBeneifsc("SBIN0000123");
        tranLog.setBeneaccountnumber("1234567890");
        tranLog.setRemittoraccountnumber("9999999999");
        tranLog.setRemittorname("TEST_USER");

        impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
    }

    /**
     * HAPPY PATH
     * gspSSLEnabled = true → JMS send
     */
    @Test
    void testPostingEph_success_sslEnabled() {
        ReflectionTestUtils.setField(postEPHPayment, "gspSSLEnabled", true);

        String response = postEPHPayment.postingEph(impsReqTrace);

        assertEquals("00", response);
        verify(jmsTemplate, times(1))
                .convertAndSend(eq("TEST.EPH.QUEUE"), anyString());
        verify(eventProducer, never()).sendEvent(anyString());
    }

    /**
     * HAPPY PATH
     * gspSSLEnabled = false → EventProducer
     */
    @Test
    void testPostingEph_success_sslDisabled() {
        ReflectionTestUtils.setField(postEPHPayment, "gspSSLEnabled", false);

        String response = postEPHPayment.postingEph(impsReqTrace);

        assertEquals("00", response);
        verify(eventProducer, times(1)).sendEvent(anyString());
        verify(jmsTemplate, never()).convertAndSend(anyString(), anyString());
    }

    /**
     * Exception inside processEphRequest
     */
    @Test
    void testPostingEph_exceptionInProcess() {
        // Remove TranLog to force NullPointerException
        impsReqTrace.contextMap.remove(ReqTraceFields.TRANLOG);

        String response = postEPHPayment.postingEph(impsReqTrace);

        assertTrue(impsReqTrace.contextMap.containsKey("FAILUREMSG"));
    }

    /**
     * postingEph outer catch block
     */
}
