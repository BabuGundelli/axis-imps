package olivecrypto.imps.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CustomerAccountInfoService;
import olivecrypto.imps.dao.service.CustomerService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.Customer;
import olivecrypto.imps.domain.CustomerAccountInfo;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class ValidateMerchantDetailsServiceTest {

    @Mock PropertyService propertyService;
    @Mock CustomerAccountInfoService customerAccountInfoService;
    @Mock CustomerService customerService;

    @InjectMocks
    ValidateMerchantDetailsService service;

    private P2AOutwardRequest req;
    private IMPSReqTrace trace;
    private TranLog tranLog;

    @BeforeEach
    void setup() {

        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();

        req = new P2AOutwardRequest();
        req.reqTrace = trace;

        tranLog = new TranLog();

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
        trace.contextMap.put("PAYMENTSERVICETYPE", "EFKON");
    }

    // =========================================
    // SUCCESS FLOW (Merchant = Y)
    // =========================================
    @Test
    void test_validateP2AMerchantDetails_success() throws Exception {
    	trace.contextMap.put("PAYMENTSERVICETYPE", "EPH");
        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenReturn(mockProperty("9999999999"))
                .thenReturn(mockProperty("1234567"));

        CustomerAccountInfo accInfo = mock(CustomerAccountInfo.class);
        when(customerAccountInfoService.findByMobileNumberAndMMID(any(), any(), eq("ACTIVE")))
                .thenReturn(accInfo);

        when(accInfo.getCustomerId()).thenReturn("C1");
        when(accInfo.getAccountNumber()).thenReturn("ACC123");

        Customer customer = mock(Customer.class);
        when(customerService.findByCustomerId("C1", "ACTIVE")).thenReturn(customer);
        when(customer.getIsMerchant()).thenReturn("Y");
        when(customer.getName()).thenReturn("MerchantName");

        tranLog.setTrantype("10");

        service.validateP2AMerchantDetails(req);

        assertEquals("MerchantName", trace.contextMap.get(ReqTraceFields.BENENAME));
        assertEquals("ACC123", trace.contextMap.get(ReqTraceFields.BENEACCOUNT));
    }
    @Test
    void test_validateP2AMerchantDetails_successcc() throws Exception {
    	trace.contextMap.put("PAYMENTSERVICETYPE", "CREDITCARD");
        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenReturn(mockProperty("9999999999"))
                .thenReturn(mockProperty("1234567"));

        CustomerAccountInfo accInfo = mock(CustomerAccountInfo.class);
        when(customerAccountInfoService.findByMobileNumberAndMMID(any(), any(), eq("ACTIVE")))
                .thenReturn(accInfo);

        when(accInfo.getCustomerId()).thenReturn("C1");
        when(accInfo.getAccountNumber()).thenReturn("ACC123");

        Customer customer = mock(Customer.class);
        when(customerService.findByCustomerId("C1", "ACTIVE")).thenReturn(customer);
        when(customer.getIsMerchant()).thenReturn("Y");
        when(customer.getName()).thenReturn("MerchantName");

        tranLog.setTrantype("10");

        service.validateP2AMerchantDetails(req);

        assertEquals("MerchantName", trace.contextMap.get(ReqTraceFields.BENENAME));
        assertEquals("ACC123", trace.contextMap.get(ReqTraceFields.BENEACCOUNT));
    }
    
    @Test
    void test_validateP2AMerchantDetails_successeph() throws Exception {

        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenReturn(mockProperty("9999999999"))
                .thenReturn(mockProperty("1234567"));

        CustomerAccountInfo accInfo = mock(CustomerAccountInfo.class);
        when(customerAccountInfoService.findByMobileNumberAndMMID(any(), any(), eq("ACTIVE")))
                .thenReturn(accInfo);

        when(accInfo.getCustomerId()).thenReturn("C1");
        when(accInfo.getAccountNumber()).thenReturn("ACC123");

        Customer customer = mock(Customer.class);
        when(customerService.findByCustomerId("C1", "ACTIVE")).thenReturn(customer);
        when(customer.getIsMerchant()).thenReturn("Y");
        when(customer.getName()).thenReturn("MerchantName");

        tranLog.setTrantype("10");

        service.validateP2AMerchantDetails(req);

        assertEquals("MerchantName", trace.contextMap.get(ReqTraceFields.BENENAME));
        assertEquals("ACC123", trace.contextMap.get(ReqTraceFields.BENEACCOUNT));
    }

    // =========================================
    // CUSTOMER ACCOUNT INFO NULL + Trantype 33
    // =========================================
    @Test
    void test_customerAccountInfoNull_trantype33() {

        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenReturn(mockProperty("999"))
                .thenReturn(mockProperty("111"));

        when(customerAccountInfoService.findByMobileNumberAndMMID(any(), any(), eq("ACTIVE")))
                .thenReturn(null);

        tranLog.setTrantype("33");

        assertThrows(IMPSException.class,
                () -> service.validateP2AMerchantDetails(req));
    }

    // =========================================
    // CUSTOMER ACCOUNT INFO NULL + Trantype != 33
    // =========================================
    @Test
    void test_customerAccountInfoNull_trantypeOther() {

        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenReturn(mockProperty("999"))
                .thenReturn(mockProperty("111"));

        when(customerAccountInfoService.findByMobileNumberAndMMID(any(), any(), eq("ACTIVE")))
                .thenReturn(null);

        tranLog.setTrantype("33");

        assertThrows(IMPSException.class,
                () -> service.validateP2AMerchantDetails(req));
    }

    // =========================================
    // CUSTOMER NULL
    // =========================================
    @Test
    void test_customerNull() {

        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenReturn(mockProperty("999"))
                .thenReturn(mockProperty("111"));

        CustomerAccountInfo accInfo = mock(CustomerAccountInfo.class);
        when(customerAccountInfoService.findByMobileNumberAndMMID(any(), any(), eq("ACTIVE")))
                .thenReturn(accInfo);

        when(accInfo.getCustomerId()).thenReturn("C1");
        tranLog.setTrantype("10");

        when(customerService.findByCustomerId("C1", "ACTIVE")).thenReturn(null);

        assertThrows(IMPSException.class,
                () -> service.validateP2AMerchantDetails(req));
    }

    // =========================================
    // NOT MERCHANT (isMerchant != Y)
    // =========================================
    @Test
    void test_notMerchant() {

        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenReturn(mockProperty("999"))
                .thenReturn(mockProperty("111"));

        CustomerAccountInfo accInfo = mock(CustomerAccountInfo.class);
        when(customerAccountInfoService.findByMobileNumberAndMMID(any(), any(), eq("ACTIVE")))
                .thenReturn(accInfo);

        when(accInfo.getCustomerId()).thenReturn("C1");

        Customer customer = mock(Customer.class);
        when(customerService.findByCustomerId("C1", "ACTIVE")).thenReturn(customer);
        when(customer.getIsMerchant()).thenReturn("N");

        tranLog.setTrantype("10");

        assertThrows(IMPSException.class,
                () -> service.validateP2AMerchantDetails(req));
    }

    // =========================================
    // FORCE FINAL CATCH BLOCK
    // =========================================
    @Test
    void test_exceptionGoesToCatchBlock() {

        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenThrow(new RuntimeException("DB down"));

        assertThrows(IMPSException.class,
                () -> service.validateP2AMerchantDetails(req));
    }

    // =========================================
    // HELPER METHOD
    // =========================================
    private PropertyConfiguration mockProperty(String value) {
        PropertyConfiguration config = new PropertyConfiguration();
        config.setPropertyValue(value);
        return config;
    }
}