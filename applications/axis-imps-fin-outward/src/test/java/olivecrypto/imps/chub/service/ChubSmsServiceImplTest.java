package olivecrypto.imps.chub.service;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.chubservice.ChubLogService;
import olivecrypto.imps.chubservice.ChubSmsExecutorService;
import olivecrypto.imps.chubservice.ChubSmsServiceImpl;
import olivecrypto.imps.chubservice.MQueueReq;
import olivecrypto.imps.chubservice.MQueueService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ChubService;
import olivecrypto.imps.dao.service.SMSTempletService;
import olivecrypto.imps.domain.SMSTemplet;
import olivecrypto.imps.domain.TranLog;

@ExtendWith(MockitoExtension.class)
class ChubSmsServiceImplTest {

    @Mock
    private ChubService chubService;
    @Mock
    private SMSTempletService smsService;
    @Mock
    private MQueueService mQueueService;
    @Mock
    private ChubLogService chubLogService;
    @Mock
    private ChubSmsExecutorService chubSmsExecutorService;

    @InjectMocks
    private ChubSmsServiceImpl service;

    private TranLog tranLog;
    private IMPSReqTrace trace;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(service, "creditDivision_id", "IMPSFIN");
        ReflectionTestUtils.setField(service, "debitDivision_id", "IMPSFIN");
        ReflectionTestUtils.setField(service, "credit_Eventname", "IMPS Credit information");
        ReflectionTestUtils.setField(service, "debit_EventName", "IMPS Debit information");

        tranLog = new TranLog();
        tranLog.setAmount(123);
        tranLog.setCreditaccountnumber("123456789012");
        tranLog.setRemittoraccountnumber("999988887777");
        tranLog.setAuxremarks("IMPS TRANSACTION IMPS  IMPS IMPS IMPS IMPS TRANSACTION ");
        tranLog.setBenename("BENENAME");
        tranLog.setRemittorname("REMITTOR");
        tranLog.setBeneMobileNumber("9999999999");
        tranLog.setRemittorMobileNumber("8888888888");
        tranLog.setTid("TXN123");
        tranLog.setRrn("RRN123");
        tranLog.setTxndate(new Date());

        trace = new IMPSReqTrace();
        trace.apiName = "API";
        trace.txnId = "TRACE123";
    }

    // ---------- CREDIT SUCCESS (MOBILE + EMAIL) ----------
    @Test
    void paymentChubCnfCredit_success_mobileAndEmail() {
    	tranLog.setAuxremarks("1234567890123456789012345678901234567890" +  // 40 chars
    "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890" +     // 36 chars
    "EXTRA-DATA-FOR-SUBSTRING-TESTING");
    	var a = new Object[]{"8888888888", "Y","1"}; 
//    	var b=  new Object[]{"1"}; var c= new Object[]{"x"};
    	List<Object[]> mobileList = new ArrayList<>();
    	mobileList.add(a);
//    	mobileList.add(b); mobileList.add(c);
		when(chubService.findByForAcIdforMobileNo(anyString()))
				.thenReturn(mobileList);
        SMSTemplet template = new SMSTemplet();
        template.setChebId("CHEB123");
        when(smsService.findBySourceAndMessagekey(eq("IMPS"), contains("CREDIT")))
                .thenReturn(template);

        MQueueReq req = TestObjectFactory.mockMQueueReq();
        when(mQueueService.prepareMQueueReq(any(), any(), any(), any(), any(), any()))
                .thenReturn(req);

        service.paymentChubCnfCredit(tranLog, trace);

        verify(chubLogService).chubLogData(any());
        verify(chubSmsExecutorService).processChubSms(anyString());
    }

    // ---------- CREDIT NO MOBILE & NO EMAIL ----------
    @Test
    void paymentChubCnfCredit_noMobileNoEmail_returns() {
    	tranLog.setAuxremarks("1234567890123456789012345678901234567890" +  // 40 chars
    "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890" +     // 36 chars
    "EXTRA-DATA-FOR-SUBSTRING-TESTING");
        SMSTemplet template = new SMSTemplet();
        template.setChebId("CHEB123");
        when(smsService.findBySourceAndMessagekey(eq("IMPS"), contains("CREDIT")))
                .thenReturn(template);
        when(chubService.findByForAcIdforEmailId(anyString()))
        .thenReturn(List.of("debit@test.com"));
        MQueueReq req = TestObjectFactory.mockMQueueReq();
        when(mQueueService.prepareMQueueReq(any(), any(), any(), any(), any(), any()))
                .thenReturn(req);

        service.paymentChubCnfCredit(tranLog, trace);

    }

    // ---------- DEBIT SUCCESS ----------
    @Test
    void paymentChubCnfDebit_success() {
    	
    	var a = new Object[]{"8888888888", "Y","1"}; 
//    	var b=  new Object[]{"1"}; var c= new Object[]{"x"};
    	List<Object[]> mobileList = new ArrayList<>();
    	mobileList.add(a);
//    	mobileList.add(b); mobileList.add(c);
		when(chubService.findByForAcIdforMobileNo(anyString()))
				.thenReturn(mobileList);
        when(chubService.findByForAcIdforEmailId(anyString()))
                .thenReturn(List.of("debit@test.com"));

        SMSTemplet template = new SMSTemplet();
        template.setChebId("CHEB456");
        when(smsService.findBySourceAndMessagekey(eq("IMPS"), contains("DEBIT")))
                .thenReturn(template);

        MQueueReq req = TestObjectFactory.mockMQueueReq();
        when(mQueueService.prepareMQueueReq(any(), any(), any(), any(), any(), any()))
                .thenReturn(req);

        service.paymentChubCnfDebit(tranLog, 12345, trace);

    }

    // ---------- TEMPLATE NULL ----------
    @Test
    void sendCreditMsg_templateNull_noSend() {
        when(smsService.findBySourceAndMessagekey(any(), any()))
                .thenReturn(null);

        service.sendDebitMsg("100", "1234", "01-01-25 10:10:10",
                "Narr", "Name", "CID", "TXN",
                "9999", "mail@test.com", "CREDIT", "RRN", "S");

        verifyNoInteractions(chubSmsExecutorService);
    }

    // ---------- STATIC UTILS ----------
    @Test
    void utilityMethods_coverage() {
        assert ChubSmsServiceImpl.validateFlag("N", "1");
        assert !ChubSmsServiceImpl.validateFlag("Y", "1");

        assert ChubSmsServiceImpl.isEmpty(null);
        assert ChubSmsServiceImpl.isEmpty(" ");

        assert "123.45".equals(ChubSmsServiceImpl.convertPaisasToRs("12345"));
    }
}
