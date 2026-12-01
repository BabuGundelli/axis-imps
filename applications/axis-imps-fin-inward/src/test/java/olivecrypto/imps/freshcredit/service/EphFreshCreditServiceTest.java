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
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.eph.service.RelianceEphVerificaitonService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.service.SendResponseService;
import olivecrypto.imps.reqpay.service.ValidateMerchantDetailsService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class EphFreshCreditServiceTest {

	@Mock
	private RelianceEphVerificaitonService relianceEphVerificaitonService;

	@Mock
	private PropertyService propertyService;

	@Mock
	private ValidateMerchantDetailsService validateMerchantDetailsService;

	@Mock
	private FreshRequestToCBSService freshRequestToCBSService;

	@Mock
	private PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

	@Mock
	private SendResponseService sendResponseService;

	@Mock
	private UdirVo udirVo;

	@InjectMocks
	private EphFreshCreditService service;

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
		trace.apiName = "EPH";
		trace.txnId = "TXN123";
		trace.contextMap = new HashMap<>();
		trace.contextMap.put(ReqTraceFields.UDIR_VO, udirVo);
		trace.contextMap.put(ReqTraceFields.BENEACCOUNT, "BENE12345");

		data.impsReqTrace = trace;
	}

	/*
	 * test successful eph verification and credit request processing
	 */
	@Test
	void testProcessEph_Success() throws Exception {

		when(relianceEphVerificaitonService.processRelianceEphVerification(any())).thenReturn(ResultCode.TXN_SUCESS);

		assertDoesNotThrow(() -> service.processEph(data));

		assertEquals(ReqTraceFields.EPH, data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE));

		verify(validateMerchantDetailsService).validateP2AMerchantDetails(data.impsReqTrace);

		verify(freshRequestToCBSService).processCreditRequestToCbs(data, "BENE12345", udirVo);

		verify(sendResponseService, never()).sendResponseToNPCI(any(), any(), any(), any());
	}

	/*
	 * test eph verification failure response
	 */
	@Test
	void testProcessEph_VerificationFailed() throws Exception {

		when(relianceEphVerificaitonService.processRelianceEphVerification(any())).thenReturn("FAILED");

		assertDoesNotThrow(() -> service.processEph(data));

		verify(sendResponseService).sendResponseToNPCI(data, "EPH Verification Failed", ResultCode.INVALID_MAS, udirVo);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test null eph response
	 */
	@Test
	void testProcessEph_NullResponse() throws Exception {

		when(relianceEphVerificaitonService.processRelianceEphVerification(any())).thenReturn(null);

		assertDoesNotThrow(() -> service.processEph(data));

		verify(sendResponseService).sendResponseToNPCI(data, "EPH Verification Failed", ResultCode.INVALID_MAS, udirVo);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test exception during merchant validation
	 */
	@Test
	void testProcessEph_MerchantValidationException() {

		try {
			doThrow(new RuntimeException("Merchant Validation Error")).when(validateMerchantDetailsService)
					.validateP2AMerchantDetails(any());
		} catch (IMPSException e) {
			e.printStackTrace();
		}

		assertDoesNotThrow(() -> service.processEph(data));

		verify(sendResponseService).sendResponseToNPCI(data, "Merchant Validation Error", ResultCode.INVALID_MAS,
				udirVo);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test exception during eph verification
	 */
	@Test
	void testProcessEph_VerificationException() throws Exception {

		doThrow(new RuntimeException("EPH Service Error")).when(relianceEphVerificaitonService)
				.processRelianceEphVerification(any());

		assertDoesNotThrow(() -> service.processEph(data));

		verify(sendResponseService).sendResponseToNPCI(data, "EPH Service Error", ResultCode.INVALID_MAS, udirVo);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test exception during cbs processing
	 */
	@Test
	void testProcessEph_CbsException() throws Exception {

		when(relianceEphVerificaitonService.processRelianceEphVerification(any())).thenReturn(ResultCode.TXN_SUCESS);

		doThrow(new RuntimeException("CBS Error")).when(freshRequestToCBSService).processCreditRequestToCbs(any(),
				any(), any());

		assertDoesNotThrow(() -> service.processEph(data));

		verify(sendResponseService).sendResponseToNPCI(data, "CBS Error", ResultCode.INVALID_MAS, udirVo);
	}

	/*
	 * test null beneficiary account
	 */
	@Test
	void testProcessEph_NullBeneficiaryAccount() throws Exception {

		data.impsReqTrace.contextMap.remove(ReqTraceFields.BENEACCOUNT);

		when(relianceEphVerificaitonService.processRelianceEphVerification(any())).thenReturn(ResultCode.TXN_SUCESS);

		service.processEph(data);

		verify(freshRequestToCBSService).processCreditRequestToCbs(data, null, udirVo);
	}

	/*
	 * test null udir vo
	 */
	@Test
	void testProcessEph_NullUdirVo() throws Exception {

		data.impsReqTrace.contextMap.remove(ReqTraceFields.UDIR_VO);

		when(relianceEphVerificaitonService.processRelianceEphVerification(any())).thenReturn(ResultCode.TXN_SUCESS);

		service.processEph(data);

		verify(freshRequestToCBSService).processCreditRequestToCbs(data, "BENE12345", null);
	}
}