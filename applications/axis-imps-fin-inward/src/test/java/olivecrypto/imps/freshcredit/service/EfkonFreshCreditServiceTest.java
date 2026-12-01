package olivecrypto.imps.freshcredit.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.efkon.service.EfkonPaymentPosting;
import olivecrypto.imps.efkon.service.VerifyEfkonWallet;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.service.SendResponseService;
import olivecrypto.imps.reqpay.service.ValidateMerchantDetailsService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class EfkonFreshCreditServiceTest {

	@Mock
	private EfkonPaymentPosting efkonPaymentPosting;

	@Mock
	private VerifyEfkonWallet efkonWallet;

	@Mock
	private PropertyService propertyService;

	@Mock
	private ValidateMerchantDetailsService validateMerchantDetailsService;

	@Mock
	private SendResponseService sendResponseService;

	@Mock
	private FreshRequestToCBSService freshRequestToCBSService;

	@Mock
	private PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

	@InjectMocks
	private EfkonFreshCreditService service;

	private ReqChkTxnData data;
	private IMPSReqTrace trace;
	private UdirVo vo;

	@BeforeEach
	void setUp() {

		data = new ReqChkTxnData();
		trace = new IMPSReqTrace();
		vo = new UdirVo();

		trace.contextMap = new HashMap<>();
		trace.contextMap.put(ReqTraceFields.UDIR_VO, vo);
		trace.contextMap.put(ReqTraceFields.BENEACCOUNT, "1234567890");
		trace.apiName = "TEST_API";

		data.impsReqTrace = trace;
	}

	// Success scenario

	@Test
	void processEfkonSuccess() throws Exception {

		doReturn(ResultCode.TXN_SUCESS).when(efkonWallet).efkonWalletValidation(any());

		assertDoesNotThrow(() -> service.processEfkon(data));

		assertEquals("EFKON", trace.contextMap.get("PAYMENTSERVICETYPE"));

		verify(validateMerchantDetailsService).validateP2AMerchantDetails(trace);

		verify(efkonWallet).efkonWalletValidation(trace);

		verify(freshRequestToCBSService).processCreditRequestToCbs(data, "1234567890", vo);

		verify(sendResponseService, never()).sendResponseToNPCI(any(), anyString(), anyString(), any());
	}

	// Efkon validation returns failure code

	@Test
	void processEfkonValidationFailed() throws Exception {

		doReturn("91").when(efkonWallet).efkonWalletValidation(any());

		assertDoesNotThrow(() -> service.processEfkon(data));

		ArgumentCaptor<String> descriptionCaptor = ArgumentCaptor.forClass(String.class);

		ArgumentCaptor<String> codeCaptor = ArgumentCaptor.forClass(String.class);

		verify(sendResponseService).sendResponseToNPCI(eq(data), descriptionCaptor.capture(), codeCaptor.capture(),
				eq(vo));

		assertEquals("EFKON VALIDATION FAILED", descriptionCaptor.getValue());

		assertEquals("91", codeCaptor.getValue());

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), anyString(), any());
	}

	// Efkon validation returns null

	@Test
	void processEfkonNullWalletResponse() throws Exception {

		doReturn(null).when(efkonWallet).efkonWalletValidation(any());

		assertDoesNotThrow(() -> service.processEfkon(data));

		ArgumentCaptor<String> descriptionCaptor = ArgumentCaptor.forClass(String.class);

		ArgumentCaptor<String> codeCaptor = ArgumentCaptor.forClass(String.class);

		verify(sendResponseService).sendResponseToNPCI(eq(data), descriptionCaptor.capture(), codeCaptor.capture(),
				eq(vo));

		assertEquals("EFKON VALIDATION FAILED", descriptionCaptor.getValue());

		assertEquals(null, codeCaptor.getValue());

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), anyString(), any());
	}

	// Merchant validation throws runtime exception

	@Test
	void processEfkonMerchantValidationException() {

		try {
			doThrow(new RuntimeException("Merchant Validation Error")).when(validateMerchantDetailsService)
					.validateP2AMerchantDetails(any());
		} catch (IMPSException e) {
			e.printStackTrace();
		}

		assertDoesNotThrow(() -> service.processEfkon(data));

		ArgumentCaptor<String> messageCaptor = ArgumentCaptor.forClass(String.class);

		ArgumentCaptor<String> codeCaptor = ArgumentCaptor.forClass(String.class);

		verify(sendResponseService).sendResponseToNPCI(eq(data), messageCaptor.capture(), codeCaptor.capture(), eq(vo));

		assertEquals("Merchant Validation Error", messageCaptor.getValue());

		assertEquals("MQ", codeCaptor.getValue());

		verifyNoInteractions(freshRequestToCBSService);
	}

	// Wallet validation throws runtime exception

	@Test
	void processEfkonWalletValidationException() throws Exception {

		doThrow(new RuntimeException("Wallet Error")).when(efkonWallet).efkonWalletValidation(any());

		assertDoesNotThrow(() -> service.processEfkon(data));

		ArgumentCaptor<String> messageCaptor = ArgumentCaptor.forClass(String.class);

		ArgumentCaptor<String> codeCaptor = ArgumentCaptor.forClass(String.class);

		verify(sendResponseService).sendResponseToNPCI(eq(data), messageCaptor.capture(), codeCaptor.capture(), eq(vo));

		assertEquals("Wallet Error", messageCaptor.getValue());

		assertEquals("MQ", codeCaptor.getValue());
	}

	// CBS processing throws runtime exception

	@Test
	void processEfkonCbsException() throws Exception {

		doReturn(ResultCode.TXN_SUCESS).when(efkonWallet).efkonWalletValidation(any());

		doThrow(new RuntimeException("CBS Error")).when(freshRequestToCBSService).processCreditRequestToCbs(any(),
				anyString(), any());

		assertDoesNotThrow(() -> service.processEfkon(data));

		ArgumentCaptor<String> messageCaptor = ArgumentCaptor.forClass(String.class);

		ArgumentCaptor<String> codeCaptor = ArgumentCaptor.forClass(String.class);

		verify(sendResponseService).sendResponseToNPCI(eq(data), messageCaptor.capture(), codeCaptor.capture(), eq(vo));

		assertEquals("CBS Error", messageCaptor.getValue());

		assertEquals("MQ", codeCaptor.getValue());
	}

	// Beneficiary account not available

	@Test
	void processEfkonBeneficiaryAccountNull() throws Exception {

		trace.contextMap.remove(ReqTraceFields.BENEACCOUNT);

		doReturn(ResultCode.TXN_SUCESS).when(efkonWallet).efkonWalletValidation(any());

		assertDoesNotThrow(() -> service.processEfkon(data));

		verify(freshRequestToCBSService).processCreditRequestToCbs(eq(data), isNull(), eq(vo));
	}

	// UDIR VO not available

	@Test
	void processEfkonUdirVoNull() throws Exception {

		trace.contextMap.remove(ReqTraceFields.UDIR_VO);

		doReturn(ResultCode.TXN_SUCESS).when(efkonWallet).efkonWalletValidation(any());

		assertDoesNotThrow(() -> service.processEfkon(data));

		verify(freshRequestToCBSService).processCreditRequestToCbs(eq(data), eq("1234567890"), isNull());
	}
}