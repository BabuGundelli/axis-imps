
package olivecrypto.imps.reqpay.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.eq;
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
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.SchemeCodesService;
import olivecrypto.imps.domain.IMPSSchemeCodes;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class ValidateSchemeCodeTest {

	private static final String SCHEME_CODE = "SBNRE";
	private static final String TXN_TYPE = "P2AANDP2P";
	private static final String BLOCKED = "BLOCKED";

	@InjectMocks
	private ValidateSchemeCodesService service;

	@Mock
	private SchemeCodesService schemeCodesService;

	@Mock
	private PrepareAndSendRespPayService prepareAndSendRespPayService;

	private ReqPayData data;

	@BeforeEach
	void setup() {
		data = new ReqPayData();

		data.impsReqTrace = new IMPSReqTrace("PAY", "TXN123sda2389windqi0oamksnka");
		data.impsReqTrace.contextMap = new HashMap<>();

		Payee payee = new Payee();
		payee.setMobileNum("9999999999");
		payee.setActype("SAVINGS");
		data.payee = payee;

		TranLog tranLog = new TranLog();
		tranLog.setRemitteracctype("SAVINGS");

		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

		data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2ANORMALTXN);

		data.impsReqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, "1234567890");

		data.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE,
				new String[] { SCHEME_CODE, "BENENAME123456789012345", "SBNREINR" });

		// The blocked scheme validation reads SCHEMECODE from contextMap.
		data.impsReqTrace.contextMap.put(ReqTraceFields.SCHEMECODE, SCHEME_CODE);
	}

	@Test
	void validateP2A_success_shouldMoveForward() throws IMPSException {
		IMPSSchemeCodes imps = new IMPSSchemeCodes();
		imps.setSchemecode(SCHEME_CODE);
		imps.setTxntype(TXN_TYPE);
		imps.setProcessflag(false);

		when(schemeCodesService.getBySchemeCode(eq(SCHEME_CODE), eq(TXN_TYPE), eq(BLOCKED))).thenReturn(imps);

		assertDoesNotThrow(() -> service.blockedSchemeCodeValidation(data));

		verify(schemeCodesService).getBySchemeCode(eq(SCHEME_CODE), eq(TXN_TYPE), eq(BLOCKED));
	}
}
