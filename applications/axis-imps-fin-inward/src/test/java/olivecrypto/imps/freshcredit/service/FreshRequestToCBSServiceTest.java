package olivecrypto.imps.freshcredit.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.same;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.stubbing.Answer;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.service.AccTypeValidationService;
import olivecrypto.imps.reqpay.service.PaymentPostingService;
import olivecrypto.imps.reqpay.service.SMSSenderService;
import olivecrypto.imps.reqpay.service.ValidateFirSchemeCodesService;
import olivecrypto.imps.reqpay.service.ValidateSchemeCodesService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class FreshRequestToCBSServiceTest {

	@Mock
	private AxisHandler axisHandler;

	@Mock
	private ValidateSchemeCodesService validateSchemeCodesService;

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
	private ValidateFirSchemeCodesService validateFirSchemeCodes;

	@Mock
	private PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

	@Mock
	private IMPSReqTrace trace;

	@Mock
	private UdirVo vo;

	@Mock
	private TranLog tranLog;

	@Mock
	private MUX mux;

	private FreshRequestToCBSService service;
	private ReqChkTxnData data;
	private Payee payee;
	private Payer payer;
	private Txn txn;
	private Map<String, Object> contextMap;

	@BeforeEach
	void setUp() throws Exception {
		service = new FreshRequestToCBSService(axisHandler, validateSchemeCodesService, propertyService, senderService,
				paymentPostingService, cbsResponseCodeMapService, accTypeValidationService, tranLogService,
				validateFirSchemeCodes, prepareAndSendRespChkTxnService);

		data = new ReqChkTxnData();
		payee = new Payee();
		payer = new Payer();
		txn = new Txn();

		payee.setAcAddrType(AddressType.ACCOUNT.name());
		payee.setActype("SAVINGS");
		payee.setAcnum("123456789012");
		payee.setMmid("1234567");
		payee.setMobileNum("9876543210");

		payer.setActype("SAVINGS");
		payer.setAmountValue("100.00");
		payer.setAcnum("987654321012");

		txn.setOrgRrn("123456789012");
		txn.setId("TXN123456");
		txn.setCustRef("ABCDEF1234567890");
		txn.setInitiationMode("00");
		txn.setTs("2026-11-16T10:00:00");

		data.setPayee(payee);
		data.setPayer(payer);
		data.setTxn(txn);
		data.setImpsReqTrace(trace);

		contextMap = new HashMap<>();
		setField(trace, "contextMap", contextMap);

		contextMap.put(ReqTraceFields.UDIR_VO, vo);
		contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2ANORMALTXN);

		setField(service, "cbstimeout", 10000L);
		setField(service, "targetMux", "TEST-MUX");
		setField(service, "nreNroSet", Set.of("NRE01", "NRO01"));
	}

	private PropertyConfiguration property(String value) {
		PropertyConfiguration configuration = mock(PropertyConfiguration.class);
		doReturn(value).when(configuration).getPropertyValue();
		return configuration;
	}

	private void setField(Object target, String fieldName, Object value) throws Exception {
		Field field = target.getClass().getDeclaredField(fieldName);
		field.setAccessible(true);
		field.set(target, value);
	}

	private Object invokePrivate(String methodName, Class<?>[] parameterTypes, Object... arguments) throws Exception {

		Method method = FreshRequestToCBSService.class.getDeclaredMethod(methodName, parameterTypes);
		method.setAccessible(true);
		return method.invoke(service, arguments);
	}

	private Object getField(String fieldName) throws Exception {
		Field field = FreshRequestToCBSService.class.getDeclaredField(fieldName);
		field.setAccessible(true);
		return field.get(service);
	}

	private ISOMsg createIsoResponse(String rc) throws Exception {
		ISOMsg response = mock(ISOMsg.class);
		doReturn(rc).when(response).getString(39);
		return response;
	}

	private String createField125() {
		StringBuilder value = new StringBuilder();
		value.append("SAVING");
		value.append("NRE01");
		value.append(" ".repeat(34));
		value.append("BENEFICIARY NAME      ");
		value.append(" ".repeat(60));
		return value.substring(0, 125);
	}

	// INIT

	@Test
	void init_success() throws Exception {
		doReturn(property("10000")).when(propertyService).findBySourceAndPropertyName("imps", "p2a.cbs.timeout");

		doReturn(property("CBS-MUX")).when(propertyService).findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux");

		doReturn(property("NRE01, NRO01")).when(propertyService).findBySourceAndPropertyName("nre.nro", "schemcode");

		service.init();

		assertEquals(10000L, getField("cbstimeout"));
		assertEquals("CBS-MUX", getField("targetMux"));
		assertEquals(Set.of("NRE01", "NRO01"), getField("nreNroSet"));
	}

	// UPDATE TRANLOG

	@Test
	void updateTranlogVo_success() {
		contextMap.put(ReqTraceFields.BENEACCOUNT, "123456789");
		contextMap.put(ReqTraceFields.BENEFICIARYACCTYPE, "CURRENT");

		service.updateTranlogVo(data, "987654321", "CBS-MUX");

		verify(tranLog).setBeneficiaryacctype("CURRENT");
		verify(tranLog).setCreditaccountnumber("123456789");
		verify(tranLog).setDebitaccountnumber("987654321");
		verify(tranLog).setCbsMuxName("CBS-MUX");
	}

	@Test
	void updateTranlogVo_beneficiaryTypeFallback() {
		contextMap.put(ReqTraceFields.BENEACCOUNT, "123456789");
		contextMap.remove(ReqTraceFields.BENEFICIARYACCTYPE);

		service.updateTranlogVo(data, "987654321", "CBS-MUX");

		verify(tranLog).setBeneficiaryacctype("SAVINGS");
	}

	@Test
	void updateTranlogVo_exception() {
		contextMap.put(ReqTraceFields.TRANLOG, null);

		assertDoesNotThrow(() -> service.updateTranlogVo(data, "123", "MUX"));
	}

	// FAILED ACCOUNT ENQUIRY

	@Test
	void handlefailedAccEnqResponse_p2a114() {
		contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2ANORMALTXN);

		service.handlefailedAccEnqResponse(data, "114", vo);

		assertEquals("52", contextMap.get(ReqTraceFields.RC));
		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
	}

	@Test
	void handlefailedAccEnqResponse_p2a52() {
		contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2ANORMALTXN);

		service.handlefailedAccEnqResponse(data, "52", vo);

		assertEquals("52", contextMap.get(ReqTraceFields.RC));
	}

	@Test
	void handlefailedAccEnqResponse_otherRc() {
		contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2PTXN);

		service.handlefailedAccEnqResponse(data, "12", vo);

		assertEquals(ResultCode.INVALID_MAS, contextMap.get(ReqTraceFields.RC));
	}

	@Test
	void handlefailedAccEnqResponse_exception() {
		doThrow(new RuntimeException("Test exception")).when(prepareAndSendRespChkTxnService)
				.prepareUdirRespChkTxn(data);

		assertDoesNotThrow(() -> service.handlefailedAccEnqResponse(data, "12", vo));

		verify(trace).addNewEntry(IMPSReqTrace.PROCESS_END);
		verify(trace).log();
	}

	// ACCOUNT ENQUIRY REQUEST

	@Test
	void processAccEnqRequestToCbs_nullRequest() throws Exception {
		doReturn(null).when(axisHandler).getAccEnqReq(anyString(), anyString(), same(trace));

		service.processAccEnqRequestToCbs(data, "123456789");

		verify(vo).getFailureCodes(eq("RET"), eq("120"), eq("UR"), eq(ReqTraceFields.FAILURE), eq(""));

		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
	}

	@Test
	void processAccEnqRequestToCbs_successCallback() throws Exception {
		ISOMsg request = mock(ISOMsg.class);
		ISOMsg response = mock(ISOMsg.class);

		doReturn(request).when(axisHandler).getAccEnqReq(anyString(), anyString(), same(trace));

		doReturn("127.0.0.1:9000").when(axisHandler).getCbsDetailsDetails(any());

		doReturn("12").when(response).getString(39);

		try (MockedStatic<QMUX> qmux = mockStatic(QMUX.class)) {
			qmux.when(() -> QMUX.getMUX("TEST-MUX")).thenReturn(mux);

			doAnswer((Answer<Void>) invocation -> {
				ISOResponseListener listener = invocation.getArgument(2);
				listener.responseReceived(response, request);
				return null;
			}).when(mux).request(same(request), anyLong(), any(ISOResponseListener.class), same(request));

			service.processAccEnqRequestToCbs(data, "123456789");

			verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
		}
	}

	@Test
	void processAccEnqRequestToCbs_timeoutCallback() throws Exception {
		ISOMsg request = mock(ISOMsg.class);

		doReturn(request).when(axisHandler).getAccEnqReq(anyString(), anyString(), same(trace));

		try (MockedStatic<QMUX> qmux = mockStatic(QMUX.class)) {
			qmux.when(() -> QMUX.getMUX("TEST-MUX")).thenReturn(mux);

			doAnswer((Answer<Void>) invocation -> {
				ISOResponseListener listener = invocation.getArgument(2);
				listener.expired(request);
				return null;
			}).when(mux).request(same(request), anyLong(), any(ISOResponseListener.class), same(request));

			service.processAccEnqRequestToCbs(data, "123456789");

			verify(trace).addNewEntry(IMPSReqTrace.REQ_EXP);
			verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
		}
	}

	@Test
	void processAccEnqRequestToCbs_axisException() throws Exception {

		doThrow(new RuntimeException("CBS error")).when(axisHandler).getAccEnqReq(anyString(), anyString(),
				same(trace));

		RuntimeException exception = assertThrows(RuntimeException.class,
				() -> service.processAccEnqRequestToCbs(data, "123"));

		assertEquals("CBS error", exception.getMessage());

		verify(prepareAndSendRespChkTxnService, never()).prepareUdirRespChkTxn(data);
	} // ACCOUNT ENQUIRY RESPONSE

	@Test
	void processAccountEnquiryResponse_nullResponse() throws Exception {
		invokePrivate("processAccountEnquiryResponse",
				new Class<?>[] { ReqChkTxnData.class, ISOMsg.class, String.class, UdirVo.class }, data, null,
				"123456789", vo);

		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
	}

	@Test
	void processAccountEnquiryResponse_failureResponse() throws Exception {
		ISOMsg response = createIsoResponse("12");

		invokePrivate("processAccountEnquiryResponse",
				new Class<?>[] { ReqChkTxnData.class, ISOMsg.class, String.class, UdirVo.class }, data, response,
				"123456789", vo);

		assertEquals(ResultCode.INVALID_MAS, contextMap.get(ReqTraceFields.RC));
		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
	}

	@Test
	void processAccountEnquiryResponse_exception() throws Exception {
		ISOMsg response = mock(ISOMsg.class);

		doThrow(new RuntimeException("CBS error")).when(response).getString(39);

		invokePrivate("processAccountEnquiryResponse",
				new Class<?>[] { ReqChkTxnData.class, ISOMsg.class, String.class, UdirVo.class }, data, response,
				"123456789", vo);

		verify(trace).logTrace("CBS error");
	}

	// SUCCESS ACCOUNT ENQUIRY RESPONSE

	@Test
	void handleSuccessAccEnqResponse_missingField125() throws Exception {
		ISOMsg response = mock(ISOMsg.class);
		doReturn(null).when(response).getString(125);

		assertThrows(java.lang.reflect.InvocationTargetException.class,
				() -> invokePrivate("handleSuccessAccEnqResponse",
						new Class<?>[] { ReqChkTxnData.class, ISOMsg.class, String.class, UdirVo.class }, data,
						response, "123456789", vo));
	}

	@Test
	void handleSuccessAccEnqResponse_validationDisabled() throws Exception {
		doReturn(property("false")).when(propertyService).findBySourceAndPropertyName("account.type.validations.enable",
				"inward");

		doReturn(property("987654321012")).when(propertyService).findBySourceAndPropertyName("ACCOUNTS",
				"npcidebitp2aaccount");

		doReturn(property("TEST-MUX")).when(propertyService).findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux");

		ISOMsg response = mock(ISOMsg.class);
		doReturn(createField125()).when(response).getString(125);

		doReturn(mock(ISOMsg.class)).when(axisHandler).p2aInWard(anyString(), anyString(), same(trace), anyString(),
				anyString(), anyString(), anyString(), anyString(), anyString());

		try (MockedStatic<QMUX> qmux = mockStatic(QMUX.class)) {
			qmux.when(() -> QMUX.getMUX("TEST-MUX")).thenReturn(mux);

			doAnswer(invocation -> null).when(mux).request(any(ISOMsg.class), anyLong(), any(ISOResponseListener.class),
					any());

			invokePrivate("handleSuccessAccEnqResponse",
					new Class<?>[] { ReqChkTxnData.class, ISOMsg.class, String.class, UdirVo.class }, data, response,
					"123456789", vo);

			verify(validateSchemeCodesService).validateSchemeCodeForFreshCredit(data);
		}
	}

	@Test
	void handleSuccessAccEnqResponse_accountTypeValidationEnabled() throws Exception {
		doReturn(property("true")).when(propertyService).findBySourceAndPropertyName("account.type.validations.enable",
				"inward");

		doReturn("CURRENT").when(accTypeValidationService).accountTypeValidations(anyString(), same(trace));

		doReturn(property("987654321012")).when(propertyService).findBySourceAndPropertyName("ACCOUNTS",
				"npcidebitp2aaccount");

		doReturn(property("TEST-MUX")).when(propertyService).findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux");

		ISOMsg response = mock(ISOMsg.class);
		doReturn(createField125()).when(response).getString(125);

		doReturn(mock(ISOMsg.class)).when(axisHandler).p2aInWard(anyString(), anyString(), same(trace), anyString(),
				anyString(), anyString(), anyString(), anyString(), anyString());

		try (MockedStatic<QMUX> qmux = mockStatic(QMUX.class)) {
			qmux.when(() -> QMUX.getMUX("TEST-MUX")).thenReturn(mux);

			doAnswer(invocation -> null).when(mux).request(any(ISOMsg.class), anyLong(), any(ISOResponseListener.class),
					any());

			invokePrivate("handleSuccessAccEnqResponse",
					new Class<?>[] { ReqChkTxnData.class, ISOMsg.class, String.class, UdirVo.class }, data, response,
					"123456789", vo);

			verify(accTypeValidationService).accountTypeValidations(anyString(), same(trace));
		}
	}

	// CREDIT REQUEST

	@Test
	void processCreditRequestToCbs_p2aRequest() throws Exception {
		doReturn(property("987654321012")).when(propertyService).findBySourceAndPropertyName("ACCOUNTS",
				"npcidebitp2aaccount");

		doReturn(property("TEST-MUX")).when(propertyService).findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux");

		payee.setAcAddrType(AddressType.ACCOUNT.name());

		doReturn(mock(ISOMsg.class)).when(axisHandler).p2aInWard(anyString(), anyString(), same(trace), anyString(),
				anyString(), anyString(), anyString(), anyString(), anyString());

		try (MockedStatic<QMUX> qmux = mockStatic(QMUX.class)) {
			qmux.when(() -> QMUX.getMUX("TEST-MUX")).thenReturn(mux);

			doAnswer(invocation -> null).when(mux).request(any(ISOMsg.class), anyLong(), any(ISOResponseListener.class),
					any());

			service.processCreditRequestToCbs(data, "123456789", vo);

			verify(axisHandler).p2aInWard(anyString(), anyString(), same(trace), anyString(), anyString(), anyString(),
					anyString(), anyString(), anyString());
		}
	}

	@Test
	void processCreditRequestToCbs_p2pRequest() throws Exception {
		doReturn(property("987654321012")).when(propertyService).findBySourceAndPropertyName("ACCOUNTS",
				"npcidebitp2aaccount");

		doReturn(property("TEST-P2P-MUX")).when(propertyService).findBySourceAndPropertyName("imps",
				"p2p.cbs.pool.mux");

		payee.setAcAddrType(AddressType.MOBILE.name());

		doReturn(mock(ISOMsg.class)).when(axisHandler).p2pInWard(anyString(), anyString(), same(trace), anyString(),
				anyString(), anyString(), anyString(), anyString(), anyString());

		try (MockedStatic<QMUX> qmux = mockStatic(QMUX.class)) {
			qmux.when(() -> QMUX.getMUX("TEST-P2P-MUX")).thenReturn(mux);

			doAnswer(invocation -> null).when(mux).request(any(ISOMsg.class), anyLong(), any(ISOResponseListener.class),
					any());

			service.processCreditRequestToCbs(data, "123456789", vo);

			verify(axisHandler).p2pInWard(anyString(), anyString(), same(trace), anyString(), anyString(), anyString(),
					anyString(), anyString(), anyString());
		}
	}

	@Test
	void processCreditRequestToCbs_timeoutCallback() throws Exception {
		doReturn(property("987654321012")).when(propertyService).findBySourceAndPropertyName("ACCOUNTS",
				"npcidebitp2aaccount");

		doReturn(property("TEST-MUX")).when(propertyService).findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux");

		doReturn(mock(ISOMsg.class)).when(axisHandler).p2aInWard(anyString(), anyString(), same(trace), anyString(),
				anyString(), anyString(), anyString(), anyString(), anyString());

		try (MockedStatic<QMUX> qmux = mockStatic(QMUX.class)) {
			qmux.when(() -> QMUX.getMUX("TEST-MUX")).thenReturn(mux);

			doAnswer(invocation -> {
				ISOResponseListener listener = invocation.getArgument(2);
				listener.expired("timeout");
				return null;
			}).when(mux).request(any(ISOMsg.class), anyLong(), any(ISOResponseListener.class), any());

			service.processCreditRequestToCbs(data, "123456789", vo);

			verify(trace).logTrace("NO_RESPONSE_FROM_CBS", "ISSUER_INOPERATIVE");
			verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
		}
	}

	// CBS CREDIT RESPONSE

	@Test
	void processCbsCreditResponse_issuerInoperative() {
		CBSResponseCode responseCode = mock(CBSResponseCode.class);

		doReturn(responseCode).when(cbsResponseCodeMapService).findByCbsRc("91");
		doReturn(ResultCode.ISSUER_INOPERATIVE).when(responseCode).getImpsrc();
		doReturn("Issuer unavailable").when(responseCode).getDescription();

		ISOMsg response = mock(ISOMsg.class);
		doReturn("91").when(response).getString(39);

		service.processCbsCreditResponse(response, data, vo);

		verify(trace).logTrace("DEEMED_RESPONSE_FROM_CBS");
		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
	}

	@Test
	void processCbsCreditResponse_nullMapping() {
		ISOMsg response = mock(ISOMsg.class);
		doReturn("91").when(response).getString(39);

		doReturn(null).when(cbsResponseCodeMapService).findByCbsRc("91");

		service.processCbsCreditResponse(response, data, vo);

		verify(trace).logTrace("DEEMED_RESPONSE_FROM_CBS");
	}

	@Test
	void processCbsCreditResponse_successP2a() {
		CBSResponseCode responseCode = mock(CBSResponseCode.class);

		doReturn(responseCode).when(cbsResponseCodeMapService).findByCbsRc("00");
		doReturn(ResultCode.TXN_SUCESS).when(responseCode).getImpsrc();
		doReturn("Success").when(responseCode).getDescription();

		ISOMsg response = mock(ISOMsg.class);
		doReturn("00").when(response).getString(39);

		contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2ANORMALTXN);

		service.processCbsCreditResponse(response, data, vo);

		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
		verify(senderService).sendSms(trace);
	}

	@Test
	void processCbsCreditResponse_successServiceTransaction() {
		CBSResponseCode responseCode = mock(CBSResponseCode.class);

		doReturn(responseCode).when(cbsResponseCodeMapService).findByCbsRc("00");
		doReturn(ResultCode.TXN_SUCESS).when(responseCode).getImpsrc();
		doReturn("Success").when(responseCode).getDescription();

		ISOMsg response = mock(ISOMsg.class);
		doReturn("00").when(response).getString(39);

		contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, "SERVICE");

		service.processCbsCreditResponse(response, data, vo);

		verify(paymentPostingService).processPaymentPostings(payee.getAcnum(), trace);

		Object remaining = contextMap.get("ASYNC_REMAINING");

		assertInstanceOf(AtomicInteger.class, remaining);
		assertEquals(3, ((AtomicInteger) remaining).get());
	}

	@Test
	void processCbsCreditResponse_failure() {
		CBSResponseCode responseCode = mock(CBSResponseCode.class);

		doReturn(responseCode).when(cbsResponseCodeMapService).findByCbsRc("12");
		doReturn("12").when(responseCode).getImpsrc();
		doReturn("Failed").when(responseCode).getDescription();

		ISOMsg response = mock(ISOMsg.class);
		doReturn("12").when(response).getString(39);

		service.processCbsCreditResponse(response, data, vo);

		verify(vo).getFailureCodes(eq("RET"), eq("120"), eq("UR"), eq(ReqTraceFields.FAILURE), eq("12"));

		verify(prepareAndSendRespChkTxnService).prepareUdirRespChkTxn(data);
	}

	@Test
	void processCbsCreditResponse_exception() {
		ISOMsg response = mock(ISOMsg.class);

		doThrow(new RuntimeException("CBS error")).when(response).getString(39);

		assertDoesNotThrow(() -> service.processCbsCreditResponse(response, data, vo));

		verify(trace).logTrace("CBS error");
	}
}