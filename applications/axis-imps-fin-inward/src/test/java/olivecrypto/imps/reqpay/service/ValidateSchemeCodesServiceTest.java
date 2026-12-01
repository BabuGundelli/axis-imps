
package olivecrypto.imps.reqpay.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.data.service.SchemeCodesService;
import olivecrypto.imps.domain.IMPSSchemeCodes;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class ValidateSchemeCodesServiceTest {

	private static final String SCHEME_CODE = "SBI";
	private static final String SCHEMA = "SBIINR";
	private static final String SCHEME_GROUP = "P2AANDP2P";
	private static final String BLOCKED = "BLOCKED";
	private static final String NRE_BLOCKED = "NREBLOCKED";

	@InjectMocks
	private ValidateSchemeCodesService service;

	@Mock
	private PropertyService propertyService;

	@Mock
	private SchemeCodesService schemeCodesService;

	@Mock
	private PrepareAndSendRespPayService prepareAndSendRespPayService;

	private ReqPayData payData;

	@BeforeEach
	void setUp() {
		payData = new ReqPayData();
		payData.impsReqTrace = new IMPSReqTrace("PAY", "TXN123");
		payData.impsReqTrace.contextMap = new HashMap<>();

		Payer payer = new Payer();
		payer.setActype("SAV");
		payData.setPayer(payer);

		TranLog tranLog = new TranLog();
		tranLog.setRemitteracctype("SAV");
		tranLog.setProcessingcode("000000");

		payData.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		payData.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2ANORMALTXN);
		payData.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE,
				new String[] { SCHEME_CODE, "BENEFICIARY NAME", SCHEMA });
		payData.impsReqTrace.contextMap.put(ReqTraceFields.SCHEMA, SCHEMA);
		payData.impsReqTrace.contextMap.put(ReqTraceFields.SCHEMECODE, SCHEME_CODE);
	}

	@Test
	void validateSchemeCode_success() throws Exception {
		mockCommonProperties("false");
		mockSchemeCodes(null, null);

		assertDoesNotThrow(() -> service.validateSchemeCode(payData));

		verify(schemeCodesService).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED);
		verify(schemeCodesService).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCode_invalidCurrency() {
		payData.impsReqTrace.contextMap.put(ReqTraceFields.SCHEMA, "SBIUSD");

		assertEquals(ResultCode.INVALID_TRANSACTION,
				assertThrows(IMPSException.class, () -> service.validateSchemeCode(payData)).getCode());

		verify(schemeCodesService, never()).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED);
	}

	@Test
	void validateSchemeCode_invalidAllowedScheme() {
		mockProperty("imps", "p2a.allowed.schemes", "HDFC");

		assertEquals(ResultCode.INVALID_MAS,
				assertThrows(IMPSException.class, () -> service.validateSchemeCode(payData)).getCode());

		verify(schemeCodesService, never()).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED);
	}

	@Test
	void validateSchemeCode_blockedScheme() throws Exception {
		mockProperty("imps", "p2a.allowed.schemes", "SBI|HDF|ICI");

		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED)).thenReturn(createSchemeCode(true));

		IMPSException exception = assertThrows(IMPSException.class, () -> service.validateSchemeCode(payData));

		assertEquals(ResultCode.NRE_ACCOUNT, exception.getCode());
		assertEquals(ResultCode.NRE_ACCOUNT, payData.impsReqTrace.contextMap.get(ReqTraceFields.RC));

		verify(schemeCodesService, never()).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCode_nroPayerAndNrePayee() {
		setPayerAccountType(payData, "NRO");
		payData.impsReqTrace.contextMap.put(ReqTraceFields.BENEFICIARYACCTYPE, "NRE");

		mockCommonProperties("true");
		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED)).thenReturn(null);

		IMPSException exception = assertThrows(IMPSException.class, () -> service.validateSchemeCode(payData));

		assertEquals(ResultCode.NRE_ACCOUNT, exception.getCode());
		assertEquals(ResultCode.NRE_ACCOUNT, payData.impsReqTrace.contextMap.get(ReqTraceFields.RC));

		verify(schemeCodesService, never()).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCode_nreBlockedScheme() throws Exception {
		mockCommonProperties("false");
		mockSchemeCodes(null, createSchemeCode(true));

		IMPSException exception = assertThrows(IMPSException.class, () -> service.validateSchemeCode(payData));

		assertEquals(ResultCode.NRE_ACCOUNT, exception.getCode());
	}

	@Test
	void validateSchemeCode_processingCode9040_shouldSkipNreSchemeLookup() throws Exception {
		setProcessingCode(payData, "904000");

		mockCommonProperties("false");
		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED)).thenReturn(null);

		assertDoesNotThrow(() -> service.validateSchemeCode(payData));

		verify(schemeCodesService, never()).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCode_nonP2ATransaction_shouldSkipAllowedSchemeValidation() throws Exception {
		payData.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, "P2PTXN");
		payData.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE, null);

		mockProperty("inward", "nro.nre.account.validation.enable", "false");
		mockSchemeCodes(null, null);

		assertDoesNotThrow(() -> service.validateSchemeCode(payData));

		verify(propertyService, never()).findBySourceAndPropertyName("imps", "p2a.allowed.schemes");
	}

	@Test
	void validateSchemeCode_nullCbsResponse_shouldSkipAllowedSchemeValidation() throws Exception {
		payData.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE, null);

		mockProperty("inward", "nro.nre.account.validation.enable", "false");
		mockSchemeCodes(null, null);

		assertDoesNotThrow(() -> service.validateSchemeCode(payData));

		verify(propertyService, never()).findBySourceAndPropertyName("imps", "p2a.allowed.schemes");
	}

	// Fresh credit validation tests

	@Test
	void validateSchemeCodeForFreshCredit_success() throws Exception {
		ReqChkTxnData data = createFreshCreditData();

		mockCommonProperties("false");
		mockSchemeCodes(null, null);

		assertDoesNotThrow(() -> service.validateSchemeCodeForFreshCredit(data));

		verify(schemeCodesService).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED);
		verify(schemeCodesService).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCodeForFreshCredit_invalidCurrency() {
		ReqChkTxnData data = createFreshCreditData();
		data.impsReqTrace.contextMap.put(ReqTraceFields.SCHEMA, "SBIUSD");

		assertEquals(ResultCode.INVALID_TRANSACTION,
				assertThrows(IMPSException.class, () -> service.validateSchemeCodeForFreshCredit(data)).getCode());
	}

	@Test
	void validateSchemeCodeForFreshCredit_invalidAllowedScheme() {
		ReqChkTxnData data = createFreshCreditData();
		mockProperty("imps", "p2a.allowed.schemes", "HDFC");

		assertEquals(ResultCode.INVALID_MAS,
				assertThrows(IMPSException.class, () -> service.validateSchemeCodeForFreshCredit(data)).getCode());
	}

	@Test
	void validateSchemeCodeForFreshCredit_blockedScheme() throws Exception {
		ReqChkTxnData data = createFreshCreditData();

		mockProperty("imps", "p2a.allowed.schemes", "SBI|HDF|ICI");

		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED)).thenReturn(createSchemeCode(true));

		IMPSException exception = assertThrows(IMPSException.class,
				() -> service.validateSchemeCodeForFreshCredit(data));

		assertEquals(ResultCode.NRE_ACCOUNT, exception.getCode());
		assertEquals(ResultCode.NRE_ACCOUNT, data.impsReqTrace.contextMap.get(ReqTraceFields.RC));

		verify(schemeCodesService, never()).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCodeForFreshCredit_nroPayerAndNrePayee() throws Exception {
		ReqChkTxnData data = createFreshCreditData();
		setPayerAccountType(data, "NRO");
		data.impsReqTrace.contextMap.put(ReqTraceFields.BENEFICIARYACCTYPE, "NRE");

		mockCommonProperties("true");
		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED)).thenReturn(null);

		IMPSException exception = assertThrows(IMPSException.class,
				() -> service.validateSchemeCodeForFreshCredit(data));

		assertEquals(ResultCode.NRE_ACCOUNT, exception.getCode());
		assertEquals(ResultCode.NRE_ACCOUNT, data.impsReqTrace.contextMap.get(ReqTraceFields.RC));

		verify(schemeCodesService, never()).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCodeForFreshCredit_nreBlockedScheme() throws Exception {
		ReqChkTxnData data = createFreshCreditData();

		mockCommonProperties("false");
		mockSchemeCodes(null, createSchemeCode(true));

		IMPSException exception = assertThrows(IMPSException.class,
				() -> service.validateSchemeCodeForFreshCredit(data));

		assertEquals(ResultCode.NRE_ACCOUNT, exception.getCode());
	}

	@Test
	void validateSchemeCodeForFreshCredit_processingCode9040_shouldSkipNreLookup() throws Exception {
		ReqChkTxnData data = createFreshCreditData();
		setProcessingCode(data, "904000");

		mockCommonProperties("false");
		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED)).thenReturn(null);

		assertDoesNotThrow(() -> service.validateSchemeCodeForFreshCredit(data));

		verify(schemeCodesService, never()).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCodeForFreshCredit_nonP2ATransaction_shouldSkipAllowedSchemeValidation() throws Exception {
		ReqChkTxnData data = createFreshCreditData();
		data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, "P2PTXN");
		data.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE, null);

		mockProperty("inward", "nro.nre.account.validation.enable", "false");
		mockSchemeCodes(null, null);

		assertDoesNotThrow(() -> service.validateSchemeCodeForFreshCredit(data));

		verify(propertyService, never()).findBySourceAndPropertyName("imps", "p2a.allowed.schemes");
	}

	@Test
	void validateSchemeCodeForFreshCredit_nullCbsResponse_shouldSkipAllowedSchemeValidation() throws Exception {
		ReqChkTxnData data = createFreshCreditData();
		data.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE, null);

		mockProperty("inward", "nro.nre.account.validation.enable", "false");
		mockSchemeCodes(null, null);

		assertDoesNotThrow(() -> service.validateSchemeCodeForFreshCredit(data));

		verify(propertyService, never()).findBySourceAndPropertyName("imps", "p2a.allowed.schemes");
	}

	@Test
	void validateSchemeCode_nreValidationEnabled_payerNotNro() throws Exception {

		payData.payer.setActype("SAV");
		payData.impsReqTrace.contextMap.put(ReqTraceFields.BENEFICIARYACCTYPE, "NRE");

		mockCommonProperties("true");

		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED)).thenReturn(null);

		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED)).thenReturn(null);

		assertDoesNotThrow(() -> service.validateSchemeCode(payData));

		verify(schemeCodesService).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCode_nreValidationEnabled_schemaCodeNull() throws Exception {

		payData.impsReqTrace.contextMap.put(ReqTraceFields.SCHEMECODE, null);

		mockProperty("imps", "p2a.allowed.schemes", "SBI|HDF|ICI");
		mockProperty("inward", "nro.nre.account.validation.enable", "true");

		when(schemeCodesService.getBySchemeCode(null, SCHEME_GROUP, BLOCKED)).thenReturn(null);

		when(schemeCodesService.getBySchemeCode(null, SCHEME_GROUP, NRE_BLOCKED)).thenReturn(null);

		assertDoesNotThrow(() -> service.validateSchemeCode(payData));

		verify(schemeCodesService).getBySchemeCode(null, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCodeForFreshCredit_nreValidationEnabled_payerNotNro() throws Exception {

		ReqChkTxnData data = createFreshCreditData();

		data.payer.setActype("SAV");
		data.impsReqTrace.contextMap.put(ReqTraceFields.BENEFICIARYACCTYPE, "NRE");

		mockCommonProperties("true");

		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED)).thenReturn(null);

		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED)).thenReturn(null);

		assertDoesNotThrow(() -> service.validateSchemeCodeForFreshCredit(data));

		verify(schemeCodesService).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCodeForFreshCredit_nreValidationEnabled_schemaCodeNull() throws Exception {

		ReqChkTxnData data = createFreshCreditData();

		data.impsReqTrace.contextMap.put(ReqTraceFields.SCHEMECODE, null);

		mockProperty("imps", "p2a.allowed.schemes", "SBI|HDF|ICI");
		mockProperty("inward", "nro.nre.account.validation.enable", "true");

		when(schemeCodesService.getBySchemeCode(null, SCHEME_GROUP, BLOCKED)).thenReturn(null);

		when(schemeCodesService.getBySchemeCode(null, SCHEME_GROUP, NRE_BLOCKED)).thenReturn(null);

		assertDoesNotThrow(() -> service.validateSchemeCodeForFreshCredit(data));

		verify(schemeCodesService).getBySchemeCode(null, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCode_allowedSchemesNull_shouldThrowNullPointerException() {
		mockProperty("imps", "p2a.allowed.schemes", null);

		assertThrows(NullPointerException.class, () -> service.validateSchemeCode(payData));
	}

	@Test
	void validateSchemeCode_allowedSchemesBlank_shouldThrowInvalidMas() {
		mockProperty("imps", "p2a.allowed.schemes", "");

		IMPSException exception = assertThrows(IMPSException.class, () -> service.validateSchemeCode(payData));

		assertEquals(ResultCode.INVALID_MAS, exception.getCode());
	}

	@Test
	void validateSchemeCodeForFreshCredit_allowedSchemesNull_shouldThrowNullPointerException() {
		ReqChkTxnData data = createFreshCreditData();

		mockProperty("imps", "p2a.allowed.schemes", null);

		assertThrows(NullPointerException.class, () -> service.validateSchemeCodeForFreshCredit(data));
	}

	@Test
	void validateSchemeCodeForFreshCredit_allowedSchemesBlank_shouldThrowInvalidMas() {
		ReqChkTxnData data = createFreshCreditData();

		mockProperty("imps", "p2a.allowed.schemes", "");

		IMPSException exception = assertThrows(IMPSException.class,
				() -> service.validateSchemeCodeForFreshCredit(data));

		assertEquals(ResultCode.INVALID_MAS, exception.getCode());
	}

	@Test
	void validateSchemeCode_nreConfigurationNull_shouldContinueValidation() throws Exception {

		mockProperty("imps", "p2a.allowed.schemes", "SBI|HDF|ICI");
		mockProperty("inward", "nro.nre.account.validation.enable", null);
		mockSchemeCodes(null, null);

		assertDoesNotThrow(() -> service.validateSchemeCode(payData));

		verify(schemeCodesService).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCode_nreConfigurationBlank_shouldContinueValidation() throws Exception {

		mockProperty("imps", "p2a.allowed.schemes", "SBI|HDF|ICI");
		mockProperty("inward", "nro.nre.account.validation.enable", "   ");
		mockSchemeCodes(null, null);

		assertDoesNotThrow(() -> service.validateSchemeCode(payData));

		verify(schemeCodesService).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCodeForFreshCredit_nreConfigurationNull_shouldContinueValidation() throws Exception {

		ReqChkTxnData data = createFreshCreditData();

		mockProperty("imps", "p2a.allowed.schemes", "SBI|HDF|ICI");
		mockProperty("inward", "nro.nre.account.validation.enable", null);
		mockSchemeCodes(null, null);

		assertDoesNotThrow(() -> service.validateSchemeCodeForFreshCredit(data));

		verify(schemeCodesService).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	@Test
	void validateSchemeCodeForFreshCredit_nreConfigurationBlank_shouldContinueValidation() throws Exception {

		ReqChkTxnData data = createFreshCreditData();

		mockProperty("imps", "p2a.allowed.schemes", "SBI|HDF|ICI");
		mockProperty("inward", "nro.nre.account.validation.enable", "   ");
		mockSchemeCodes(null, null);

		assertDoesNotThrow(() -> service.validateSchemeCodeForFreshCredit(data));

		verify(schemeCodesService).getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED);
	}

	private ReqChkTxnData createFreshCreditData() {
		ReqChkTxnData data = new ReqChkTxnData();
		data.impsReqTrace = new IMPSReqTrace("CHKTXN", "TXN456");
		data.impsReqTrace.contextMap = new HashMap<>();

		Payer payer = new Payer();
		payer.setActype("SAV");
		data.setPayer(payer);

		TranLog tranLog = new TranLog();
		tranLog.setProcessingcode("000000");

		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2ANORMALTXN);
		data.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE,
				new String[] { SCHEME_CODE, "BENEFICIARY NAME", SCHEMA });
		data.impsReqTrace.contextMap.put(ReqTraceFields.SCHEMA, SCHEMA);
		data.impsReqTrace.contextMap.put(ReqTraceFields.SCHEMECODE, SCHEME_CODE);

		return data;
	}

	private void mockCommonProperties(String nreValidationEnabled) {
		mockProperty("imps", "p2a.allowed.schemes", "SBI|HDF|ICI");
		mockProperty("inward", "nro.nre.account.validation.enable", nreValidationEnabled);
	}

	private void mockProperty(String source, String propertyName, String value) {
		PropertyConfiguration property = new PropertyConfiguration();
		property.setPropertyValue(value);

		when(propertyService.findBySourceAndPropertyName(source, propertyName)).thenReturn(property);
	}

	private void mockSchemeCodes(IMPSSchemeCodes blockedScheme, IMPSSchemeCodes nreBlockedScheme) throws Exception {
		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, BLOCKED)).thenReturn(blockedScheme);
		when(schemeCodesService.getBySchemeCode(SCHEME_CODE, SCHEME_GROUP, NRE_BLOCKED)).thenReturn(nreBlockedScheme);
	}

	private IMPSSchemeCodes createSchemeCode(boolean processFlag) {
		IMPSSchemeCodes schemeCode = new IMPSSchemeCodes();
		schemeCode.setProcessflag(processFlag);
		return schemeCode;
	}

	private void setPayerAccountType(ReqPayData data, String accountType) {
		data.payer.setActype(accountType);
	}

	private void setPayerAccountType(ReqChkTxnData data, String accountType) {
		data.payer.setActype(accountType);
	}

	private void setProcessingCode(ReqPayData data, String processingCode) {
		TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		tranLog.setProcessingcode(processingCode);
	}

	private void setProcessingCode(ReqChkTxnData data, String processingCode) {
		TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		tranLog.setProcessingcode(processingCode);
	}
}
