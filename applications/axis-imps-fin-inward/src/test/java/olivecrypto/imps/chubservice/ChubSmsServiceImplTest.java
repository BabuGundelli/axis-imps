package olivecrypto.imps.chubservice;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ChubService;
import olivecrypto.imps.dao.service.SMSTempletService;
import olivecrypto.imps.domain.SMSTemplet;
import olivecrypto.imps.domain.TranLog;

@ExtendWith(MockitoExtension.class)
class ChubSmsServiceImplTest {

	private static final String LONG_REMARKS = "1234567890123456789012345678901234567890"
			+ "ABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890" + "EXTRA-DATA-FOR-SUBSTRING-TESTING";
	private static final String CHEB_ID = "CHEB123";
	private static final String SOURCE = "IMPS";
	private static final String CREDIT = "CREDIT";
	private static final String DIVISION_ID = "IMPSFIN";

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
		ReflectionTestUtils.setField(service, "creditDivision_id", DIVISION_ID);
		ReflectionTestUtils.setField(service, "debitDivision_id", DIVISION_ID);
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
	void paymentChubCnfCreditSuccessMobileAndEmail() {
		tranLog.setAuxremarks(LONG_REMARKS);

		List<Object[]> mobileList = new ArrayList<>();
		mobileList.add(new Object[] { "8888888888", "Y", "1" });

		when(chubService.findByForAcIdforMobileNo(anyString())).thenReturn(mobileList);
		when(chubService.findByForAcIdforEmailId(anyString())).thenReturn(Collections.singletonList("credit@test.com"));

		SMSTemplet template = new SMSTemplet();
		template.setChebId(CHEB_ID);
		when(smsService.findBySourceAndMessagekey(eq(SOURCE), contains(CREDIT))).thenReturn(template);

		MQueueReq req = TestObjectFactory.mockMQueueReq();
		when(mQueueService.prepareMQueueReq(any(), any(), any(), any(), any(), any())).thenReturn(req);

		service.paymentChubCnfCredit(tranLog, trace);

		verify(chubLogService).chubLogData(any());
		verify(chubSmsExecutorService).processChubSms(anyString());
	}

	@Test
	void paymentChubCnfCreditNoMobileNoEmailReturns() {
		tranLog.setAuxremarks(LONG_REMARKS);

		service.paymentChubCnfCredit(tranLog, trace);

		verifyNoInteractions(chubSmsExecutorService);
	}

	@Test
	void sendCreditMsgTemplateNullNoSend() {
		when(smsService.findBySourceAndMessagekey(any(), any())).thenReturn(null);

		service.sendCreditMsg("100", "1234", "01-01-25 10:10:10", "Narr", "Name", "CID", "TXN", "9999", "mail@test.com",
				CREDIT, "RRN", "S");

		verifyNoInteractions(chubSmsExecutorService);
	}

	@Test
	void validateFlagAllBranches() {
		assertTrue(ChubSmsServiceImpl.validateFlag("N", "1"));
		assertTrue(ChubSmsServiceImpl.validateFlag("n", "3"));
		assertFalse(ChubSmsServiceImpl.validateFlag("N", "2"));
		assertFalse(ChubSmsServiceImpl.validateFlag("Y", "1"));
		assertFalse(ChubSmsServiceImpl.validateFlag(null, "1"));
	}

	@Test
	void paymentChubCnfCreditNullTransactionDateSetsDate() {
		tranLog.setTxndate(null);
		tranLog.setAuxremarks(LONG_REMARKS);

		trace.contextMap.put("TIMESTAMP", "2026-11-16T10:00:00.000+05:30");

		List<Object[]> mobileList = new ArrayList<>();
		mobileList.add(new Object[] { "8888888888", "Y", "1" });
		when(chubService.findByForAcIdforMobileNo(anyString())).thenReturn(mobileList);

		SMSTemplet template = new SMSTemplet();
		template.setChebId(CHEB_ID);
		when(smsService.findBySourceAndMessagekey(eq(SOURCE), contains(CREDIT))).thenReturn(template);

		MQueueReq req = TestObjectFactory.mockMQueueReq();
		when(mQueueService.prepareMQueueReq(any(), any(), any(), any(), any(), any())).thenReturn(req);

		service.paymentChubCnfCredit(tranLog, trace);

		assertNotNull(tranLog.getTxndate());
		verify(chubLogService).chubLogData(any());
	}

	@Test
	void paymentChubCnfCreditNullTransactionDate() {
		tranLog.setTxndate(null);
		tranLog.setAuxremarks(LONG_REMARKS);
		trace.contextMap.put("TIMESTAMP", "16-11-26 10:00:00");

		assertDoesNotThrow(() -> service.paymentChubCnfCredit(tranLog, trace));
	}
}
