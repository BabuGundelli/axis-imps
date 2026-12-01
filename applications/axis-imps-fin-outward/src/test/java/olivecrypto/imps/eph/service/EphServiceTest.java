package olivecrypto.imps.eph.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.ValidateMerchantDetailsService;
import olivecrypto.imps.testdata.TestData;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

class EphServiceTest {

    @Mock AxisOnusGroupService processRequestToCbs;
    @Mock PublishResponseService prepareAndSendRespPayService;
    @Mock PostEPHPayment postEPHpayment;
    @Mock RelianceEphVerificaitonService relianceEphVerificaitonService;
    @Mock PropertyService propertyService;
    @Mock ValidateMerchantDetailsService validateMerchantDetailsService;

    @InjectMocks
    EphService ephService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue("p2aoutward");
	    lenient().when(propertyService.findBySourceAndPropertyName("intra", "eph.payment.type")).thenReturn(p);

    }

    

    @Test
    void testEphResponseNull() throws Exception {
        P2AOutwardRequest data = TestData.getP2Areq();
        when(relianceEphVerificaitonService.processRelianceEphVerification(any())).thenReturn(null);

        ephService.processEph(data);

        // Verify warning logged via trace map
        assertTrue(data.reqTrace.contextMap.containsKey(ReqTraceFields.PAYMENTSERVICETYPE));
    }

    @Test
    void testEphResponseFailure() throws Exception {
    	P2AOutwardRequest data = TestData.getP2Areq();
        when(relianceEphVerificaitonService.processRelianceEphVerification(any()))
                .thenReturn(ResultCode.INVALID_MAS);

        ephService.processEph(data);

        verify(validateMerchantDetailsService).validateP2AMerchantDetails(data);
    }

    @Test
    void testEphResponseSuccess() throws Exception {
    	P2AOutwardRequest data = TestData.getP2Areq();
        when(relianceEphVerificaitonService.processRelianceEphVerification(any()))
                .thenReturn(ResultCode.TXN_SUCESS);
        data.reqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, "POOL123");

        ephService.processEph(data);

    }

    @Test
    void testIMPSException() throws Exception {
    	P2AOutwardRequest data = TestData.getP2Areq();
        doThrow(new IMPSException(ResultCode.INVALID_MAS, "IMPS_ERROR"))
            .when(validateMerchantDetailsService).validateP2AMerchantDetails(data);

        ephService.processEph(data);

        assertEquals(data.reqTrace.contextMap.get("FAILUREMSG"), "VALIDATEMERCHANTDETAILS_FAILED");
    }

    @Test
    void testGenericException() throws Exception {
    	P2AOutwardRequest data = TestData.getP2Areq();
        doThrow(new RuntimeException("GENERIC_ERROR"))
            .when(validateMerchantDetailsService).validateP2AMerchantDetails(data);

        ephService.processEph(data);

        assertEquals(ResultCode.SYSTEM_MALFUNCTION, data.reqTrace.responsecode);
    }
}
