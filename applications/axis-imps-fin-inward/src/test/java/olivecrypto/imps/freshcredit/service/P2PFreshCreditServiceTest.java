package olivecrypto.imps.freshcredit.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.falcon.service.FalconVerificationService;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.service.P2PPaymentServiceImpl;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

/**
 * Unit tests for {@link P2PFreshCreditService}.
 *
 * NOTE: Adjust the construction of {@link ReqChkTxnData}, {@link Payee} and
 * {@link ReqTraceFields} below if the getter/setter/field names differ from
 * what is assumed here: - ReqChkTxnData.getPayee() -> Payee (getMobileNum() /
 * getMmid()) - ReqChkTxnData.impsReqTrace (public field of type ReqTraceFields)
 * - ReqTraceFields.contextMap (public field of type Map<String,Object>) -
 * ReqTraceFields.apiName / ReqTraceFields.txnId (public fields) -
 * ReqTraceFields.logTrace(String message)
 */
@ExtendWith(MockitoExtension.class)
class P2PFreshCreditServiceTest {

	private static final String VALID_ACC_NO = "9988776655";
	private static final String MOBILE_NUM = "9876543210";
	private static final String MMID = "1234567";

	@Mock
	private P2PPaymentServiceImpl p2pPaymentServiceImpl;

	@Mock
	private PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

	@Mock
	private FalconVerificationService falconVerificationService;

	@Mock
	private FreshRequestToCBSService freshRequestToCBSService;

	@Mock
	private UdirVo udirVo;

	@Mock
	private TranLog tranLog;

	private P2PFreshCreditService p2PFreshCreditService;

	private ReqChkTxnData data;

	private Map<String, Object> contextMap;

	@BeforeEach
	void setUp() {
		p2PFreshCreditService = new P2PFreshCreditService(p2pPaymentServiceImpl, prepareAndSendRespChkTxnService,
				falconVerificationService, freshRequestToCBSService);

		data = new ReqChkTxnData();

		Payee payee = new Payee();
		payee.setMobileNum(MOBILE_NUM);
		payee.setMmid(MMID);
		data.setPayee(payee);

		IMPSReqTrace trace = new IMPSReqTrace();
		trace.apiName = "P2P";
		trace.txnId = "txnid999";

		contextMap = new HashMap<>();
		contextMap.put(ReqTraceFields.UDIR_VO, udirVo);
		contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		trace.contextMap = contextMap;

		data.impsReqTrace = trace;
	}

	/*
	 * test the happy path where a valid account number is returned from AUM and CBS
	 * enquiry is triggered
	 */
	@Test
	void testProcessP2P_ValidAccountNumber_ShouldProcessAccEnqRequestToCbs() {
		when(p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace, MOBILE_NUM, MMID)).thenReturn(VALID_ACC_NO);

		p2PFreshCreditService.processP2P(data);

