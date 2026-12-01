
package olivecrypto.imps.udir.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.HashMap;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.CreateIMPSTranLogService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.freshcredit.service.FreshCreditHandlerService;
import olivecrypto.imps.freshcredit.service.FreshRequestToCBSService;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.service.PaymentPostingService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class InwardUdirCheckStatusServiceTest {

	@Mock
	private PrepareAndSendRespChkTxnService checkStatusResponseService;

	@Mock
	private TranLogService tranLogService;

	@Mock
	private AxisHandler axisHandler;

	@Mock
	private PropertyService propertyService;

	@Mock
	private PropertyService propertyConfigService;

	@Mock
	private CbsResponseCodeMapService cbsResponseCodeMapService;

	@Mock
	private CreateIMPSTranLogService createIMPSTranLogService;

	@Mock
	private FreshCreditHandlerService freshCreditHandlerService;

	@Mock
	private FreshRequestToCBSService freshRequestToCBSService;

	@Mock
	private PaymentPostingService paymentPostingService;

	private InwardUdirCheckStatusService service;

	private ReqChkTxnData req;

	private IMPSReqTrace trace;

	@BeforeEach
	void setUp() {
		service = new InwardUdirCheckStatusService(checkStatusResponseService, tranLogService, axisHandler,
				propertyService, cbsResponseCodeMapService, createIMPSTranLogService, freshCreditHandlerService,
				freshRequestToCBSService, propertyConfigService, paymentPostingService);

		ReflectionTestUtils.setField(service, "udirdisputediasable", false);

		req = new ReqChkTxnData();
		req.txn = new Txn();
		req.txn.setOrgTxnId("ORG_TXN_123");
		req.txn.setOrgRrn("123456789012");

		trace = new IMPSReqTrace("CHKTXN", "TXN456");
		trace.contextMap = new HashMap<>();
		req.impsReqTrace = trace;

		setTransactionTimestamp(OffsetDateTime.now().toString());
	}

	// ---------------------------------------------------------
	// AUTO UPDATE STATUS CHECK
	// ---------------------------------------------------------

	@Test
	void processAutoUpdateStatusCheck_whenDisabled_shouldPrepareFailureResponse() {
		ReflectionTestUtils.setField(service, "udirdisputediasable", true);

		service.processAutoUpdateStatusCheck(req);

		verify(checkStatusResponseService).prepareUdirRespChkTxn(req);
		verify(tranLogService, never()).findByRrnAndTxnid(anyString(), anyString());
	}

	@Test
	void processAutoUpdateStatusCheck_whenTransactionNotFoundAndDateNotAllowed() {
		when(tranLogService.findByRrnAndTxnid(anyString(), anyString())).thenReturn(null);

		setTransactionTimestamp(OffsetDateTime.now().minusDays(1).toString());

		service.processAutoUpdateStatusCheck(req);

		verify(createIMPSTranLogService, never()).createNewTranLog(any());
		verify(freshCreditHandlerService, never()).processfreshCredit(any(), any());
	}

	@Test
	void processAutoUpdateStatusCheck_whenTransactionNotFound_shouldProcessFreshCredit() {
		TranLog savedTranLog = new TranLog();

		when(tranLogService.findByRrnAndTxnid(anyString(), anyString())).thenReturn(null);
		when(propertyService.findBySourceAndPropertyName("UDIR", "udir.processtime")).thenReturn(property("23:59:59"));
		when(createIMPSTranLogService.createNewTranLog(req)).thenReturn(savedTranLog);
		when(tranLogService.save(any(TranLog.class))).thenReturn(savedTranLog);

		service.processAutoUpdateStatusCheck(req);

		verify(createIMPSTranLogService).createNewTranLog(req);
		verify(tranLogService).save(savedTranLog);
		verify(freshCreditHandlerService).processfreshCredit(eq(req), any(UdirVo.class));
	}

	@Test
	void processAutoUpdateStatusCheck_whenExistingTransactionSuccessfulByAuxRc() {
		TranLog tranLog = new TranLog();
		tranLog.setAuxrc(ResultCode.TXN_SUCESS);

		when(tranLogService.findByRrnAndTxnid(anyString(), anyString())).thenReturn(tranLog);

		service.processAutoUpdateStatusCheck(req);

		verify(checkStatusResponseService).prepareUdirRespChkTxn(req);
	}

	@Test
	void processAutoUpdateStatusCheck_whenExistingTransactionSuccessfulByResponseCode() {
		TranLog tranLog = new TranLog();
		tranLog.setAuxrc("05");
		tranLog.setResponsecode(ResultCode.TXN_SUCESS);

		when(tranLogService.findByRrnAndTxnid(anyString(), anyString())).thenReturn(tranLog);

		service.processAutoUpdateStatusCheck(req);

		verify(checkStatusResponseService).prepareUdirRespChkTxn(req);
	}

	@Test
	void processAutoUpdateStatusCheck_whenExistingTransactionFailed() {
		TranLog tranLog = new TranLog();
		tranLog.setAuxrc("05");
		tranLog.setResponsecode("05");

		when(tranLogService.findByRrnAndTxnid(anyString(), anyString())).thenReturn(tranLog);

		service.processAutoUpdateStatusCheck(req);

		verify(checkStatusResponseService).prepareUdirRespChkTxn(req);
	}

	@Test
	void processAutoUpdateStatusCheck_whenStatusIsTimeout_shouldSendCbsRequest() throws Exception {
		TranLog tranLog = pendingTranLog();

		when(tranLogService.findByRrnAndTxnid(anyString(), anyString())).thenReturn(tranLog);
		when(axisHandler.prepareEnquiryRequest(req)).thenReturn(new ISOMsg());

		ArgumentCaptor<ISOResponseListener> captor = ArgumentCaptor.forClass(ISOResponseListener.class);

		try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {
			MUX mux = mock(MUX.class);
			mockedQMUX.when(() -> QMUX.getMUX("CBS-MUX")).thenReturn(mux);

			service.processAutoUpdateStatusCheck(req);

			verify(mux).request(any(ISOMsg.class), eq(30000L), captor.capture(), any());

			assertNotNull(captor.getValue());
			captor.getValue().expired(null);
		}

		verify(axisHandler).prepareEnquiryRequest(req);
		verify(checkStatusResponseService).prepareUdirRespChkTxn(req);
	}

	@Test
	void processAutoUpdateStatusCheck_whenCbsReturnsSuccess() throws Exception {
		TranLog tranLog = pendingTranLog();

		CBSResponseCode responseCode = new CBSResponseCode();
		responseCode.setImpsrc(ResultCode.APPROVED);
		responseCode.setAdjFlag("TCC");
		responseCode.setAdjCode("102");

		when(cbsResponseCodeMapService.findByCbsRc("000")).thenReturn(responseCode);

		invokeAutoUpdateCbsResponse(tranLog, "000");

		verify(checkStatusResponseService).prepareUdirRespChkTxn(req);
		assertEquals(ResultCode.APPROVED, tranLog.getAuxrc());
	}

	@Test
	void processAutoUpdateStatusCheck_whenCbsReturnsAccountBlocked() throws Exception {
		TranLog tranLog = pendingTranLog();

		CBSResponseCode responseCode = new CBSResponseCode();
		responseCode.setImpsrc(ResultCode.ACCOUNT_BLOCKED);

		when(cbsResponseCodeMapService.findByCbsRc("M3")).thenReturn(responseCode);

		invokeAutoUpdateCbsResponse(tranLog, "M3");

		verify(checkStatusResponseService).prepareUdirRespChkTxn(req);
		assertEquals(ResultCode.ACCOUNT_BLOCKED, tranLog.getAuxrc());
	}

	@Test
	void processAutoUpdateStatusCheck_whenCbsReturnsTimeout() throws Exception {
		TranLog tranLog = pendingTranLog();

		CBSResponseCode responseCode = new CBSResponseCode();
		responseCode.setImpsrc(ResultCode.TIMEOUT);

		when(cbsResponseCodeMapService.findByCbsRc("091")).thenReturn(responseCode);

		invokeAutoUpdateCbsResponse(tranLog, "091");

		verify(checkStatusResponseService).prepareUdirRespChkTxn(req);
		assertEquals(ResultCode.TIMEOUT, tranLog.getAuxrc());
	}

	@Test
	void processAutoUpdateStatusCheck_whenCbsReturnsOtherFailure() throws Exception {
		TranLog tranLog = pendingTranLog();

		CBSResponseCode responseCode = new CBSResponseCode();
		responseCode.setImpsrc("05");

		when(cbsResponseCodeMapService.findByCbsRc("999")).thenReturn(responseCode);

		invokeAutoUpdateCbsResponse(tranLog, "999");

		verify(checkStatusResponseService).prepareUdirRespChkTxn(req);
		assertEquals("05", tranLog.getAuxrc());
	}

	@Test
	void processAutoUpdateStatusCheck_whenCbsMappingIsNull_shouldHandleException() throws Exception {
		TranLog tranLog = pendingTranLog();

		when(cbsResponseCodeMapService.findByCbsRc("000")).thenReturn(null);

		invokeAutoUpdateCbsResponse(tranLog, "000");

		verify(checkStatusResponseService, never()).prepareUdirRespChkTxn(req);
	}

	@Test
	void processAutoUpdateStatusCheck_whenCbsResponseIsNull() throws Exception {
		TranLog tranLog = pendingTranLog();

		when(tranLogService.findByRrnAndTxnid(anyString(), anyString())).thenReturn(tranLog);
		when(axisHandler.prepareEnquiryRequest(req)).thenReturn(new ISOMsg());

		ArgumentCaptor<ISOResponseListener> captor = ArgumentCaptor.forClass(ISOResponseListener.class);

		try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {
			MUX mux = mock(MUX.class);
			mockedQMUX.when(() -> QMUX.getMUX("CBS-MUX")).thenReturn(mux);

			service.processAutoUpdateStatusCheck(req);

			verify(mux).request(any(ISOMsg.class), eq(30000L), captor.capture(), any());

			captor.getValue().responseReceived(null, null);
		}

		verify(checkStatusResponseService).prepareUdirRespChkTxn(req);
	}

	@Test
	void processAutoUpdateStatusCheck_whenCbsRequestExpires() throws Exception {
		TranLog tranLog = pendingTranLog();

		when(tranLogService.findByRrnAndTxnid(anyString(), anyString())).thenReturn(tranLog);
		when(axisHandler.prepareEnquiryRequest(req)).thenReturn(new ISOMsg());

		ArgumentCaptor<ISOResponseListener> captor = ArgumentCaptor.forClass(ISOResponseListener.class);

		try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {
			MUX mux = mock(MUX.class);
			mockedQMUX.when(() -> QMUX.getMUX("CBS-MUX")).thenReturn(mux);

			service.processAutoUpdateStatusCheck(req);

			verify(mux).request(any(ISOMsg.class), eq(30000L), captor.capture(), any());

			captor.getValue().expired(null);
		}

		verify(checkStatusResponseService).prepareUdirRespChkTxn(req);
	}

	@Test
	void processAutoUpdateStatusCheck_whenAxisThrowsIsoException() throws Exception {
		TranLog tranLog = pendingTranLog();

		when(tranLogService.findByRrnAndTxnid(anyString(), anyString())).thenReturn(tranLog);
		when(axisHandler.prepareEnquiryRequest(req)).thenThrow(new ISOException("CBS request error"));

		service.processAutoUpdateStatusCheck(req);

		verify(axisHandler).prepareEnquiryRequest(req);
		verify(checkStatusResponseService, never()).prepareUdirRespChkTxn(req);
	}

	@Test
	void processAutoUpdateStatusCheck_whenMuxIsNotFound() throws Exception {
		TranLog tranLog = pendingTranLog();

		when(tranLogService.findByRrnAndTxnid(anyString(), anyString())).thenReturn(tranLog);
		when(axisHandler.prepareEnquiryRequest(req)).thenReturn(new ISOMsg());

		try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {
			mockedQMUX.when(() -> QMUX.getMUX("CBS-MUX"))
					.thenThrow(new org.jpos.util.NameRegistrar.NotFoundException("MUX not found"));

			service.processAutoUpdateStatusCheck(req);
		}

		verify(axisHandler).prepareEnquiryRequest(req);
		verify(checkStatusResponseService, never()).prepareUdirRespChkTxn(req);
	}

	@Test
	void processAutoUpdateStatusCheck_whenDatabaseThrowsException() {
		when(tranLogService.findByRrnAndTxnid(anyString(), anyString()))
				.thenThrow(new RuntimeException("Database error"));

		service.processAutoUpdateStatusCheck(req);

		verify(checkStatusResponseService, never()).prepareUdirRespChkTxn(req);
	}

	// ---------------------------------------------------------
	// DISPUTE REQUEST
	// ---------------------------------------------------------
	@Test
	void processUdirDisputeReqChktxn_whenTransactionNotFound() throws ISOException {

		when(tranLogService.findBytxnId("ORG_TXN_123")).thenReturn(null);

		service.processUdirDisputeReqChktxn(req);

		verify(tranLogService).findBytxnId("ORG_TXN_123");

		verify(axisHandler, never()).prepareEnquiryRequest(any(ReqChkTxnData.class));

		verify(checkStatusResponseService, never()).prepareUdirTxnDisputeRespChkTxn(req);
	}

	@Test
	void processUdirDisputeReqChktxn_whenResponseIsNot91() throws ISOException {

		TranLog tranLog = new TranLog();
		tranLog.setResponsecode("05");

		when(tranLogService.findBytxnId("ORG_TXN_123")).thenReturn(tranLog);

		service.processUdirDisputeReqChktxn(req);

		verify(tranLogService).findBytxnId("ORG_TXN_123");

		verify(axisHandler, never()).prepareEnquiryRequest(any(ReqChkTxnData.class));

		verify(checkStatusResponseService, never()).prepareUdirTxnDisputeRespChkTxn(req);
	}

	@Test
	void processUdirDisputeReqChktxn_whenTransactionIsOlderThanOneDay() throws ISOException {

		TranLog tranLog = recentPendingTranLog();

		// Set transaction date to more than one day ago.
		tranLog.setTxndate(Date.from(LocalDate.now().minusDays(2).atStartOfDay(ZoneId.systemDefault()).toInstant()));

		when(tranLogService.findBytxnId("ORG_TXN_123")).thenReturn(tranLog);

		service.processUdirDisputeReqChktxn(req);

		verify(tranLogService).findBytxnId("ORG_TXN_123");

		verify(axisHandler, never()).prepareEnquiryRequest(any(ReqChkTxnData.class));

		verify(checkStatusResponseService, never()).prepareUdirTxnDisputeRespChkTxn(req);
	}

	@Test
	void processUdirDisputeReqChktxn_whenResponse91_shouldSendCbsRequest() throws Exception {
		TranLog tranLog = recentPendingTranLog();

		when(tranLogService.findBytxnId("ORG_TXN_123")).thenReturn(tranLog);
		when(propertyService.findBySourceAndPropertyName("UDIR", "autoupdate.check.status.mux"))
				.thenReturn(property("CBS-MUX"));
		when(axisHandler.prepareEnquiryRequest(req)).thenReturn(new ISOMsg());

		ArgumentCaptor<ISOResponseListener> captor = ArgumentCaptor.forClass(ISOResponseListener.class);

		try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {
			MUX mux = mock(MUX.class);
			mockedQMUX.when(() -> QMUX.getMUX("CBS-MUX")).thenReturn(mux);

			service.processUdirDisputeReqChktxn(req);

			verify(mux).request(any(ISOMsg.class), eq(30000L), captor.capture(), any());

			assertNotNull(captor.getValue());
		}

		verify(axisHandler).prepareEnquiryRequest(req);
	}

	@Test
	void processUdirDisputeReqChktxn_whenCbsReturnsSuccess() throws Exception {
		TranLog tranLog = recentPendingTranLog();
		ArgumentCaptor<ISOResponseListener> captor = mockDisputeCbsRequest(tranLog);

		ISOMsg response = new ISOMsg();
		response.set(39, "000");

		captor.getValue().responseReceived(response, null);

		verify(checkStatusResponseService).prepareUdirTxnDisputeRespChkTxn(req);
		assertEquals(ResultCode.TXN_SUCESS, tranLog.getAuxrc());
	}

	@Test
	void processUdirDisputeReqChktxn_whenCbsReturnsOriginalTransactionFailed() throws Exception {
		TranLog tranLog = recentPendingTranLog();
		ArgumentCaptor<ISOResponseListener> captor = mockDisputeCbsRequest(tranLog);

		ISOMsg response = new ISOMsg();
		response.set(39, "119");

		captor.getValue().responseReceived(response, null);

		verify(checkStatusResponseService).prepareUdirTxnDisputeRespChkTxn(req);
		assertEquals(ResultCode.ORIGINALTXN_FAILED, tranLog.getAuxrc());
	}

	@Test
	void processUdirDisputeReqChktxn_whenCbsReturnsOtherResponse() throws Exception {
		TranLog tranLog = recentPendingTranLog();
		ArgumentCaptor<ISOResponseListener> captor = mockDisputeCbsRequest(tranLog);

		ISOMsg response = new ISOMsg();
		response.set(39, "999");

		captor.getValue().responseReceived(response, null);

		verify(checkStatusResponseService, never()).prepareUdirTxnDisputeRespChkTxn(req);
	}

	@Test
	void processUdirDisputeReqChktxn_whenCbsRequestExpires() throws Exception {
		TranLog tranLog = recentPendingTranLog();
		ArgumentCaptor<ISOResponseListener> captor = mockDisputeCbsRequest(tranLog);

		captor.getValue().expired(null);

		verify(checkStatusResponseService, never()).prepareUdirTxnDisputeRespChkTxn(req);
	}

	

	@Test
	void processUdirDisputeReqChktxn_whenMuxIsNotFound() throws Exception {
		TranLog tranLog = recentPendingTranLog();

		when(tranLogService.findBytxnId("ORG_TXN_123")).thenReturn(tranLog);
		when(propertyService.findBySourceAndPropertyName("UDIR", "autoupdate.check.status.mux"))
				.thenReturn(property("MISSING-MUX"));
		when(axisHandler.prepareEnquiryRequest(req)).thenReturn(new ISOMsg());

		try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {
			mockedQMUX.when(() -> QMUX.getMUX("MISSING-MUX"))
					.thenThrow(new org.jpos.util.NameRegistrar.NotFoundException("MUX not found"));

			service.processUdirDisputeReqChktxn(req);
		}

		verify(axisHandler).prepareEnquiryRequest(req);
		verify(checkStatusResponseService, never()).prepareUdirTxnDisputeRespChkTxn(req);
	}

	@Test
	void processUdirDisputeReqChktxn_whenDatabaseThrowsRuntimeException() {

		when(tranLogService.findBytxnId("ORG_TXN_123")).thenThrow(new IllegalStateException("Database error"));

		assertThrows(IllegalStateException.class, () -> service.processUdirDisputeReqChktxn(req));

		verify(tranLogService).findBytxnId("ORG_TXN_123");

		verify(checkStatusResponseService, never()).prepareUdirTxnDisputeRespChkTxn(req);
	}

	@Test
	void processUdirDisputeReqChktxn_whenPropertyConfigurationIsNull() throws ISOException {

		TranLog tranLog = recentPendingTranLog();

		when(tranLogService.findBytxnId("ORG_TXN_123")).thenReturn(tranLog);

		when(propertyService.findBySourceAndPropertyName("UDIR", "autoupdate.check.status.mux")).thenReturn(null);

		assertThrows(NullPointerException.class, () -> service.processUdirDisputeReqChktxn(req));

		verify(tranLogService).findBytxnId("ORG_TXN_123");

		verify(propertyService).findBySourceAndPropertyName("UDIR", "autoupdate.check.status.mux");

		verify(axisHandler).prepareEnquiryRequest(req);

		verify(checkStatusResponseService, never()).prepareUdirTxnDisputeRespChkTxn(req);
	}
	// ---------------------------------------------------------
	// DATE VALIDATION
	// ---------------------------------------------------------

	@Test
	void isSameDayAndBefore2330_whenConfiguredTimeIsInFuture() {
		mockUdirTime("23:59:59");

		assertTrue(service.isSameDayAndBefore2330(new Date()));
	}

	@Test
	void isSameDayAndBefore2330_whenConfiguredTimeIsInPast() {
		mockUdirTime("00:00:00");

		assertFalse(service.isSameDayAndBefore2330(new Date()));
	}

	@Test
	void isSameDayAndBefore2330_whenDateIsNull() {
		assertFalse(service.isSameDayAndBefore2330(null));
	}

	@Test
	void isSameDayAndBefore2330_whenDateIsFromPreviousDay() {
		mockUdirTime("23:59:59");

		Date yesterday = Date.from(LocalDate.now().minusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());

		assertFalse(service.isSameDayAndBefore2330(yesterday));
	}

	@Test
	void isSameDayAndBefore2330_whenPropertyIsMissing() {
		when(propertyService.findBySourceAndPropertyName("UDIR", "udir.processtime")).thenReturn(null);

		assertFalse(service.isSameDayAndBefore2330(new Date()));
	}

	@Test
	void isSameDayAndBefore2330_whenConfiguredTimeIsInvalid() {
		mockUdirTime("INVALID");

		assertFalse(service.isSameDayAndBefore2330(new Date()));
	}

	@Test
	void isSameDayAndBefore2330_whenConfiguredTimeIsNull() {
		mockUdirTime(null);

		assertFalse(service.isSameDayAndBefore2330(new Date()));
	}

	// ---------------------------------------------------------
	// TEST HELPERS
	// ---------------------------------------------------------

	private TranLog pendingTranLog() {
		TranLog tranLog = new TranLog();
		tranLog.setAuxrc(null);
		tranLog.setResponsecode(ResultCode.TIMEOUT);
		tranLog.setCbsMuxName("CBS-MUX");
		return tranLog;
	}

	private TranLog recentPendingTranLog() {
		TranLog tranLog = pendingTranLog();
		tranLog.setTxndate(new Date());
		return tranLog;
	}

	private PropertyConfiguration property(String value) {
		PropertyConfiguration configuration = new PropertyConfiguration();
		configuration.setPropertyValue(value);
		return configuration;
	}

	private void mockUdirTime(String time) {
		when(propertyService.findBySourceAndPropertyName("UDIR", "udir.processtime")).thenReturn(property(time));
	}

	private void setTransactionTimestamp(String timestamp) {
		ReflectionTestUtils.setField(req.txn, "ts", timestamp);
	}

	private void invokeAutoUpdateCbsResponse(TranLog tranLog, String responseCode) throws Exception {

		when(tranLogService.findByRrnAndTxnid(anyString(), anyString())).thenReturn(tranLog);
		when(axisHandler.prepareEnquiryRequest(req)).thenReturn(new ISOMsg());

		ArgumentCaptor<ISOResponseListener> captor = ArgumentCaptor.forClass(ISOResponseListener.class);

		try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {
			MUX mux = mock(MUX.class);
			mockedQMUX.when(() -> QMUX.getMUX("CBS-MUX")).thenReturn(mux);

			service.processAutoUpdateStatusCheck(req);

			verify(mux).request(any(ISOMsg.class), eq(30000L), captor.capture(), any());

			ISOMsg response = new ISOMsg();
			response.set(39, responseCode);
			captor.getValue().responseReceived(response, null);
		}
	}

	private ArgumentCaptor<ISOResponseListener> mockDisputeCbsRequest(TranLog tranLog) throws Exception {

		when(tranLogService.findBytxnId("ORG_TXN_123")).thenReturn(tranLog);
		when(propertyService.findBySourceAndPropertyName("UDIR", "autoupdate.check.status.mux"))
				.thenReturn(property("CBS-MUX"));
		when(axisHandler.prepareEnquiryRequest(req)).thenReturn(new ISOMsg());

		ArgumentCaptor<ISOResponseListener> captor = ArgumentCaptor.forClass(ISOResponseListener.class);

		try (MockedStatic<QMUX> mockedQMUX = mockStatic(QMUX.class)) {
			MUX mux = mock(MUX.class);
			mockedQMUX.when(() -> QMUX.getMUX("CBS-MUX")).thenReturn(mux);

			service.processUdirDisputeReqChktxn(req);

			verify(mux).request(any(ISOMsg.class), eq(30000L), captor.capture(), any());
		}

		assertNotNull(captor.getValue());
		return captor;
	}

	@Test
	void processUdirDisputeReqChktxn_whenAxisThrowsIsoException() throws ISOException {

		TranLog tranLog = recentPendingTranLog();

		tranLog.setResponsecode("91");
		tranLog.setAuxrc(null);
		tranLog.setTxndate(new Date());

		// Ensure the transaction ID matches the lookup.
		req.txn.orgTxnId = "ORG_TXN_123";

		when(tranLogService.findBytxnId("ORG_TXN_123")).thenReturn(tranLog);

		when(axisHandler.prepareEnquiryRequest(req)).thenThrow(new ISOException("ISO error"));

		service.processUdirDisputeReqChktxn(req);

		verify(tranLogService).findBytxnId("ORG_TXN_123");

		verify(axisHandler).prepareEnquiryRequest(req);

		verify(checkStatusResponseService, never()).prepareUdirTxnDisputeRespChkTxn(req);
	}
}
