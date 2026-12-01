package olivecrypto.imps.reqpay.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.AccountsTypeConfigService;
import olivecrypto.imps.domain.AccountsTypeConfig;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class AccTypeValidationServiceTest {

	@Mock
	private AccountsTypeConfigService accountsTypeConfigService;

	@InjectMocks
	private AccTypeValidationService accTypeValidationService;

	private IMPSReqTrace reqTrace;

	@BeforeEach
	void setup() {
		reqTrace = new IMPSReqTrace();
		reqTrace.apiName = "ACC_TYPE_API";
		reqTrace.txnId = "TXN123";
	}

	/**
	 * schemeType > 3 chars and config exists
	 */
	@Test
	void testAccountTypeValidations_ConfigFound() {
		AccountsTypeConfig config = new AccountsTypeConfig();
		config.setAccounttype("SAVINGS");

		when(accountsTypeConfigService.findBySchemetype("SAV")).thenReturn(config);

		String result = accTypeValidationService.accountTypeValidations("SAV", reqTrace);

		assertEquals("SAVINGS", result);
		verify(accountsTypeConfigService).findBySchemetype("SAV");
	}

	/**
	 * schemeType > 3 chars but config NOT found
	 */
	@Test
	void testAccountTypeValidations_ConfigNotFound() {
		when(accountsTypeConfigService.findBySchemetype("CUR")).thenReturn(null);

		String result = accTypeValidationService.accountTypeValidations("CUR", reqTrace);

		assertEquals(ReqTraceFields.SAVINGS, result);
		verify(accountsTypeConfigService).findBySchemetype("CUR");
	}

	/**
	 * schemeType length <= 3
	 */
	@Test
	void testAccountTypeValidations_ShortSchemeType() {
		when(accountsTypeConfigService.findBySchemetype("SAV")).thenReturn(null);

		String result = accTypeValidationService.accountTypeValidations("SAV", reqTrace);

		assertEquals(ReqTraceFields.SAVINGS, result);

		verify(accountsTypeConfigService, times(1)).findBySchemetype("SAV");
	}

	/**
	 * schemeType is null
	 */
	@Test
	void testAccountTypeValidations_NullSchemeType() {

	    String result = accTypeValidationService
	            .accountTypeValidations(null, reqTrace);

	    assertEquals(ReqTraceFields.SAVINGS, result);

	    verifyNoInteractions(accountsTypeConfigService);
	}

	/**
	 * Exception scenario
	 */
	@Test
	void testAccountTypeValidations_Exception() {
		when(accountsTypeConfigService.findBySchemetype("SAV")).thenThrow(new RuntimeException("DB error"));

		String result = accTypeValidationService.accountTypeValidations("SAV", reqTrace);

		assertEquals(ReqTraceFields.SAVINGS, result);
		verify(accountsTypeConfigService).findBySchemetype("SAV");
	}
}
