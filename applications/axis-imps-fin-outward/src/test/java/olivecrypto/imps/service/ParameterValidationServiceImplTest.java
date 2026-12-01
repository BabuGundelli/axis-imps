package olivecrypto.imps.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.lang.reflect.Field;
import java.util.HashMap;

import org.jpos.iso.ISOUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.IFSCService;
import olivecrypto.imps.dao.service.IfscBlockedService;
import olivecrypto.imps.dao.service.NBinService;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.IFSC;
import olivecrypto.imps.domain.IfscBlocked;
import olivecrypto.imps.domain.NBin;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.IMPSValidationException;
import olivecrypto.imps.util.MoneyUtil;
import olivecrypto.imps.util.OutwardUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class ParameterValidationServiceImplTest {

	@Mock ServiceProviderService serviceProviderService;
	@Mock IFSCService ifscService;
	@Mock NBinService nBinService;
	@Mock IfscBlockedService ifscBlockedService;
	@Mock PropertyService propertyService;
	@Mock OutwardUtil outwardUtil;
	@Mock ServiceProvider sp;
	@Mock IFSC ifsc;
	@Mock NBin nbin;
	@Mock IfscBlocked blocked;

	ParameterValidationServiceImpl service;
	IMPSReqTrace trace;
	P2AOutwardRequest req;

	@BeforeEach
	void setUp() {
		service = new ParameterValidationServiceImpl(serviceProviderService, ifscService, nBinService,
				ifscBlockedService, propertyService, outwardUtil);

		trace = mock(IMPSReqTrace.class);
		trace.contextMap = new HashMap<>();
		trace.apiName = "P2AREQPAY";
		trace.txnId = "TXN1";
		trace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);

		req = new P2AOutwardRequest();
		req.reqTrace = trace;
		req.requestId = "REQ1";
		req.remitterMobileNumber = "9876543210";
		req.remitterName = "Remitter";
		req.remarks = "remarks";
		req.remitterAccntNum = "ACC1";
		req.remitterMmid = "1234567";
		req.mobServiceProviderId = "MSP1";
		req.beneIfsc = "HDFC0001234";
		req.beneAccntNum = "BENEACC";
		req.amount = "100.50";

		when(sp.getMspId()).thenReturn("MSP1");
		when(sp.getValidateAccNo()).thenReturn("0");
		when(sp.getResponseEnabled()).thenReturn("1");
		when(sp.getAccountNumber()).thenReturn("ACC1");
		when(sp.getMmid()).thenReturn("1234567");
		when(sp.getMobileNo()).thenReturn("9876543210");

		when(outwardUtil.getRRN()).thenReturn(new String[] { "RRN1", "STAN1" });
		when(ifsc.getNbin()).thenReturn("NB01");
		when(ifscService.findByIfsc("HDFC0001234")).thenReturn(ifsc);
		when(ifscBlockedService.findByIfsc(anyString())).thenReturn(null);
	}

	private P2POutwardRequest newP2P() {
		P2POutwardRequest p = new P2POutwardRequest();
		p.reqTrace = trace;
		p.remitterMobileNumber = "9876543210";
		p.remitterName = "Remitter";
		p.remarks = "remarks";
		p.amount = "100.50";
		p.mobServiceProviderId = "MSP1";
		p.beneMmid = "ABCD1234567";
		return p;
	}

	private void setFir(P2AOutwardRequest r, String originator, String bene) throws Exception {
		Field f = P2AOutwardRequest.class.getField("fir");
		Object fir = f.get(r);
		if (fir == null) {
			fir = f.getType().getDeclaredConstructor().newInstance();
			f.set(r, fir);
		}
		ReflectionTestUtils.setField(fir, "originatorName", originator);
		ReflectionTestUtils.setField(fir, "beneficiaryCustomerName", bene);
	}

	private IMPSValidationException validationError(org.junit.jupiter.api.function.Executable e) {
		return assertThrows(IMPSValidationException.class, e);
	}

	// ========================= parameterValidationP2AReqPay =========================

	@Test
	void p2aReqPay_valid_setsContextAndReturnsTrue() throws Exception {
		req.rptCode = "RPT1";
		req.chequeDetails = "CHQ1";

		assertTrue(service.parameterValidationP2AReqPay(req));

		assertEquals("919876543210", req.remitterMobileNumber);
		assertEquals(MoneyUtil.toPaisa("100.50"), trace.contextMap.get(ReqTraceFields.TXNAMOUNT));
		assertEquals("RPT1", trace.contextMap.get("RPTCODE"));
		assertEquals("CHQ1", trace.contextMap.get(ReqTraceFields.CHEQUEDETAILS));
		assertEquals("RRN1", trace.contextMap.get(ReqTraceFields.RRN));
		assertEquals("STAN1", trace.contextMap.get(ReqTraceFields.STAN));
		verify(trace).addNewEntry("VALIDATION_COMPLETED");
	}

	@Test
	void p2aReqPay_twelveDigitMobile_stripsCountryCodeAndReprefixes() throws Exception {
		req.remitterMobileNumber = "919876543210";

		service.parameterValidationP2AReqPay(req);

		assertEquals("919876543210", req.remitterMobileNumber);
	}

	@Test
	void p2aReqPay_shortMobile_isZeroPaddedRightThenPrefixed() throws Exception {
		req.remitterMobileNumber = "12345";

		service.parameterValidationP2AReqPay(req);

		assertEquals("91" + ISOUtil.zeropadRight("12345", 10), req.remitterMobileNumber);
	}

	@Test
	void p2aReqPay_elevenDigitMobile_keepsLastTenThenPrefixes() throws Exception {
		req.remitterMobileNumber = "09876543210";

		service.parameterValidationP2AReqPay(req);

		assertEquals("919876543210", req.remitterMobileNumber);
	}

	@Test
	void p2aReqPay_thirteenDigitMobile_keepsLastTen() throws Exception {
		req.remitterMobileNumber = "0019876543210";

		service.parameterValidationP2AReqPay(req);

		assertEquals("919876543210", req.remitterMobileNumber);
	}

	@Test
	void p2aReqPay_longNameAndRemarksAreTruncated() throws Exception {
		req.remitterName = "N".repeat(150);
		req.remarks = "R".repeat(80);

		service.parameterValidationP2AReqPay(req);

		assertEquals(99, req.remitterName.length());
		assertEquals(50, req.remarks.length());
	}

	@Test
	void p2aReqPay_boundaryLengthsAreKept() throws Exception {
		req.remitterName = "N".repeat(99);
		req.remarks = "R".repeat(50);

		service.parameterValidationP2AReqPay(req);

		assertEquals(99, req.remitterName.length());
		assertEquals(50, req.remarks.length());
	}

	@Test
	void p2aReqPay_nullNameAndRemarks_becomeEmptyStrings() throws Exception {
		req.remitterName = null;
		req.remarks = null;

		service.parameterValidationP2AReqPay(req);

		assertEquals("", req.remitterName);
		assertEquals("", req.remarks);
	}

	@Test
	void p2aReqPay_blankOptionalFields_areNotPutInContext() throws Exception {
		req.amount = " ";
		req.rptCode = null;
		req.chequeDetails = "";

		service.parameterValidationP2AReqPay(req);

		assertFalse(trace.contextMap.containsKey(ReqTraceFields.TXNAMOUNT));
		assertFalse(trace.contextMap.containsKey("RPTCODE"));
		assertFalse(trace.contextMap.containsKey(ReqTraceFields.CHEQUEDETAILS));
	}

	@Test
	void p2aReqPay_lobAndCrn_bothExtracted() throws Exception {
		req.crnNumber = "RET/12345";

		service.parameterValidationP2AReqPay(req);

		assertEquals("RET", trace.contextMap.get("LOB"));
		assertEquals("12345", trace.contextMap.get("CRN_NUMBER"));
	}

	@Test
	void p2aReqPay_lobTooShort_onlyCrnStored() throws Exception {
		req.crnNumber = "AB/123";

		service.parameterValidationP2AReqPay(req);

		assertFalse(trace.contextMap.containsKey("LOB"));
		assertEquals("123", trace.contextMap.get("CRN_NUMBER"));
	}

	@Test
	void p2aReqPay_lobTooLong_onlyCrnStored() throws Exception {
		req.crnNumber = "TOOLONG/123";

		service.parameterValidationP2AReqPay(req);

		assertFalse(trace.contextMap.containsKey("LOB"));
		assertEquals("123", trace.contextMap.get("CRN_NUMBER"));
	}

	@Test
	void p2aReqPay_emptyLobBeforeSlash_onlyCrnStored() throws Exception {
		req.crnNumber = "/123";

		service.parameterValidationP2AReqPay(req);

		assertFalse(trace.contextMap.containsKey("LOB"));
		assertEquals("123", trace.contextMap.get("CRN_NUMBER"));
	}

	@Test
	void p2aReqPay_lobWithMissingCrn_onlyLobStored() throws Exception {
		req.crnNumber = "RET/";

		service.parameterValidationP2AReqPay(req);

		assertEquals("RET", trace.contextMap.get("LOB"));
		assertFalse(trace.contextMap.containsKey("CRN_NUMBER"));
	}

	@Test
	void p2aReqPay_invalidLobWithMissingCrn_nothingStored() throws Exception {
		req.crnNumber = "AB/";

		service.parameterValidationP2AReqPay(req);

		assertFalse(trace.contextMap.containsKey("LOB"));
		assertFalse(trace.contextMap.containsKey("CRN_NUMBER"));
	}

	@Test
	void p2aReqPay_crnWithoutSlash_storedAsCrn() throws Exception {
		req.crnNumber = "98765";

		service.parameterValidationP2AReqPay(req);

		assertFalse(trace.contextMap.containsKey("LOB"));
		assertEquals("98765", trace.contextMap.get("CRN_NUMBER"));
	}

	@Test
	void p2aReqPay_nullOrEmptyCrn_nothingStored() throws Exception {
		req.crnNumber = null;
		service.parameterValidationP2AReqPay(req);
		req.crnNumber = "";
		service.parameterValidationP2AReqPay(req);

		assertFalse(trace.contextMap.containsKey("LOB"));
		assertFalse(trace.contextMap.containsKey("CRN_NUMBER"));
	}

	@Test
	void p2aReqPay_nullMobile_becomesSystemMalfunction() {
		req.remitterMobileNumber = null;

		IMPSException ex = assertThrows(IMPSException.class, () -> service.parameterValidationP2AReqPay(req));

		assertEquals(ResultCode.SYSTEM_MALFUNCTION, ex.getCode());
		assertEquals(ReqTraceFields.SYSTEM_MALFUNCTION, ex.getDescription());
	}

	@Test
	void p2aReqPay_rrnGenerationFails_becomesSystemMalfunction() {
		when(outwardUtil.getRRN()).thenThrow(new RuntimeException("rrn down"));

		IMPSException ex = assertThrows(IMPSException.class, () -> service.parameterValidationP2AReqPay(req));

		assertEquals(ResultCode.SYSTEM_MALFUNCTION, ex.getCode());
	}

	// ========================= validateDatabeforeReqLogCapture =========================

	@Test
	void reqLogCapture_valid_setsMspIdAndNbinFromIfsc() throws Exception {
		service.validateDatabeforeReqLogCapture(req);

		assertEquals("MSP1", trace.contextMap.get(ReqTraceFields.MSPID));
		assertEquals("NB01", trace.contextMap.get(ReqTraceFields.NBIN));
		verify(nBinService, never()).findByIfsc(anyString());
	}

	@Test
	void reqLogCapture_axisSuvidha_matchingDetails_defaultsBlankName() throws Exception {
		when(sp.getMspId()).thenReturn("AXISSUVIDHA");
		req.remitterName = "";

		service.validateDatabeforeReqLogCapture(req);

		assertEquals("SUVIDHA", req.remitterName);
	}

	@Test
	void reqLogCapture_axisSuvidha_keepsProvidedName() throws Exception {
		when(sp.getMspId()).thenReturn("AXISSUVIDHA");

		service.validateDatabeforeReqLogCapture(req);

		assertEquals("Remitter", req.remitterName);
	}

	@Test
	void reqLogCapture_axisSuvidha_accountMismatch_notPermitted() {
		when(sp.getMspId()).thenReturn("AXISSUVIDHA");
		when(sp.getAccountNumber()).thenReturn("OTHER");

		IMPSValidationException e = validationError(() -> service.validateDatabeforeReqLogCapture(req));

		assertEquals("56", e.getCode());
		assertEquals("Txn Not Permitted", e.getDescription());
	}

	@Test
	void reqLogCapture_axisSuvidha_mmidMismatch_notPermitted() {
		when(sp.getMspId()).thenReturn("AXISSUVIDHA");
		when(sp.getMmid()).thenReturn("9999999");

		assertEquals("56", validationError(() -> service.validateDatabeforeReqLogCapture(req)).getCode());
	}

	@Test
	void reqLogCapture_axisSuvidha_mobileMismatch_notPermitted() {
		when(sp.getMspId()).thenReturn("AXISSUVIDHA");
		when(sp.getMobileNo()).thenReturn("1111111111");

		assertEquals("56", validationError(() -> service.validateDatabeforeReqLogCapture(req)).getCode());
	}

	@Test
	void reqLogCapture_axisUssd_defaultsBlankName() throws Exception {
		when(sp.getMspId()).thenReturn("AXISUSSD");
		req.remitterName = null;

		service.validateDatabeforeReqLogCapture(req);

		assertEquals("AXISREMIT", req.remitterName);
	}

	@Test
	void reqLogCapture_requestIdTooLong_responseEnabled_includesRequestId() {
		req.requestId = "R".repeat(21);

		IMPSValidationException e = validationError(() -> service.validateDatabeforeReqLogCapture(req));

		assertEquals("R12", e.getCode());
		assertEquals(req.requestId, e.getRequestId());
	}

	@Test
	void reqLogCapture_requestIdTooLong_responseDisabled_omitsRequestId() {
		when(sp.getResponseEnabled()).thenReturn("0");
		req.requestId = "R".repeat(21);

		IMPSValidationException e = validationError(() -> service.validateDatabeforeReqLogCapture(req));

		assertEquals("R12", e.getCode());
		assertNull(e.getRequestId());
	}

	@Test
	void reqLogCapture_requestIdExactly20_isAccepted() throws Exception {
		req.requestId = "R".repeat(20);

		service.validateDatabeforeReqLogCapture(req);

		assertEquals("NB01", trace.contextMap.get(ReqTraceFields.NBIN));
	}

	@Test
	void reqLogCapture_ifscTooLong_responseEnabled_includesRequestId() {
		req.beneIfsc = "HDFC00012345";

		IMPSValidationException e = validationError(() -> service.validateDatabeforeReqLogCapture(req));

		assertEquals("MJ", e.getCode());
		assertEquals("REQ1", e.getRequestId());
	}

	@Test
	void reqLogCapture_ifscTooLong_responseDisabled_omitsRequestId() {
		when(sp.getResponseEnabled()).thenReturn("0");
		req.beneIfsc = "HDFC00012345";

		IMPSValidationException e = validationError(() -> service.validateDatabeforeReqLogCapture(req));

		assertEquals("MJ", e.getCode());
		assertNull(e.getRequestId());
	}

	@Test
	void reqLogCapture_beneAccountMissing_declines92() {
		req.beneAccntNum = "  ";

		IMPSValidationException e = validationError(() -> service.validateDatabeforeReqLogCapture(req));

		assertEquals("92", e.getCode());
		assertEquals("BENE_ACCOUNT_NO NOT PRESENT", e.getDescription());
	}

	@Test
	void reqLogCapture_shortRemitterMmid_declinesD12() {
		req.remitterMmid = "123456";

		assertEquals("D12", validationError(() -> service.validateDatabeforeReqLogCapture(req)).getCode());
	}

	@Test
	void reqLogCapture_nullRemitterMmid_isAccepted() throws Exception {
		req.remitterMmid = null;

		service.validateDatabeforeReqLogCapture(req);

		assertEquals("NB01", trace.contextMap.get(ReqTraceFields.NBIN));
	}

	@Test
	void reqLogCapture_validateAccNo_matchingDetails_isAccepted() throws Exception {
		when(sp.getValidateAccNo()).thenReturn("1");
		when(sp.getAccountNumber()).thenReturn("ACC0,ACC1,ACC2");

		service.validateDatabeforeReqLogCapture(req);

		assertEquals("NB01", trace.contextMap.get(ReqTraceFields.NBIN));
	}

	@Test
	void reqLogCapture_validateAccNo_accountNotListed_notPermitted() {
		when(sp.getValidateAccNo()).thenReturn("1");
		when(sp.getAccountNumber()).thenReturn("OTHER1,OTHER2");

		assertEquals("56", validationError(() -> service.validateDatabeforeReqLogCapture(req)).getCode());
	}

	@Test
	void reqLogCapture_validateAccNo_mmidMismatch_notPermitted() {
		when(sp.getValidateAccNo()).thenReturn("1");
		when(sp.getMmid()).thenReturn("9999999");

		assertEquals("56", validationError(() -> service.validateDatabeforeReqLogCapture(req)).getCode());
	}

	@Test
	void reqLogCapture_validateAccNo_mobileMismatch_notPermitted() {
		when(sp.getValidateAccNo()).thenReturn("1");
		when(sp.getMobileNo()).thenReturn("1111111111");

		assertEquals("56", validationError(() -> service.validateDatabeforeReqLogCapture(req)).getCode());
	}

	@Test
	void reqLogCapture_ifscBlocked_responseEnabled_includesRequestId() {
		when(ifscBlockedService.findByIfsc("HDFC0001234")).thenReturn(blocked);

		IMPSValidationException e = validationError(() -> service.validateDatabeforeReqLogCapture(req));

		assertEquals("MJ", e.getCode());
		assertEquals("REQ1", e.getRequestId());
	}

	@Test
	void reqLogCapture_ifscBlocked_responseDisabled_omitsRequestId() {
		when(sp.getResponseEnabled()).thenReturn("0");
		when(ifscBlockedService.findByIfsc("HDFC0001234")).thenReturn(blocked);

		IMPSValidationException e = validationError(() -> service.validateDatabeforeReqLogCapture(req));

		assertEquals("MJ", e.getCode());
		assertNull(e.getRequestId());
	}

	@Test
	void reqLogCapture_ifscNotFound_usesNbinTableByIfscPrefix() throws Exception {
		when(ifscService.findByIfsc("HDFC0001234")).thenReturn(null);
		when(nbin.getNbin()).thenReturn("NB02");
		when(nBinService.findByIfsc("HDFC")).thenReturn(nbin);

		service.validateDatabeforeReqLogCapture(req);

		assertEquals("NB02", trace.contextMap.get(ReqTraceFields.NBIN));
	}

	@Test
	void reqLogCapture_ifscWithBlankNbin_fallsBackToNbinTable() throws Exception {
		when(ifsc.getNbin()).thenReturn(" ");
		when(nbin.getNbin()).thenReturn("NB02");
		when(nBinService.findByIfsc("HDFC")).thenReturn(nbin);

		service.validateDatabeforeReqLogCapture(req);

		assertEquals("NB02", trace.contextMap.get(ReqTraceFields.NBIN));
	}

	@Test
	void reqLogCapture_noNbinAnywhere_responseEnabled_declinesMjWithRequestId() {
		when(ifscService.findByIfsc("HDFC0001234")).thenReturn(null);
		when(nBinService.findByIfsc("HDFC")).thenReturn(null);

		IMPSValidationException e = validationError(() -> service.validateDatabeforeReqLogCapture(req));

		assertEquals("MJ", e.getCode());
		assertEquals("REQ1", e.getRequestId());
	}

	@Test
	void reqLogCapture_noNbinAnywhere_responseDisabled_declinesMjWithoutRequestId() {
		when(sp.getResponseEnabled()).thenReturn("0");
		when(ifscService.findByIfsc("HDFC0001234")).thenReturn(null);
		when(nBinService.findByIfsc("HDFC")).thenReturn(null);

		IMPSValidationException e = validationError(() -> service.validateDatabeforeReqLogCapture(req));

		assertEquals("MJ", e.getCode());
		assertNull(e.getRequestId());
	}

	@Test
	void reqLogCapture_nbinRowWithBlankValue_declinesMj() {
		when(ifscService.findByIfsc("HDFC0001234")).thenReturn(null);
		when(nbin.getNbin()).thenReturn("");
		when(nBinService.findByIfsc("HDFC")).thenReturn(nbin);

		assertEquals("MJ", validationError(() -> service.validateDatabeforeReqLogCapture(req)).getCode());
	}

	// ========================= parameterValidationP2AFirReqPay =========================

	@Test
	void firReqPay_valid_setsContextAndReturnsTrue() throws Exception {
		assertTrue(service.parameterValidationP2AFirReqPay(req));

		assertEquals(MoneyUtil.toPaisa("100.50"), trace.contextMap.get(ReqTraceFields.TXNAMOUNT));
		assertEquals("RRN1", trace.contextMap.get(ReqTraceFields.RRN));
		assertEquals("STAN1", trace.contextMap.get(ReqTraceFields.STAN));
		verify(trace).addNewEntry("VALIDATION_COMPLETED");
	}

	@Test
	void firReqPay_ifscMissingAndNbinTableMissing_throwsMj() {
		when(ifscService.findByIfsc("HDFC0001234")).thenReturn(null);
		when(nBinService.findByIfsc("HDFC")).thenReturn(null);

		IMPSValidationException e = validationError(() -> service.parameterValidationP2AFirReqPay(req));

		assertEquals("MJ", e.getCode());
	}

	@Test
	void firReqPay_ifscBlankNbinAndNbinTableBlank_throwsMj() {
		when(ifsc.getNbin()).thenReturn("");
		when(nbin.getNbin()).thenReturn(" ");
		when(nBinService.findByIfsc("HDFC")).thenReturn(nbin);

		assertEquals("MJ", validationError(() -> service.parameterValidationP2AFirReqPay(req)).getCode());
	}

	@Test
	void firReqPay_ifscMissingButNbinTableHasValue_isAccepted() throws Exception {
		when(ifscService.findByIfsc("HDFC0001234")).thenReturn(null);
		when(nbin.getNbin()).thenReturn("NB02");
		when(nBinService.findByIfsc("HDFC")).thenReturn(nbin);

		assertTrue(service.parameterValidationP2AFirReqPay(req));
	}

	@Test
	void firReqPay_ifscBlocked_throwsImpsException92() {
		when(ifscBlockedService.findByIfsc("HDFC0001234")).thenReturn(blocked);

		IMPSException e = assertThrows(IMPSException.class, () -> service.parameterValidationP2AFirReqPay(req));

		assertEquals("92", e.getCode());
		assertEquals("INVALID NBIN", e.getDescription());
	}

	@Test
	void firReqPay_axisSuvidha_mismatch_throwsNotPermitted() {
		when(sp.getMspId()).thenReturn("AXISSUVIDHA");
		when(sp.getAccountNumber()).thenReturn("OTHER");

		IMPSValidationException e = validationError(() -> service.parameterValidationP2AFirReqPay(req));

		assertEquals("56", e.getCode());
	}

	@Test
	void firReqPay_axisSuvidha_match_defaultsBlankName() throws Exception {
		when(sp.getMspId()).thenReturn("AXISSUVIDHA");
		req.remitterName = null;

		service.parameterValidationP2AFirReqPay(req);

		assertEquals("SUVIDHA", req.remitterName);
	}

	@Test
	void firReqPay_axisUssd_defaultsBlankName() throws Exception {
		when(sp.getMspId()).thenReturn("AXISUSSD");
		req.remitterName = "";

		service.parameterValidationP2AFirReqPay(req);

		assertEquals("AXISREMIT", req.remitterName);
	}

	@Test
	void firReqPay_truncatesNameAndRemarks_andDefaultsNulls() throws Exception {
		req.remitterName = "N".repeat(120);
		req.remarks = "R".repeat(70);
		service.parameterValidationP2AFirReqPay(req);
		assertEquals(99, req.remitterName.length());
		assertEquals(50, req.remarks.length());

		req.remitterName = null;
		req.remarks = null;
		service.parameterValidationP2AFirReqPay(req);
		assertEquals("", req.remitterName);
		assertEquals("", req.remarks);
	}

	@Test
	void firReqPay_blankAmount_notPutInContext() throws Exception {
		req.amount = null;

		service.parameterValidationP2AFirReqPay(req);

		assertFalse(trace.contextMap.containsKey(ReqTraceFields.TXNAMOUNT));
	}

	@Test
	void firReqPay_unexpectedException_isSwallowedAndTraced() throws Exception {
		when(outwardUtil.getRRN()).thenThrow(new RuntimeException("rrn down"));

		assertTrue(service.parameterValidationP2AFirReqPay(req));

		verify(trace).logTrace("rrn down", IMPSReqTrace.PROCESS_END);
		verify(trace, never()).addNewEntry("VALIDATION_COMPLETED");
	}

	@Test
	void firReqPay_serviceProviderMissing_isSwallowedAndReturnsTrue() throws Exception {
		trace.contextMap.remove(ReqTraceFields.SERVICEPROVIDER);

		assertTrue(service.parameterValidationP2AFirReqPay(req));

		verify(trace, never()).addNewEntry("VALIDATION_COMPLETED");
	}

	// ========================= validateFIRDatabeforeReqLogCapture =========================

	@Test
	void firReqLogCapture_twelveDigitMobile_stripsFirstTwoDigits() throws Exception {
		req.remitterMobileNumber = "919876543210";
		setFir(req, "orig", "bene");

		service.validateFIRDatabeforeReqLogCapture(req);

		assertEquals("9876543210", req.remitterMobileNumber);
	}

	@Test
	void firReqLogCapture_shortMobile_isZeroPaddedRight() throws Exception {
		req.remitterMobileNumber = "12345";
		setFir(req, "orig", "bene");

		service.validateFIRDatabeforeReqLogCapture(req);

		assertEquals(ISOUtil.zeropadRight("12345", 10), req.remitterMobileNumber);
	}

	@Test
	void firReqLogCapture_elevenDigitMobile_keepsLastTen() throws Exception {
		req.remitterMobileNumber = "09876543210";
		setFir(req, "orig", "bene");

		service.validateFIRDatabeforeReqLogCapture(req);

		assertEquals("9876543210", req.remitterMobileNumber);
	}

	@Test
	void firReqLogCapture_tenDigitMobile_unchanged() throws Exception {
		setFir(req, "orig", "bene");

		service.validateFIRDatabeforeReqLogCapture(req);

		assertEquals("9876543210", req.remitterMobileNumber);
	}

	@Test
	void firReqLogCapture_longNamesAreTruncatedTo100() throws Exception {
		setFir(req, "O".repeat(130), "B".repeat(101));

		service.validateFIRDatabeforeReqLogCapture(req);

		assertEquals("O".repeat(100), ReflectionTestUtils.getField(req.fir, "originatorName"));
		assertEquals("B".repeat(100), ReflectionTestUtils.getField(req.fir, "beneficiaryCustomerName"));
	}

	@Test
	void firReqLogCapture_namesUpTo100_areUnchanged() throws Exception {
		setFir(req, "O".repeat(100), "short");

		service.validateFIRDatabeforeReqLogCapture(req);

		assertEquals("O".repeat(100), ReflectionTestUtils.getField(req.fir, "originatorName"));
		assertEquals("short", ReflectionTestUtils.getField(req.fir, "beneficiaryCustomerName"));
	}

	// ========================= parameterValidationP2PReqPay =========================

	@Test
	void p2pReqPay_valid_setsContextAndReturnsTrue() throws Exception {
		P2POutwardRequest p = newP2P();

		assertTrue(service.parameterValidationP2PReqPay(p));

		assertEquals("919876543210", p.remitterMobileNumber);
		assertEquals(MoneyUtil.toPaisa("100.50"), trace.contextMap.get(ReqTraceFields.TXNAMOUNT));
		assertEquals("MSP1", trace.contextMap.get(ReqTraceFields.MSPID));
		assertEquals("ABCD", trace.contextMap.get(ReqTraceFields.NBIN));
		assertEquals("RRN1", trace.contextMap.get(ReqTraceFields.RRN));
		assertEquals("STAN1", trace.contextMap.get(ReqTraceFields.STAN));
		verify(trace).addNewEntry("VALIDATION_COMPLETED");
	}

	@Test
	void p2pReqPay_nonTenDigitMobile_isNotPrefixed() throws Exception {
		P2POutwardRequest p = newP2P();
		p.remitterMobileNumber = "919876543210";

		service.parameterValidationP2PReqPay(p);

		assertEquals("919876543210", p.remitterMobileNumber);
	}

	@Test
	void p2pReqPay_truncatesAndDefaultsNameAndRemarks() throws Exception {
		P2POutwardRequest p = newP2P();
		p.remitterName = "N".repeat(120);
		p.remarks = "R".repeat(70);
		service.parameterValidationP2PReqPay(p);
		assertEquals(99, p.remitterName.length());
		assertEquals(50, p.remarks.length());

		p.remitterName = null;
		p.remarks = null;
		service.parameterValidationP2PReqPay(p);
		assertEquals("", p.remitterName);
		assertEquals("", p.remarks);
	}

	@Test
	void p2pReqPay_blankAmount_notPutInContext() throws Exception {
		P2POutwardRequest p = newP2P();
		p.amount = "";

		service.parameterValidationP2PReqPay(p);

		assertFalse(trace.contextMap.containsKey(ReqTraceFields.TXNAMOUNT));
	}

	@Test
	void p2pReqPay_shortBeneMmid_throwsStringIndexOutOfBounds() {
		P2POutwardRequest p = newP2P();
		p.beneMmid = "ABC";

		assertThrows(StringIndexOutOfBoundsException.class, () -> service.parameterValidationP2PReqPay(p));
	}

	// ========================= check status =========================

	@Test
	void p2aCheckStatus_tenDigitMobile_isPrefixed() throws Exception {
		P2ACheckStatus c = new P2ACheckStatus();
		c.reqTrace = trace;
		c.remittermobilenumber = "9876543210";

		service.parameterValidationP2AcheckStatus(c);

		assertEquals("919876543210", c.remittermobilenumber);
		verify(trace).addNewEntry("VALIDATION_COMPLETED");
	}

	@Test
	void p2aCheckStatus_otherLength_isUnchanged() throws Exception {
		P2ACheckStatus c = new P2ACheckStatus();
		c.reqTrace = trace;
		c.remittermobilenumber = "919876543210";

		service.parameterValidationP2AcheckStatus(c);

		assertEquals("919876543210", c.remittermobilenumber);
		verify(trace).addNewEntry("VALIDATION_COMPLETED");
	}

	@Test
	void p2pCheckStatus_tenDigitMobile_isPrefixedAndReturnsFalse() throws Exception {
		P2PCheckStatus c = new P2PCheckStatus();
		c.reqTrace = trace;
		c.remittermobilenumber = "9876543210";

		assertFalse(service.parameterValidationP2PcheckStatus(c));

		assertEquals("919876543210", c.remittermobilenumber);
		verify(trace).addNewEntry("VALIDATION_COMPLETED");
	}

	@Test
	void p2pCheckStatus_otherLength_isUnchanged() throws Exception {
		P2PCheckStatus c = new P2PCheckStatus();
		c.reqTrace = trace;
		c.remittermobilenumber = "919876543210";

		service.parameterValidationP2PcheckStatus(c);

		assertEquals("919876543210", c.remittermobilenumber);
	}
}