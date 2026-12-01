package olivecrypto.imps.reqpay.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.chubservice.ChubsmsService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class SMSSenderServiceTest {

    @InjectMocks
    private SMSSenderService service;

    @Mock
    private ChubsmsService chubSmsService;

    @Mock
    private InwardUtil inwardUtil;

    @Mock
    private PropertyService propertyService;

    ReqPayData data;
    TranLog tranLog;

    @BeforeEach
    void setup() {
        data = new ReqPayData();
		data.impsReqTrace = new IMPSReqTrace("PAY", "TXN12345");
		Txn txn = new Txn();
		txn.setId("txn123");
		data.txn = txn;

		Payer payer = new Payer();
		payer.setAcAddrType("ACCOUNT");
		payer.setAcnum("1234567890"); // Mobile number
		payer.setAcifsc("TEST1234567"); // MMID
		data.setPayer(payer);
		Payee payee = new Payee();
		payee.setAcAddrType("ACCOUNT");
		payee.setAcnum("1234567890"); // Mobile number
		payee.setAcifsc("TEST1234567");
		data.payee = payee;
		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, new TranLog());
		data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, "P2ANORMALTXN");


        tranLog = new TranLog();
        tranLog.setAmount(60000);
        tranLog.setTraninfo("CREDITI");

        data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, "00");

        // Manually inject @Value field
        ReflectionTestUtils.setField(service, "chubamount", 50000);
    }

    // ----------------------------------------------------
    // SUCCESS → Chub SMS triggered
    // ----------------------------------------------------
    @Test
    void sendSms_success() {

        service.sendSms(data.impsReqTrace);

        verify(chubSmsService)
                .paymentChubCnfCredit(eq(tranLog), eq(data.impsReqTrace));

        verify(inwardUtil)
                .markAsyncCompleted(data.impsReqTrace);
    }

    // ----------------------------------------------------
    // responseCode NOT success
    // ----------------------------------------------------
    @Test
    void sendSms_responseCodeNotSuccess() {

        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, "05");

        service.sendSms(data.impsReqTrace);

        verify(chubSmsService, never())
                .paymentChubCnfCredit(any(), any());

        verify(inwardUtil).markAsyncCompleted(data.impsReqTrace);
    }

    // ----------------------------------------------------
    // amount <= configured limit
    // ----------------------------------------------------
    @Test
    void sendSms_amountBelowLimit() {

        tranLog.setAmount(1000);

        service.sendSms(data.impsReqTrace);

        verify(chubSmsService, never())
                .paymentChubCnfCredit(any(), any());

        verify(inwardUtil).markAsyncCompleted(data.impsReqTrace);
    }

    // ----------------------------------------------------
    // traninfo last char NOT 'I'
    // ----------------------------------------------------
    @Test
    void sendSms_notInwardTxn() {

        tranLog.setTraninfo("CREDITD");

        service.sendSms(data.impsReqTrace);

        verify(chubSmsService, never())
                .paymentChubCnfCredit(any(), any());

        verify(inwardUtil).markAsyncCompleted(data.impsReqTrace);
    }

    // ----------------------------------------------------
    // EXCEPTION PATH
    // ----------------------------------------------------
    @Test
    void sendSms_exception() {

        doThrow(new RuntimeException("SMS FAILED"))
                .when(chubSmsService)
                .paymentChubCnfCredit(any(), any());

        service.sendSms(data.impsReqTrace);

        // exception swallowed, finally executed
        verify(inwardUtil).markAsyncCompleted(data.impsReqTrace);
    }
}
