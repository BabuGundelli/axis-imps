package olivecrypto.imps.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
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

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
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

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class CBSRequestServiceTest {

	private static final String FINKILL_MSG = "INTERNAL PROCESS DECLINED BY FINKILL";

	@Mock AxisHandler axisHandler;
	@Mock(answer = Answers.RETURNS_DEEP_STUBS) PropertyService propertyService;
	@Mock ImpsCbsResponseHandler cbsResponseHandler;
	@Mock CbsResponseCodeMapService cbsResponseCodeMapService;
	@Mock GetServiceCharge getServiceCharge;
	@Mock FinKillService finKillService;
	@Mock MUX mux;
	@Mock ISOMsg request;

	CBSRequestService service;
	P2AOutwardRequest p2aReq;
	P2POutwardRequest p2pReq;
	IMPSReqTrace p2aTrace;
	IMPSReqTrace p2pTrace;
	MockedStatic<QMUX> qmux;

	@BeforeEach
	void setUp() throws Exception {
		service = spy(new CBSRequestService(axisHandler, propertyService, cbsResponseHandler,
				cbsResponseCodeMapService, getServiceCharge, finKillService));

		p2aTrace = newTrace("P2AREQPAY");
		p2aReq = new P2AOutwardRequest();
		p2aReq.reqTrace = p2aTrace;

		p2pTrace = newTrace("P2PREQPAY");
		p2pReq = new P2POutwardRequest();
		p2pReq.reqTrace = p2pTrace;

		stubProp("outward.fin", "offus.fin.kill.enable", "false");
		stubProp("outward.fin", "onus.fin.kill.enable", "false");

		qmux = mockStatic(QMUX.class);
		qmux.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

		doNothing().when(service).publishP2AResponse(anyString(), anyString(), any());
		doNothing().when(service).publishP2PResponse(anyString(), anyString(), any());
	}

	@AfterEach
	void tearDown() {
		qmux.close();
	}

	private IMPSReqTrace newTrace(String api) {
		IMPSReqTrace t = mock(IMPSReqTrace.class);
		t.contextMap = new HashMap<>();
		t.apiName = api;
		t.txnId = "TXN1";
		t.responsecode = "05";
		return t;
	}

	private void stubProp(String source, String name, String value) {
		when(propertyService.findBySourceAndPropertyName(source, name).getPropertyValue()).thenReturn(value);
	}

	private ISOResponseListener captureListener() throws Exception {
		ArgumentCaptor<ISOResponseListener> captor = ArgumentCaptor.forClass(ISOResponseListener.class);
		verify(mux).request(eq(request), eq(5000L), captor.capture(), eq(request));
		return captor.getValue();
	}

	private ISOMsg response(String rc) {
		ISOMsg res = mock(ISOMsg.class);
		when(res.getString(39)).thenReturn(rc);
		return res;
	}

	private void muxNotFound() {
		qmux.when(() -> QMUX.getMUX("MUX1")).thenThrow(new NotFoundException("not found"));
	}

	private void muxRequestFails() throws Exception {
		doThrow(new ISOException("iso")).when(mux).request(any(ISOMsg.class), anyLong(),
				any(ISOResponseListener.class), any());
	}

	// ========================= processP2AReqToCBS =========================

	@Test
	void p2aReqToCbs_sendsRequestAndRecordsTrace() throws Exception {
		service.processP2AReqToCBS(request, "MUX1", 5000L, p2aReq);

		verify(p2aTrace).addNewEntry("DEBIT_REQ_TO_CBS");
		captureListener();
		verify(finKillService, never()).checkFinKill(any());
	}

	@Test
	void p2aReqToCbs_finKillEnabledAndTriggered_declinesWithoutCbsCall() throws Exception {
		stubProp("outward.fin", "offus.fin.kill.enable", "true");
		when(finKillService.checkFinKill(p2aTrace)).thenReturn(true);

		service.processP2AReqToCBS(request, "MUX1", 5000L, p2aReq);

		verify(service).publishP2AResponse("05", FINKILL_MSG, p2aReq);
		verify(mux, never()).request(any(), anyLong(), any(), any());
	}

	@Test
	void p2aReqToCbs_finKillEnabledButNotTriggered_continues() throws Exception {
		stubProp("outward.fin", "offus.fin.kill.enable", "true");
		when(finKillService.checkFinKill(p2aTrace)).thenReturn(false);

		service.processP2AReqToCBS(request, "MUX1", 5000L, p2aReq);

		verify(finKillService).checkFinKill(p2aTrace);
		captureListener();
	}

	@Test
	void p2aReqToCbs_responseReceived_delegatesToOffUsHandler() throws Exception {
		service.processP2AReqToCBS(request, "MUX1", 5000L, p2aReq);
		ISOResponseListener listener = captureListener();
		ISOMsg res = response("000");

		listener.responseReceived(res, null);

		verify(p2aTrace).addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
		assertEquals("000", p2aTrace.cbsRc);
		verify(axisHandler).getCbsDetailsDetails(any());
		verify(cbsResponseHandler).processP2AOffUsCbsResponse(res, p2aReq, request);
	}

	@Test
	void p2aReqToCbs_expired_publishesIssuerInoperative() throws Exception {
		service.processP2AReqToCBS(request, "MUX1", 5000L, p2aReq);
		ISOResponseListener listener = captureListener();

		listener.expired(null);

		verify(p2aTrace).addNewEntry("CBS_RESPONSE_EXPIRED");
		assertEquals(ResultCode.TIMEOUT, p2aTrace.responsecode);
		verify(service).publishP2AResponse(ResultCode.ISSUER_INOPERATIVE, ReqTraceFields.TIMEOUT, p2aReq);
	}

	@Test
	void p2aReqToCbs_muxNotFound_publishesNf() {
		muxNotFound();

		service.processP2AReqToCBS(request, "MUX1", 5000L, p2aReq);

		assertEquals(ResultCode.TIMEOUT, p2aTrace.contextMap.get(ReqTraceFields.RC));
		verify(service).publishP2AResponse("NF", "CBS MUX Not Found", p2aReq);
	}

	@Test
	void p2aReqToCbs_isoExceptionOnRequest_publishesNf() throws Exception {
		muxRequestFails();

		service.processP2AReqToCBS(request, "MUX1", 5000L, p2aReq);

		assertEquals(ResultCode.TIMEOUT, p2aTrace.contextMap.get(ReqTraceFields.RC));
		verify(service).publishP2AResponse("NF", "CBS MUX Not Found", p2aReq);
	}

	// ========================= processReqToCBS =========================

	@Test
	void reqToCbs_sendsRequestAndRecordsTrace() throws Exception {
		service.processReqToCBS(request, "MUX1", 5000L, p2aReq);

		verify(p2aTrace).addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
		captureListener();
	}

	@Test
	void reqToCbs_usesOnusFinKillProperty_andDeclinesWhenTriggered() throws Exception {
		stubProp("outward.fin", "onus.fin.kill.enable", "true");
		when(finKillService.checkFinKill(p2aTrace)).thenReturn(true);

		service.processReqToCBS(request, "MUX1", 5000L, p2aReq);

		verify(service).publishP2AResponse("05", FINKILL_MSG, p2aReq);
		verify(mux, never()).request(any(), anyLong(), any(), any());
	}

	@Test
	void reqToCbs_offusFinKillPropertyDoesNotAffectOnusFlow() throws Exception {
		stubProp("outward.fin", "offus.fin.kill.enable", "true");

		service.processReqToCBS(request, "MUX1", 5000L, p2aReq);

		verify(finKillService, never()).checkFinKill(any());
		captureListener();
	}

	@Test
	void reqToCbs_responseReceived_delegatesToCbsResponseHandler() throws Exception {
		service.processReqToCBS(request, "MUX1", 5000L, p2aReq);
		ISOResponseListener listener = captureListener();
		ISOMsg res = response("000");

		listener.responseReceived(res, null);

		assertEquals("000", p2aTrace.cbsRc);
		verify(axisHandler).getCbsDetailsDetails(any());
		verify(cbsResponseHandler).processCbsResponse(res, p2aReq, request);
	}

	@Test
	void reqToCbs_expired_p2aOutwardPaymentType_publishesR91() throws Exception {
		p2aTrace.contextMap.put("PAYMENTTYPE", "P2AOUTWARD");
		service.processReqToCBS(request, "MUX1", 5000L, p2aReq);
		ISOResponseListener listener = captureListener();

		listener.expired(null);

		assertEquals(ResultCode.TIMEOUT, p2aTrace.responsecode);
		verify(service).publishP2AResponse("R91", ReqTraceFields.TIMEOUT, p2aReq);
	}

	@Test
	void reqToCbs_expired_otherPaymentType_publishes91() throws Exception {
		p2aTrace.contextMap.put("PAYMENTTYPE", "P2A");
		service.processReqToCBS(request, "MUX1", 5000L, p2aReq);
		ISOResponseListener listener = captureListener();

		listener.expired(null);

		verify(service).publishP2AResponse("91", ReqTraceFields.TIMEOUT, p2aReq);
	}

	@Test
	void reqToCbs_expired_noPaymentType_publishes91() throws Exception {
		service.processReqToCBS(request, "MUX1", 5000L, p2aReq);
		ISOResponseListener listener = captureListener();

		listener.expired(null);

		verify(service).publishP2AResponse("91", ReqTraceFields.TIMEOUT, p2aReq);
	}

	@Test
	void reqToCbs_muxNotFound_publishesNf() {
		muxNotFound();

		service.processReqToCBS(request, "MUX1", 5000L, p2aReq);

		assertEquals(ResultCode.TIMEOUT, p2aTrace.contextMap.get(ReqTraceFields.RC));
		verify(service).publishP2AResponse("NF", "CBS MUX Not Found", p2aReq);
	}

	@Test
	void reqToCbs_isoExceptionOnRequest_publishesNf() throws Exception {
		muxRequestFails();

		service.processReqToCBS(request, "MUX1", 5000L, p2aReq);

		verify(service).publishP2AResponse("NF", "CBS MUX Not Found", p2aReq);
	}

	@Test
	void reqToCbs_unexpectedExceptionIsNotCaught() {
		stubProp("outward.fin", "onus.fin.kill.enable", "true");
		when(finKillService.checkFinKill(p2aTrace)).thenThrow(new IllegalStateException("boom"));

		assertThrows(IllegalStateException.class,
				() -> service.processReqToCBS(request, "MUX1", 5000L, p2aReq));
	}

	// ========================= processDebitReqToCBS =========================

	@Test
	void debitReqToCbs_sendsRequestAndRecordsTrace() throws Exception {
		service.processDebitReqToCBS(request, "MUX1", 5000L, p2aReq, "CBSGOOGLE");

		verify(p2aTrace).addNewEntry("SEND_DEBIT_REQ_TO_CBS");
		captureListener();
	}

	@Test
	void debitReqToCbs_finKillTriggered_declines() throws Exception {
		stubProp("outward.fin", "onus.fin.kill.enable", "true");
		when(finKillService.checkFinKill(p2aTrace)).thenReturn(true);

		service.processDebitReqToCBS(request, "MUX1", 5000L, p2aReq, "CBSGOOGLE");

		verify(service).publishP2AResponse("05", FINKILL_MSG, p2aReq);
		verify(mux, never()).request(any(), anyLong(), any(), any());
	}

	@Test
	void debitReqToCbs_responseReceived_passesPoolTypeToHandler() throws Exception {
		service.processDebitReqToCBS(request, "MUX1", 5000L, p2aReq, "CBSFINACALE");
		ISOResponseListener listener = captureListener();
		ISOMsg res = response("000");

		listener.responseReceived(res, null);

		assertEquals("000", p2aTrace.cbsRc);
		verify(cbsResponseHandler).processCbsDebitResponse(res, p2aReq, request, "CBSFINACALE");
	}

	@Test
	void debitReqToCbs_expired_publishesR91() throws Exception {
		service.processDebitReqToCBS(request, "MUX1", 5000L, p2aReq, "CBSGOOGLE");
		ISOResponseListener listener = captureListener();

		listener.expired(null);

		assertEquals("R91", p2aTrace.responsecode);
		verify(service).publishP2AResponse("R91", ReqTraceFields.TIMEOUT, p2aReq);
	}

	@Test
	void debitReqToCbs_muxNotFound_setsRcNfAndPublishesNf() {
		muxNotFound();

		service.processDebitReqToCBS(request, "MUX1", 5000L, p2aReq, "CBSGOOGLE");

		assertEquals("NF", p2aTrace.contextMap.get(ReqTraceFields.RC));
		verify(service).publishP2AResponse("NF", "CBS MUX Not Found", p2aReq);
	}

	@Test
	void debitReqToCbs_isoExceptionOnRequest_publishesNf() throws Exception {
		muxRequestFails();

		service.processDebitReqToCBS(request, "MUX1", 5000L, p2aReq, "CBSGOOGLE");

		assertEquals("NF", p2aTrace.contextMap.get(ReqTraceFields.RC));
		verify(service).publishP2AResponse("NF", "CBS MUX Not Found", p2aReq);
	}

	// ========================= processP2PReqToCBS =========================

	@Test
	void p2pReqToCbs_sendsRequestWithoutFinKillCheck() throws Exception {
		service.processP2PReqToCBS(request, "MUX1", 5000L, p2pReq);

		verify(p2pTrace).addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
		verify(finKillService, never()).checkFinKill(any());
		captureListener();
	}

	@Test
	void p2pReqToCbs_responseReceived_delegatesToP2PHandler() throws Exception {
		service.processP2PReqToCBS(request, "MUX1", 5000L, p2pReq);
		ISOResponseListener listener = captureListener();
		ISOMsg res = response("000");

		listener.responseReceived(res, null);

		assertEquals("000", p2pTrace.cbsRc);
		verify(axisHandler).getCbsDetailsDetails(any());
		verify(cbsResponseHandler).processP2PCbsResponse(res, p2pReq, request);
	}

	@Test
	void p2pReqToCbs_expired_publishesIssuerInoperative() throws Exception {
		service.processP2PReqToCBS(request, "MUX1", 5000L, p2pReq);
		ISOResponseListener listener = captureListener();

		listener.expired(null);

		assertEquals(ResultCode.TIMEOUT, p2pTrace.responsecode);
		verify(service).publishP2PResponse(ResultCode.ISSUER_INOPERATIVE, ReqTraceFields.TIMEOUT, p2pReq);
	}

	@Test
	void p2pReqToCbs_muxNotFound_publishesNf() {
		muxNotFound();

		service.processP2PReqToCBS(request, "MUX1", 5000L, p2pReq);

		assertEquals(ResultCode.TIMEOUT, p2pTrace.contextMap.get(ReqTraceFields.RC));
		verify(service).publishP2PResponse("NF", "CBS MUX Not Found", p2pReq);
	}

	@Test
	void p2pReqToCbs_isoExceptionOnRequest_publishesNf() throws Exception {
		muxRequestFails();

		service.processP2PReqToCBS(request, "MUX1", 5000L, p2pReq);

		verify(service).publishP2PResponse("NF", "CBS MUX Not Found", p2pReq);
	}

	// ========================= processP2POffusDebitToCBS =========================

	@Test
	void p2pOffusDebit_sendsRequestAndRecordsTrace() throws Exception {
		service.processP2POffusDebitToCBS(request, "MUX1", 5000L, p2pReq);

		verify(p2pTrace).addNewEntry("SEND_DEBIT_REQ_TO_CBS");
		verify(finKillService, never()).checkFinKill(any());
		captureListener();
	}

	@Test
	void p2pOffusDebit_finKillTriggered_declinesWithoutCbsCall() throws Exception {
		stubProp("outward.fin", "offus.fin.kill.enable", "true");
		when(finKillService.checkFinKill(p2pTrace)).thenReturn(true);

		service.processP2POffusDebitToCBS(request, "MUX1", 5000L, p2pReq);

		verify(service).publishP2PResponse("05", FINKILL_MSG, p2pReq);
		verify(mux, never()).request(any(), anyLong(), any(), any());
	}

	@Test
	void p2pOffusDebit_finKillEnabledButNotTriggered_continues() throws Exception {
		stubProp("outward.fin", "offus.fin.kill.enable", "true");
		when(finKillService.checkFinKill(p2pTrace)).thenReturn(false);

		service.processP2POffusDebitToCBS(request, "MUX1", 5000L, p2pReq);

		captureListener();
	}

	@Test
	void p2pOffusDebit_responseReceived_delegatesToOffUsHandler() throws Exception {
		service.processP2POffusDebitToCBS(request, "MUX1", 5000L, p2pReq);
		ISOResponseListener listener = captureListener();
		ISOMsg res = response("000");

		listener.responseReceived(res, null);

		assertEquals("000", p2pTrace.cbsRc);
		verify(cbsResponseHandler).processP2POffUsCbsResponse(res, p2pReq, request);
	}

	@Test
	void p2pOffusDebit_expired_publishesIssuerInoperative() throws Exception {
		service.processP2POffusDebitToCBS(request, "MUX1", 5000L, p2pReq);
		ISOResponseListener listener = captureListener();

		listener.expired(null);

		assertEquals(ResultCode.TIMEOUT, p2pTrace.responsecode);
		verify(service).publishP2PResponse(ResultCode.ISSUER_INOPERATIVE, ReqTraceFields.TIMEOUT, p2pReq);
	}

	@Test
	void p2pOffusDebit_muxNotFound_setsRcIssuerInoperativeAndPublishesNf() {
		muxNotFound();

		service.processP2POffusDebitToCBS(request, "MUX1", 5000L, p2pReq);

		assertEquals(ResultCode.ISSUER_INOPERATIVE, p2pTrace.contextMap.get(ReqTraceFields.RC));
		verify(service).publishP2PResponse("NF", "CBS MUX Not Found", p2pReq);
	}

	@Test
	void p2pOffusDebit_isoExceptionOnRequest_publishesNf() throws Exception {
		muxRequestFails();

		service.processP2POffusDebitToCBS(request, "MUX1", 5000L, p2pReq);

		assertEquals(ResultCode.ISSUER_INOPERATIVE, p2pTrace.contextMap.get(ReqTraceFields.RC));
		verify(service).publishP2PResponse("NF", "CBS MUX Not Found", p2pReq);
	}
}