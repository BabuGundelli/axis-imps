package olivecrypto.imps.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.jpos.iso.ISOMsg;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class AxisOnusGroupServiceTest {

	@Mock(answer = Answers.RETURNS_DEEP_STUBS) PropertyService propertyService;
	@Mock AxisHandler axisHandler;
	@Mock CBSRequestService cbsRequestService;
	@Mock CbsResponseCodeMapService cbsResponseCodeMapService;
	@Mock AxisResponseService axisResponseService;
	@Mock ServiceProvider sp;
	@Mock TranLog tranLog;
	@Mock ISOMsg isoMsg;

	AxisOnusGroupService service;
	P2AOutwardRequest p2aReq;
	P2POutwardRequest p2pReq;
	IMPSReqTrace p2aTrace;
	IMPSReqTrace p2pTrace;

	@BeforeEach
	void setUp() {
		service = spy(new AxisOnusGroupService(propertyService, axisHandler, cbsRequestService,
				cbsResponseCodeMapService, axisResponseService));

		stubProp("axis.cbs", "cbsgooglepoolmux", "GOOGLEMUX");
		stubProp("axis.cbs", "cbspoolmux", "POOLMUX");
		stubProp("cc.cbs", "cbs_timeout", "30");
		stubProp("CBS_MUX", "cbs_timeout", "60");
		stubProp("onus.credit", "poolactype", "10");
		stubProp("onus.debit", "intrapool", "POOL");
		service.init();

		p2aTrace = newTrace("P2AREQPAY");
		p2aReq = new P2AOutwardRequest();
		p2aReq.reqTrace = p2aTrace;

		p2pTrace = newTrace("P2PREQPAY");
		p2pReq = new P2POutwardRequest();
		p2pReq.reqTrace = p2pTrace;
		p2pReq.remitterAccntNum = "REMACC";

		when(tranLog.getDebitaccountnumber()).thenReturn("111");
		when(tranLog.getCreditaccountnumber()).thenReturn("222");
		when(sp.getTargetMux()).thenReturn("GOOGLEMUX");
	}

	private IMPSReqTrace newTrace(String api) {
		IMPSReqTrace t = mock(IMPSReqTrace.class);
		t.contextMap = new HashMap<>();
		t.apiName = api;
		t.txnId = "TXN1";
		t.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);
		t.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		return t;
	}

	private void stubProp(String source, String name, String value) {
		when(propertyService.findBySourceAndPropertyName(source, name).getPropertyValue()).thenReturn(value);
	}

	// ------------------------- init -------------------------

	@Test
	void init_loadsMuxNamesAndTimeouts() {
		assertEquals("GOOGLEMUX", AxisOnusGroupService.cbsGooglePoolMux);
		assertEquals("POOLMUX", AxisOnusGroupService.cbsPoolMux);
		assertEquals(30L, AxisOnusGroupService.ccCbsTimeout);
		assertEquals(60L, AxisOnusGroupService.cbsTimeout);
	}

	@Test
	void init_nonNumericTimeout_throwsNumberFormatException() {
		stubProp("cc.cbs", "cbs_timeout", "abc");

		assertThrows(NumberFormatException.class, () -> service.init());
	}

	// ------------------------- processOnusGroup: google, non credit card -------------------------

	@Test
	void googleMux_nonCreditCard_usesCreditPoolAndGoogleCbsFlow() throws Exception {
		p2aTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, "P2A");
		when(axisHandler.getP2AOnusReq("P2A", p2aTrace, "111", "222", "10", "")).thenReturn(isoMsg);

		service.processOnusGroup(p2aReq);

		verify(tranLog).setCbsMuxName("GOOGLEMUX");
		assertSame(isoMsg, p2aTrace.contextMap.get("DEBIT_ISOMSG"));
		assertEquals("GOOGLEMUX", p2aTrace.contextMap.get("NEW_FINACLE_MUX_NAME"));
		verify(cbsRequestService).processDebitReqToCBS(isoMsg, "GOOGLEMUX", 60L, p2aReq, "CBSGOOGLE");
		verify(cbsRequestService, never()).processReqToCBS(any(), any(), any(), any());
	}

	@Test
	void googleMux_paymentServiceTypeNull_treatedAsNonCreditCard() throws Exception {
		when(axisHandler.getP2AOnusReq(any(), any(), any(), any(), any(), any())).thenReturn(isoMsg);

		service.processOnusGroup(p2aReq);

		verify(cbsRequestService).processDebitReqToCBS(isoMsg, "GOOGLEMUX", 60L, p2aReq, "CBSGOOGLE");
	}

	@Test
	void googleMux_muxNameComparisonIsCaseInsensitive() throws Exception {
		when(sp.getTargetMux()).thenReturn("googlemux");
		when(axisHandler.getP2AOnusReq(any(), any(), any(), any(), any(), any())).thenReturn(isoMsg);

		service.processOnusGroup(p2aReq);

		verify(cbsRequestService).processDebitReqToCBS(eq(isoMsg), eq("GOOGLEMUX"), eq(60L), eq(p2aReq),
				eq("CBSGOOGLE"));
	}

	// ------------------------- processOnusGroup: google, credit card, new finacle -------------------------

	@Test
	void googleMux_creditCard_newFinacle_usesIntraPoolAndCcTimeout() throws Exception {
		p2aTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.CREDITCARD);
		p2aTrace.contextMap.put("FINACLETYPE", "NEWFINACLE");
		when(axisHandler.getP2AOnusReq("P2A", p2aTrace, "111", "222", "", "POOL")).thenReturn(isoMsg);

		service.processOnusGroup(p2aReq);

		verify(tranLog).setCbsMuxName("GOOGLEMUX");
		assertSame(isoMsg, p2aTrace.contextMap.get("DEBIT_ISOMSG"));
		assertEquals("GOOGLEMUX", p2aTrace.contextMap.get("NEW_FINACLE_MUX_NAME"));
		verify(cbsRequestService).processDebitReqToCBS(isoMsg, "GOOGLEMUX", 30L, p2aReq, "CBSFINACALE");
	}

	@Test
	void googleMux_creditCard_newFinacle_isCaseInsensitive() throws Exception {
		p2aTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.CREDITCARD.toLowerCase());
		p2aTrace.contextMap.put("FINACLETYPE", "newfinacle");
		when(axisHandler.getP2AOnusReq(any(), any(), any(), any(), any(), any())).thenReturn(isoMsg);

		service.processOnusGroup(p2aReq);

		verify(cbsRequestService).processDebitReqToCBS(isoMsg, "GOOGLEMUX", 30L, p2aReq, "CBSFINACALE");
	}

	// ------------------------- processOnusGroup: default (old finacle / non-google) -------------------------

	@Test
	void googleMux_creditCard_oldFinacle_fallsToDefaultBranch() throws Exception {
		p2aTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.CREDITCARD);
		p2aTrace.contextMap.put("FINACLETYPE", "OLDFINACLE");
		p2aTrace.contextMap.put("LOB", "RETAIL");
		when(axisHandler.prepareP2aOnUsReq(p2aTrace, "111", "222", "p2a", "RETAIL")).thenReturn(isoMsg);

		service.processOnusGroup(p2aReq);

		verify(tranLog).setCbsMuxName("GOOGLEMUX");
		verify(cbsRequestService).processReqToCBS(isoMsg, "GOOGLEMUX", 60L, p2aReq);
		verify(cbsRequestService, never()).processDebitReqToCBS(any(), any(), any(), any(), any());
	}

	@Test
	void googleMux_creditCard_finacleTypeMissing_fallsToDefaultBranch() throws Exception {
		p2aTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.CREDITCARD);
		when(axisHandler.prepareP2aOnUsReq(any(), any(), any(), any(), any())).thenReturn(isoMsg);

		service.processOnusGroup(p2aReq);

		verify(cbsRequestService).processReqToCBS(isoMsg, "GOOGLEMUX", 60L, p2aReq);
	}

	@Test
	void googleMux_creditCard_blankFinacleType_fallsToDefaultBranch() throws Exception {
		p2aTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.CREDITCARD);
		p2aTrace.contextMap.put("FINACLETYPE", "   ");
		when(axisHandler.prepareP2aOnUsReq(any(), any(), any(), any(), any())).thenReturn(isoMsg);

		service.processOnusGroup(p2aReq);

		verify(cbsRequestService).processReqToCBS(isoMsg, "GOOGLEMUX", 60L, p2aReq);
	}

	@Test
	void nonGoogleMux_usesOldFinacleRequestWithLob() throws Exception {
		when(sp.getTargetMux()).thenReturn("POOLMUX");
		p2aTrace.contextMap.put("LOB", "RETAIL");
		when(axisHandler.prepareP2aOnUsReq(p2aTrace, "111", "222", "p2a", "RETAIL")).thenReturn(isoMsg);

		service.processOnusGroup(p2aReq);

		verify(tranLog).setCbsMuxName("POOLMUX");
		verify(cbsRequestService).processReqToCBS(isoMsg, "POOLMUX", 60L, p2aReq);
		verify(axisHandler, never()).getP2AOnusReq(any(), any(), any(), any(), any(), any());
	}

	@Test
	void nonGoogleMux_lobMissing_passesNullLob() throws Exception {
		when(sp.getTargetMux()).thenReturn("POOLMUX");
		when(axisHandler.prepareP2aOnUsReq(p2aTrace, "111", "222", "p2a", null)).thenReturn(isoMsg);

		service.processOnusGroup(p2aReq);

		verify(cbsRequestService).processReqToCBS(isoMsg, "POOLMUX", 60L, p2aReq);
	}

	// ------------------------- processOnusGroup: errors -------------------------

	@Test
	void processOnusGroup_serviceProviderMissing_publishesSystemMalfunction() {
		p2aTrace.contextMap.remove(ReqTraceFields.SERVICEPROVIDER);
		doNothing().when(service).publishP2AResponse(anyString(), anyString(), any());

		service.processOnusGroup(p2aReq);

		verify(service).publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, p2aReq);
		verify(cbsRequestService, never()).processReqToCBS(any(), any(), any(), any());
	}

	@Test
	void processOnusGroup_targetMuxNull_publishesSystemMalfunction() {
		when(sp.getTargetMux()).thenReturn(null);
		doNothing().when(service).publishP2AResponse(anyString(), anyString(), any());

		service.processOnusGroup(p2aReq);

		verify(service).publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, p2aReq);
	}

	@Test
	void processOnusGroup_handlerThrows_publishesSystemMalfunction() throws Exception {
		when(axisHandler.getP2AOnusReq(any(), any(), any(), any(), any(), any()))
				.thenThrow(new RuntimeException("boom"));
		doNothing().when(service).publishP2AResponse(anyString(), anyString(), any());

		service.processOnusGroup(p2aReq);

		verify(service).publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, p2aReq);
		verify(cbsRequestService, never()).processDebitReqToCBS(any(), any(), any(), any(), any());
	}

	@Test
	void processOnusGroup_cbsRequestThrows_publishesSystemMalfunction() throws Exception {
		when(sp.getTargetMux()).thenReturn("POOLMUX");
		when(axisHandler.prepareP2aOnUsReq(any(), any(), any(), any(), any())).thenReturn(isoMsg);
		org.mockito.Mockito.doThrow(new RuntimeException("cbs down")).when(cbsRequestService)
				.processReqToCBS(any(), any(), any(), any());
		doNothing().when(service).publishP2AResponse(anyString(), anyString(), any());

		service.processOnusGroup(p2aReq);

		verify(service).publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, p2aReq);
	}

	// ------------------------- processP2POnusGroup -------------------------

	@Test
	void p2pOnusGroup_buildsRequestAndSendsToCbs() throws Exception {
		when(sp.getTargetMux()).thenReturn("POOLMUX");
		when(axisHandler.getP2POnusReq("p2p", p2pTrace, "REMACC")).thenReturn(isoMsg);

		service.processP2POnusGroup(p2pReq);

		verify(tranLog).setCbsMuxName("POOLMUX");
		verify(cbsRequestService).processP2PReqToCBS(isoMsg, "POOLMUX", 60L, p2pReq);
	}

	@Test
	void p2pOnusGroup_usesServiceProviderMuxNameEvenForGoogleMux() throws Exception {
		when(axisHandler.getP2POnusReq(any(), any(), any())).thenReturn(isoMsg);

		service.processP2POnusGroup(p2pReq);

		verify(cbsRequestService).processP2PReqToCBS(isoMsg, "GOOGLEMUX", 60L, p2pReq);
	}

	@Test
	void p2pOnusGroup_serviceProviderMissing_publishesSystemMalfunction() {
		p2pTrace.contextMap.remove(ReqTraceFields.SERVICEPROVIDER);
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());

		service.processP2POnusGroup(p2pReq);

		verify(service).publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, p2pReq);
		verify(cbsRequestService, never()).processP2PReqToCBS(any(), any(), any(), any());
	}

	@Test
	void p2pOnusGroup_handlerThrows_publishesSystemMalfunction() throws Exception {
		when(axisHandler.getP2POnusReq(any(), any(), any())).thenThrow(new RuntimeException("boom"));
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());

		service.processP2POnusGroup(p2pReq);

		verify(service).publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, p2pReq);
	}

	@Test
	void p2pOnusGroup_cbsRequestThrows_publishesSystemMalfunction() throws Exception {
		when(axisHandler.getP2POnusReq(any(), any(), any())).thenReturn(isoMsg);
		org.mockito.Mockito.doThrow(new RuntimeException("cbs down")).when(cbsRequestService)
				.processP2PReqToCBS(any(), any(), any(), any());
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());

		service.processP2POnusGroup(p2pReq);

		verify(service).publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, p2pReq);
	}
}