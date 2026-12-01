
package olivecrypto.imps.cc.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.Answers;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.cc.css.CSSValidationService;
import olivecrypto.imps.dao.service.CustomerAccountInfoService;
import olivecrypto.imps.dao.service.CustomerService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.CBSRequestService;
import olivecrypto.imps.service.CreditCardCbsPostingSelector;
import olivecrypto.imps.service.ValidateMerchantDetailsService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class CreditCardServiceTest {

	@Mock
	EnquiryCreditCard enquiryCreditCard;

	@Mock
	CreditCardPaymentPosting cardPaymentPosting;

	@Mock(answer = Answers.RETURNS_DEEP_STUBS)
	PropertyService propertyService;

	@Mock
	CustomerAccountInfoService customerAccountInfoService;

	@Mock
	CustomerService customerService;

	@Mock
	CreditCardCbsPostingSelector cardCbsPostingSelector;

	@Mock
	CBSRequestService cbsRequestService;

	@Mock
	AxisOnusGroupService axisOnusGroupService;

	@Mock
	ValidateMerchantDetailsService validateMerchantDetailsService;

	@Mock
	TokenGeneration tokenGeneration;

	@Mock
	CSSValidationService cssValidationService;

	@Spy
	@InjectMocks
	CreditCardService creditCardService;

	private P2AOutwardRequest req;
	private IMPSReqTrace trace;
	private TranLog tranLog;

	private static final String PROPERTY_SOURCE = "imps.creditcard.css.enquiry";

	private static final String ONUS_ENABLE = "onus.enable";

	private static final String NORMAL_ACCOUNT = "1234567890123456";

	private static final String VIRTUAL_CC_ACCOUNT = "9112345678901234";

	@BeforeEach
	void setUp() {
		req = mock(P2AOutwardRequest.class);

		trace = new IMPSReqTrace();
		trace.contextMap = new HashMap<>();
		trace.txnId = "TEST123456";
		trace.apiName = "ReqPay";

		tranLog = mock(TranLog.class);

		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		trace.contextMap.put(ReqTraceFields.BENEACCOUNT, NORMAL_ACCOUNT);

		ReflectionTestUtils.setField(req, "reqTrace", trace);

		lenient().when(tranLog.getBeneaccountnumber()).thenReturn(NORMAL_ACCOUNT);

		// Prevent the inherited response method from executing its actual logic.
		lenient().doNothing().when(creditCardService).publishP2AResponse(anyString(), anyString(), same(req));
	}

	private void mockOnusProperty(String value) {
		when(propertyService.findBySourceAndPropertyName(PROPERTY_SOURCE, ONUS_ENABLE).getPropertyValue())
				.thenReturn(value);
	}

	// 1. Normal Credit Card - CSS On-Us enabled
	@Test
	void testProcessCc_NormalCC_CssEnabled_Approved() throws IMPSException {
		mockOnusProperty("true");

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(req);

		verify(validateMerchantDetailsService).validateP2AMerchantDetails(req);

		verify(cssValidationService).processCssPrimeEnquiry(trace);

		verify(cardCbsPostingSelector).finicalValidation(trace);
		verify(axisOnusGroupService).processOnusGroup(req);

		verifyNoInteractions(tokenGeneration, enquiryCreditCard);
	}

	// 2. Virtual CC - CSS On-Us enabled and CSS Virtual CC enabled
	@Test
	void testProcessCc_VirtualCC_CssVirtualEnabled_Approved() {
		mockOnusProperty("true");

		when(tranLog.getBeneaccountnumber()).thenReturn(VIRTUAL_CC_ACCOUNT);

		when(cssValidationService.isCssVirtualCCEnabled()).thenReturn(true);

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(req);

		verify(cssValidationService).isCssVirtualCCEnabled();
		verify(cssValidationService).processCssPrimeEnquiry(trace);

		verify(cardCbsPostingSelector).finicalValidation(trace);
		verify(axisOnusGroupService).processOnusGroup(req);

		verifyNoInteractions(tokenGeneration, enquiryCreditCard);
	}

	// 3. Virtual CC - CSS Virtual CC disabled, use existing verification
	@Test
	void testProcessCc_VirtualCC_CssVirtualDisabled_ExistingFlow() {
		mockOnusProperty("true");

		when(tranLog.getBeneaccountnumber()).thenReturn(VIRTUAL_CC_ACCOUNT);

		when(cssValidationService.isCssVirtualCCEnabled()).thenReturn(false);

		when(enquiryCreditCard.processEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(req);

		verify(cssValidationService).isCssVirtualCCEnabled();
		verify(cssValidationService, never()).processCssPrimeEnquiry(any());

		verify(tokenGeneration).generateToken(trace);
		verify(enquiryCreditCard).processEnquiry(trace);

		verify(cardCbsPostingSelector).finicalValidation(trace);
		verify(axisOnusGroupService).processOnusGroup(req);
	}

	// 4. CSS On-Us disabled - use existing verification
	@Test
	void testProcessCc_CssOnusDisabled_ExistingFlow() {
		mockOnusProperty("false");

		when(enquiryCreditCard.processEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(req);

		verify(tokenGeneration).generateToken(trace);
		verify(enquiryCreditCard).processEnquiry(trace);

		verify(cssValidationService, never()).processCssPrimeEnquiry(any());

		verify(cardCbsPostingSelector).finicalValidation(trace);
		verify(axisOnusGroupService).processOnusGroup(req);
	}

	// 5. CSS enabled but validation returns failure
	@Test
	void testProcessCc_CssValidationFailed() {
		mockOnusProperty("true");

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn("12");

		creditCardService.processCc(req);

		verify(creditCardService).publishP2AResponse(eq(ResultCode.INVALID_MAS), eq("INVALID_MAS"), same(req));

		verify(cardCbsPostingSelector, never()).finicalValidation(any());

		verify(axisOnusGroupService, never()).processOnusGroup(any());
	}

	// 6. Existing Credit Card enquiry returns failure
	@Test
	void testProcessCc_ExistingEnquiryFailed() {
		mockOnusProperty("false");

		when(enquiryCreditCard.processEnquiry(trace)).thenReturn("12");

		creditCardService.processCc(req);

		verify(tokenGeneration).generateToken(trace);
		verify(enquiryCreditCard).processEnquiry(trace);

		verify(creditCardService).publishP2AResponse(eq(ResultCode.INVALID_MAS), eq("INVALID_MAS"), same(req));

		verify(cardCbsPostingSelector, never()).finicalValidation(any());
	}

	// 7. Merchant validation throws IMPSException

	// 8. Property lookup throws an exception
	@Test
	void testProcessCc_PropertyLookupThrowsException() {
		when(propertyService.findBySourceAndPropertyName(PROPERTY_SOURCE, ONUS_ENABLE))
				.thenThrow(new RuntimeException("Property lookup failed"));

		creditCardService.processCc(req);

		assertEquals("Property lookup failed", trace.contextMap.get("FAILUREMSG"));

		verify(creditCardService).publishP2AResponse(eq(ResultCode.SYSTEM_MALFUNCTION), eq("Property lookup failed"),
				same(req));

		verifyNoInteractions(tokenGeneration, enquiryCreditCard, cssValidationService, cardCbsPostingSelector,
				axisOnusGroupService);
	}

	// 9. Token generation throws an exception
	@Test
	void testProcessCc_TokenGenerationThrowsException() {
		mockOnusProperty("false");

		doThrow(new RuntimeException("Token generation failed")).when(tokenGeneration).generateToken(trace);

		creditCardService.processCc(req);

		assertEquals("Token generation failed", trace.contextMap.get("FAILUREMSG"));

		verify(creditCardService).publishP2AResponse(eq(ResultCode.SYSTEM_MALFUNCTION), eq("Token generation failed"),
				same(req));

		verify(enquiryCreditCard, never()).processEnquiry(any());
	}

	// 10. Existing enquiry throws an exception
	@Test
	void testProcessCc_EnquiryThrowsException() {
		mockOnusProperty("false");

		when(enquiryCreditCard.processEnquiry(trace)).thenThrow(new RuntimeException("Enquiry failed"));

		creditCardService.processCc(req);

		verify(creditCardService).publishP2AResponse(eq(ResultCode.SYSTEM_MALFUNCTION), eq("Enquiry failed"),
				same(req));

		verify(cardCbsPostingSelector, never()).finicalValidation(any());
	}

	// 11. CSS validation throws an exception
	@Test
	void testProcessCc_CssValidationThrowsException() {
		mockOnusProperty("true");

		when(cssValidationService.processCssPrimeEnquiry(trace))
				.thenThrow(new RuntimeException("CSS validation failed"));

		creditCardService.processCc(req);

		verify(creditCardService).publishP2AResponse(eq(ResultCode.SYSTEM_MALFUNCTION), eq("CSS validation failed"),
				same(req));

		verify(cardCbsPostingSelector, never()).finicalValidation(any());
	}

	// 12. Financial validation throws an exception
	@Test
	void testProcessCc_FinancialValidationThrowsException() {
		mockOnusProperty("true");

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		doThrow(new RuntimeException("Financial validation failed")).when(cardCbsPostingSelector)
				.finicalValidation(trace);

		creditCardService.processCc(req);

		verify(cardCbsPostingSelector).finicalValidation(trace);

		assertEquals("Financial validation failed", trace.contextMap.get("FAILUREMSG"));

		verify(creditCardService).publishP2AResponse(eq(ResultCode.SYSTEM_MALFUNCTION),
				eq("Financial validation failed"), same(req));

		verify(axisOnusGroupService, never()).processOnusGroup(any());
	}

	// 13. On-Us group processing throws an exception
	@Test
	void testProcessCc_OnusGroupThrowsException() {
		mockOnusProperty("true");

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		doThrow(new RuntimeException("Onus group processing failed")).when(axisOnusGroupService).processOnusGroup(req);

		creditCardService.processCc(req);

		verify(cardCbsPostingSelector).finicalValidation(trace);
		verify(axisOnusGroupService).processOnusGroup(req);

		verify(creditCardService).publishP2AResponse(eq(ResultCode.SYSTEM_MALFUNCTION),
				eq("Onus group processing failed"), same(req));
	}

	// 14. Virtual CC account is not 16 digits - normal CSS route
	@Test
	void testProcessCc_VirtualAccountLengthNot16() {
		mockOnusProperty("true");

		when(tranLog.getBeneaccountnumber()).thenReturn("911234567890");

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(req);

		verify(cssValidationService, never()).isCssVirtualCCEnabled();

		verify(cssValidationService).processCssPrimeEnquiry(trace);
	}

	// 15. Beneficiary account is null - normal CSS route
	@Test
	void testProcessCc_NullBeneficiaryAccount() {
		mockOnusProperty("true");

		when(tranLog.getBeneaccountnumber()).thenReturn(null);

		when(cssValidationService.processCssPrimeEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(req);

		verify(cssValidationService, never()).isCssVirtualCCEnabled();

		verify(cssValidationService).processCssPrimeEnquiry(trace);
	}

	// 16. Virtual CC and On-Us CSS disabled - existing flow
	@Test
	void testProcessCc_VirtualCC_CssOnusDisabled() {
		mockOnusProperty("false");

		when(tranLog.getBeneaccountnumber()).thenReturn(VIRTUAL_CC_ACCOUNT);

		when(enquiryCreditCard.processEnquiry(trace)).thenReturn(ResultCode.APPROVED);

		creditCardService.processCc(req);

		verify(cssValidationService, never()).isCssVirtualCCEnabled();

		verify(cssValidationService, never()).processCssPrimeEnquiry(any());

		verify(tokenGeneration).generateToken(trace);
		verify(enquiryCreditCard).processEnquiry(trace);
	}
}
