package olivecrypto.imps.reqpay.service;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class FirPaymentServiceImplTest {

    @Mock
    private ProcessRequestToCbs processRequestToCbs;

    @Mock
    private PrepareAndSendRespPayService prepareAndSendRespPayService;

    @InjectMocks
    private FirPaymentServiceImpl firPaymentService;

    private ReqPayData reqPayData;
    private IMPSReqTrace reqTrace;

    @BeforeEach
    void setup() {
        reqTrace = new IMPSReqTrace();
        reqTrace.apiName = "FIR_PAYMENT_API";
        reqTrace.txnId = "TXN_FIR_001";

        Payee payee = new Payee();
        payee.setAcnum("1234567890");

        reqPayData = new ReqPayData();
        reqPayData.impsReqTrace = reqTrace;
        reqPayData.setPayee(payee);
    }

    /**
     * Success case
     */
    @Test
    void testProcessFirTransaction_Success() {
        firPaymentService.processFirTransaction(reqPayData);

        // verify payment service type set
        assert reqPayData.impsReqTrace.contextMap
                .get(ReqTraceFields.PAYMENTSERVICETYPE)
                .equals(ReqTraceFields.P2AFIRTXN);

        // verify CBS enquiry call
        verify(processRequestToCbs)
                .processAccEnqRequestToCbs(reqPayData, "1234567890");

        // no response prepared here
        verifyNoInteractions(prepareAndSendRespPayService);
    }

    /**
     * Exception scenario
     */
    @Test
    void testProcessFirTransaction_Exception() {
        doThrow(new RuntimeException("CBS failure"))
                .when(processRequestToCbs)
                .processAccEnqRequestToCbs(any(), anyString());

        firPaymentService.processFirTransaction(reqPayData);

        // verify CBS call attempted
        verify(processRequestToCbs)
                .processAccEnqRequestToCbs(reqPayData, "1234567890");

        // response not prepared as per current implementation
        verifyNoInteractions(prepareAndSendRespPayService);
    }
}
