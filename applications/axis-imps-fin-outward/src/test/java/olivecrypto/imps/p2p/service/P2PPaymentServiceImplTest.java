package olivecrypto.imps.p2p.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import olivecrypto.imps.account.enquiry.SchemeCodeValidationService;
import olivecrypto.imps.aum.AumServiceImpl;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.falcon.service.FalconOutwardpostingService;
import olivecrypto.imps.falcon.service.FalconVerificationService;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.service.AccountBasedSelector;
import olivecrypto.imps.service.CBSRequestService;
import olivecrypto.imps.service.GetServiceCharge;
import olivecrypto.imps.service.ValidateSchemeCodesService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class P2PPaymentServiceImplTest {

	@Mock FalconOutwardpostingService falconOutwardpostingService;
	@Mock AumServiceImpl aumService;
	@Mock AccountBasedSelector accountBasedSelector;
	@Mock AxisHandler axisHandler;
	@Mock TranLogService tranLogService;
	@Mock(answer = Answers.RETURNS_DEEP_STUBS) PropertyService propertyService;
	@Mock GetServiceCharge getServiceCharge;
	@Mock CBSRequestService cbsRequestService;
	@Mock ValidateSchemeCodesService validateSchemeCodesService;
	@Mock ValidateSchemaParticipant2 schemaParticipant2;
	@Mock SchemeCodeValidationService schemeCodeValidationService;
	@Mock FalconVerificationService falconVerificationService;
	@Mock CbsResponseCodeMapService cbsResponseCodeMapService;
	@Mock TranLog tranLog;
	@Mock MUX mux;

	P2PPaymentServiceImpl service;
	P2POutwardRequest req;
	IMPSReqTrace trace;
	MockedStatic<QMUX> qmux;

	@BeforeEach
	void setUp() throws Exception {
		service = spy(new P2PPaymentServiceImpl(falconOutwardpostingService, aumService, accountBasedSelector,
				axisHandler, tranLogService, propertyService, getServiceCharge, cbsRequestService,
				validateSchemeCodesService, schemaParticipant2, schemeCodeValidationService,
				falconVerificationService));

		trace = mock(IMPSReqTrace.class);
		trace.contextMap = new HashMap<>();
		trace.apiName = "P2PREQPAY";
		trace.txnId = "TXN1";

		req = new P2POutwardRequest();
		req.reqTrace = trace;
		req.beneMobileNumber = "9000000000";
		req.beneMmid = "BMMID";
		req.remitterAccntNum = "REMACC";

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		trace.contextMap.put("ONUSOFFUS", "OFFUS");

		when(falconVerificationService.falconVerification(trace)).thenReturn(true);
		when(tranLog.getRrn()).thenReturn("RRN1");

		qmux = mockStatic(QMUX.class);
		qmux.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);
	}

	@AfterEach
	void tearDown() {
		qmux.close();
	}

	private void stubProp(String source, String name, String value) {
		when(propertyService.findBySourceAndPropertyName(source, name).getPropertyValue()).thenReturn(value);
	}

	private void stubAumProps() {
		stubProp("this.channelid", "AUM", "CH1");
		stubProp("this.action", "AUM", "ACT1");
		stubProp("this.url", "AUM", "http://aum");
	}

	/** Builds ISO field 125: [0,6]=scheme type, [6,11]=scheme code, [45,65]=beneficiary name. */
	private String field125(String name) {
		return "TYPE01" + "SC001" + "x".repeat(34) + String.format("%-20s", name);
	}

	// ------------------------- processP2PPayment -------------------------

	@Test
	void falconVerificationFails_stopsProcessing() throws Exception {
		when(falconVerificationService.falconVerification(trace)).thenReturn(false);

		service.processP2PPayment(req);

		verify(trace, never()).addNewEntry("FALCON_VER_COMPLETED");
		verify(schemaParticipant2, never()).processRemiAccEnquiry(any(), any());
		verify(service, never()).aumCall(any());
	}

	@Test
	void offUs_delegatesToSchemaParticipant() throws Exception {
		service.processP2PPayment(req);

		verify(trace).addNewEntry("FALCON_VER_COMPLETED");
		verify(schemaParticipant2).processRemiAccEnquiry(any(), any(NameEnqSchema.class));
		verify(service, never()).aumCall(any());
	}

	@Test
	void onUs_aumReturnsAccount_savesTranLogAndEnquiresCbs() throws Exception {
		trace.contextMap.put("ONUSOFFUS", "ONUS");
		doReturnAccount("ACC123");
		doNothing().when(service).processBeneAccEnqReqToCBS(any(), anyString(), anyString(), any());

		service.processP2PPayment(req);

		verify(tranLog).setBeneaccountnumber("ACC123");
		verify(tranLogService).save(tranLog);
		verify(service).processBeneAccEnqReqToCBS(eq(req), eq("ACC123"), eq("RRN1"), any(NameEnqSchema.class));
		verify(schemaParticipant2, never()).processRemiAccEnquiry(any(), any());
	}

	@Test
	void onUs_isCaseInsensitive() throws Exception {
		trace.contextMap.put("ONUSOFFUS", "onus");
		doReturnAccount("ACC123");
		doNothing().when(service).processBeneAccEnqReqToCBS(any(), anyString(), anyString(), any());

		service.processP2PPayment(req);

		verify(service).processBeneAccEnqReqToCBS(eq(req), eq("ACC123"), eq("RRN1"), any());
	}

	@Test
	void onUs_aumReturnsNull_publishesInvalidMas() throws Exception {
		trace.contextMap.put("ONUSOFFUS", "ONUS");
		doReturnAccount(null);
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());

		service.processP2PPayment(req);

		verify(service).publishP2PResponse(ResultCode.INVALID_MAS, "INVALID_MAS", req);
		verify(tranLogService, never()).save(any());
	}

	@Test
	void impsException_publishesDecline() throws Exception {
		doThrow(new IMPSException("51", "declined")).when(schemaParticipant2).processRemiAccEnquiry(any(), any());
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());

		service.processP2PPayment(req);

		verify(service).publishP2PResponse("51", "declined", req);
	}

	@Test
	void unexpectedException_publishesSystemMalfunction() throws Exception {
		doThrow(new RuntimeException("boom")).when(schemaParticipant2).processRemiAccEnquiry(any(), any());
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());

		service.processP2PPayment(req);

		verify(service).publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
	}

	@Test
	void falconThrows_publishesSystemMalfunction() {
		when(falconVerificationService.falconVerification(trace)).thenThrow(new RuntimeException("falcon down"));
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());

		service.processP2PPayment(req);

		verify(service).publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
	}

	private void doReturnAccount(String account) {
		stubAumProps();
		when(aumService.getByMobileNoNbinMas("CH1", "http://aum", trace, "ACT1", "9000000000", "BMMID"))
				.thenReturn(account);
	}

	// ------------------------- aumCall -------------------------

	@Test
	void aumCall_readsPropertiesAndDelegatesToAumService() {
		doReturnAccount("ACC999");

		String result = service.aumCall(req);

		assertEquals("ACC999", result);
		verify(trace).addNewEntry("AUMCALL_COMPLETED");
		verify(aumService).getByMobileNoNbinMas("CH1", "http://aum", trace, "ACT1", "9000000000", "BMMID");
	}

	// ------------------------- processBeneAccEnqReqToCBS -------------------------

	private ISOResponseListener sendCbsRequestAndCaptureListener(NameEnqSchema schema) throws Exception {
		ISOMsg request = mock(ISOMsg.class);
		when(axisHandler.getAccEnqReq("ACC123", "RRN1", trace)).thenReturn(request);
		stubProp("CBS_MUX", "target_mux", "MUX1");
		stubProp("CBS_MUX", "cbs_timeout", "5000");
		stubProp("account.type.validations.enable", "outward.fin", "true");

		service.processBeneAccEnqReqToCBS(req, "ACC123", "RRN1", schema);

		ArgumentCaptor<ISOResponseListener> captor = ArgumentCaptor.forClass(ISOResponseListener.class);
		verify(trace).addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
		verify(mux).request(eq(request), eq(5000L), captor.capture(), eq(request));
		return captor.getValue();
	}

	@Test
	void cbsRequest_sendsAccountEnquiryOverConfiguredMux() throws Exception {
		ISOResponseListener listener = sendCbsRequestAndCaptureListener(new NameEnqSchema());

		assertEquals(false, listener == null);
		verify(trace, never()).addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
	}

	@Test
	void cbsListener_successResponse_parsesField125AndProcessesResponse() throws Exception {
		NameEnqSchema schema = new NameEnqSchema();
		ISOResponseListener listener = sendCbsRequestAndCaptureListener(schema);
		ISOMsg res = mock(ISOMsg.class);
		when(res.getString(39)).thenReturn("000");
		when(res.getString(125)).thenReturn(field125("BENEFICIARY NAME"));

		listener.responseReceived(res, null);

		verify(trace).addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
		ArgumentCaptor<String[]> arr = ArgumentCaptor.forClass(String[].class);
		verify(service).processBeneAccEnquiryResponse(eq(req), arr.capture(), eq(schema));
		assertEquals("SC001", arr.getValue()[0]);
		assertEquals("BENEFICIARY NAME", arr.getValue()[1].trim());
		assertEquals("TYPE01", arr.getValue()[2]);
		assertEquals("BENEFICIARY NAME", schema.beneName);
		assertEquals("SC001", schema.beneschemeCode);
		verify(tranLog).setBeneficiaryacctype(ReqTraceFields.SAVINGS);
	}

	@Test
	void cbsListener_nonSuccessCode_publishesRm1() throws Exception {
		ISOResponseListener listener = sendCbsRequestAndCaptureListener(new NameEnqSchema());
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());
		ISOMsg res = mock(ISOMsg.class);
		when(res.getString(39)).thenReturn("117");

		listener.responseReceived(res, null);

		verify(service).publishP2PResponse("RM1", "BENE CBS RESPONSE NULL", req);
		verify(service, never()).processBeneAccEnquiryResponse(any(), any(), any());
	}

	@Test
	void cbsListener_impsExceptionFromProcessing_publishesDecline() throws Exception {
		ISOResponseListener listener = sendCbsRequestAndCaptureListener(new NameEnqSchema());
		doThrow(new IMPSException("51", "blocked scheme")).when(service)
				.processBeneAccEnquiryResponse(any(), any(), any());
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());
		ISOMsg res = mock(ISOMsg.class);
		when(res.getString(39)).thenReturn("000");
		when(res.getString(125)).thenReturn(field125("NAME"));

		listener.responseReceived(res, null);

		verify(service).publishP2PResponse("51", "blocked scheme", req);
	}

	@Test
	void cbsListener_unexpectedExceptionFromProcessing_publishesSystemMalfunction() throws Exception {
		ISOResponseListener listener = sendCbsRequestAndCaptureListener(new NameEnqSchema());
		doThrow(new RuntimeException("boom")).when(service).processBeneAccEnquiryResponse(any(), any(), any());
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());
		ISOMsg res = mock(ISOMsg.class);
		when(res.getString(39)).thenReturn("000");
		when(res.getString(125)).thenReturn(field125("NAME"));

		listener.responseReceived(res, null);

		verify(service).publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
	}

	@Test
	void cbsListener_expired_publishesInvalidMas() throws Exception {
		ISOResponseListener listener = sendCbsRequestAndCaptureListener(new NameEnqSchema());
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());

		listener.expired(null);

		verify(trace).addNewEntry("CBS_RESPONSE_EXPIRED");
		verify(service).publishP2PResponse(ResultCode.INVALID_MAS, "BENE ACC ENQ FAILURE", req);
	}

	// ------------------------- processBeneAccEnquiryResponse -------------------------

	@Test
	void enquiryResponse_nullArray_doesNothing() throws Exception {
		service.processBeneAccEnquiryResponse(req, null, new NameEnqSchema());

		verify(tranLog, never()).setBeneficiaryacctype(any());
		verify(tranLog, never()).setBenename(any());
	}

	@Test
	void enquiryResponse_trimsValuesAndAppliesSavingsWhenValidationEnabled() throws Exception {
		stubProp("account.type.validations.enable", "outward.fin", "true");
		NameEnqSchema schema = new NameEnqSchema();

		service.processBeneAccEnquiryResponse(req, new String[] { " SC1 ", "  Alice  ", "TYP001" }, schema);

		assertEquals("Alice", schema.beneName);
		assertEquals("SC1", schema.beneschemeCode);
		assertEquals("TYP001", schema.beneschemeType);
		verify(tranLog).setBeneficiaryacctype(ReqTraceFields.SAVINGS);
		verify(tranLog).setBenename("Alice");
		assertEquals("Alice", trace.contextMap.get(ReqTraceFields.BENENAME));
		verify(schemeCodeValidationService, never()).accountTypeCheck(any(), any());
	}

	@Test
	void enquiryResponse_longNameIsTruncatedTo20Chars() throws Exception {
		stubProp("account.type.validations.enable", "outward.fin", "true");
		NameEnqSchema schema = new NameEnqSchema();

		service.processBeneAccEnquiryResponse(req,
				new String[] { "SC1", "ABCDEFGHIJKLMNOPQRSTUVWXYZ", "TYP001" }, schema);

		assertEquals("ABCDEFGHIJKLMNOPQRST", schema.beneName);
		verify(tranLog).setBenename("ABCDEFGHIJKLMNOPQRST");
	}

	@Test
	void enquiryResponse_accountTypeValidationDisabled_usesSchemeCodeValidationResult() throws Exception {
		stubProp("account.type.validations.enable", "outward.fin", "false");
		String[] arr = { "SC1", "Alice", "TYP001" };
		when(schemeCodeValidationService.accountTypeCheck(trace, arr)).thenReturn("CURRENT");

		service.processBeneAccEnquiryResponse(req, arr, new NameEnqSchema());

		verify(tranLog).setBeneficiaryacctype("CURRENT");
	}

	@Test
	void enquiryResponse_nullElements_areSkipped() throws Exception {
		stubProp("account.type.validations.enable", "outward.fin", "true");
		NameEnqSchema schema = new NameEnqSchema();

		service.processBeneAccEnquiryResponse(req, new String[] { null, null, null }, schema);

		assertNull(schema.beneName);
		assertNull(schema.beneschemeCode);
		assertNull(schema.beneschemeType);
		verify(tranLog, never()).setBenename(any());
		assertEquals(false, trace.contextMap.containsKey(ReqTraceFields.BENENAME));
		verify(tranLog).setBeneficiaryacctype(ReqTraceFields.SAVINGS);
	}

	@Test
	void enquiryResponse_blankName_isNotSetOnTranLog() throws Exception {
		stubProp("account.type.validations.enable", "outward.fin", "true");

		service.processBeneAccEnquiryResponse(req, new String[] { "SC1", "   ", "TYP001" }, new NameEnqSchema());

		verify(tranLog, never()).setBenename(any());
	}

	@Test
	void enquiryResponse_onUs_runsBlockedSchemeValidationAndRemitterEnquiry() throws Exception {
		stubProp("account.type.validations.enable", "outward.fin", "true");
		trace.contextMap.put("ONUSOFFUS", "ONUS");
		NameEnqSchema schema = new NameEnqSchema();

		service.processBeneAccEnquiryResponse(req, new String[] { "SC1", "Alice", "TYP001" }, schema);

		verify(validateSchemeCodesService).blockedSchemeCodeValidation(trace, schema);
		verify(schemaParticipant2).getByCustNameSchemaByAccountNumber(req, "REMACC", "RRN1", schema);
	}

	@Test
	void enquiryResponse_offUs_skipsOnUsValidations() throws Exception {
		stubProp("account.type.validations.enable", "outward.fin", "true");

		service.processBeneAccEnquiryResponse(req, new String[] { "SC1", "Alice", "TYP001" }, new NameEnqSchema());

		verify(validateSchemeCodesService, never()).blockedSchemeCodeValidation(any(), any());
		verify(schemaParticipant2, never()).getByCustNameSchemaByAccountNumber(any(), any(), any(), any());
	}
}