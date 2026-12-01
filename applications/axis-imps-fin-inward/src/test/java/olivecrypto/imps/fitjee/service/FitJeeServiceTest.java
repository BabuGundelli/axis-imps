package olivecrypto.imps.fitjee.service;

import static org.mockito.Mockito.*;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.reqpay.service.ProcessRequestToCbs;
import olivecrypto.imps.reqpay.service.TestDataUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class FitJeeServiceTest {

    @Mock
    private ProcessRequestToCbs processRequestToCbs;

    @Mock
    private PrepareAndSendRespPayService prepareAndSendRespPayService;

    @Mock
    private FitPaymentPostingService fitjeeposting;

    @Mock
    private FitVerification fitVerification;

    @InjectMocks
    private FitJeeService fitJeeService;

    private ReqPayData data;

    @BeforeEach
    void setup() {
        data = TestDataUtil.buildReqPayData("1234567890", "SBIN0020366");
    }

    // ============================
    // ✅ CASE 1: SUCCESS FLOW
    // fitjeeResponse = 1
    // ============================
    @Test
    void testProcessFitJee_success() {

        when(fitVerification.processFitVerificationRequest(any()))
                .thenReturn(1);

        fitJeeService.processFitJee(data);

        // verify CBS call
        verify(processRequestToCbs, times(1))
                .processCreditRequestToCbs(data, "1234567890");

        // verify no failure response sent
        verify(prepareAndSendRespPayService, never())
                .prepareRespPay(any());

        // verify context updated
        assert data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE)
                .equals(ReqTraceFields.FITJEE);
    }

    // ============================
    // ✅ CASE 2: FITJEE FAILURE FLOW
    // fitjeeResponse != 1
    // ============================
    @Test
    void testProcessFitJee_failure() {

        when(fitVerification.processFitVerificationRequest(any()))
                .thenReturn(0);

        fitJeeService.processFitJee(data);

        // verify prepareRespPay called TWICE
        verify(prepareAndSendRespPayService, times(2))
                .prepareRespPay(data);

        // verify CBS NOT called
        verify(processRequestToCbs, never())
                .processCreditRequestToCbs(any(), anyString());

        // verify failure context values
        assert data.impsReqTrace.contextMap.get("FAILUREMSG")
                .equals("FITJEE_VERFICATION_FAILURE");
        assert data.impsReqTrace.contextMap.get(ReqTraceFields.RC)
                .equals(ResultCode.INVALID_MAS);
    }

    // ============================
    // ✅ CASE 3: EXCEPTION FLOW
    // ============================
    @Test
    void testProcessFitJee_exception() {

        when(fitVerification.processFitVerificationRequest(any()))
                .thenThrow(new RuntimeException("Fitjee Down"));

        fitJeeService.processFitJee(data);

        // verify prepareRespPay called once
        verify(prepareAndSendRespPayService, times(1))
                .prepareRespPay(data);

        // verify CBS NOT called
        verify(processRequestToCbs, never())
                .processCreditRequestToCbs(any(), anyString());

        // verify response code set
        assert data.impsReqTrace.responsecode.equals(ResultCode.INVALID_MAS);

        // verify failure message set
        assert data.impsReqTrace.contextMap.get("FAILUREMSG")
                .equals("FITJEE_VERFICATION_FAILURE");
    }
}
