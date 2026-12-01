package olivecrypto.imps.freshcredit.service;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class P2AFreshCreditServiceTest {

	private static final String ACC_NO = "1234567890";
	private static final String FITJEE_ACC_NO = "1111122222";
	private static final String EFKON_IFSC = "EFKN0001234";
	private static final String EPH_IFSC = "EPHB0005678";
	private static final String CC_IFSC = "CCRD0009999";
	private static final String NORMAL_IFSC = "HDFC0001234";

	@Mock
	private PropertyService propertyConfigService;

	@Mock
	private FitJeeFreshCreditService fitJeeFreshCreditService;

	@Mock
	private EfkonFreshCreditService efkonFreshCreditService;

	@Mock
	private CreditCardFreshCreditService ccService;

	@Mock
	private NormalFreshCreditTxnService normalFreshCreditTxnService;

	@Mock
	private EphFreshCreditService ephFreshCreditService;

	@Mock
	private PropertyConfiguration fitjeeAccPropertyConfig;

	@Mock
	private PropertyConfiguration ephPropertyConfig;

	@Mock
	private PropertyConfiguration efkonPropertyConfig;

	@Mock
	private PropertyConfiguration ccPropertyConfig;

	private P2AFreshCreditService p2AFreshCreditService;

	private ReqChkTxnData data;

	@BeforeEach
	void setUp() {
		p2AFreshCreditService = new P2AFreshCreditService(propertyConfigService, fitJeeFreshCreditService,
				efkonFreshCreditService, ccService, normalFreshCreditTxnService, ephFreshCreditService);

		data = new ReqChkTxnData();

		Payee payee = new Payee();
		payee.setAcnum(ACC_NO);
		payee.setAcifsc(NORMAL_IFSC);
		data.setPayee(payee);
		IMPSReqTrace trace = new IMPSReqTrace();
		trace.apiName = "P2A";
		trace.txnId = "txnid123";
		data.impsReqTrace = trace;
	}

	/*
	 * test that the request is routed to FitJee service when the account number is
	 * present in the fitjee account set
	 */
	@Test
	void testProcessP2A_FitjeeAccountMatch_ShouldRouteToFitJeeService() {
		when(propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee"))
				.thenReturn(fitjeeAccPropertyConfig);
		when(fitjeeAccPropertyConfig.getPropertyValue()).thenReturn(FITJEE_ACC_NO + "," + ACC_NO);

		p2AFreshCreditService.processP2A(data);

		verify(fitJeeFreshCreditService, times(1)).processFitJee(data);
		verifyNoInteractions(efkonFreshCreditService, ephFreshCreditService, ccService, normalFreshCreditTxnService);
		assert data.impsReqTrace.apiName.endsWith("_" + ReqTraceFields.FITJEE);
	}

	/*
	 * test that the request is routed to Efkon service when the IFSC matches the
	 * efkon IFSC set
	 */
	@Test
	void testProcessP2A_EfkonIfscMatch_ShouldRouteToEfkonService() {
		data.getPayee().setAcifsc(EFKON_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee"))
				.thenReturn(fitjeeAccPropertyConfig);
		when(fitjeeAccPropertyConfig.getPropertyValue()).thenReturn(FITJEE_ACC_NO);

		when(propertyConfigService.findBySourceAndPropertyName("eph", P2AFreshCreditService.IFSCS))
				.thenReturn(ephPropertyConfig);
		when(ephPropertyConfig.getPropertyValue()).thenReturn(EPH_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("efkon", P2AFreshCreditService.IFSCS))
				.thenReturn(efkonPropertyConfig);
		when(efkonPropertyConfig.getPropertyValue()).thenReturn(EFKON_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("credit.card", P2AFreshCreditService.IFSCS))
				.thenReturn(ccPropertyConfig);
		when(ccPropertyConfig.getPropertyValue()).thenReturn(CC_IFSC);

		p2AFreshCreditService.processP2A(data);

		verify(efkonFreshCreditService, times(1)).processEfkon(data);
		verify(ephFreshCreditService, never()).processEph(data);
		verify(ccService, never()).processCc(data);
		verify(normalFreshCreditTxnService, never()).processP2ANormalTxnForfreshCredit(data);
		assert data.impsReqTrace.apiName.endsWith("_" + ReqTraceFields.EFKON);
	}

	/*
	 * test that the request is routed to Eph service when the IFSC matches the eph
	 * IFSC set and not the efkon set
	 */
	@Test
	void testProcessP2A_EphIfscMatch_ShouldRouteToEphService() {
		data.getPayee().setAcifsc(EPH_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee"))
				.thenReturn(fitjeeAccPropertyConfig);
		when(fitjeeAccPropertyConfig.getPropertyValue()).thenReturn(FITJEE_ACC_NO);

		when(propertyConfigService.findBySourceAndPropertyName("eph", P2AFreshCreditService.IFSCS))
				.thenReturn(ephPropertyConfig);
		when(ephPropertyConfig.getPropertyValue()).thenReturn(EPH_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("efkon", P2AFreshCreditService.IFSCS))
				.thenReturn(efkonPropertyConfig);
		when(efkonPropertyConfig.getPropertyValue()).thenReturn(EFKON_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("credit.card", P2AFreshCreditService.IFSCS))
				.thenReturn(ccPropertyConfig);
		when(ccPropertyConfig.getPropertyValue()).thenReturn(CC_IFSC);

		p2AFreshCreditService.processP2A(data);

		verify(ephFreshCreditService, times(1)).processEph(data);
		verify(efkonFreshCreditService, never()).processEfkon(data);
		verify(ccService, never()).processCc(data);
		verify(normalFreshCreditTxnService, never()).processP2ANormalTxnForfreshCredit(data);
		assert data.impsReqTrace.apiName.endsWith("_" + ReqTraceFields.EPH);
	}

	/*
	 * test that the request is routed to Credit Card service when the IFSC matches
	 * the cc set and not efkon/eph sets
	 */
	@Test
	void testProcessP2A_CcIfscMatch_ShouldRouteToCcService() {
		data.getPayee().setAcifsc(CC_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee"))
				.thenReturn(fitjeeAccPropertyConfig);
		when(fitjeeAccPropertyConfig.getPropertyValue()).thenReturn(FITJEE_ACC_NO);

		when(propertyConfigService.findBySourceAndPropertyName("eph", P2AFreshCreditService.IFSCS))
				.thenReturn(ephPropertyConfig);
		when(ephPropertyConfig.getPropertyValue()).thenReturn(EPH_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("efkon", P2AFreshCreditService.IFSCS))
				.thenReturn(efkonPropertyConfig);
		when(efkonPropertyConfig.getPropertyValue()).thenReturn(EFKON_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("credit.card", P2AFreshCreditService.IFSCS))
				.thenReturn(ccPropertyConfig);
		when(ccPropertyConfig.getPropertyValue()).thenReturn(CC_IFSC);

		p2AFreshCreditService.processP2A(data);

		verify(ccService, times(1)).processCc(data);
		verify(efkonFreshCreditService, never()).processEfkon(data);
		verify(ephFreshCreditService, never()).processEph(data);
		verify(normalFreshCreditTxnService, never()).processP2ANormalTxnForfreshCredit(data);
		assert data.impsReqTrace.apiName.endsWith("_" + ReqTraceFields.CREDITCARD);
	}

	/*
	 * test that the request is routed to Normal service when the IFSC matches none
	 * of efkon/eph/cc sets (default case)
	 */
	@Test
	void testProcessP2A_NoIfscMatch_ShouldRouteToNormalService() {
		data.getPayee().setAcifsc(NORMAL_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee"))
				.thenReturn(fitjeeAccPropertyConfig);
		when(fitjeeAccPropertyConfig.getPropertyValue()).thenReturn(FITJEE_ACC_NO);

		when(propertyConfigService.findBySourceAndPropertyName("eph", P2AFreshCreditService.IFSCS))
				.thenReturn(ephPropertyConfig);
		when(ephPropertyConfig.getPropertyValue()).thenReturn(EPH_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("efkon", P2AFreshCreditService.IFSCS))
				.thenReturn(efkonPropertyConfig);
		when(efkonPropertyConfig.getPropertyValue()).thenReturn(EFKON_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("credit.card", P2AFreshCreditService.IFSCS))
				.thenReturn(ccPropertyConfig);
		when(ccPropertyConfig.getPropertyValue()).thenReturn(CC_IFSC);

		p2AFreshCreditService.processP2A(data);

		verify(normalFreshCreditTxnService, times(1)).processP2ANormalTxnForfreshCredit(data);
		verify(efkonFreshCreditService, never()).processEfkon(data);
		verify(ephFreshCreditService, never()).processEph(data);
		verify(ccService, never()).processCc(data);
		// apiName should remain unchanged for the default/normal branch
		assert data.impsReqTrace.apiName.equals("P2A");
	}

	/*
	 * test the warn log branch and the resulting exception when the efkon IFSC
	 * property value is null
	 */
	@Test
	void testProcessP2A_NullEfkonIfscConfig_ShouldTriggerWarnLogAndBeCaughtAsException() {
		// In the real implementation, Set.of(efkonIfscs.split(",")) will NPE if
		// efkonIfscs is null, which is caught by the outer try/catch.
		data.getPayee().setAcifsc(NORMAL_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee"))
				.thenReturn(fitjeeAccPropertyConfig);
		when(fitjeeAccPropertyConfig.getPropertyValue()).thenReturn(FITJEE_ACC_NO);

		when(propertyConfigService.findBySourceAndPropertyName("eph", P2AFreshCreditService.IFSCS))
				.thenReturn(ephPropertyConfig);
		when(ephPropertyConfig.getPropertyValue()).thenReturn(EPH_IFSC);

		when(propertyConfigService.findBySourceAndPropertyName("efkon", P2AFreshCreditService.IFSCS))
				.thenReturn(efkonPropertyConfig);
		when(efkonPropertyConfig.getPropertyValue()).thenReturn(null);

		when(propertyConfigService.findBySourceAndPropertyName("credit.card", P2AFreshCreditService.IFSCS))
				.thenReturn(ccPropertyConfig);
		when(ccPropertyConfig.getPropertyValue()).thenReturn(CC_IFSC);

		p2AFreshCreditService.processP2A(data);

		// Because efkonIfscs is null, Set.of(efkonIfscs.split(",")) throws NPE,
		// which is caught by the outer catch block -> no downstream service invoked,
		// and logTrace is called on the trace object.
		verifyNoInteractions(fitJeeFreshCreditService, efkonFreshCreditService, ephFreshCreditService, ccService,
				normalFreshCreditTxnService);
	}

	/*
	 * test the exception when the fitjee accounts property value is null (NPE on
	 * split of null string)
	 */
	@Test
	void testProcessP2A_NullFitjeeAccountsProperty_ShouldCatchExceptionAndLogTrace() {
		when(propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee"))
				.thenReturn(fitjeeAccPropertyConfig);
		when(fitjeeAccPropertyConfig.getPropertyValue()).thenReturn(null);

		p2AFreshCreditService.processP2A(data);

		verifyNoInteractions(fitJeeFreshCreditService, efkonFreshCreditService, ephFreshCreditService, ccService,
				normalFreshCreditTxnService);
	}

	/*
	 * test the exception when propertyConfigService throws, and verify it is not
	 * propagated
	 */
	@Test
	void testProcessP2A_PropertyServiceThrowsException_ShouldBeCaughtGracefully() {
		when(propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee"))
				.thenThrow(new RuntimeException("property lookup failed"));

		p2AFreshCreditService.processP2A(data);

		verifyNoInteractions(fitJeeFreshCreditService, efkonFreshCreditService, ephFreshCreditService, ccService,
				normalFreshCreditTxnService);
	}

	/* test the exception when getPayee() returns null (NPE on getAcnum) */
	@Test
	void testProcessP2A_NullPayee_ShouldBeCaughtGracefully() {
		data.setPayee(null);

		p2AFreshCreditService.processP2A(data);

		verifyNoInteractions(propertyConfigService, fitJeeFreshCreditService, efkonFreshCreditService,
				ephFreshCreditService, ccService, normalFreshCreditTxnService);
	}

	/* test the exception when a downstream service throws during processing */
	@Test
	void testProcessP2A_DownstreamServiceThrows_ShouldBeCaughtGracefully() {
		when(propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee"))
				.thenReturn(fitjeeAccPropertyConfig);
		when(fitjeeAccPropertyConfig.getPropertyValue()).thenReturn(ACC_NO);

		org.mockito.Mockito.doThrow(new RuntimeException("downstream failure")).when(fitJeeFreshCreditService)
				.processFitJee(data);

		p2AFreshCreditService.processP2A(data);

		verify(fitJeeFreshCreditService, times(1)).processFitJee(data);
	}
}