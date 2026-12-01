package olivecrypto.imps.efkon.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.ValidateMerchantDetailsService;
import olivecrypto.imps.testdata.TestData;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class EfkonServiceTest {

    @InjectMocks
    private EfkonService efkonService;

    @Mock
    PublishResponseService publishResponseService;

    @Mock
    private AxisOnusGroupService processRequestToCbs;


    @Mock
    private VerifyEfkonWallet efkonWallet;

    @Mock
    private PropertyService propertyService;


    @Mock
    private ValidateMerchantDetailsService validateMerchantDetailsService;

    private P2AOutwardRequest data;

    @BeforeEach
    void setUp() {
        data = TestData.getP2Areq();

        IMPSReqTrace trace = new IMPSReqTrace();
        trace.txnId = "TXN123";
        trace.apiName = "EFKON_API";
        trace.contextMap = new HashMap<>();
        trace.contextMap.put(ReqTraceFields.BENEACCOUNT, "1234567890");


        data.reqTrace = trace;
    }

    // ================= SUCCESS FLOW =================
    @Test
    void processEfkon_success() throws IMPSException {
        when(efkonWallet.efkonWalletValidation(any()))
                .thenReturn(ResultCode.TXN_SUCESS);

        efkonService.processEfkon(data);

    }

    // ================= EFKON FAILURE =================
    @Test
    void processEfkon_efkonFailure() throws IMPSException {
        when(efkonWallet.efkonWalletValidation(any()))
                .thenReturn("FAILURE");

        efkonService.processEfkon(data);

    }

    // ================= IMPS EXCEPTION =================
    @Test
    void processEfkon_impsException() throws IMPSException {
        doThrow(new IMPSException("96", "Invalid merchant"))
                .when(validateMerchantDetailsService)
                .validateP2AMerchantDetails(data);

        efkonService.processEfkon(data);

    }

    // ================= GENERIC EXCEPTION =================
    @Test
    void processEfkon_genericException() throws IMPSException {
        when(efkonWallet.efkonWalletValidation(any()))
                .thenThrow(new RuntimeException("MQ Down"));

        efkonService.processEfkon(data);

    }
}
