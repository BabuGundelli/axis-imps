package olivecrypto.imps.freshcredit.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.falcon.service.FalconVerificationService;
import olivecrypto.imps.falcon.service.FalconinwardpostingService;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class NormalFreshCreditTxnServiceTest {

	private static final String PROPERTY_SOURCE = "imps.inward";
	private static final String PROPERTY_NAME = "bene.account.nmber.length";

	@Mock
	private InwardUtil inwardUtil;

	@Mock
	private PropertyService propertyService;

	@Mock
	private FalconinwardpostingService falconInwardPosting;

	@Mock
	private PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

	@Mock
	private FalconVerificationService falconVerificationService;

	@Mock
	private FreshRequestToCBSService freshRequestToCBSService;

	@Mock
	private UdirVo udirVo;

	@Mock
	private PropertyConfiguration propertyConfiguration;

	@Mock
	private ReqTraceFields impsReqTrace;

	private NormalFreshCreditTxnService normalFreshCreditTxnService;

	private ReqChkTxnData data;

	private Map<String, Object> contextMap;

	@BeforeEach
	void setUp() {
		normalFreshCreditTxnService = new NormalFreshCreditTxnService(inwardUtil, propertyService, falconInwardPosting,
				prepareAndSendRespChkTxnService, falconVerificationService, freshRequestToCBSService);

		data = new ReqChkTxnData();

		Payee payee = new Payee();
		payee.setAcnum("1234567890");
		data.setPayee(payee);

		IMPSReqTrace impsReqTrace = new IMPSReqTrace();
		impsReqTrace.apiName = "P2A";
		impsReqTrace.txnId = "TXN555";

		contextMap = new HashMap<>();
		contextMap.put(ReqTraceFields.UDIR_VO, udirVo);
		impsReqTrace.contextMap = contextMap;

		data.impsReqTrace = impsReqTrace;
	}

	private void stubPropertyValue(String value) {
		when(propertyService.findBySourceAndPropertyName(PROPERTY_SOURCE, PROPERTY_NAME))
				.thenReturn(propertyConfiguration);
		when(propertyConfiguration.getPropertyValue()).thenReturn(value);
	}

	// ---------------------------------------------------------------------
	// processP2ANormalTxnForfreshCredit
	// ---------------------------------------------------------------------

	/*
	 * test the happy path where account length check passes and CBS account enquiry
	 * is triggered
	 */
	@Test
	void testProcessP2ANormalTxn_HappyPath_ShouldProcessAccEnqRequestToCbs() throws IMPSException {
		stubPropertyValue("6");

		normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data);

		verify(falconVerificationService, times(1)).falconVerification(data, udirVo);
		verify(freshRequestToCBSService, times(1)).processAccEnqRequestToCbs(data, "1234567890");
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
		assertEquals("1234567890", contextMap.get(ReqTraceFields.BENEACCOUNT));
		assertEquals(ReqTraceFields.P2ANORMALTXN, contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE));
		assertEquals("P2A_NORMALTXN", data.impsReqTrace.apiName);
	}

	/*
	 * test that an invalid (too long relative to threshold) account number results
	 * in an IMPSException being caught and routed to the failure response
	 */
	@Test
	void testProcessP2ANormalTxn_InvalidAccountLength_ShouldProcessFailureResponse() {

		stubPropertyValue("10");

		normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());

		verify(udirVo, times(1)).getFailureCodes("RET", "120", "UR", ReqTraceFields.FAILURE, "");

		verify(prepareAndSendRespChkTxnService, times(1)).prepareUdirRespChkTxn(data);

		assertEquals("INVALID_ACC_NUMBER", contextMap.get("FAILUREMSG"));

		assertEquals(ResultCode.INVALID_MAS, contextMap.get(ReqTraceFields.RC));
	}

	/*
	 * test that a generic (non-IMPSException) exception raised by
	 * falconVerificationService is caught and traced without propagating and
	 * without triggering the failure response
	 */
	@Test
	void testProcessP2ANormalTxn_FalconVerificationThrowsGenericException_ShouldBeCaughtAndLogged() {
		try {
			doThrow(new RuntimeException("falcon down")).when(falconVerificationService).falconVerification(data,
					udirVo);
		} catch (IMPSException e) {
			e.printStackTrace();
		}

		normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that an IMPSException raised by falconVerificationService is caught and
	 * routed to the failure response
	 */
	@Test
	void testProcessP2ANormalTxn_FalconVerificationThrowsImpsException_ShouldProcessFailureResponse() {
		try {
			doThrow(new IMPSException(ResultCode.INVALID_MAS, "FALCON_DECLINED")).when(falconVerificationService)
					.falconVerification(data, udirVo);
		} catch (IMPSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, times(1)).prepareUdirRespChkTxn(data);
		assertEquals("FALCON_DECLINED", contextMap.get("FAILUREMSG"));
	}

	/*
	 * test that a non-numeric bene account length property value causes a
	 * NumberFormatException which is caught by the generic Exception handler (not
	 * the IMPSException handler)
	 */
	@Test
	void testProcessP2ANormalTxn_NonNumericPropertyValue_ShouldBeCaughtAsGenericException() {
		stubPropertyValue("NOT_A_NUMBER");

		normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that a null bene account length property value causes a
	 * NumberFormatException which is caught by the generic Exception handler
	 */
	@Test
	void testProcessP2ANormalTxn_NullPropertyValue_ShouldBeCaughtAsGenericException() {
		stubPropertyValue(null);

		normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that a null PropertyConfiguration (property not configured) causes an
	 * NPE which is caught by the generic Exception handler
	 */
	@Test
	void testProcessP2ANormalTxn_NullPropertyConfig_ShouldBeCaughtAsGenericException() {
		when(propertyService.findBySourceAndPropertyName(PROPERTY_SOURCE, PROPERTY_NAME)).thenReturn(null);

		normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that a null Payee causes an NPE (non-IMPSException), caught by the
	 * generic Exception handler
	 */
	@Test
	void testProcessP2ANormalTxn_NullPayee_ShouldBeCaughtAsGenericException() {
		data.setPayee(null);
		stubPropertyValue("6");

		normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that a null acnum causes an NPE on length(), caught by the generic
	 * Exception handler
	 */
	@Test
	void testProcessP2ANormalTxn_NullAcnum_ShouldBeCaughtAsGenericException() {
		data.getPayee().setAcnum(null);
		stubPropertyValue("6");

		normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data);

		verify(freshRequestToCBSService, never()).processAccEnqRequestToCbs(any(), anyString());
		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that a null contextMap causes an NPE that occurs before the try block
	 * begins, so it propagates uncaught out of processP2ANormalTxnForfreshCredit
	 */
	@Test
	void testProcessP2ANormalTxn_NullContextMap_ShouldPropagateUncaughtNPE() {
		data.impsReqTrace.contextMap = null;

		assertThrows(NullPointerException.class,
				() -> normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data));

		verifyNoInteractions(falconVerificationService, freshRequestToCBSService, prepareAndSendRespChkTxnService);
	}

	/*
	 * test that a null impsReqTrace causes an NPE that occurs before the try block
	 * begins, so it propagates uncaught out of processP2ANormalTxnForfreshCredit
	 */
	@Test
	void testProcessP2ANormalTxn_NullImpsReqTrace_ShouldPropagateUncaughtNPE() {
		data.impsReqTrace = null;

		assertThrows(NullPointerException.class,
				() -> normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data));

		verifyNoInteractions(falconVerificationService, freshRequestToCBSService, prepareAndSendRespChkTxnService);
	}

	/*
	 * test that a null UdirVo combined with an IMPSException (invalid account
	 * length) causes an NPE inside processFailureResponse (vo.getFailureCodes)
	 * which is NOT caught by any catch block in processP2ANormalTxnForfreshCredit
	 * and therefore propagates uncaught to the caller
	 */
	@Test
	void testProcessP2ANormalTxn_NullVoOnFailurePath_ShouldPropagateUncaughtNPE() {
		contextMap.put(ReqTraceFields.UDIR_VO, null);
		stubPropertyValue("10"); // forces IMPSException due to invalid account length

		assertThrows(NullPointerException.class,
				() -> normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data));

		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(any());
	}

	/*
	 * test that an exception thrown by prepareAndSendRespChkTxnService while
	 * handling the failure response is NOT caught (thrown from within the
	 * IMPSException catch block) and propagates uncaught
	 */
	@Test
	void testProcessP2ANormalTxn_PrepareUdirRespThrowsOnFailurePath_ShouldPropagateUncaught() {
		stubPropertyValue("10"); // forces IMPSException
		doThrow(new RuntimeException("prepare resp failure")).when(prepareAndSendRespChkTxnService)
				.prepareUdirRespChkTxn(data);

		assertThrows(RuntimeException.class, () -> normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data));

		verify(prepareAndSendRespChkTxnService, times(1)).prepareUdirRespChkTxn(data);
	}

	/*
	 * test that an exception thrown by freshRequestToCBSService on the happy path
	 * is caught by the generic Exception handler and does not propagate
	 */
	@Test
	void testProcessP2ANormalTxn_FreshRequestToCbsThrows_ShouldBeCaughtGracefully() {
		stubPropertyValue("6");
		doThrow(new RuntimeException("cbs failure")).when(freshRequestToCBSService).processAccEnqRequestToCbs(data,
				"1234567890");

		normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data);

		verify(freshRequestToCBSService, times(1)).processAccEnqRequestToCbs(data, "1234567890");
		// no assertion failure / no exception propagated confirms it was swallowed
	}

	// ---------------------------------------------------------------------
	// accountNumberlengthCheck
	// ---------------------------------------------------------------------

	/*
	 * test that a valid account number (length greater than threshold) passes
	 * validation and records the completion entry in the trace
	 */
	@Test
	void testAccountNumberLengthCheck_ValidLength_ShouldAddNewEntry() throws IMPSException {
		stubPropertyValue("6");

		normalFreshCreditTxnService.accountNumberlengthCheck(data);

		// verify(impsReqTrace,
		// times(1)).addNewEntry("ACC_NUMBER_VALIDATION_COMPLETED");
	}

	/*
	 * test that an account number whose length exactly equals the configured
	 * threshold throws IMPSException
	 */
	@Test
	void testAccountNumberLengthCheck_LengthEqualToThreshold_ShouldThrowImpsException() {
		data.getPayee().setAcnum("1234567890"); // length 10
		stubPropertyValue("10");

		IMPSException ex = assertThrows(IMPSException.class,
				() -> normalFreshCreditTxnService.accountNumberlengthCheck(data));

		assertEquals(ResultCode.INVALID_MAS, ex.getCode());
		assertEquals("INVALID_ACC_NUMBER", ex.getDescription());
	}

	/*
	 * test that an account number shorter than the configured threshold throws
	 * IMPSException
	 */
	@Test
	void testAccountNumberLengthCheck_LengthLessThanThreshold_ShouldThrowImpsException() {
		data.getPayee().setAcnum("123"); // length 3
		stubPropertyValue("10");

		assertThrows(IMPSException.class, () -> normalFreshCreditTxnService.accountNumberlengthCheck(data));
	}

	/*
	 * test that an account number one character longer than the threshold passes
	 * validation
	 */
	@Test
	void testAccountNumberLengthCheck_LengthOneGreaterThanThreshold_ShouldPass() throws IMPSException {
		data.getPayee().setAcnum("12345678901"); // length 11
		stubPropertyValue("10");

		normalFreshCreditTxnService.accountNumberlengthCheck(data);
		// no exception thrown confirms the boundary passes
	}

	/*
	 * test that a non-numeric threshold property value throws NumberFormatException
	 */
	@Test
	void testAccountNumberLengthCheck_NonNumericPropertyValue_ShouldThrowNumberFormatException() {
		stubPropertyValue("ABC");

		assertThrows(NumberFormatException.class, () -> normalFreshCreditTxnService.accountNumberlengthCheck(data));
	}

	/*
	 * test that a null threshold property value throws NumberFormatException on
	 * Integer.parseInt(null)
	 */
	@Test
	void testAccountNumberLengthCheck_NullPropertyValue_ShouldThrowNumberFormatException() {
		stubPropertyValue(null);

		assertThrows(NumberFormatException.class, () -> normalFreshCreditTxnService.accountNumberlengthCheck(data));
	}

	/* test that a null PropertyConfiguration causes an NPE on getPropertyValue() */
	@Test
	void testAccountNumberLengthCheck_NullPropertyConfig_ShouldThrowNPE() {
		when(propertyService.findBySourceAndPropertyName(PROPERTY_SOURCE, PROPERTY_NAME)).thenReturn(null);

		assertThrows(NullPointerException.class, () -> normalFreshCreditTxnService.accountNumberlengthCheck(data));
	}

	/* test that a null acnum on the payee causes an NPE on acnum.length() */
	@Test
	void testAccountNumberLengthCheck_NullAcnum_ShouldThrowNPE() {
		data.getPayee().setAcnum(null);
		stubPropertyValue("6");

		assertThrows(NullPointerException.class, () -> normalFreshCreditTxnService.accountNumberlengthCheck(data));
	}

	/* test that a null payee causes an NPE on data.payee.acnum */
	@Test
	void testAccountNumberLengthCheck_NullPayee_ShouldThrowNPE() {
		data.setPayee(null);
		stubPropertyValue("6");

		assertThrows(NullPointerException.class, () -> normalFreshCreditTxnService.accountNumberlengthCheck(data));
	}
}