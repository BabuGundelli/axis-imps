
package olivecrypto.imps.reqpay.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.aum.AumService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.falcon.service.FalconinwardpostingService;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class NormalTxnServiceTest {

	@Mock
	private ProcessRequestToCbs processRequestToCbs;

	@Mock
	private PrepareAndSendRespPayService prepareAndSendRespPayService;

	@Mock
	private InwardUtil inwardUtil;

	@Mock
	private PropertyService propertyService;

	@Mock
	private AumService aumService;

	@Mock
	private FalconinwardpostingService falconInwardPosting;

	private NormalTxnService normalTxnService;

	@BeforeEach
	void setUp() {
		normalTxnService = new NormalTxnService(processRequestToCbs, prepareAndSendRespPayService, inwardUtil,
				propertyService, aumService, falconInwardPosting);
	}

	private ReqPayData createReqPayData(String accountNumber) {
		ReqPayData data = new ReqPayData();

		Payee payee = new Payee();
		payee.setAcnum(accountNumber);
		data.setPayee(payee);

		IMPSReqTrace trace = new IMPSReqTrace();
		trace.apiName = "ReqPay";
		trace.contextMap = new HashMap<>();

		data.impsReqTrace = trace;

		return data;
	}

	private void mockProperty(String source, String propertyName, String value) {
		PropertyConfiguration configuration = mock(PropertyConfiguration.class);

		when(propertyService.findBySourceAndPropertyName(source, propertyName)).thenReturn(configuration);

		when(configuration.getPropertyValue()).thenReturn(value);
	}

	@Test
	void processP2ANormalTxn_FalconDisabled_ShouldProcessAccountEnquiry() {
		ReqPayData data = createReqPayData("1234567890");

		mockProperty("imps.inward.falcon", "falcon.disable", "true");
		mockProperty("imps.inward", "bene.account.nmber.length", "5");

		assertDoesNotThrow(() -> normalTxnService.processP2ANormalTxn(data));

		assertEquals("ReqPay_NORMALTXN", data.impsReqTrace.apiName);
		assertEquals("1234567890", data.impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT));
		assertEquals(ReqTraceFields.P2ANORMALTXN, data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE));

		verify(falconInwardPosting, never()).processInwardFalconposting(any());

		verify(processRequestToCbs).processAccEnqRequestToCbs(data, "1234567890");
	}

	@Test
	void processP2ANormalTxn_FalconSuccess_ShouldProcessAccountEnquiry() {
		ReqPayData data = createReqPayData("1234567890");

		mockProperty("imps.inward.falcon", "falcon.disable", "false");
		mockProperty("imps.inward", "bene.account.nmber.length", "5");

		when(falconInwardPosting.processInwardFalconposting(data.impsReqTrace)).thenReturn("00");

		assertDoesNotThrow(() -> normalTxnService.processP2ANormalTxn(data));

		verify(falconInwardPosting).processInwardFalconposting(data.impsReqTrace);

		verify(processRequestToCbs).processAccEnqRequestToCbs(data, "1234567890");

		verify(prepareAndSendRespPayService, never()).prepareRespPay(any());
	}

	@Test
	void processP2ANormalTxn_FalconFailure_ShouldPrepareFailureResponse() {
		ReqPayData data = createReqPayData("1234567890");

		mockProperty("imps.inward.falcon", "falcon.disable", "false");

		when(falconInwardPosting.processInwardFalconposting(data.impsReqTrace)).thenReturn("FR");

		assertDoesNotThrow(() -> normalTxnService.processP2ANormalTxn(data));

		assertEquals("FALCON_FAILURE", data.impsReqTrace.contextMap.get("FAILUREMSG"));
		assertEquals("ZI", data.impsReqTrace.contextMap.get(ReqTraceFields.RC));

		verify(prepareAndSendRespPayService).prepareRespPay(data);

		verify(processRequestToCbs, never()).processAccEnqRequestToCbs(any(), anyString());
	}

	@Test
	void accountNumberlengthCheck_ValidLength_ShouldNotThrow() throws Exception {
		ReqPayData data = createReqPayData("1234567890");

		mockProperty("imps.inward", "bene.account.nmber.length", "5");

		assertDoesNotThrow(() -> normalTxnService.accountNumberlengthCheck(data));

		verify(propertyService).findBySourceAndPropertyName("imps.inward", "bene.account.nmber.length");
	}

	@Test
	void accountNumberlengthCheck_EqualLength_ShouldThrowException() {
		ReqPayData data = createReqPayData("12345");

		mockProperty("imps.inward", "bene.account.nmber.length", "5");

		assertThrows(IMPSException.class, () -> normalTxnService.accountNumberlengthCheck(data));
	}

	@Test
	void accountNumberlengthCheck_ShortLength_ShouldThrowException() {
		ReqPayData data = createReqPayData("123");

		mockProperty("imps.inward", "bene.account.nmber.length", "5");

		assertThrows(IMPSException.class, () -> normalTxnService.accountNumberlengthCheck(data));
	}

	@Test
	void processP2ANormalTxn_InvalidAccountLength_ShouldPrepareFailureResponse() {
		ReqPayData data = createReqPayData("12345");

		mockProperty("imps.inward.falcon", "falcon.disable", "true");
		mockProperty("imps.inward", "bene.account.nmber.length", "5");

		assertDoesNotThrow(() -> normalTxnService.processP2ANormalTxn(data));

		assertEquals("INVALID_ACC_NUMBER", data.impsReqTrace.contextMap.get("FAILUREMSG"));

		verify(prepareAndSendRespPayService).prepareRespPay(data);

		verify(processRequestToCbs, never()).processAccEnqRequestToCbs(any(), anyString());
	}

	@Test
	void processP2ANormalTxn_PropertyServiceException_ShouldHandleException() {
		ReqPayData data = createReqPayData("1234567890");

		when(propertyService.findBySourceAndPropertyName("imps.inward.falcon", "falcon.disable"))
				.thenThrow(new RuntimeException("Property service error"));

		assertDoesNotThrow(() -> normalTxnService.processP2ANormalTxn(data));

		assertEquals("ReqPay_NORMALTXN", data.impsReqTrace.apiName);

		verifyNoInteractions(processRequestToCbs);
		verifyNoInteractions(prepareAndSendRespPayService);
	}

	@Test
	void processP2ANormalTxn_FalconException_ShouldHandleException() {
		ReqPayData data = createReqPayData("1234567890");

		mockProperty("imps.inward.falcon", "falcon.disable", "false");

		when(falconInwardPosting.processInwardFalconposting(data.impsReqTrace))
				.thenThrow(new RuntimeException("Falcon service error"));

		assertDoesNotThrow(() -> normalTxnService.processP2ANormalTxn(data));

		verifyNoInteractions(processRequestToCbs);
		verifyNoInteractions(prepareAndSendRespPayService);
	}

	@Test
	void processP2ANormalTxn_InvalidTimeoutProperty_ShouldHandleException() {
		ReqPayData data = createReqPayData("1234567890");

		mockProperty("imps.inward.falcon", "falcon.disable", "true");
		mockProperty("imps.inward", "bene.account.nmber.length", "INVALID");

		assertDoesNotThrow(() -> normalTxnService.processP2ANormalTxn(data));

		verifyNoInteractions(processRequestToCbs);
		verifyNoInteractions(prepareAndSendRespPayService);
	}
}
