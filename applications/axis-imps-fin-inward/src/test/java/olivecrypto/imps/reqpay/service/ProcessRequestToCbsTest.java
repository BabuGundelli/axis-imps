
package olivecrypto.imps.reqpay.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.nullable;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class ProcessRequestToCbsTest {

	private static final String CBS_MUX = "cbs-host-mux";
	private static final String BENEFICIARY_ACCOUNT = "9876543210";
	private static final String REMITTOR_ACCOUNT = "1234567890";

	@InjectMocks
	private ProcessRequestToCbs service;

	@Mock
	private AxisHandler axisHandler;

	@Mock
	private ValidateSchemeCodesService validateSchemeCodesService;

	@Mock
	private ValidateFirSchemeCodesService validateFirSchemeCodes;

	@Mock
	private PrepareAndSendRespPayService prepareAndSendRespPayService;

	@Mock
	private PropertyService propertyService;

	@Mock
	private SMSSenderService senderService;

	@Mock
	private PaymentPostingService paymentPostingService;

	@Mock
	private CbsResponseCodeMapService cbsResponseCodeMapService;

	@Mock
	private AccTypeValidationService accTypeValidationService;

	@Mock
	private TranLogService tranLogService;

	@Mock
	private InwardFinKillService finKillService;

	@Mock
	private MUX mux;

	@Mock
	private ISOMsg isoRequest;

	@Mock
	private ISOMsg isoResponse;

	private ReqPayData data;

	@BeforeEach
	void setUp() {
		mockProperty("imps", "p2a.cbs.timeout", "5000");
		mockProperty("imps", "p2a.cbs.pool.mux", CBS_MUX);
		mockProperty("nre.nro", "schemcode", "12345,67890");

		data = new ReqPayData();
		data.impsReqTrace = new IMPSReqTrace("PAY", "TXN12345");

		Txn txn = new Txn();
		txn.setId("TXN12345");
		txn.custRef = "1234567890123456";
		data.txn = txn;

		Payer payer = new Payer();
		payer.setAcAddrType("ACCOUNT");
		payer.setAcnum("1111111111");
		data.setPayer(payer);

		Payee payee = new Payee();
		payee.setAcAddrType("ACCOUNT");
		payee.setAcnum(BENEFICIARY_ACCOUNT);
		payee.setActype("SAVINGS");
		data.payee = payee;

		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, new TranLog());
		data.impsReqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, BENEFICIARY_ACCOUNT);
		data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2ANORMALTXN);

		service.init();
	}

	private void mockProperty(String source, String propertyName, String value) {
		PropertyConfiguration property = mock(PropertyConfiguration.class);
		when(property.getPropertyValue()).thenReturn(value);
		when(propertyService.findBySourceAndPropertyName(source, propertyName)).thenReturn(property);
	}

	private void mockMuxRequest() throws ISOException {
		doNothing().when(mux).request(any(ISOMsg.class), anyLong(), any(ISOResponseListener.class), any());
	}

	private void mockMuxResponse(ISOMsg response) throws ISOException {

		doAnswer(invocation -> {
			ISOResponseListener listener = invocation.getArgument(2);
			listener.responseReceived(response, null);
			return null;
		}).when(mux).request(any(ISOMsg.class), anyLong(), any(ISOResponseListener.class), any());
	}

	private void mockMuxExpiry() throws ISOException {
		doAnswer(invocation -> {
			ISOResponseListener listener = invocation.getArgument(2);
			listener.expired(null);
			return null;
		}).when(mux).request(any(ISOMsg.class), anyLong(), any(ISOResponseListener.class), any());
	}

	private void mockRemittorAccount() {
		mockProperty("ACCOUNTS", "npcidebitp2aaccount", REMITTOR_ACCOUNT);
	}

	@Test
	void processAccEnqRequestToCbs_nullRequest_shouldFailTransaction() throws Exception {

		when(axisHandler.getAccEnqReq(anyString(), anyString(), any(IMPSReqTrace.class))).thenReturn(null);

		service.processAccEnqRequestToCbs(data, BENEFICIARY_ACCOUNT);

		verify(prepareAndSendRespPayService).prepareRespPay(data);
		assertEquals(ResultCode.SYSTEM_MALFUNCTION, data.impsReqTrace.contextMap.get(ReqTraceFields.RC));
	}

	@Test
	void processAccEnqRequestToCbs_requestShouldBeSent() throws Exception {
		when(axisHandler.getAccEnqReq(anyString(), anyString(), any(IMPSReqTrace.class))).thenReturn(isoRequest);

		try (MockedStatic<QMUX> mockedMux = mockStatic(QMUX.class)) {
			mockedMux.when(() -> QMUX.getMUX(CBS_MUX)).thenReturn(mux);
			mockMuxRequest();

			service.processAccEnqRequestToCbs(data, BENEFICIARY_ACCOUNT);

			verify(axisHandler).getAccEnqReq(BENEFICIARY_ACCOUNT, data.getTxn().custRef, data.impsReqTrace);
			verify(mux).request(eq(isoRequest), anyLong(), any(ISOResponseListener.class), eq(isoRequest));
		}
	}

	@Test
	void processAccEnqRequestToCbs_successResponse_shouldContinueCreditRequest() throws Exception {

		when(axisHandler.getAccEnqReq(anyString(), anyString(), any(IMPSReqTrace.class))).thenReturn(isoRequest);

		when(isoResponse.getString(39)).thenReturn("000");
		when(isoResponse.getString(125)).thenReturn(buildCbsResponseField());

		mockProperty("account.type.validations.enable", "inward", "false");
		mockRemittorAccount();
		mockProperty("inward.fin", "fin.kill.enable", "false");

		when(axisHandler.p2aInWard(anyString(), anyString(), any(IMPSReqTrace.class), anyString(), any(),
				nullable(String.class), nullable(String.class), anyString(), anyString())).thenReturn(isoRequest);

		assertEquals(ReqTraceFields.P2ANORMALTXN, data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE));

		try (MockedStatic<QMUX> mockedMux = mockStatic(QMUX.class)) {
			mockedMux.when(() -> QMUX.getMUX(CBS_MUX)).thenReturn(mux);

			mockMuxResponse(isoResponse);

			service.processAccEnqRequestToCbs(data, BENEFICIARY_ACCOUNT);

			verify(axisHandler).p2aInWard(anyString(), anyString(), any(IMPSReqTrace.class), anyString(), any(),
					nullable(String.class), nullable(String.class), anyString(), anyString());
		}
	}

	@Test
	void processAccEnqRequestToCbs_expiredCallback_shouldFailTransaction() throws Exception {

		when(axisHandler.getAccEnqReq(anyString(), anyString(), any(IMPSReqTrace.class))).thenReturn(isoRequest);

		try (MockedStatic<QMUX> mockedMux = mockStatic(QMUX.class)) {
			mockedMux.when(() -> QMUX.getMUX(CBS_MUX)).thenReturn(mux);
			mockMuxExpiry();

			service.processAccEnqRequestToCbs(data, BENEFICIARY_ACCOUNT);

			verify(prepareAndSendRespPayService).prepareRespPay(data);
			assertEquals(ResultCode.INVALID_MAS, data.impsReqTrace.contextMap.get(ReqTraceFields.RC));
		}
	}

	@Test
	void processAccEnqRequestToCbs_isoException_shouldFailTransaction() throws Exception {

		when(axisHandler.getAccEnqReq(anyString(), anyString(), any(IMPSReqTrace.class))).thenReturn(isoRequest);

		try (MockedStatic<QMUX> mockedMux = mockStatic(QMUX.class)) {
			mockedMux.when(() -> QMUX.getMUX(CBS_MUX)).thenReturn(mux);

			doThrow(new ISOException("ISO failure")).when(mux).request(eq(isoRequest), anyLong(),
					any(ISOResponseListener.class), eq(isoRequest));

			service.processAccEnqRequestToCbs(data, BENEFICIARY_ACCOUNT);

			verify(prepareAndSendRespPayService).prepareRespPay(data);

			assertEquals(ResultCode.INVALID_MAS, data.impsReqTrace.contextMap.get(ReqTraceFields.RC));
		}
	}

	@Test
	void processCreditRequestToCbs_accountAddress_shouldSendP2ARequest() throws Exception {

		mockRemittorAccount();
		mockProperty("inward.fin", "fin.kill.enable", "false");

		when(axisHandler.p2aInWard(anyString(), anyString(), any(IMPSReqTrace.class), anyString(), any(),
				nullable(String.class), nullable(String.class), anyString(), anyString())).thenReturn(isoRequest);

		try (MockedStatic<QMUX> mockedMux = mockStatic(QMUX.class)) {
			mockedMux.when(() -> QMUX.getMUX(CBS_MUX)).thenReturn(mux);

			mockMuxRequest();

			service.processCreditRequestToCbs(data, BENEFICIARY_ACCOUNT);

			verify(axisHandler).p2aInWard(anyString(), anyString(), any(IMPSReqTrace.class), anyString(), any(),
					nullable(String.class), nullable(String.class), anyString(), anyString());

			verify(mux).request(eq(isoRequest), anyLong(), any(ISOResponseListener.class), eq(isoRequest));
		}
	}

	@Test
	void processCreditRequestToCbs_mobileAddress_shouldSendP2PRequest() throws Exception {

		data.payee.setAcAddrType("MOBILE");

		mockRemittorAccount();
		mockProperty("imps", "p2p.cbs.pool.mux", "p2p-cbs-mux");
		mockProperty("inward.fin", "fin.kill.enable", "false");

		when(axisHandler.p2pInWard(anyString(), anyString(), any(IMPSReqTrace.class), anyString(), any(),
				nullable(String.class), nullable(String.class), anyString(), anyString())).thenReturn(isoRequest);

		try (MockedStatic<QMUX> mockedMux = mockStatic(QMUX.class)) {

			mockedMux.when(() -> QMUX.getMUX("p2p-cbs-mux")).thenReturn(mux);

			mockMuxRequest();

			service.processCreditRequestToCbs(data, BENEFICIARY_ACCOUNT);

			verify(axisHandler).p2pInWard(anyString(), anyString(), any(IMPSReqTrace.class), anyString(), any(),
					nullable(String.class), nullable(String.class), anyString(), eq("MOBILE"));

			verify(mux).request(eq(isoRequest), anyLong(), any(ISOResponseListener.class), eq(isoRequest));
		}
	}

	@Test
	void processCreditRequestToCbs_finKillEnabled_shouldReturnEarly() throws Exception {

		mockRemittorAccount();
		mockProperty("inward.fin", "fin.kill.enable", "true");
		when(finKillService.checkFinKill(data.impsReqTrace)).thenReturn(true);

		service.processCreditRequestToCbs(data, BENEFICIARY_ACCOUNT);

		verify(finKillService).checkFinKill(data.impsReqTrace);
		verify(prepareAndSendRespPayService).prepareRespPay(data);
		verifyNoInteractions(mux);
	}

	@Test
	void processCreditRequestToCbs_expiredCallback_shouldSetFailure() throws Exception {

		mockRemittorAccount();
		mockProperty("inward.fin", "fin.kill.enable", "false");

		when(axisHandler.p2aInWard(anyString(), anyString(), any(IMPSReqTrace.class), anyString(), any(),
				nullable(String.class), nullable(String.class), anyString(), anyString())).thenReturn(isoRequest);

		try (MockedStatic<QMUX> mockedMux = mockStatic(QMUX.class)) {

			mockedMux.when(() -> QMUX.getMUX(CBS_MUX)).thenReturn(mux);

			mockMuxExpiry();

			service.processCreditRequestToCbs(data, BENEFICIARY_ACCOUNT);

			verify(axisHandler).p2aInWard(anyString(), anyString(), any(IMPSReqTrace.class), anyString(), any(),
					nullable(String.class), nullable(String.class), anyString(), eq("ACCOUNT"));

			verify(prepareAndSendRespPayService).prepareRespPay(data);

			assertEquals(ResultCode.ISSUER_INOPERATIVE, data.impsReqTrace.contextMap.get(ReqTraceFields.RC));
		}
	}

	@Test
	void processCreditRequestToCbs_isoException_shouldLogTrace() throws Exception {

		mockRemittorAccount();
		mockProperty("inward.fin", "fin.kill.enable", "false");

		when(axisHandler.p2aInWard(anyString(), anyString(), any(IMPSReqTrace.class), anyString(), any(),
				nullable(String.class), nullable(String.class), anyString(), anyString())).thenReturn(isoRequest);

		try (MockedStatic<QMUX> mockedMux = mockStatic(QMUX.class)) {
			mockedMux.when(() -> QMUX.getMUX(CBS_MUX)).thenReturn(mux);

			doThrow(new ISOException("ISO failure")).when(mux).request(eq(isoRequest), anyLong(),
					any(ISOResponseListener.class), eq(isoRequest));

			service.processCreditRequestToCbs(data, BENEFICIARY_ACCOUNT);

			verify(axisHandler).p2aInWard(anyString(), anyString(), any(IMPSReqTrace.class), anyString(), any(),
					nullable(String.class), nullable(String.class), anyString(), anyString());

			verify(mux).request(eq(isoRequest), anyLong(), any(ISOResponseListener.class), eq(isoRequest));
		}
	}

	@Test
	void updateTranlogVo_shouldUpdateTransactionLog() {
		TranLog tranLog = new TranLog();
		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		data.impsReqTrace.contextMap.put(ReqTraceFields.BENEFICIARYACCTYPE, "CURRENT");

		service.updateTranlogVo(data, REMITTOR_ACCOUNT, CBS_MUX);

		assertEquals(BENEFICIARY_ACCOUNT, tranLog.getCreditaccountnumber());
		assertEquals(REMITTOR_ACCOUNT, tranLog.getDebitaccountnumber());
		assertEquals("CURRENT", tranLog.getBeneficiaryacctype());
		assertEquals(CBS_MUX, tranLog.getCbsMuxName());
	}

	@Test
	void updateTranlogVo_missingTranlog_shouldNotThrowException() {
		data.impsReqTrace.contextMap.remove(ReqTraceFields.TRANLOG);

		service.updateTranlogVo(data, REMITTOR_ACCOUNT, CBS_MUX);
	}

	@Test
	void processCbsCreditResponse_success_shouldPrepareResponseAndSendSms() {
		CBSResponseCode responseCode = new CBSResponseCode();
		responseCode.setImpsrc(ResultCode.TXN_SUCESS);
		responseCode.setDescription("Success");

		when(isoResponse.getString(39)).thenReturn("000");
		when(cbsResponseCodeMapService.findByCbsRc("000")).thenReturn(responseCode);
		mockProperty("inward.fir", "fir.chub.enabled", "false");

		service.processCbsCreditResponse(isoResponse, data);

		verify(prepareAndSendRespPayService).prepareRespPay(data);
		verify(senderService).sendSms(data.impsReqTrace);
	}

	@Test
	void processCbsCreditResponse_deemed_shouldSaveTranlogAndReturn() {
		CBSResponseCode responseCode = new CBSResponseCode();
		responseCode.setImpsrc(ResultCode.ISSUER_INOPERATIVE);

		when(isoResponse.getString(39)).thenReturn("A91");
		when(cbsResponseCodeMapService.findByCbsRc("A91")).thenReturn(responseCode);

		service.processCbsCreditResponse(isoResponse, data);

		verify(tranLogService).save(any(TranLog.class));
		verifyNoInteractions(senderService);
		verify(prepareAndSendRespPayService, never()).prepareRespPay(data);
	}

	@Test
	void processCbsCreditResponse_failure_shouldPrepareFailureResponse() {
		CBSResponseCode responseCode = new CBSResponseCode();
		responseCode.setImpsrc("05");

		when(isoResponse.getString(39)).thenReturn("05");
		when(cbsResponseCodeMapService.findByCbsRc("05")).thenReturn(responseCode);

		service.processCbsCreditResponse(isoResponse, data);

		verify(prepareAndSendRespPayService).prepareRespPay(data);
		verifyNoInteractions(senderService);
	}

	@Test
	void getNpciRc_mappingFound_shouldReturnMappedCode() {
		CBSResponseCode responseCode = new CBSResponseCode();
		responseCode.setImpsrc("00");
		responseCode.setDescription("Success");

		when(cbsResponseCodeMapService.findByCbsRc("000")).thenReturn(responseCode);

		assertEquals("00", service.getNpciRc("000", data));
		assertEquals("Success", data.impsReqTrace.contextMap.get("FAILUREMSG"));
	}

	@Test
	void getNpciRc_mappingNotFound_shouldReturnIssuerInoperative() {
		when(cbsResponseCodeMapService.findByCbsRc("999")).thenReturn(null);

		assertEquals(ResultCode.ISSUER_INOPERATIVE, service.getNpciRc("999", data));
	}

	@Test
	void getNpciRc_mappingWithoutImpsCode_shouldReturnIssuerInoperative() {
		CBSResponseCode responseCode = new CBSResponseCode();
		responseCode.setDescription("CBS failure");

		when(cbsResponseCodeMapService.findByCbsRc("999")).thenReturn(responseCode);

		assertEquals(ResultCode.ISSUER_INOPERATIVE, service.getNpciRc("999", data));
	}

	@Test
	void getNpciRc_serviceException_shouldReturnIssuerInoperative() {
		when(cbsResponseCodeMapService.findByCbsRc("888")).thenThrow(new RuntimeException("Database failure"));

		assertEquals(ResultCode.ISSUER_INOPERATIVE, service.getNpciRc("888", data));
	}

	@Test
	void handlefailedAccEnqResponse_p2aAndRc114_shouldMapTo52() {
		data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2ANORMALTXN);

		service.handlefailedAccEnqResponse(data, "114");

		assertEquals("52", data.impsReqTrace.contextMap.get(ReqTraceFields.RC));
		verify(prepareAndSendRespPayService).prepareRespPay(data);
	}

	@Test
	void handlefailedAccEnqResponse_otherRc_shouldMapToInvalidMas() {
		data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2PTXN);

		service.handlefailedAccEnqResponse(data, "05");

		assertEquals(ResultCode.INVALID_MAS, data.impsReqTrace.contextMap.get(ReqTraceFields.RC));
		verify(prepareAndSendRespPayService).prepareRespPay(data);
	}

	private String buildCbsResponseField() {

		char[] response = new char[125];
		Arrays.fill(response, ' ');

		System.arraycopy("SAV001".toCharArray(), 0, response, 0, 6);
		System.arraycopy("12345".toCharArray(), 0, response, 6, 5);
		System.arraycopy("BENEFICIARY NAME".toCharArray(), 0, response, 45, "BENEFICIARY NAME".length());

		return new String(response);
	}

	@Test
	void processAccEnqRequestToCbs_impsException_shouldSetFailureMessage() throws Exception {

		when(axisHandler.getAccEnqReq(anyString(), anyString(), any(IMPSReqTrace.class))).thenReturn(isoRequest);

		when(isoResponse.getString(39)).thenReturn("000");
		when(isoResponse.getString(125)).thenReturn(null);

		try (MockedStatic<QMUX> mockedMux = mockStatic(QMUX.class)) {
			mockedMux.when(() -> QMUX.getMUX(CBS_MUX)).thenReturn(mux);

			mockMuxResponse(isoResponse);

			service.processAccEnqRequestToCbs(data, BENEFICIARY_ACCOUNT);

			assertEquals(ResultCode.INVALID_MAS, data.impsReqTrace.contextMap.get(ReqTraceFields.RC));

			assertEquals("AC_INQUIRY_FAILED", data.impsReqTrace.contextMap.get("FAILUREMSG"));

			verify(prepareAndSendRespPayService).prepareRespPay(data);
		}
	}

	@Test
	void processAccEnqRequestToCbs_genericException_shouldFailWithInvalidMas() throws Exception {

		when(axisHandler.getAccEnqReq(anyString(), anyString(), any(IMPSReqTrace.class))).thenReturn(isoRequest);

		when(isoResponse.getString(39)).thenThrow(new RuntimeException("CBS response processing failure"));

		try (MockedStatic<QMUX> mockedMux = mockStatic(QMUX.class)) {
			mockedMux.when(() -> QMUX.getMUX(CBS_MUX)).thenReturn(mux);

			mockMuxResponse(isoResponse);

			service.processAccEnqRequestToCbs(data, BENEFICIARY_ACCOUNT);

			assertEquals(ResultCode.INVALID_MAS, data.impsReqTrace.contextMap.get(ReqTraceFields.RC));

			verify(prepareAndSendRespPayService).prepareRespPay(data);
		}
	}

	@Test
	void processCbsCreditResponse_serviceTransaction_shouldProcessPaymentPostings() {

		CBSResponseCode responseCode = new CBSResponseCode();
		responseCode.setImpsrc(ResultCode.TXN_SUCESS);
		responseCode.setDescription("Success");

		data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, "SERVICE_TXN");

		when(isoResponse.getString(39)).thenReturn("000");
		when(cbsResponseCodeMapService.findByCbsRc("000")).thenReturn(responseCode);

		mockProperty("inward.fir", "fir.chub.enabled", "false");

		service.processCbsCreditResponse(isoResponse, data);

		verify(paymentPostingService).processPaymentPostings(BENEFICIARY_ACCOUNT, data.impsReqTrace);

		verify(prepareAndSendRespPayService).prepareRespPay(data);
		verify(senderService).sendSms(data.impsReqTrace);

		AtomicInteger asyncRemaining = (AtomicInteger) data.impsReqTrace.contextMap.get("ASYNC_REMAINING");

		assertNotNull(asyncRemaining);
		assertEquals(3, asyncRemaining.get());
	}

	@Test
	void processAccEnqRequestToCbs_firTransaction_shouldValidateBlockedAndAllowedSchemes() throws Exception {

		data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2AFIRTXN);

		when(axisHandler.getAccEnqReq(anyString(), anyString(), any(IMPSReqTrace.class))).thenReturn(isoRequest);

		when(isoResponse.getString(39)).thenReturn("000");
		when(isoResponse.getString(125)).thenReturn(buildCbsResponseField());

		mockProperty("account.type.validations.enable", "inward", "false");
		mockRemittorAccount();
		mockProperty("inward.fin", "fin.kill.enable", "true");

		when(finKillService.checkFinKill(data.impsReqTrace)).thenReturn(true);

		when(axisHandler.p2aInWard(anyString(), anyString(), any(IMPSReqTrace.class), anyString(), any(),
				nullable(String.class), nullable(String.class), anyString(), anyString())).thenReturn(isoRequest);

		try (MockedStatic<QMUX> mockedMux = mockStatic(QMUX.class)) {

			mockedMux.when(() -> QMUX.getMUX(CBS_MUX)).thenReturn(mux);

			// Invoke responseReceived() so that the FIR validation branch executes.
			mockMuxResponse(isoResponse);

			service.processAccEnqRequestToCbs(data, BENEFICIARY_ACCOUNT);

			verify(validateFirSchemeCodes).validateFIRBlockSchema(data);
			verify(validateFirSchemeCodes).validateFIRAllowSchema(data);
			verify(finKillService).checkFinKill(data.impsReqTrace);
			verify(prepareAndSendRespPayService).prepareRespPay(data);

			// The initial account enquiry request is sent through the MUX.
			verify(mux).request(any(ISOMsg.class), anyLong(), any(ISOResponseListener.class), any());
		}
	}
}
