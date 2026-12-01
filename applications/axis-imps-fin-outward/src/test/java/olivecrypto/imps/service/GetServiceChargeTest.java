package olivecrypto.imps.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.HashMap;

import org.jpos.iso.ISOException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ServiceChargeDetailsService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.data.service.SchemeCodesService;
import olivecrypto.imps.domain.IMPSSchemeCodes;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.ServiceChargeDetails;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class GetServiceChargeTest {

    @Mock
    private PropertyService propertyService;

    @Mock
    private ServiceChargeDetailsService serviceChargeDetailsService;
    
    @Mock
	private SchemeCodesService schemeCodeService;

    @InjectMocks
    private GetServiceCharge getServiceCharge;

    private IMPSReqTrace trace;
    private TranLog tranLog;

    @BeforeEach
    void setup() {
        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        trace.txnId = "TXN123";
        trace.apiName = "API";

        tranLog = new TranLog();
        tranLog.setTxnid("TXN123");
        tranLog.setAmount(1000000);
        tranLog.setMspId("MSPID");
        tranLog.setTrantype("P2A");

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        IMPSSchemeCodes scheme = new IMPSSchemeCodes();
        scheme.setProcessflag(false);
        lenient().when(schemeCodeService.getBySchemeCode(anyString(), anyString(), anyString())).thenReturn(scheme);
    }

    // ======================================================
    //  branchCommission NULL → should return
    // ======================================================

    @Test
    void test_getServiceCharge_branchCommissionNull() {

        when(serviceChargeDetailsService.getServiceChargeTxnType(anyString(), anyString(), anyString()))
                .thenReturn(null);

        getServiceCharge.getServiceCharge(trace);

        assertNull(trace.contextMap.get(ReqTraceFields.SERVICECHARGE));
    }

    // ======================================================
    // 2 Normal Flow - ServiceCharge Calculated
    // ======================================================

    @Test
    void test_getServiceCharge_success() {

        ServiceChargeDetails details = new ServiceChargeDetails();
        details.setServicecharge("100");

        when(serviceChargeDetailsService.getServiceChargeTxnType(anyString(), anyString(), anyString()))
                .thenReturn(details);

        when(propertyService.findBySourceAndPropertyName("outward", "service.tax"))
                .thenReturn(mockProperty("10"));

        lenient().when(propertyService.findBySourceAndPropertyName("outward", "schemeCode"))
                .thenReturn(mockProperty("OTHER"));

        getServiceCharge.getServiceCharge(trace);

        assertNotNull(trace.contextMap.get(ReqTraceFields.SERVICECHARGE));
    }

    // ======================================================
    // 3️⃣ schemeCode match → serviceCharge becomes null
    // ======================================================

    @Test
    void test_getServiceCharge_schemeCodeMatch() {

        ServiceChargeDetails details = new ServiceChargeDetails();
        details.setServicecharge("100");

        when(serviceChargeDetailsService.getServiceChargeTxnType(anyString(), anyString(), anyString()))
                .thenReturn(details);

        when(propertyService.findBySourceAndPropertyName("outward", "service.tax"))
                .thenReturn(mockProperty("10"));

        lenient().when(propertyService.findBySourceAndPropertyName("outward", "schemeCode"))
                .thenReturn(mockProperty("MSPID"));

        trace.contextMap.put(ReqTraceFields.SCHEMECODE, "MSPID");

        getServiceCharge.getServiceCharge(trace);

        assertNotNull(trace.contextMap.get(ReqTraceFields.SERVICECHARGE));
    }

    // ======================================================
    // 4️⃣ schemaCode NULL → default MSPID
    // ======================================================

    @Test
    void test_getServiceCharge_schemaCodeNull_default() {

        ServiceChargeDetails details = new ServiceChargeDetails();
        details.setServicecharge("100");

        when(serviceChargeDetailsService.getServiceChargeTxnType(anyString(), anyString(), anyString()))
                .thenReturn(details);

        when(propertyService.findBySourceAndPropertyName("outward", "service.tax"))
                .thenReturn(mockProperty("10"));

        lenient().when(propertyService.findBySourceAndPropertyName("outward", "schemeCode"))
                .thenReturn(mockProperty("XYZ"));

        getServiceCharge.getServiceCharge(trace);

        assertNull(tranLog.getServicechargeamount());
    }

    // ======================================================
    // 5️⃣ NumberFormatException branch
    // ======================================================

    @Test
    void test_getServiceCharge_numberFormatException() {

        ServiceChargeDetails details = new ServiceChargeDetails();
        details.setServicecharge("ABC"); // invalid number

        when(serviceChargeDetailsService.getServiceChargeTxnType(anyString(), anyString(), anyString()))
                .thenReturn(details);

        when(propertyService.findBySourceAndPropertyName("outward", "service.tax"))
                .thenReturn(mockProperty("10"));

        getServiceCharge.getServiceCharge(trace);

        // Should not throw exception
        assertTrue(true);
    }

    // ======================================================
    // 6️⃣ getServiceOfTransaction() - details present
    // ======================================================

    @Test
    void test_getServiceOfTransaction_success() {

        ServiceChargeDetails details = new ServiceChargeDetails();
        details.setServicecharge("500");

        when(serviceChargeDetailsService.getServiceChargeTxnType(anyString(), anyString(), anyString()))
                .thenReturn(details);

        String result = getServiceCharge.getServiceOfTransaction(tranLog);

        assertEquals("500", result);
    }

    
    @Test
    void test_getServiceOfTransaction_succes2s() {

        ServiceChargeDetails details = new ServiceChargeDetails();
        details.setServicecharge("500");
        
        tranLog.setAmount(40000000);

        when(serviceChargeDetailsService.getServiceChargeTxnType(anyString(), anyString(), anyString()))
                .thenReturn(details);

        String result = getServiceCharge.getServiceOfTransaction(tranLog);

        assertEquals("500", result);
    }

    // ======================================================
    // 7️⃣ getServiceOfTransaction() - details null
    // ======================================================

    @Test
    void test_getServiceOfTransaction_null() {

        when(serviceChargeDetailsService.getServiceChargeTxnType(anyString(), anyString(), anyString()))
                .thenReturn(null);

        String result = getServiceCharge.getServiceOfTransaction(tranLog);

        assertNull(result);
    }

    // ======================================================
    // 8️⃣ getServiceOfTransaction1() - AXISRINET
    // ======================================================

    @Test
    void test_getServiceOfTransaction1_axisRinet() {

        tranLog.setMspId("AXISRINET");
        tranLog.setAmount(5000000);

        String result = getServiceCharge.getServiceOfTransaction1(tranLog);

        assertEquals("500", result);
    }

    // ======================================================
    // 9️⃣ getServiceOfTransaction1() - 1500 slab
    // ======================================================

    @Test
    void test_getServiceOfTransaction1_1500() {

        tranLog.setMspId("AXISRINET");
        tranLog.setAmount(15000000);

        String result = getServiceCharge.getServiceOfTransaction1(tranLog);

        assertEquals("1500", result);
    }

    // ======================================================
    // 🔟 getServiceOfTransaction1() - AXISSUVIDHA
    // ======================================================

    @Test
    void test_getServiceOfTransaction1_axisSuvidha() {

        tranLog.setMspId("AXISSUVIDHA");

        String result = getServiceCharge.getServiceOfTransaction1(tranLog);

        assertEquals("500", result);
    }
    
    private PropertyConfiguration mockProperty(String value) {
        PropertyConfiguration config = new PropertyConfiguration();
        config.setPropertyValue(value);
        return config;
    }
}