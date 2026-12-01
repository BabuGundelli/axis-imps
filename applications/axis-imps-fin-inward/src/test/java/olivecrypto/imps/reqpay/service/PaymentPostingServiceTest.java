
package olivecrypto.imps.reqpay.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.cc.service.CreditCardPaymentPosting;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.efkon.service.EfkonPaymentPosting;
import olivecrypto.imps.eph.service.PostEPHPayment;
import olivecrypto.imps.fitjee.service.FitPaymentPostingService;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class PaymentPostingServiceTest {

	private static final String ACCOUNT_NUMBER = "1234567890";

	@InjectMocks
	private PaymentPostingService service;

	@Mock
	private EfkonPaymentPosting efkonPaymentPosting;

	@Mock
	private PostEPHPayment postEPHPayment;

	@Mock
	private FitPaymentPostingService fitPaymentPostingService;

	@Mock
	private CreditCardPaymentPosting ccPaymentPosting;

	@Mock
	private PrepareAndSendRespPayService respPayService;

	@Mock
	private PropertyService propertyService;

	@Mock
	private InwardUtil inwardUtil;

	@Mock
	private SMSSenderService senderService;

	private IMPSReqTrace impsReqTrace;

	@BeforeEach
	void setUp() {
		impsReqTrace = new IMPSReqTrace("PAY", "TXN123");
		impsReqTrace.contextMap = new HashMap<>();
	}

	// EFKON payment posting

	@Test
	void processPaymentPostings_efkon_shouldProcessPayment() {
		impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.EFKON);

		service.processPaymentPostings(ACCOUNT_NUMBER, impsReqTrace);

		verify(efkonPaymentPosting).efkonPaymentPosting(ACCOUNT_NUMBER, impsReqTrace);

		verify(inwardUtil).markAsyncCompleted(impsReqTrace);
	}

	// EPH payment posting

	@Test
	void processPaymentPostings_eph_shouldProcessPayment() {
		impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.EPH);

		service.processPaymentPostings(ACCOUNT_NUMBER, impsReqTrace);

		verify(postEPHPayment).postingEph(impsReqTrace);

		verify(inwardUtil).markAsyncCompleted(impsReqTrace);
	}

	// Credit card payment posting

	@Test
	void processPaymentPostings_creditCard_shouldProcessPayment() {
		impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.CREDITCARD);

		service.processPaymentPostings(ACCOUNT_NUMBER, impsReqTrace);

		verify(ccPaymentPosting).processPaymentPosting(impsReqTrace);

		verify(inwardUtil).markAsyncCompleted(impsReqTrace);
	}

	// FITJEE payment posting

	@Test
	void processPaymentPostings_fitjee_shouldProcessPayment() {
		impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.FITJEE);

		service.processPaymentPostings(ACCOUNT_NUMBER, impsReqTrace);

		verify(fitPaymentPostingService).processFitPaymentPosting(impsReqTrace);

		verify(inwardUtil).markAsyncCompleted(impsReqTrace);
	}

	// Default case when no service matches

	@Test
	void processPaymentPostings_unknownService_shouldNotPostPayment() {
		impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, "UNKNOWN_SERVICE");

		service.processPaymentPostings(ACCOUNT_NUMBER, impsReqTrace);

		verifyNoInteractions(efkonPaymentPosting, postEPHPayment, ccPaymentPosting, fitPaymentPostingService);

		verify(inwardUtil).markAsyncCompleted(impsReqTrace);
	}

	// Exception during EFKON posting

	@Test
	void processPaymentPostings_whenEfkonThrowsException_shouldMarkAsyncCompleted() {
		impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.EFKON);

		doThrow(new RuntimeException("DB down")).when(efkonPaymentPosting).efkonPaymentPosting(anyString(),
				any(IMPSReqTrace.class));

		service.processPaymentPostings(ACCOUNT_NUMBER, impsReqTrace);

		verify(efkonPaymentPosting).efkonPaymentPosting(ACCOUNT_NUMBER, impsReqTrace);

		verify(inwardUtil).markAsyncCompleted(impsReqTrace);
	}

	// Null payment service type

	@Test
	void processPaymentPostings_nullServiceType_shouldMarkAsyncCompleted() {
		impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, null);

		service.processPaymentPostings(ACCOUNT_NUMBER, impsReqTrace);

		verifyNoInteractions(efkonPaymentPosting, postEPHPayment, ccPaymentPosting, fitPaymentPostingService);

		verify(inwardUtil).markAsyncCompleted(impsReqTrace);
	}

	// Case-insensitive service type

	@Test
	void processPaymentPostings_lowercaseEfkon_shouldProcessPayment() {
		impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.EFKON.toLowerCase());

		service.processPaymentPostings(ACCOUNT_NUMBER, impsReqTrace);

		verify(efkonPaymentPosting).efkonPaymentPosting(ACCOUNT_NUMBER, impsReqTrace);

		verify(inwardUtil).markAsyncCompleted(impsReqTrace);
	}
}
