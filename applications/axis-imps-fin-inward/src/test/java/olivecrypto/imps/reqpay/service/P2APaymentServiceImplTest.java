package olivecrypto.imps.reqpay.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.cc.service.CreditCardService;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.efkon.service.EfkonService;
import olivecrypto.imps.eph.service.EphService;
import olivecrypto.imps.fitjee.service.FitJeeService;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;

@ExtendWith(MockitoExtension.class)
class P2APaymentServiceImplTest {

    @InjectMocks
    private P2APaymentServiceImpl service  ;

    @Mock
    private PrepareAndSendRespPayService prepareAndSendRespPayService;

    @Mock
    private PropertyService propertyConfigService;

    @Mock
    private FitJeeService fitJeeService;

    @Mock
    private EfkonService efkonService;

    @Mock
    private EphService ephService;

    @Mock
    private CreditCardService ccService;

    @Mock
    private NormalTxnService normalTxnService;

    @Mock
    private PropertyConfiguration fitjeeProp;
    @Mock
    private PropertyConfiguration ephProp;
    @Mock
    private PropertyConfiguration efkonProp;
    @Mock
    private PropertyConfiguration ccProp;

    // --------------------------------------------------
    // FITJEE FLOW
    // --------------------------------------------------
    @Test
    void processP2APayment_fitjeeAccount() {

        ReqPayData data =
                TestDataUtil.buildReqPayData("FIT123", "ANYIFSC");

        when(propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee"))
                .thenReturn(fitjeeProp);
        when(fitjeeProp.getPropertyValue())
                .thenReturn("FIT123,FIT456");

        service.processP2APayment(data);

        verify(fitJeeService).processFitJee(data);
        verifyNoInteractions(efkonService, ephService, ccService, normalTxnService);
    }

    // --------------------------------------------------
    // EFKON FLOW
    // --------------------------------------------------
    @Test
    void processP2APayment_efkonIfsc() {

        ReqPayData data =
                TestDataUtil.buildReqPayData("ACC1", "EFK001");

        mockCommonProperties();

        when(efkonProp.getPropertyValue()).thenReturn("EFK001,EFK002");

        service.processP2APayment(data);

        verify(efkonService).processEfkon(data);
    }

    // --------------------------------------------------
    // EPH FLOW
    // --------------------------------------------------
    @Test
    void processP2APayment_ephIfsc() {

        ReqPayData data =
                TestDataUtil.buildReqPayData("ACC1", "EPH001");

        mockCommonProperties();
        when(ephProp.getPropertyValue()).thenReturn("EPH001");

        service.processP2APayment(data);

        verify(ephService).processEph(data);
    }

    // --------------------------------------------------
    // CREDIT CARD FLOW
    // --------------------------------------------------
    @Test
    void processP2APayment_creditCardIfsc() {

        ReqPayData data =
                TestDataUtil.buildReqPayData("ACC1", "CC001");

        mockCommonProperties();
        when(ccProp.getPropertyValue()).thenReturn("CC001");

        service.processP2APayment(data);

        verify(ccService).processCc(data);
    }

    // --------------------------------------------------
    // NORMAL FLOW (DEFAULT)
    // --------------------------------------------------
    @Test
    void processP2APayment_normalTxn() {

        ReqPayData data =
                TestDataUtil.buildReqPayData("ACC1", "OTHERIFSC");

        mockCommonProperties();

        service.processP2APayment(data);

        verify(normalTxnService).processP2ANormalTxn(data);
    }

    // --------------------------------------------------
    // EXCEPTION FLOW
    // --------------------------------------------------
    @Test
    void processP2APayment_exception() {

        ReqPayData data =
                TestDataUtil.buildReqPayData("ACC1", "EFK001");

        when(propertyConfigService.findBySourceAndPropertyName(any(), any()))
                .thenThrow(new RuntimeException("DB DOWN"));

        service.processP2APayment(data);

        // must not throw
        verifyNoInteractions(fitJeeService, efkonService, ephService, ccService);
    }

    // --------------------------------------------------
    // COMMON PROPERTY STUBS
    // --------------------------------------------------
    private void mockCommonProperties() {

        when(propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee"))
                .thenReturn(fitjeeProp);
        when(fitjeeProp.getPropertyValue()).thenReturn("FIT999");

        when(propertyConfigService.findBySourceAndPropertyName("efkon", P2APaymentServiceImpl.IFSCS))
                .thenReturn(efkonProp);
        when(efkonProp.getPropertyValue()).thenReturn("NONE");

        when(propertyConfigService.findBySourceAndPropertyName("eph", P2APaymentServiceImpl.IFSCS))
                .thenReturn(ephProp);
        when(ephProp.getPropertyValue()).thenReturn("NONE");

        when(propertyConfigService.findBySourceAndPropertyName("credit.card", P2APaymentServiceImpl.IFSCS))
                .thenReturn(ccProp);
        when(ccProp.getPropertyValue()).thenReturn("NONE");
    }
}
