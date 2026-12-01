package olivecrypto.imps.freshcredit.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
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

import olivecrypto.imps.cc.service.EnquiryCreditCard;
import olivecrypto.imps.cc.service.TokenGeneration;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.service.SendResponseService;
import olivecrypto.imps.reqpay.service.ValidateMerchantDetailsService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class CreditCardFreshCreditServiceTest {

	@Mock
	private EnquiryCreditCard enquiryCreditCard;

	@Mock
	private PropertyService propertyService;

	@Mock
	private ValidateMerchantDetailsService validateMerchantDetailsService;

	@Mock
	private SendResponseService sendResponseService;

	@Mock
	private TokenGeneration tokenGeneration;

	@Mock
	private FreshRequestToCBSService freshRequestToCBSService;

	@Mock
	private PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

	@Mock
	private UdirVo udirVo;

	@InjectMocks
	private CreditCardFreshCreditService service;

	private ReqChkTxnData data;

	@BeforeEach
	void setUp() {

		data = new ReqChkTxnData();

		Payee payee = new Payee();
		payee.setAcnum("1234567890");
		data.setPayee(payee);

		Txn txn = new Txn();
		txn.setCustRef("RRN123456");
		data.setTxn(txn);

		IMPSReqTrace trace = new IMPSReqTrace();
		trace.apiName = "CC";
		trace.txnId = "TXN123";
		trace.contextMap = new HashMap<>();
		trace.contextMap.put(ReqTraceFields.UDIR_VO, udirVo);
		trace.contextMap.put(ReqTraceFields.BENEACCOUNT, "BENE12345");

		data.impsReqTrace = trace;
	}

	/*
	 * test successful credit card verification and cbs processing
	 */
	@Test
	void testProcessCc_Success() throws Exception {

		when(enquiryCreditCard.processEnquiry(any())).thenReturn(ResultCode.APPROVED);

		assertDoesNotThrow(() -> service.processCc(data));

		assertEquals(ReqTraceFields.CREDITCARD, data.impsReqTrace.contextMap.get("PAYMENTSERVICETYPE"));

		verify(validateMerchantDetailsService).validateP2AMerchantDetails(data.impsReqTrace);

		verify(tokenGeneration).generateToken(data.impsReqTrace);

		verify(freshRequestToCBSService).processCreditRequestToCbs(data, "BENE12345", udirVo);

		verify(sendResponseService, never()).sendResponseToNPCI(any(), any(), any(), any());
	}

	/*
	 * test credit card enquiry failure
	 */
	@Test
	void testProcessCc_EnquiryFailure() throws Exception {

		when(enquiryCreditCard.processEnquiry(any())).thenReturn("DECLINED");

		assertDoesNotThrow(() -> service.processCc(data));

		verify(sendResponseService).sendResponseToNPCI(data, "CC_VERIFICATION_FAILED", "DECLINED", udirVo);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test null response from credit card enquiry
	 */
	@Test
	void testProcessCc_NullResponse() throws Exception {

		when(enquiryCreditCard.processEnquiry(any())).thenReturn(null);

		assertDoesNotThrow(() -> service.processCc(data));

		verify(sendResponseService).sendResponseToNPCI(data, "CC_VERIFICATION_FAILED", null, udirVo);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test merchant validation exception
	 */
	@Test
	void testProcessCc_MerchantValidationException() {

		try {
			doThrow(new RuntimeException("Merchant Validation Error")).when(validateMerchantDetailsService)
					.validateP2AMerchantDetails(any());
		} catch (IMPSException e) {
			e.printStackTrace();
		}

		assertDoesNotThrow(() -> service.processCc(data));

		verify(sendResponseService).sendResponseToNPCI(data, "Merchant Validation Error", ResultCode.INVALID_MAS,
				udirVo);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test token generation exception
	 */
	@Test
	void testProcessCc_TokenGenerationException() {

		doThrow(new RuntimeException("Token Generation Error")).when(tokenGeneration).generateToken(any());

		assertDoesNotThrow(() -> service.processCc(data));

		verify(sendResponseService).sendResponseToNPCI(data, "Token Generation Error", ResultCode.INVALID_MAS, udirVo);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test enquiry service exception
	 */
	@Test
	void testProcessCc_EnquiryException() throws Exception {

		doThrow(new RuntimeException("CC Enquiry Error")).when(enquiryCreditCard).processEnquiry(any());

		assertDoesNotThrow(() -> service.processCc(data));

		verify(sendResponseService).sendResponseToNPCI(data, "CC Enquiry Error", ResultCode.INVALID_MAS, udirVo);

		verify(freshRequestToCBSService, never()).processCreditRequestToCbs(any(), any(), any());
	}

	/*
	 * test cbs processing exception
	 */
	@Test
	void testProcessCc_CbsException() throws Exception {

		when(enquiryCreditCard.processEnquiry(any())).thenReturn(ResultCode.APPROVED);

		doThrow(new RuntimeException("CBS Error")).when(freshRequestToCBSService).processCreditRequestToCbs(any(),
				any(), any());

		assertDoesNotThrow(() -> service.processCc(data));

		verify(sendResponseService).sendResponseToNPCI(data, "CBS Error", ResultCode.INVALID_MAS, udirVo);
	}

	/*
	 * test null beneficiary account
	 */
	@Test
	void testProcessCc_NullBeneficiaryAccount() throws Exception {

		data.impsReqTrace.contextMap.remove(ReqTraceFields.BENEACCOUNT);

		when(enquiryCreditCard.processEnquiry(any())).thenReturn(ResultCode.APPROVED);

		service.processCc(data);

		verify(freshRequestToCBSService).processCreditRequestToCbs(data, null, udirVo);
	}

	/*
	 * test null udir vo
	 */
	@Test
	void testProcessCc_NullUdirVo() throws Exception {

		data.impsReqTrace.contextMap.remove(ReqTraceFields.UDIR_VO);

		when(enquiryCreditCard.processEnquiry(any())).thenReturn(ResultCode.APPROVED);

		service.processCc(data);

		verify(freshRequestToCBSService).processCreditRequestToCbs(data, "BENE12345", null);
	}
}