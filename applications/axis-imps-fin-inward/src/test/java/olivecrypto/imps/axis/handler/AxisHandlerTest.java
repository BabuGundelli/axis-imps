
package olivecrypto.imps.axis.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.CALLS_REAL_METHODS;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOSource;
import org.jpos.iso.channel.ASCIIChannel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.NBinService;
import olivecrypto.imps.dao.service.impl.CBSTranlogServiceImpl;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSTranlog;
import olivecrypto.imps.domain.NBin;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.reqpay.service.TestDataUtil;
import olivecrypto.imps.util.PayUtil;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class AxisHandlerTest {

	@Mock
	private PropertyService propertyService;

	@Mock
	private CBSTranlogServiceImpl cbsTranlogMapperServiceImpl;

	@Mock
	private NBinService nBinService;

	private AxisHandler axisHandler;

	private IMPSReqTrace trace;

	private TranLog tranLog;

	private ReqPayData payData;

	private ReqChkTxnData chkTxnData;

	@BeforeEach
	void setUp() {

		axisHandler = new AxisHandler(propertyService, cbsTranlogMapperServiceImpl, nBinService);

		trace = new IMPSReqTrace();
		trace.apiName = "TEST_API";
		trace.txnId = "TXN123456";

		tranLog = new TranLog();
		tranLog.setTxnid("TXN123456");
		tranLog.setRrn("123456789012");
		tranLog.setAmount(100);
		tranLog.setBeneaccountnumber("987654321012");
		tranLog.setRemittoraccountnumber("123456789012");
		tranLog.setRemittorMobileNumber("919876543210");
		tranLog.setRemittormmid("1234567");
		tranLog.setRemittorname("TESTUSER");
		tranLog.setBenename("BENEFICIARY");
		tranLog.setTrantype("45");
		tranLog.setTid("AXIS123456");
		tranLog.setRemarks("TESTREMARK");
		tranLog.setDebitaccountnumber("123456789012");
		tranLog.setCreditaccountnumber("987654321012");

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

		payData = TestDataUtil.buildReqPayData("123456789012", "SBIN0020366");

		payData.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

		chkTxnData = olivecrypto.imps.reqchktxn.service.TestDataUtil.buildReqChkTxnData();

		chkTxnData.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
	}

	// -------------------------------------------------------
	// getAccEnqReq
	// -------------------------------------------------------

	@Test
	void testGetAccEnqReqSuccess() throws ISOException {

		ISOMsg msg = axisHandler.getAccEnqReq("123456789012", "123456", trace);

		assertNotNull(msg);
		assertEquals("1200", msg.getMTI());
		assertEquals("970000", msg.getString(3));
		assertEquals("123456", msg.getString(11));
		assertEquals("211", msg.getString(32));
		assertEquals("INR", msg.getString(49));
		assertEquals("01", msg.getString(125));
		assertNotNull(msg.getString(102));
	}

	// -------------------------------------------------------
	// getBase
	// -------------------------------------------------------

	@Test
	void testGetBaseWithAmount() {

		ISOMsg msg = axisHandler.getBase(trace, "123456", "100.00");

		assertNotNull(msg);
		try {
			assertEquals("1200", msg.getMTI());
		} catch (ISOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		assertEquals("400000", msg.getString(3));
		assertEquals("123456", msg.getString(11));
		assertEquals("10000", msg.getString(4));
		assertEquals("IMPSP2MOUT", msg.getString(42));

		assertNotNull(tranLog.getAuxmid());
		assertNotNull(tranLog.getAuxrrn());
		assertNotNull(tranLog.getAuxstan());
		assertNotNull(tranLog.getAuxtid());
	}

	@Test
	void testGetBaseWithoutAmount() {

		ISOMsg msg = axisHandler.getBase(trace, "123456", null);

		assertNotNull(msg);
		assertEquals("400000", msg.getString(3));
		assertNull(msg.getString(4));
	}

	// -------------------------------------------------------
	// prepareInward
	// -------------------------------------------------------

	@Test
	void testPrepareInwardCase45() {

		tranLog.setTrantype("45");

		String result = axisHandler.prepareInward(trace, "123456789012", "12345678", "919876543210", "987654321012",
				"ACCOUNT");

		assertNotNull(result);
		assertTrue(result.contains("IMPS/MRT"));
		assertTrue(result.contains("123456789012"));
	}

	@Test
	void testPrepareInwardCase46() {

		tranLog.setTrantype("46");

		String result = axisHandler.prepareInward(trace, "123456789012", "12345678", "919876543210", "987654321012",
				"ACCOUNT");

		assertNotNull(result);
		assertTrue(result.contains("IMPS/PUL"));
	}

	@Test
	void testPrepareInwardCase47() {

		tranLog.setTrantype("47");

		String result = axisHandler.prepareInward(trace, "123456789012", "12345678", "919876543210", "987654321012",
				"ACCOUNT");

		assertNotNull(result);
		assertTrue(result.contains("IMPS/P2M"));
	}

	@Test
	void testPrepareInwardCase48WithPurposeCode() {

		tranLog.setTrantype("48");

		trace.contextMap.put(ReqTraceFields.PURPOSECODE, "PC01");

		trace.contextMap.put("ORIGINATORID", "ORG001");

		String result = axisHandler.prepareInward(trace, "123456789012", "12345678", "919876543210", "987654321012",
				"ACCOUNT");

		assertNotNull(result);
		assertTrue(result.contains("IMPS/P2A"));
		assertTrue(result.contains("ORG001"));
	}

	@Test
	void testPrepareInwardCase48MobileP2U() {

		tranLog.setTrantype("48");

		trace.contextMap.put(ReqTraceFields.PURPOSECODE, "PC01");

		trace.contextMap.put("ORIGINATORID", "ORG001");

		String result = axisHandler.prepareInward(trace, "123456789012", "1234563", "919876543210", "987654321012",
				"MOBILE");

		assertNotNull(result);
		assertTrue(result.contains("IMPS/P2U"));
	}

	@Test
	void testPrepareInwardCase48WithoutPurposeCodeAndNbin() {

		tranLog.setTrantype("48");

		trace.contextMap.remove(ReqTraceFields.PURPOSECODE);

		trace.contextMap.remove("ORIGINATORID");

		trace.contextMap.remove("NBIN_TAB");

		String result = axisHandler.prepareInward(trace, "123456789012", "12345678", "919876543210", "987654321012",
				"ACCOUNT");

		assertNotNull(result);
		assertTrue(result.contains("IMPS/P2A"));
	}

	@Test
	void testPrepareInwardCase48WithNbin() {

		tranLog.setTrantype("48");

		trace.contextMap.remove(ReqTraceFields.PURPOSECODE);

		trace.contextMap.remove("ORIGINATORID");

		NBin nbin = new NBin();
		nbin.setName("AXIS BANK LIMITED");

		trace.contextMap.put("NBIN_TAB", nbin);

		String result = axisHandler.prepareInward(trace, "123456789012", "12345678", "919876543210", "987654321012",
				"ACCOUNT");

		assertNotNull(result);
		assertTrue(result.contains("IMPS/P2A"));
	}

	@Test
	void testPrepareInwardWithLongPaymentReference() {

		tranLog.setTrantype("45");
		tranLog.setRemarks("LONGPAYMENTREFERENCE123456789");

		String result = axisHandler.prepareInward(trace, "123456789012", null, null, null, "ACCOUNT");

		assertNotNull(result);
	}

	@Test
	void testPrepareInwardWithNullOptionalParameters() {

		tranLog.setTrantype("47");

		String result = axisHandler.prepareInward(trace, "123456789012", null, null, null, "ACCOUNT");

		assertNotNull(result);
	}

	@Test
	void testPrepareInwardInvalidTransactionType() {

		tranLog.setTrantype("INVALID");

		String result = axisHandler.prepareInward(trace, "123456789012", "12345678", "919876543210", "987654321012",
				"ACCOUNT");

		assertNull(result);
	}

	// -------------------------------------------------------
	// getPAN
	// -------------------------------------------------------

	@Test
	void testGetPANForMobile() {

		String result = AxisHandler.getPAN(AddressType.MOBILE, "12345678", "919876543210", "123456789012", "AXIS");

		assertNotNull(result);
		assertEquals("12345678001009876543210", result);
	}

	@Test
	void testGetPANForAccountWithLongAccountNumber() {

		String result = AxisHandler.getPAN(AddressType.ACCOUNT, "12345678", "919876543210", "123456789012345", "AXIS");

		assertNotNull(result);
		assertTrue(result.endsWith("6789012345"));
	}

	@Test
	void testGetPANForAccountWithShortAccountNumber() {

		String result = AxisHandler.getPAN(AddressType.ACCOUNT, "12345678", "919876543210", "12345678", "AXIS");

		assertNotNull(result);
		assertTrue(result.contains("AXIS00100"));
	}

	// -------------------------------------------------------
	// p2pInWard
	// -------------------------------------------------------

	@Test
	void testP2pInWardSuccess() {

		ISOMsg msg = axisHandler.p2pInWard("123456789012", "987654321012", trace, "123456789012", "100.00", "12345678",
				"919876543210", "987654321012", "ACCOUNT");

		assertNotNull(msg);
		try {
			assertEquals("1200", msg.getMTI());
		} catch (ISOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		assertEquals("400000", msg.getString(3));
		assertEquals("IMPSP2PIN", msg.getString(42));
		assertNotNull(msg.getString(102));
		assertNotNull(msg.getString(103));
		assertNotNull(msg.getString(125));
		assertEquals(msg.getString(125), tranLog.getAuxremarks());
	}

	// -------------------------------------------------------
	// p2aInWard
	// -------------------------------------------------------

	@Test
	void testP2aInWardWithNbinFound() {

		NBin nbin = new NBin();
		nbin.setName("AXIS BANK");

		when(nBinService.findByNbin(anyString())).thenReturn(nbin);

		ISOMsg msg = axisHandler.p2aInWard("123456789012", "987654321012", trace, "123456789012", "100.00", "12345678",
				"919876543210", "987654321012", "ACCOUNT");

		assertNotNull(msg);
		assertEquals("IMPSP2AIN", msg.getString(42));
		assertNotNull(trace.contextMap.get("NBIN_TAB"));
	}

	@Test
	void testP2aInWardWithNbinNotFound() {

		when(nBinService.findByNbin(anyString())).thenReturn(null);

		ISOMsg msg = axisHandler.p2aInWard("123456789012", "987654321012", trace, "123456789012", "100.00", "12345678",
				"919876543210", "987654321012", "ACCOUNT");

		assertNotNull(msg);
		assertEquals("IMPSP2AIN", msg.getString(42));
		assertNull(trace.contextMap.get("NBIN_TAB"));
	}

	@Test
	void testP2aInWardWithoutRemittorMmid() {

		tranLog.setRemittormmid(null);

		ISOMsg msg = axisHandler.p2aInWard("123456789012", "987654321012", trace, "123456789012", "100.00", "12345678",
				"919876543210", "987654321012", "ACCOUNT");

		assertNotNull(msg);
		verifyNoInteractions(nBinService);
	}

	// -------------------------------------------------------
	// padright
	// -------------------------------------------------------

	@Test
	void testPadRightSuccess() throws ISOException {

		String result = AxisHandler.padright("ABC", 5, ' ');

		assertEquals("ABC  ", result);
		assertEquals(5, result.length());
	}

	@Test
	void testPadRightWithExactLength() throws ISOException {

		String result = AxisHandler.padright("ABCDE", 5, ' ');

		assertEquals("ABCDE", result);
	}

	@Test
	void testPadRightWithTrimmedInput() throws ISOException {

		String result = AxisHandler.padright(" ABC ", 5, ' ');

		assertEquals("ABC  ", result);
	}

	@Test
	void testPadRightInvalidLength() {

		assertThrows(ISOException.class, () -> AxisHandler.padright("ABCDEFG", 3, ' '));
	}

	// -------------------------------------------------------
	// prepareEnquiryRequest - ReqChkTxnData
	// -------------------------------------------------------

	@Test
	void testPrepareEnquiryRequestWithDebitAccount() throws ISOException {

		tranLog.setDebitaccountnumber("123456789012");

		tranLog.setCreditaccountnumber("987654321012");

		ISOMsg msg = axisHandler.prepareEnquiryRequest(chkTxnData);

		assertNotNull(msg);
		assertEquals("1200", msg.getMTI());
		assertEquals("910000", msg.getString(3));
		assertEquals("211", msg.getString(32));
		assertEquals("INR", msg.getString(49));
		assertNotNull(msg.getString(102));
		assertNotNull(msg.getString(103));
	}

	@Test
	void testPrepareEnquiryRequestWithPropertyFallback() throws ISOException {

		tranLog.setDebitaccountnumber(null);

		tranLog.setCreditaccountnumber("987654321012");

		PropertyConfiguration configuration = new PropertyConfiguration();

		configuration.setPropertyValue("123456789012");

		when(propertyService.findBySourceAndPropertyName("ACCOUNTS", "npcidebitp2aaccount")).thenReturn(configuration);

		ISOMsg msg = axisHandler.prepareEnquiryRequest(chkTxnData);

		assertNotNull(msg);
		assertEquals("910000", msg.getString(3));

		verify(propertyService).findBySourceAndPropertyName("ACCOUNTS", "npcidebitp2aaccount");
	}

	// -------------------------------------------------------
	// prepareEnquiryRequest - TranLog
	// -------------------------------------------------------

	@Test
	void testPrepareEnquiryRequestWithTranLog() throws ISOException {

		ISOMsg msg = axisHandler.prepareEnquiryRequest(tranLog);

		assertNotNull(msg);
		assertEquals("1200", msg.getMTI());
		assertEquals("910000", msg.getString(3));
		assertEquals("INR", msg.getString(49));
	}

	@Test
	void testPrepareEnquiryRequestWithTranLogPropertyFallback() throws ISOException {

		tranLog.setDebitaccountnumber(null);

		PropertyConfiguration configuration = new PropertyConfiguration();

		configuration.setPropertyValue("123456789012");

		when(propertyService.findBySourceAndPropertyName("ACCOUNTS", "npcidebitp2aaccount")).thenReturn(configuration);

		ISOMsg msg = axisHandler.prepareEnquiryRequest(tranLog);

		assertNotNull(msg);
		assertEquals("910000", msg.getString(3));
	}

	// -------------------------------------------------------
	// prepareCBSIso - ReqPayData
	// -------------------------------------------------------

	@Test
	void testPrepareCBSIsoForReqPayData() {

		ISOMsg msg = axisHandler.prepareCBSIso(payData, "123456789012", tranLog);

		assertNotNull(msg);
		try {
			assertEquals("1200", msg.getMTI());
		} catch (ISOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		assertEquals("400000", msg.getString(3));
		assertEquals("IMPSP2AIN", msg.getString(42));
		assertEquals("PAY", msg.getString(43));
		assertNotNull(msg.getString(102));
		assertNotNull(msg.getString(103));
		assertNotNull(msg.getString(125));

		assertEquals("IMPSP2AIN", tranLog.getAuxmid());
		assertNotNull(tranLog.getAuxrrn());
		assertNotNull(tranLog.getAuxremarks());
	}

	// -------------------------------------------------------
	// prepareCBSIso - ReqChkTxnData
	// -------------------------------------------------------

	@Test
	void testPrepareCBSIsoForReqChkTxnData() {

		PropertyConfiguration configuration = new PropertyConfiguration();

		configuration.setPropertyValue("123456789012");

		when(propertyService.findBySourceAndPropertyName("ACCOUNTS", "npcidebitaccount")).thenReturn(configuration);

		ISOMsg msg = axisHandler.prepareCBSIso(chkTxnData, tranLog);

		assertNotNull(msg);
		try {
			assertEquals("1200", msg.getMTI());
		} catch (ISOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		assertEquals("400000", msg.getString(3));
		assertEquals("IMPSP2AIN", msg.getString(42));
		assertEquals("MCHEK", msg.getString(43));
		assertNotNull(msg.getString(125));
	}

	// -------------------------------------------------------
	// prepareReversalCreditRequest
	// -------------------------------------------------------

	@Test
	void testPrepareReversalWithoutTransactionId() {

		tranLog.setTxnid(null);

		ISOMsg msg = axisHandler.prepareReversalCreditRequest(payData, tranLog);

		assertNull(msg);

		verifyNoInteractions(cbsTranlogMapperServiceImpl);
	}

	@Test
	void testPrepareReversalWithoutCbsTranlog() {

		when(cbsTranlogMapperServiceImpl.findByTxnid("TXN123456")).thenReturn(null);

		ISOMsg msg = axisHandler.prepareReversalCreditRequest(payData, tranLog);

		assertNull(msg);
	}

	@Test
	void testPrepareReversalWithEmptyCbsData() {

		CBSTranlog cbsTranlog = new CBSTranlog();
		cbsTranlog.setCbsdata(" ");

		when(cbsTranlogMapperServiceImpl.findByTxnid("TXN123456")).thenReturn(cbsTranlog);

		ISOMsg msg = axisHandler.prepareReversalCreditRequest(payData, tranLog);

		assertNull(msg);
	}

	@Test
	void testPrepareReversalWithInvalidCbsData() {

		CBSTranlog cbsTranlog = new CBSTranlog();
		cbsTranlog.setCbsdata("INVALID_CBS_DATA");

		when(cbsTranlogMapperServiceImpl.findByTxnid("TXN123456")).thenReturn(cbsTranlog);

		ISOMsg msg = axisHandler.prepareReversalCreditRequest(payData, tranLog);

		// Invalid packed data is handled by the service.
		assertNotNull(msg);
	}

	// -------------------------------------------------------
	// getCbsDetailsDetails
	// -------------------------------------------------------

	@Test
	void testGetCbsDetailsDetailsWithNullSource() {

		String result = axisHandler.getCbsDetailsDetails(null);

		assertNull(result);
	}

	@Test
	void testGetCbsDetailsDetailsWithInvalidSource() {

		ISOSource source = mock(ISOSource.class);

		String result = axisHandler.getCbsDetailsDetails(source);

		assertNull(result);
	}

	@Test
	void testGetCbsDetailsDetailsSuccess() throws Exception {

		ASCIIChannel channel = mock(ASCIIChannel.class);
		Socket socket = mock(Socket.class);

		InetAddress address = InetAddress.getByName("127.0.0.1");

		when(channel.getSocket()).thenReturn(socket);
		when(socket.getInetAddress()).thenReturn(address);
		when(socket.getPort()).thenReturn(5000);

		String result = axisHandler.getCbsDetailsDetails(channel);

		assertEquals("127.0.0.1:5000", result);
	}

	@Test
	void testPrepareCBSIsoHandlesISOException() throws Exception {

		try (MockedConstruction<ISOMsg> mockedConstruction = mockConstruction(ISOMsg.class,
				(mock, context) -> doThrow(new ISOException("Forced ISO exception")).when(mock).set(3, "400000"))) {

			ISOMsg result = axisHandler.prepareCBSIso(payData, "123456789012", tranLog);

			assertNotNull(result);
			assertEquals(1, mockedConstruction.constructed().size());

			verify(mockedConstruction.constructed().get(0)).set(3, "400000");
		}
	}

	@Test
	void testPrepareCBSIsoForChkTxnHandlesISOException() throws Exception {

		PropertyConfiguration propertyConfiguration = new PropertyConfiguration();
		propertyConfiguration.setPropertyValue("123456789012");

		when(propertyService.findBySourceAndPropertyName("ACCOUNTS", "npcidebitaccount"))
				.thenReturn(propertyConfiguration);

		try (MockedConstruction<ISOMsg> mockedConstruction = mockConstruction(ISOMsg.class,
				(mock, context) -> doThrow(new ISOException("Forced ISO exception")).when(mock).set(3, "400000"))) {

			ISOMsg result = axisHandler.prepareCBSIso(chkTxnData, tranLog);

			assertNotNull(result);
			assertEquals(1, mockedConstruction.constructed().size());

			verify(propertyService).findBySourceAndPropertyName("ACCOUNTS", "npcidebitaccount");

			verify(mockedConstruction.constructed().get(0)).set(3, "400000");
		}
	}

	// -------------------------------------------------------
	// prepareReversalCreditRequest - Success with optional fields
	// -------------------------------------------------------

	@Test
	void testPrepareReversalCreditRequestSuccess() throws Exception {

		CBSTranlog cbsTranlog = new CBSTranlog();
		cbsTranlog.setCbsdata("VALID_PACKED_DATA");

		when(cbsTranlogMapperServiceImpl.findByTxnid("TXN123456")).thenReturn(cbsTranlog);

		ISOMsg debitReq = createDebitRequest(true, true);

		try (MockedStatic<PayUtil> payUtilMock = mockStatic(PayUtil.class);
				MockedConstruction<ISOMsg> mockedConstruction = mockConstruction(ISOMsg.class)) {

			payUtilMock.when(() -> PayUtil.fromPackedString("VALID_PACKED_DATA")).thenReturn(debitReq);

			ISOMsg result = axisHandler.prepareReversalCreditRequest(payData, tranLog);

			assertNotNull(result);
			assertEquals(1, mockedConstruction.constructed().size());

			ISOMsg reversalReq = mockedConstruction.constructed().get(0);

			verify(reversalReq).setMTI("1420");
			verify(reversalReq).set(3, "400000");
			verify(reversalReq).set(4, "000000001000");
			verify(reversalReq).set(11, "123456");
			verify(reversalReq).set(24, "400");
			verify(reversalReq).set(49, "INR");
			verify(reversalReq).set(46, "123C456");
			verify(reversalReq).set(126, "FIELD126");
			verify(reversalReq).set(127, "FIELD127");
			verify(reversalReq).set(eq(125), anyString());
			verify(reversalReq).set(eq(102), anyString());
			verify(reversalReq).set(eq(103), anyString());
			verify(reversalReq).set(eq(56), anyString());
		}
	}

	// -------------------------------------------------------
	// prepareReversalCreditRequest - Optional fields absent
	// -------------------------------------------------------

	@Test
	void testPrepareReversalCreditRequestWithoutOptionalFields() throws Exception {

		CBSTranlog cbsTranlog = new CBSTranlog();
		cbsTranlog.setCbsdata("VALID_PACKED_DATA");

		when(cbsTranlogMapperServiceImpl.findByTxnid("TXN123456")).thenReturn(cbsTranlog);

		ISOMsg debitReq = createDebitRequest(false, false);

		try (MockedStatic<PayUtil> payUtilMock = mockStatic(PayUtil.class);
				MockedConstruction<ISOMsg> mockedConstruction = mockConstruction(ISOMsg.class)) {

			payUtilMock.when(() -> PayUtil.fromPackedString("VALID_PACKED_DATA")).thenReturn(debitReq);

			ISOMsg result = axisHandler.prepareReversalCreditRequest(payData, tranLog);

			assertNotNull(result);
			assertEquals(1, mockedConstruction.constructed().size());

			ISOMsg reversalReq = mockedConstruction.constructed().get(0);

			verify(reversalReq).setMTI("1420");
			verify(reversalReq).set(3, "400000");
			verify(reversalReq).set(11, tranLog.getRrn());

			verify(reversalReq, never()).set(eq(46), anyString());
			verify(reversalReq, never()).set(eq(126), anyString());
			verify(reversalReq, never()).set(eq(127), anyString());
		}
	}

	// -------------------------------------------------------
	// prepareReversalCreditRequest - ISOException catch block
	// -------------------------------------------------------

	@Test
	void testPrepareReversalCreditRequestHandlesISOException() throws Exception {

		CBSTranlog cbsTranlog = new CBSTranlog();
		cbsTranlog.setCbsdata("VALID_PACKED_DATA");

		when(cbsTranlogMapperServiceImpl.findByTxnid("TXN123456")).thenReturn(cbsTranlog);

		ISOMsg debitReq = mock(ISOMsg.class);

		try (MockedStatic<PayUtil> payUtilMock = mockStatic(PayUtil.class);
				MockedConstruction<ISOMsg> mockedConstruction = mockConstruction(ISOMsg.class, (mock,
						context) -> doThrow(new ISOException("Forced ISO exception")).when(mock).set(3, "400000"))) {

			payUtilMock.when(() -> PayUtil.fromPackedString("VALID_PACKED_DATA")).thenReturn(debitReq);

			ISOMsg result = axisHandler.prepareReversalCreditRequest(payData, tranLog);

			assertNotNull(result);
			assertEquals(1, mockedConstruction.constructed().size());

			verify(mockedConstruction.constructed().get(0)).set(3, "400000");
		}
	}

	@Test
	void testPrepareInwardReqChkTxnExecutesPaddingBranches() throws Exception {

		tranLog.setBeneaccountnumber("12345678");
		tranLog.setRemittoraccountnumber("87654321");
		tranLog.setTid("ABC123");
		tranLog.setRemittorname("BOB");

		String result = invokePrepareInward(chkTxnData, "87654321", tranLog);

		assertNotNull(result);

		String[] narrationParts = result.split("~", -1);

		assertEquals(3, narrationParts.length);
		assertEquals(49, narrationParts[0].length());
		assertEquals(49, narrationParts[1].length());
	}

	@Test
	void testPrepareInwardReqChkTxnHandlesISOException() throws Exception {

		tranLog.setBeneaccountnumber("12345678");
		tranLog.setRemittoraccountnumber("87654321");
		tranLog.setTid("ABC123");
		tranLog.setRemittorname("BOB");

		try (MockedStatic<AxisHandler> mockedStatic = mockStatic(AxisHandler.class, CALLS_REAL_METHODS)) {

			mockedStatic
					.when(() -> AxisHandler.padright(org.mockito.ArgumentMatchers.anyString(),
							org.mockito.ArgumentMatchers.eq(49), org.mockito.ArgumentMatchers.eq(' ')))
					.thenThrow(new ISOException("Forced ISO exception"));

			String result = invokePrepareInward(chkTxnData, "87654321", tranLog);

			// f125 is not assigned because the exception occurs
			// before the narration concatenation.
			assertNull(result);

			mockedStatic.verify(() -> AxisHandler.padright(org.mockito.ArgumentMatchers.anyString(),
					org.mockito.ArgumentMatchers.eq(49), org.mockito.ArgumentMatchers.eq(' ')));
		}
	}

	private String invokePrepareInward(ReqChkTxnData req, String remittorAccountNo, TranLog transactionLog)
			throws Exception {

		Method method = AxisHandler.class.getDeclaredMethod("prepareInward", ReqChkTxnData.class, String.class,
				TranLog.class);

		method.setAccessible(true);

		return (String) method.invoke(axisHandler, req, remittorAccountNo, transactionLog);
	}

	private ISOMsg createDebitRequest(boolean includeOptionalFields, boolean includeField11) throws ISOException {

		ISOMsg debitReq = mock(ISOMsg.class);

		when(debitReq.getString(4)).thenReturn("000000001000");
		when(debitReq.getString(12)).thenReturn("123456");
		when(debitReq.getString(14)).thenReturn("2912");
		when(debitReq.getString(17)).thenReturn("1111");
		when(debitReq.getString(32)).thenReturn("12345678901");
		when(debitReq.getString(34)).thenReturn("MCHEK");
		when(debitReq.getString(41)).thenReturn("TERM0001");
		when(debitReq.getString(42)).thenReturn("MERCHANT");
		when(debitReq.getString(43)).thenReturn("MCHEK");
		when(debitReq.getString(123)).thenReturn("ABC");

		when(debitReq.hasField(11)).thenReturn(includeField11);

		if (includeField11) {
			when(debitReq.getString(11)).thenReturn("123456");
		}

		when(debitReq.hasField(46)).thenReturn(includeOptionalFields);
		when(debitReq.hasField(126)).thenReturn(includeOptionalFields);
		when(debitReq.hasField(127)).thenReturn(includeOptionalFields);

		if (includeOptionalFields) {
			when(debitReq.getString(46)).thenReturn("123D456");
			when(debitReq.getString(126)).thenReturn("FIELD126");
			when(debitReq.getString(127)).thenReturn("FIELD127");
		}

		return debitReq;
	}
}