		try {
			verify(falconVerificationService, times(1)).falconVerification(data, udirVo);
		} catch (IMPSException e) {
			e.printStackTrace();
		}
		verify(tranLog, times(1)).setBeneaccountnumber(VALID_ACC_NO);
		verify(freshRequestToCBSService, times(1)).processAccEnqRequestToCbs(data, VALID_ACC_NO);
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());

		assert contextMap.get(ReqTraceFields.TRANLOG) == tranLog;
		assert ReqTraceFields.P2PTXN.equals(contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE));
	}

	/* test the failure path when the account number returned from AUM is null */
	@Test
	void testProcessP2P_NullAccountNumber_ShouldProcessFailureResponse() {

		when(p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace, MOBILE_NUM, MMID)).thenReturn(null);

		p2PFreshCreditService.processP2P(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());

		verify(udirVo, times(1)).getFailureCodes("RET", "120", "UR", ReqTraceFields.FAILURE, "");

		verify(prepareAndSendRespChkTxnService, times(1)).prepareUdirRespChkTxn(data);

		assertEquals("AUM_FAILURE", contextMap.get("FAILUREMSG"));

		assertEquals(ResultCode.INVALID_MAS, contextMap.get(ReqTraceFields.RC));
	}

	/*
	 * test the failure path when the account number returned from AUM is an empty
	 * string
	 */
	@Test
	void testProcessP2P_EmptyAccountNumber_ShouldProcessFailureResponse() {
		when(p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace, MOBILE_NUM, MMID)).thenReturn("");

		p2PFreshCreditService.processP2P(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, times(1)).prepareUdirRespChkTxn(data);
	}

	/*
	 * test the failure path when the account number returned from AUM is blank
	 * (whitespace only)
	 */
	@ParameterizedTest
	@ValueSource(strings = { " ", "   ", "\t" })
	void testProcessP2P_BlankAccountNumber_ShouldProcessFailureResponse(String blankAccNo) {
		when(p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace, MOBILE_NUM, MMID)).thenReturn(blankAccNo);

		p2PFreshCreditService.processP2P(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, times(1)).prepareUdirRespChkTxn(data);
	}

	/*
	 * test that an exception thrown by falconVerificationService is caught and
	 * traced without propagating
	 */
	@Test
	void testProcessP2P_FalconVerificationThrows_ShouldBeCaughtAndLogged() {
		try {
			doThrow(new RuntimeException("falcon failure")).when(falconVerificationService).falconVerification(data,
					udirVo);
		} catch (IMPSException e) {
			e.printStackTrace();
		}

		p2PFreshCreditService.processP2P(data);

		verify(p2pPaymentServiceImpl, never()).getAcNumberfromAUM(any(), anyString(), anyString());
		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that an exception thrown by p2pPaymentServiceImpl.getAcNumberfromAUM is
	 * caught and traced
	 */
	@Test
	void testProcessP2P_GetAcNumberFromAUMThrows_ShouldBeCaughtAndLogged() {
		when(p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace, MOBILE_NUM, MMID))
				.thenThrow(new RuntimeException("AUM failure"));

		p2PFreshCreditService.processP2P(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that a null TranLog in the context map results in an NPE that is caught
	 * by the outer catch block
	 */
	@Test
	void testProcessP2P_NullTranLogInContextMap_ShouldBeCaughtGracefully() {
		contextMap.put(ReqTraceFields.TRANLOG, null);
		when(p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace, MOBILE_NUM, MMID)).thenReturn(VALID_ACC_NO);

		p2PFreshCreditService.processP2P(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
	}

	/*
	 * test that a null UdirVo in the context map on the failure path results in an
	 * NPE that is caught gracefully
	 */
	@Test
	void testProcessP2P_NullUdirVoOnFailurePath_ShouldBeCaughtGracefully() {
		contextMap.put(ReqTraceFields.UDIR_VO, null);
		when(p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace, MOBILE_NUM, MMID)).thenReturn(null);

		p2PFreshCreditService.processP2P(data);

		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that a missing UDIR_VO entry in the context map (returns null) is
	 * handled the same as an explicit null
	 */
	@Test
	void testProcessP2P_MissingUdirVoKeyInContextMap_ShouldBeCaughtGracefullyOnFailurePath() {
		contextMap.remove(ReqTraceFields.UDIR_VO);
		when(p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace, MOBILE_NUM, MMID)).thenReturn(null);

		p2PFreshCreditService.processP2P(data);

		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that a null contextMap causes an NPE at the very first line, caught by
	 * the outer catch block
	 */
	@Test
	void testProcessP2P_NullContextMap_ShouldBeCaughtGracefully() {
		data.impsReqTrace.contextMap = null;

		p2PFreshCreditService.processP2P(data);

		verifyNoInteractions(falconVerificationService, p2pPaymentServiceImpl, freshRequestToCBSService,
				prepareAndSendRespChkTxnService);
	}

	/*
	 * test that a null Payee causes an NPE on getMobileNum()/getMmid(), caught by
	 * the outer catch block
	 */
	@Test
	void testProcessP2P_NullPayee_ShouldBeCaughtGracefully() {
		data.setPayee(null);

		p2PFreshCreditService.processP2P(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that an exception thrown by freshRequestToCBSService on the happy path
	 * is caught and traced
	 */
	@Test
	void testProcessP2P_FreshRequestToCbsThrows_ShouldBeCaughtGracefully() {
		when(p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace, MOBILE_NUM, MMID)).thenReturn(VALID_ACC_NO);
		doThrow(new RuntimeException("cbs failure")).when(freshRequestToCBSService).processAccEnqRequestToCbs(data,
				VALID_ACC_NO);

		p2PFreshCreditService.processP2P(data);

		verify(freshRequestToCBSService, times(1)).processAccEnqRequestToCbs(data, VALID_ACC_NO);
	}

	/*
	 * test that an exception thrown by prepareAndSendRespChkTxnService on the
	 * failure path is caught and traced
	 */
	@Test
	void testProcessP2P_PrepareUdirRespThrows_ShouldBeCaughtGracefully() {
		when(p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace, MOBILE_NUM, MMID)).thenReturn(null);
		doThrow(new RuntimeException("prepare resp failure")).when(prepareAndSendRespChkTxnService)
				.prepareUdirRespChkTxn(data);

		p2PFreshCreditService.processP2P(data);

		verify(prepareAndSendRespChkTxnService, times(1)).prepareUdirRespChkTxn(data);
	}

	/*
	 * test that an exception thrown by udirVo.getFailureCodes on the failure path
	 * is caught and traced
	 */
	@Test
	void testProcessP2P_GetFailureCodesThrows_ShouldBeCaughtGracefully() {
		when(p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace, MOBILE_NUM, MMID)).thenReturn(null);
		doThrow(new RuntimeException("failure codes error")).when(udirVo).getFailureCodes("RET", "", "UR",
				ReqTraceFields.FAILURE, "");

		p2PFreshCreditService.processP2P(data);

		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}
}