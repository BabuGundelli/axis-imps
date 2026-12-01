package olivecrypto.imps.fitjee;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.fitjee.service.FitJeeService;
import olivecrypto.imps.fitjee.service.FitJeeServiceImpl;
import olivecrypto.imps.fitjee.service.FitPaymentPostingService;
import olivecrypto.imps.fitjee.service.FitVerification;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.testdata.TestData;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class FitJeeServiceTest {

    @Mock
    private AxisOnusGroupService processRequestToCbs;

    @Mock
    private PublishResponseService prepareAndSendRespPayService;

    @Mock
    private FitPaymentPostingService fitjeeposting;

    @Mock
    private FitVerification fitVerification;

    @InjectMocks
    private FitJeeServiceImpl fitJeeService;

    private P2AOutwardRequest data;

    @BeforeEach
    void setup() {
        data = TestData.getP2Areq();
    }

    // ============================
    //  CASE 1: SUCCESS FLOW
    // fitjeeResponse = 1
    // ============================
    @Test
    void testProcessFitJee_success() {

        when(fitVerification.processFitVerificationRequest(any()))
                .thenReturn(1);

        fitJeeService.processFitJee(data);

        // verify CBS call

        // verify context updated
        assert data.reqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE)
                .equals(ReqTraceFields.FITJEE);
    }

    // ============================
    //  CASE 2: FITJEE FAILURE FLOW
    // fitjeeResponse != 1
    // ============================
    @Test
    void testProcessFitJee_failure() {

        when(fitVerification.processFitVerificationRequest(any()))
                .thenReturn(0);

        fitJeeService.processFitJee(data);


    }

    // ============================
    //  CASE 3: EXCEPTION FLOW
    // ============================
    @Test
    void testProcessFitJee_exception() {

        when(fitVerification.processFitVerificationRequest(any()))
                .thenThrow(new RuntimeException("Fitjee Down"));

        fitJeeService.processFitJee(data);


    }
}
