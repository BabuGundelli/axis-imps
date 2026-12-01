
package olivecrypto.imps.cc.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.cc.css.CSSValidationService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.reqpay.service.ProcessRequestToCbs;
import olivecrypto.imps.reqpay.service.SendResponseService;
import olivecrypto.imps.reqpay.service.ValidateMerchantDetailsService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class CreditCardServiceTest {

	@Mock
	ProcessRequestToCbs processRequestToCbs;

	@Mock
	ValidateMerchantDetailsService validateMerchantDetailsService;

	@Mock
	PrepareAndSendRespPayService prepareAndSendRespPayService;

	@Mock
	EnquiryCreditCard enquiryCreditCard;

	@Mock(answer = Answers.RETURNS_DEEP_STUBS)
	PropertyService propertyService;

	@Mock
	SendResponseService sendResponseService;

	@Mock
	TokenGeneration tokenGeneration;

	@Mock
	CSSValidationService cssValidationService;

	@InjectMocks
	CreditCardService creditCardService;

	private ReqPayData data;
	private IMPSReqTrace trace;
	private TranLog tranLog;

	private static final String PROPERTY_SOURCE = "imps.creditcard.css.enquiry";
	private static final String INWARD_ENABLE = "inward.enable";

	@BeforeEach
	void setUp() {

		data = mock(ReqPayData.class, Answers.RETURNS_DEEP_STUBS);

		trace = new IMPSReqTrace();
		trace.contextMap = new HashMap<>();
		trace.txnId = "TEST123456";
		trace.apiName = "ReqPay";

		tranLog = mock(TranLog.class);

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		trace.contextMap.put(ReqTraceFields.BENEACCOUNT, "1234567890123456");

		ReflectionTestUtils.setField(data, "impsReqTrace", trace);
	}

	private void mockInwardCssProperty(String value) {
		when(propertyService.findBySourceAndPropertyName(PROPERTY_SOURCE, INWARD_ENABLE).getPropertyValue())
				.thenReturn(value);
	}

	// 1. Inward CSS enabled and normal Credit Card - CSS validation success
	@Test
	void testProcessCc_NormalCreditCard_CssEnabled_Approved() throws IMPSException {
		mockInwardCssProperty("true");

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(data);

		verify(validateMerchantDetailsService).validateP2AMerchantDetails(data.impsReqTrace);

		verify(cssValidationService).processCssPrimeEnquiry(trace);

		verify(processRequestToCbs).processCreditRequestToCbs(data, "1234567890123456");

		verifyNoInteractions(tokenGeneration, enquiryCreditCard);
		verify(sendResponseService, never()).sendResponseToNpci(any(), any(), any());
	}

	// 2. Inward CSS enabled and Virtual CC with CSS Virtual CC enabled
	@Test
	void testProcessCc_VirtualCC_CssVirtualEnabled_Approved() {

		mockInwardCssProperty("true");

		when(tranLog.getBeneaccountnumber()).thenReturn("9112345678901234");
		when(cssValidationService.isCssVirtualCCEnabled()).thenReturn(true);
		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(data);

		verify(cssValidationService).isCssVirtualCCEnabled();
		verify(cssValidationService).processCssPrimeEnquiry(trace);
		verify(processRequestToCbs).processCreditRequestToCbs(data, "1234567890123456");

		verifyNoInteractions(tokenGeneration, enquiryCreditCard);
	}

	// 3. Inward CSS enabled but Virtual CC CSS validation disabled
	@Test
	void testProcessCc_VirtualCC_CssVirtualDisabled_ExistingFlow() {
		mockInwardCssProperty("true");

		when(tranLog.getBeneaccountnumber()).thenReturn("9112345678901234");

		when(cssValidationService.isCssVirtualCCEnabled()).thenReturn(false);

		when(enquiryCreditCard.processEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(data);

		verify(cssValidationService).isCssVirtualCCEnabled();
		verify(cssValidationService, never()).processCssPrimeEnquiry(any());

		verify(tokenGeneration).generateToken(data.impsReqTrace);
		verify(enquiryCreditCard).processEnquiry(trace);

		verify(processRequestToCbs).processCreditRequestToCbs(data, "1234567890123456");
	}

	// 4. Inward CSS disabled - existing verification flow
	@Test
	void testProcessCc_InwardCssDisabled_ExistingFlow() {
		mockInwardCssProperty("false");

		when(enquiryCreditCard.processEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(data);

		verify(tokenGeneration).generateToken(data.impsReqTrace);
		verify(enquiryCreditCard).processEnquiry(trace);

		verify(cssValidationService, never()).processCssPrimeEnquiry(any());

		verify(processRequestToCbs).processCreditRequestToCbs(data, "1234567890123456");
	}

	// 5. CSS enabled but CSS validation returns failure
	@Test
	void testProcessCc_CssValidationFailed() {
		mockInwardCssProperty("true");

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn("12");

		creditCardService.processCc(data);

		verify(cssValidationService).processCssPrimeEnquiry(trace);

		verify(processRequestToCbs, never()).processCreditRequestToCbs(any(), any());

		verify(sendResponseService).sendResponseToNpci(eq(data), eq("12"), anyString());
	}

	// 6. Existing enquiry returns failure
	@Test
	void testProcessCc_ExistingEnquiryFailed() {
		mockInwardCssProperty("false");

		when(enquiryCreditCard.processEnquiry(trace)).thenReturn("12");

		creditCardService.processCc(data);

		verify(tokenGeneration).generateToken(data.impsReqTrace);
		verify(enquiryCreditCard).processEnquiry(trace);

		verify(processRequestToCbs, never()).processCreditRequestToCbs(any(), any());

		verify(sendResponseService).sendResponseToNpci(eq(data), eq("12"), anyString());
	}

	// 7. Merchant validation throws IMPSException
	@Test
	void testProcessCc_MerchantValidationThrowsIMPSException() throws IMPSException {

		doThrow(new IMPSException("M1", "Merchant validation failed")).when(validateMerchantDetailsService)
				.validateP2AMerchantDetails(data.impsReqTrace);

		creditCardService.processCc(data);

		verify(sendResponseService).sendResponseToNpci(eq(data), eq("M1"), eq("Merchant validation failed"));

		verifyNoInteractions(tokenGeneration, enquiryCreditCard, cssValidationService, processRequestToCbs);
	}

	// 8. Property lookup throws a general exception
	@Test
	void testProcessCc_PropertyLookupThrowsException() {
		when(propertyService.findBySourceAndPropertyName(PROPERTY_SOURCE, INWARD_ENABLE))
				.thenThrow(new RuntimeException("Property lookup failed"));

		creditCardService.processCc(data);

		verify(sendResponseService).sendResponseToNpci(eq(data), eq(ResultCode.INVALID_MAS),
				eq("Property lookup failed"));

		verifyNoInteractions(tokenGeneration, enquiryCreditCard, cssValidationService, processRequestToCbs);
	}

	// 9. Token generation throws an exception
	@Test
	void testProcessCc_TokenGenerationThrowsException() {
		mockInwardCssProperty("false");

		doThrow(new RuntimeException("Token generation failed")).when(tokenGeneration).generateToken(data.impsReqTrace);

		creditCardService.processCc(data);

		verify(sendResponseService).sendResponseToNpci(eq(data), eq(ResultCode.INVALID_MAS),
				eq("Token generation failed"));

		verify(enquiryCreditCard, never()).processEnquiry(any());
		verify(processRequestToCbs, never()).processCreditRequestToCbs(any(), any());
	}

	// 10. Existing Credit Card enquiry throws an exception
	@Test
	void testProcessCc_EnquiryThrowsException() {
		mockInwardCssProperty("false");

		when(enquiryCreditCard.processEnquiry(trace)).thenThrow(new RuntimeException("Enquiry failed"));

		creditCardService.processCc(data);

		verify(sendResponseService).sendResponseToNpci(eq(data), eq(ResultCode.INVALID_MAS), eq("Enquiry failed"));

		verify(processRequestToCbs, never()).processCreditRequestToCbs(any(), any());
	}

	// 11. CSS validation throws an exception
	@Test
	void testProcessCc_CssValidationThrowsException() {
		mockInwardCssProperty("true");

		when(cssValidationService.processCssPrimeEnquiry(trace))
				.thenThrow(new RuntimeException("CSS validation failed"));

		creditCardService.processCc(data);

		verify(sendResponseService).sendResponseToNpci(eq(data), eq(ResultCode.INVALID_MAS),
				eq("CSS validation failed"));

		verify(processRequestToCbs, never()).processCreditRequestToCbs(any(), any());
	}

	// 12. CBS processing throws an exception after successful validation
	@Test
	void testProcessCc_CbsProcessingThrowsException() {
		mockInwardCssProperty("true");

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		doThrow(new RuntimeException("CBS processing failed")).when(processRequestToCbs).processCreditRequestToCbs(data,
				"1234567890123456");

		creditCardService.processCc(data);

		verify(processRequestToCbs).processCreditRequestToCbs(data, "1234567890123456");

		verify(sendResponseService).sendResponseToNpci(eq(data), eq(ResultCode.INVALID_MAS),
				eq("CBS processing failed"));
	}

	// 13. Virtual CC account is not exactly 16 digits - normal card route
	@Test
	void testProcessCc_VirtualAccountLengthNot16_NormalCssRoute() {
		mockInwardCssProperty("true");

		when(tranLog.getBeneaccountnumber()).thenReturn("911234567890");

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(data);

		verify(cssValidationService, never()).isCssVirtualCCEnabled();
		verify(cssValidationService).processCssPrimeEnquiry(trace);
	}

	// 14. Account number is null - normal card route
	@Test
	void testProcessCc_NullBeneficiaryAccount_NormalCssRoute() {
		mockInwardCssProperty("true");

		when(tranLog.getBeneaccountnumber()).thenReturn(null);

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(data);

		verify(cssValidationService, never()).isCssVirtualCCEnabled();
		verify(cssValidationService).processCssPrimeEnquiry(trace);
	}

	// 15. Virtual CC account with inward CSS disabled
	@Test
	void testProcessCc_VirtualCC_InwardCssDisabled_ExistingFlow() {
		mockInwardCssProperty("false");

		when(tranLog.getBeneaccountnumber()).thenReturn("9112345678901234");

		when(enquiryCreditCard.processEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(data);

		verify(cssValidationService, never()).isCssVirtualCCEnabled();
		verify(cssValidationService, never()).processCssPrimeEnquiry(any());

		verify(tokenGeneration).generateToken(data.impsReqTrace);
		verify(enquiryCreditCard).processEnquiry(trace);
	}
}
