package olivecrypto.imps.service;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.chubservice.ChubsmsService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class SMSSenderServiceImplTest {

    @Mock
    private PropertyService propertyService;

    @Mock
    private ChubsmsService chubSmsService;

    @InjectMocks
    private SMSSenderServiceImpl service;

    private IMPSReqTrace trace;
    private TranLog tranLog;

    @BeforeEach
    void setup() {

        service.chubamount = 50000; // manually inject

        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();

        tranLog = getTranlog();

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        trace.contextMap.put(ReqTraceFields.CHARGESAPPLIEDORNOT, "FEEAPPLIED");
        PropertyConfiguration configuration = new PropertyConfiguration();
        configuration.setPropertyValue("00,91,000,907,908");
        lenient().when(propertyService.findBySourceAndPropertyName("chub.sms.enable", "responsecodes")).thenReturn(configuration);
    }

    private TranLog getTranlog() {
    	tranLog = new TranLog();
		tranLog.setResponsecode("00");
		tranLog.setAuxrc("00");
		tranLog.setMcc("1234");
        tranLog.setAmount(60000);
        tranLog.setTraninfo("P2AO");
        tranLog.setTxnid("TXN1");
        tranLog.setServicechargeamount("UMMYINR900INR100INR900");
		return tranLog;
	}

	// =========================================
    // CREDIT FLOW (I)
    // =========================================

    @Test
    void test_sendSms_creditFlow() {

    	tranLog.setTraninfo("P2A");
        service.sendSms(trace);

        verify(chubSmsService).paymentChubCnfCredit(eq(tranLog), eq(trace));
    }

    // =========================================
    // DEBIT FLOW (O)
    // =========================================

    @Test
    void test_sendSms_debitFlow() {

        tranLog.setServicechargeamount(null);

        service.sendSms(trace);

        verify(chubSmsService).paymentChubCnfDebit(eq(tranLog), anyInt(), eq(trace));
    }

    // =========================================
    // INTRABANK FLOW (neither I nor O)
    // =========================================

    @Test
    void test_sendSms_intrBankFlow() {

        tranLog.setServicechargeamount(null);
        tranLog.setTraninfo("P2A");
        service.sendSms(trace);

        verify(chubSmsService).paymentChubCnfDebit(eq(tranLog), anyInt(), eq(trace));
        verify(chubSmsService).paymentChubCnfCredit(eq(tranLog), eq(trace));
    }

    // =========================================
    // RESPONSE CODE NOT 00
    // =========================================

    @Test
    void test_sendSms_responseNot00() {

        tranLog.setResponsecode("M1");

        service.sendSms(trace);

        verifyNoInteractions(chubSmsService);
    }

    // =========================================
    // MCC BLOCKED
    // =========================================

    @Test
    void test_sendSms_blockedMcc() {

        tranLog.setResponsecode("00");
        tranLog.setMcc("4513");
        service.sendSms(trace);

        verifyNoInteractions(chubSmsService);
    }

    // =========================================
    // EXCEPTION IN CREDIT CALL
    // =========================================


    @Test
    void test_sendSms_debitException() {


        doThrow(new RuntimeException("error"))
                .when(chubSmsService)
                .paymentChubCnfDebit(any(), anyInt(), any());

        service.sendSms(trace);

        verify(chubSmsService).paymentChubCnfDebit(any(), anyInt(), any());
    }

    // =========================================
    // NUMBER FORMAT EXCEPTION
    // =========================================

    @Test
    void test_sendSms_numberFormatException() {

    	tranLog.setTraninfo("P2A");
    	tranLog.setTxnid("23");
        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        service.sendSms(trace);
    }
}