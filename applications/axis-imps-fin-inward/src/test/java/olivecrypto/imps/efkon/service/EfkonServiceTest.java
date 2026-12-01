
package olivecrypto.imps.efkon.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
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
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.reqpay.service.ProcessRequestToCbs;
import olivecrypto.imps.reqpay.service.SendResponseService;
import olivecrypto.imps.reqpay.service.ValidateMerchantDetailsService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class EfkonServiceTest {

	@InjectMocks
	private EfkonService efkonService;

	@Mock
	private EfkonPaymentPosting efkonPaymentPosting;

	@Mock
	private ProcessRequestToCbs processRequestToCbs;

	@Mock
	private PrepareAndSendRespPayService prepareAndSendRespPayService;

	@Mock
	private VerifyEfkonWallet efkonWallet;

	@Mock
	private PropertyService propertyService;

	@Mock
	private ValidateMerchantDetailsService validateMerchantDetailsService;

	@Mock
	private SendResponseService sendResponseService;

	private ReqPayData data;

	@BeforeEach
	void setUp() {
		data = new ReqPayData();

		IMPSReqTrace trace = new IMPSReqTrace();
		trace.txnId = "TXN123";
		trace.apiName = "EFKON_API";
		trace.contextMap = new HashMap<>();
		trace.contextMap.put(ReqTraceFields.BENEACCOUNT, "1234567890");

		Txn txn = new Txn();
		txn.setCustRef("RRN123");

		Payee payee = new Payee();
		payee.setAcnum("9999999999");

		data.impsReqTrace = trace;
		data.setTxn(txn);
		data.setPayee(payee);
	}

	@Test
	void processEfkon_success() throws Exception {
		when(efkonWallet.efkonWalletValidation(data.impsReqTrace)).thenReturn(ResultCode.TXN_SUCESS);

		efkonService.processEfkon(data);

		assertEquals("EFKON", data.impsReqTrace.contextMap.get("PAYMENTSERVICETYPE"));

		verify(validateMerchantDetailsService).validateP2AMerchantDetails(data.impsReqTrace);

		verify(efkonWallet).efkonWalletValidation(data.impsReqTrace);

		verify(processRequestToCbs).processCreditRequestToCbs(data, "1234567890");

		verifyNoInteractions(sendResponseService);
		verifyNoInteractions(prepareAndSendRespPayService);
	}

	@Test
	void processEfkon_success_caseInsensitive() throws Exception {
		when(efkonWallet.efkonWalletValidation(data.impsReqTrace)).thenReturn(ResultCode.TXN_SUCESS.toLowerCase());

		efkonService.processEfkon(data);

		verify(processRequestToCbs).processCreditRequestToCbs(data, "1234567890");

		verifyNoInteractions(sendResponseService);
	}

	@Test
	void processEfkon_efkonFailure() throws Exception {
		when(efkonWallet.efkonWalletValidation(data.impsReqTrace)).thenReturn("FAILURE");

		efkonService.processEfkon(data);

		verify(sendResponseService).sendResponseToNpci(data, "FAILURE", "EFKON VALIDATION FAILED");

		verify(processRequestToCbs, never()).processCreditRequestToCbs(data, "1234567890");
	}

	@Test
	void processEfkon_impsException() throws Exception {
		doThrow(new IMPSException("96", "Invalid merchant")).when(validateMerchantDetailsService)
				.validateP2AMerchantDetails(data.impsReqTrace);

		efkonService.processEfkon(data);

		verify(sendResponseService).sendResponseToNpci(data, "96", "Invalid merchant");

		verify(efkonWallet, never()).efkonWalletValidation(data.impsReqTrace);

		verify(processRequestToCbs, never()).processCreditRequestToCbs(data, "1234567890");
	}

	@Test
	void processEfkon_genericException() throws Exception {
		when(efkonWallet.efkonWalletValidation(data.impsReqTrace)).thenThrow(new RuntimeException("MQ Down"));

		efkonService.processEfkon(data);

		verify(sendResponseService).sendResponseToNpci(data, "MQ", "MQ Down");

		verify(processRequestToCbs, never()).processCreditRequestToCbs(data, "1234567890");
	}

	@Test
	void processEfkon_genericExceptionDuringCbsProcessing() throws Exception {
		when(efkonWallet.efkonWalletValidation(data.impsReqTrace)).thenReturn(ResultCode.TXN_SUCESS);

		doThrow(new RuntimeException("CBS connection failed")).when(processRequestToCbs).processCreditRequestToCbs(data,
				"1234567890");

		efkonService.processEfkon(data);

		verify(sendResponseService).sendResponseToNpci(data, "MQ", "CBS connection failed");
	}

	@Test
	void processEfkon_nullResponse() throws Exception {
		when(efkonWallet.efkonWalletValidation(data.impsReqTrace)).thenReturn(null);

		efkonService.processEfkon(data);

		verify(sendResponseService).sendResponseToNpci(data, null, "EFKON VALIDATION FAILED");

		verify(processRequestToCbs, never()).processCreditRequestToCbs(data, "1234567890");
	}
}
