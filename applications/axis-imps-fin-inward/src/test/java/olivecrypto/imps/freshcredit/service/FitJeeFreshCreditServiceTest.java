package olivecrypto.imps.freshcredit.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.fitjee.service.FitVerification;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class FitJeeFreshCreditServiceTest {

	@Mock
	private FitVerification fitVerification;

	@Mock
	private FreshRequestToCBSService freshRequestToCBSService;

	@Mock
	private PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

	@Mock
	private UdirVo udirVo;

	@InjectMocks
	private FitJeeFreshCreditService service;

	private ReqChkTxnData data;

	@BeforeEach
	void setUp() {

		data = new ReqChkTxnData();

		Payee payee = new Payee();
		payee.setAcnum("1234567890");
		data.setPayee(payee);

		Txn txn = new Txn();
		txn.setCustRef("RRN123456");
		data.setTxn(txn);

		IMPSReqTrace trace = new IMPSReqTrace();
		trace.apiName = "FITJEE";
		trace.txnId = "TXN123";
		trace.contextMap = new HashMap<>();
		trace.contextMap.put(ReqTraceFields.UDIR_VO, udirVo);

		data.impsReqTrace = trace;
	}

	/*
	 * test successful fitjee verification and CBS processing
	 */
	@Test
	void testProcessFitJee_Success() throws Exception {

		when(fitVerification.processFitVerificationRequest(any())).thenReturn(1);

		assertDoesNotThrow(() -> service.processFitJee(data));

		assertEquals(ReqTraceFields.FITJEE, data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE));

		verify(freshRequestToCBSService).processCreditRequestToCbs(data, "1234567890", udirVo);

		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test fitjee failure response when response is 0
	 */
	@Test
	void testProcessFitJee_FailureResponseZero() throws Exception {

		when(fitVerification.processFitVerificationRequest(any())).thenReturn(0);

		service.processFitJee(data);

		assertEquals("FITJEE_VERFICATION_FAILURE", data.impsReqTrace.contextMap.get("FAILUREMSG"));

		assertEquals(ResultCode.INVALID_MAS, data.impsReqTrace.contextMap.get(ReqTraceFields.RC));

		verify(udirVo).getFailureCodes("RET", "120", "UR", ReqTraceFields.FAILURE, "");

		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test fitjee failure response when response is negative
	 */
	@Test
	void testProcessFitJee_FailureResponseNegative() throws Exception {

		when(fitVerification.processFitVerificationRequest(any())).thenReturn(-1);

		service.processFitJee(data);

		assertEquals("FITJEE_VERFICATION_FAILURE", data.impsReqTrace.contextMap.get("FAILUREMSG"));

		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test fitjee failure response when response is greater than 1
	 */
	@Test
	void testProcessFitJee_FailureResponseOtherValue() throws Exception {

		when(fitVerification.processFitVerificationRequest(any())).thenReturn(999);

		service.processFitJee(data);

		assertEquals("FITJEE_VERFICATION_FAILURE", data.impsReqTrace.contextMap.get("FAILUREMSG"));

		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test exception during fitjee verification
	 */
	@Test
	void testProcessFitJee_VerificationException() throws Exception {

		doThrow(new RuntimeException("Fitjee Error")).when(fitVerification).processFitVerificationRequest(any());

		assertDoesNotThrow(() -> service.processFitJee(data));

		assertEquals(ResultCode.INVALID_MAS, data.impsReqTrace.responsecode);

		assertEquals("FITJEE_VERFICATION_FAILURE", data.impsReqTrace.contextMap.get("FAILUREMSG"));

		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
	}

	/*
	 * test exception during CBS processing
	 */
	@Test
	void testProcessFitJee_CbsException() throws Exception {

		when(fitVerification.processFitVerificationRequest(any())).thenReturn(1);

		doThrow(new RuntimeException("CBS Error")).when(freshRequestToCBSService).processCreditRequestToCbs(any(),
				any(), any());

		assertDoesNotThrow(() -> service.processFitJee(data));

		assertEquals(ResultCode.INVALID_MAS, data.impsReqTrace.responsecode);

		assertEquals("FITJEE_VERFICATION_FAILURE", data.impsReqTrace.contextMap.get("FAILUREMSG"));

		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
	}

	/*
	 * test successful processing when account number is null
	 */
	@Test
	void testProcessFitJee_NullAccountNumber() throws Exception {

		data.getPayee().setAcnum(null);

		when(fitVerification.processFitVerificationRequest(any())).thenReturn(1);

		service.processFitJee(data);

		verify(freshRequestToCBSService).processCreditRequestToCbs(data, null, udirVo);
	}
}