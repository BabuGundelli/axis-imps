package olivecrypto.imps.p2p.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.CBSRequestService;
import olivecrypto.imps.service.CBSService;
import olivecrypto.imps.service.GetServiceCharge;
import olivecrypto.imps.service.ValidateSchemeCodesService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class ValidateSchemaParticipant2Test {

	@Mock AxisHandler axisHandler;
	@Mock(answer = Answers.RETURNS_DEEP_STUBS) PropertyService propertyService;
	@Mock ValidateSchemeCodesService validateSchemeCodesService;
	@Mock GetServiceCharge getServiceCharge;
	@Mock AxisOnusGroupService axisOnusGroupService;
	@Mock CBSRequestService cbsRequestService;
	@Mock CBSService cbsService;
	@Mock SchemeCodeValidationService schemeCodeValidationService;
	@Mock TranLog tranLog;
	@Mock ServiceProvider serviceProvider;
	@Mock MUX mux;

	ValidateSchemaParticipant2 service;
	P2POutwardRequest req;
	IMPSReqTrace trace;
	MockedStatic<QMUX> qmux;

	@BeforeEach
	void setUp() throws Exception {
		service = spy(new ValidateSchemaParticipant2(axisHandler, propertyService, validateSchemeCodesService,
				getServiceCharge, axisOnusGroupService, cbsRequestService, cbsService,
				schemeCodeValidationService));

		trace = mock(IMPSReqTrace.class);
		trace.contextMap = new HashMap<>();
		trace.apiName = "P2PREQPAY";
		trace.txnId = "TXN1";

		req = new P2POutwardRequest();
		req.reqTrace = trace;
		req.remitterAccntNum = "REMACC";

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		trace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, serviceProvider);
		trace.contextMap.put("ONUSOFFUS", "OFFUS");

		when(tranLog.getRemittoraccountnumber()).thenReturn("ACC123");
		when(tranLog.getMspId()).thenReturn("MSP1");
		when(tranLog.getRrn()).thenReturn("RRN1");
		when(serviceProvider.getOfficeAccount()).thenReturn("ACC123,ACC456");

		stubProp("CBS_MUX", "target_mux", "MUX1");
		stubProp("CBS_MUX", "cbs_timeout", "5000");
		stubProp("account.type.validations.enable", "outward.fin", "true");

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

	/** Builds ISO field 125: [0,6]=scheme type, [6,11]=scheme code, [45,65]=name. */
	private String field125(String name) {
		return "TYPE01" + "SC001" + "x".repeat(34) + String.format("%-20s", name);
	}

	// ------------------------- processRemiAccEnquiry -------------------------

	@Test
	void processRemiAccEnquiry_accountInOfficeAccounts_chargesAndHandlesOnusOffus() throws Exception {
		doNothing().when(service).handleP2POnusOffus(any(), any(), anyString());
		NameEnqSchema schema = new NameEnqSchema();

		service.processRemiAccEnquiry(req, schema);

		verify(service, never()).getByCustNameSchemaByAccountNumber(any(), any(), any(), any());
		verify(getServiceCharge).getServiceCharge(trace);
		verify(service).handleP2POnusOffus(req, schema, "OFFUS");
	}

	@Test
	void processRemiAccEnquiry_accountNotInOfficeAccounts_doesAccountEnquiryAndReturns() throws Exception {
		when(serviceProvider.getOfficeAccount()).thenReturn("OTHER1,OTHER2");
		doNothing().when(service).getByCustNameSchemaByAccountNumber(any(), any(), any(), any());
		NameEnqSchema schema = new NameEnqSchema();

		service.processRemiAccEnquiry(req, schema);

		verify(service).getByCustNameSchemaByAccountNumber(req, "ACC123", "RRN1", schema);
		verify(getServiceCharge, never()).getServiceCharge(any());
		verify(service, never()).handleP2POnusOffus(any(), any(), any());
	}

	@Test
	void processRemiAccEnquiry_accountNull_skipsEnquiry() throws Exception {
		when(tranLog.getRemittoraccountnumber()).thenReturn(null);
		doNothing().when(service).handleP2POnusOffus(any(), any(), any());

		service.processRemiAccEnquiry(req, new NameEnqSchema());

		verify(service, never()).getByCustNameSchemaByAccountNumber(any(), any(), any(), any());
		verify(getServiceCharge).getServiceCharge(trace);
	}

	@Test
	void processRemiAccEnquiry_mspIdNull_stillProcesses() throws Exception {
		when(tranLog.getMspId()).thenReturn(null);
		doNothing().when(service).handleP2POnusOffus(any(), any(), any());

		service.processRemiAccEnquiry(req, new NameEnqSchema());

		verify(service).handleP2POnusOffus(eq(req), any(), eq("OFFUS"));
	}

	// ------------------------- handleP2POnusOffus -------------------------

	@Test
	void handleP2POnusOffus_onUs_checksNreAndProcessesOnusGroup() throws Exception {
		NameEnqSchema schema = new NameEnqSchema();

		service.handleP2POnusOffus(req, schema, "ONUS");

		assertEquals("MUX1", service.targetMux);
		assertEquals(5000L, service.cbstimeout);
		verify(validateSchemeCodesService).checkOnusNre(trace, schema, "P2PONUS");
		verify(axisOnusGroupService).processP2POnusGroup(req);
		verify(validateSchemeCodesService, never()).checkOffUsNreSchema(any(), any(), any());
		verify(cbsRequestService, never()).processP2POffusDebitToCBS(any(), any(), any(), any());
	}

	@Test
	void handleP2POnusOffus_offUs_storesCbsRequestAndDebits() throws Exception {
		NameEnqSchema schema = new NameEnqSchema();
		ISOMsg isomsg = mock(ISOMsg.class);
		when(axisHandler.getP2POffusReq(trace, "REMACC")).thenReturn(isomsg);

		service.handleP2POnusOffus(req, schema, "OFFUS");

		verify(validateSchemeCodesService).checkOffUsNreSchema(trace, schema, "P2POFFUS");
		verify(cbsService).storeCBSRequest(isomsg, trace);
		verify(cbsRequestService).processP2POffusDebitToCBS(isomsg, "MUX1", 5000L, req);
		verify(axisOnusGroupService, never()).processP2POnusGroup(any());
	}

	@Test
	void handleP2POnusOffus_nullFlag_treatedAsOffUs() throws Exception {
		when(axisHandler.getP2POffusReq(any(), any())).thenReturn(mock(ISOMsg.class));

		service.handleP2POnusOffus(req, new NameEnqSchema(), null);

		verify(validateSchemeCodesService).checkOffUsNreSchema(any(), any(), eq("P2POFFUS"));
		verify(axisOnusGroupService, never()).processP2POnusGroup(any());
	}

	@Test
	void handleP2POnusOffus_nre_validationFailurePropagates() throws Exception {
		doThrow(new IMPSException("51", "NRE blocked")).when(validateSchemeCodesService)
				.checkOnusNre(any(), any(), anyString());

		IMPSException ex = assertThrows(IMPSException.class,
				() -> service.handleP2POnusOffus(req, new NameEnqSchema(), "ONUS"));

		assertEquals("51", ex.getCode());
		verify(axisOnusGroupService, never()).processP2POnusGroup(any());
	}

	// ------------------------- getByCustNameSchemaByAccountNumber -------------------------

	private ISOResponseListener sendEnquiryAndCaptureListener(NameEnqSchema schema) throws Exception {
		ISOMsg request = mock(ISOMsg.class);
		when(axisHandler.getAccEnqReq("ACC123", "RRN1", trace)).thenReturn(request);

		service.getByCustNameSchemaByAccountNumber(req, "ACC123", "RRN1", schema);

		ArgumentCaptor<ISOResponseListener> captor = ArgumentCaptor.forClass(ISOResponseListener.class);
		verify(trace).addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
		verify(mux).request(eq(request), eq(5000L), captor.capture(), eq(request));
		return captor.getValue();
	}

	@Test
	void enquiry_sendsRequestOverConfiguredMuxWithoutProcessingYet() throws Exception {
		sendEnquiryAndCaptureListener(new NameEnqSchema());

		verify(trace, never()).addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
		verify(service, never()).processRemittorAccEnquiryResponse(any(), any(), any());
	}

	@Test
	void enquiryListener_success_parsesField125AndCompletes() throws Exception {
		NameEnqSchema schema = new NameEnqSchema();
		ISOResponseListener listener = sendEnquiryAndCaptureListener(schema);
		doNothing().when(service).processRemittorAccEnquiryResponse(any(), any(), any());
		ISOMsg res = mock(ISOMsg.class);
		when(res.getString(39)).thenReturn("000");
		when(res.getString(125)).thenReturn(field125("REMITTER NAME"));

		listener.responseReceived(res, null);

		verify(trace).addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
		ArgumentCaptor<String[]> arr = ArgumentCaptor.forClass(String[].class);
		verify(service).processRemittorAccEnquiryResponse(eq(req), arr.capture(), eq(schema));
		assertEquals("SC001", arr.getValue()[0]);
		assertEquals("REMITTER NAME", arr.getValue()[1].trim());
		assertEquals("TYPE01", arr.getValue()[2]);
		verify(trace).addNewEntry("ACC_ENQ_COMPLETED");
	}

	@Test
	void enquiryListener_nonSuccessCode_publishesRm1CbsFailure() throws Exception {
		ISOResponseListener listener = sendEnquiryAndCaptureListener(new NameEnqSchema());
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());
		ISOMsg res = mock(ISOMsg.class);
		when(res.getString(39)).thenReturn("117");

		listener.responseReceived(res, null);

		verify(service).publishP2PResponse("RM1", "CBS FAILURE", req);
		verify(service, never()).processRemittorAccEnquiryResponse(any(), any(), any());
	}

	@Test
	void enquiryListener_impsExceptionFromProcessing_publishesDecline() throws Exception {
		ISOResponseListener listener = sendEnquiryAndCaptureListener(new NameEnqSchema());
		doThrow(new IMPSException("51", "blocked scheme")).when(service)
				.processRemittorAccEnquiryResponse(any(), any(), any());
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());
		ISOMsg res = mock(ISOMsg.class);
		when(res.getString(39)).thenReturn("000");
		when(res.getString(125)).thenReturn(field125("NAME"));

		listener.responseReceived(res, null);

		verify(service).publishP2PResponse("51", "blocked scheme", req);
		verify(trace, never()).addNewEntry("ACC_ENQ_COMPLETED");
	}

	@Test
	void enquiryListener_malformedField125_propagatesRuntimeException() throws Exception {
		ISOResponseListener listener = sendEnquiryAndCaptureListener(new NameEnqSchema());
		ISOMsg res = mock(ISOMsg.class);
		when(res.getString(39)).thenReturn("000");
		when(res.getString(125)).thenReturn("short"); // substring(6, 11) fails

		assertThrows(StringIndexOutOfBoundsException.class, () -> listener.responseReceived(res, null));
	}

	@Test
	void enquiryListener_expired_publishesInvalidMas() throws Exception {
		ISOResponseListener listener = sendEnquiryAndCaptureListener(new NameEnqSchema());
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());

		listener.expired(null);

		verify(trace).addNewEntry("CBS_RESPONSE_EXPIRED");
		verify(service).publishP2PResponse(ResultCode.INVALID_MAS, "REME ACC ENQ FAILURE", req);
	}

	// ------------------------- processRemittorAccEnquiryResponse -------------------------

	@Test
	void enquiryResponse_nullArray_doesNothing() throws Exception {
		service.processRemittorAccEnquiryResponse(req, null, new NameEnqSchema());

		verify(tranLog, never()).setRemitteracctype(any());
		verify(getServiceCharge, never()).getServiceCharge(any());
	}

	@Test
	void enquiryResponse_validationDisabled_setsSavingsAndContinues() throws Exception {
		stubProp("account.type.validations.enable", "outward.fin", "false");
		doNothing().when(service).handleP2POnusOffus(any(), any(), any());
		NameEnqSchema schema = new NameEnqSchema();

		service.processRemittorAccEnquiryResponse(req, new String[] { " SC1 ", "  Alice  ", "TYP001" }, schema);

		assertEquals("Alice", schema.remeName);
		assertEquals("SC1", schema.remeschemeCode);
		assertEquals("TYP001", schema.remeschemeType);
		assertEquals("SC1", trace.contextMap.get(ReqTraceFields.SCHEMECODE));
		verify(schemeCodeValidationService, never()).accountTypeCheck(any(), any());
		verify(tranLog).setRemitteracctype(ReqTraceFields.SAVINGS);
		verify(getServiceCharge).getServiceCharge(trace);
		verify(service).handleP2POnusOffus(req, schema, "OFFUS");
	}

	@Test
	void enquiryResponse_validationEnabled_usesSchemeCodeValidationResult() throws Exception {
		String[] arr = { "SC1", "Alice", "TYP001" };
		when(schemeCodeValidationService.accountTypeCheck(trace, arr)).thenReturn("CURRENT");
		doNothing().when(service).handleP2POnusOffus(any(), any(), any());

		service.processRemittorAccEnquiryResponse(req, arr, new NameEnqSchema());

		verify(tranLog).setRemitteracctype("CURRENT");
	}

	@Test
	void enquiryResponse_longNameTruncatedTo20Chars() throws Exception {
		doNothing().when(service).handleP2POnusOffus(any(), any(), any());
		NameEnqSchema schema = new NameEnqSchema();

		service.processRemittorAccEnquiryResponse(req,
				new String[] { "SC1", "ABCDEFGHIJKLMNOPQRSTUVWXYZ", "TYP001" }, schema);

		assertEquals("ABCDEFGHIJKLMNOPQRST", schema.remeName);
	}

	@Test
	void enquiryResponse_nullElementsSkipped() throws Exception {
		doNothing().when(service).handleP2POnusOffus(any(), any(), any());
		NameEnqSchema schema = new NameEnqSchema();

		service.processRemittorAccEnquiryResponse(req, new String[] { null, null, null }, schema);

		assertNull(schema.remeName);
		assertNull(schema.remeschemeCode);
		assertNull(schema.remeschemeType);
		assertEquals(false, trace.contextMap.containsKey(ReqTraceFields.SCHEMECODE));
		verify(service).handleP2POnusOffus(req, schema, "OFFUS");
	}

	@Test
	void enquiryResponse_impsExceptionIsRethrownWithSameCodeAndDescription() throws Exception {
		IMPSException original = new IMPSException("51", "blocked scheme");
		doThrow(original).when(service).handleP2POnusOffus(any(), any(), any());

		IMPSException ex = assertThrows(IMPSException.class, () -> service.processRemittorAccEnquiryResponse(req,
				new String[] { "SC1", "Alice", "TYP001" }, new NameEnqSchema()));

		assertEquals("51", ex.getCode());
		assertEquals("blocked scheme", ex.getDescription());
		assertEquals(false, ex == original);
	}

	@Test
	void enquiryResponse_unexpectedExceptionBecomesSystemMalfunction() throws Exception {
		doThrow(new RuntimeException("boom")).when(getServiceCharge).getServiceCharge(trace);

		IMPSException ex = assertThrows(IMPSException.class, () -> service.processRemittorAccEnquiryResponse(req,
				new String[] { "SC1", "Alice", "TYP001" }, new NameEnqSchema()));

		assertEquals(ResultCode.SYSTEM_MALFUNCTION, ex.getCode());
		assertEquals(ReqTraceFields.SYSTEM_MALFUNCTION, ex.getDescription());
		verify(service, never()).handleP2POnusOffus(any(), any(), any());
	}

	@Test
	void enquiryResponse_missingTranLog_becomesSystemMalfunction() {
		trace.contextMap.remove(ReqTraceFields.TRANLOG); // NPE on tranlog.setRemitteracctype

		IMPSException ex = assertThrows(IMPSException.class, () -> service.processRemittorAccEnquiryResponse(req,
				new String[] { "SC1", "Alice", "TYP001" }, new NameEnqSchema()));

		assertEquals(ResultCode.SYSTEM_MALFUNCTION, ex.getCode());
	}

	@Test
	void enquiryResponse_passesOnusFlagToHandler() throws Exception {
		trace.contextMap.put("ONUSOFFUS", "ONUS");
		doNothing().when(service).handleP2POnusOffus(any(), any(), any());
		NameEnqSchema schema = new NameEnqSchema();

		service.processRemittorAccEnquiryResponse(req, new String[] { "SC1", "Alice", "TYP001" }, schema);

		verify(service).handleP2POnusOffus(req, schema, "ONUS");
	}
}