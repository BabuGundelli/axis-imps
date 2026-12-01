package olivecrypto.imps.service;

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
import olivecrypto.imps.efkon.service.EfkonPaymentPosting;
import olivecrypto.imps.eph.service.PostEPHPayment;
import olivecrypto.imps.fitjee.service.FitPaymentPostingService;
import olivecrypto.imps.p2A.P2AOutwardRequest;

@ExtendWith(MockitoExtension.class)
class PaymentPostingServiceTest {

    @Mock EfkonPaymentPosting efkonPaymentPosting;
    @Mock PostEPHPayment postEPHPayment;
    @Mock FitPaymentPostingService fitPaymentPostingService;
    @Mock CreditCardPaymentPosting ccPaymentPosting;
    @Mock SMSSenderService senderService;

    @InjectMocks
    PaymentPostingService service;

    private P2AOutwardRequest req;
    private IMPSReqTrace trace;

    @BeforeEach
    void setup() {
        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();

        req = new P2AOutwardRequest();
        req.reqTrace = trace;
    }

    // ===========================
    // EFKON
    // ===========================

    @Test
    void test_processPaymentPostings_EFKON() {

        trace.contextMap.put("PAYMENTSERVICETYPE", "EFKON");

        service.processPaymentPostings(req);

        verify(efkonPaymentPosting).efkonPaymentPosting(req);
    }

    // ===========================
    // EPH
    // ===========================

    @Test
    void test_processPaymentPostings_EPH() {

        trace.contextMap.put("PAYMENTSERVICETYPE", "EPH");

        service.processPaymentPostings(req);

        verify(postEPHPayment).postingEph(trace);
    }

    // ===========================
    // CREDIT CARD
    // ===========================

    @Test
    void test_processPaymentPostings_CREDITCARD() {

        trace.contextMap.put("PAYMENTSERVICETYPE", "CREDITCARD");

        service.processPaymentPostings(req);

        verify(ccPaymentPosting).processPaymentPosting(trace);
    }

    // ===========================
    // FITJEE
    // ===========================

    @Test
    void test_processPaymentPostings_FITJEE() {

        trace.contextMap.put("PAYMENTSERVICETYPE", "FITJEE");

        service.processPaymentPostings(req);

        verify(fitPaymentPostingService).processFitPaymentPosting(trace);
    }

    // ===========================
    // CCNEWFINACLE1 (No action)
    // ===========================

    @Test
    void test_processPaymentPostings_CCNEWFINACLE1() {

        trace.contextMap.put("PAYMENTSERVICETYPE", "CCNEWFINACLE1");

        service.processPaymentPostings(req);

        verifyNoInteractions(efkonPaymentPosting,
                             postEPHPayment,
                             ccPaymentPosting,
                             fitPaymentPostingService);
    }

    // ===========================
    // CCNEWFINACLE2 (No action)
    // ===========================

    @Test
    void test_processPaymentPostings_CCNEWFINACLE2() {

        trace.contextMap.put("PAYMENTSERVICETYPE", "CCNEWFINACLE2");

        service.processPaymentPostings(req);

        verifyNoInteractions(efkonPaymentPosting,
                             postEPHPayment,
                             ccPaymentPosting,
                             fitPaymentPostingService);
    }

    // ===========================
    // ONUS (No action)
    // ===========================

    @Test
    void test_processPaymentPostings_ONUS() {

        trace.contextMap.put("PAYMENTSERVICETYPE", "ONUS");

        service.processPaymentPostings(req);

        verifyNoInteractions(efkonPaymentPosting,
                             postEPHPayment,
                             ccPaymentPosting,
                             fitPaymentPostingService);
    }

    // ===========================
    // DEFAULT
    // ===========================

    @Test
    void test_processPaymentPostings_default() {

        trace.contextMap.put("PAYMENTSERVICETYPE", "UNKNOWN");

        service.processPaymentPostings(req);

        verifyNoInteractions(efkonPaymentPosting,
                             postEPHPayment,
                             ccPaymentPosting,
                             fitPaymentPostingService);
    }

    // ===========================
    // EXCEPTION COVERAGE
    // ===========================

    @Test
    void test_processPaymentPostings_exception() {

        trace.contextMap.put("PAYMENTSERVICETYPE", "EFKON");

        doThrow(new RuntimeException("error"))
                .when(efkonPaymentPosting)
                .efkonPaymentPosting(req);

        service.processPaymentPostings(req);

        verify(efkonPaymentPosting).efkonPaymentPosting(req);
    }
}