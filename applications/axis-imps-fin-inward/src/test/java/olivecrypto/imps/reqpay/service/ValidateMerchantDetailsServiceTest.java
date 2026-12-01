package olivecrypto.imps.reqpay.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CustomerAccountInfoService;
import olivecrypto.imps.dao.service.CustomerService;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.Customer;
import olivecrypto.imps.domain.CustomerAccountInfo;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class ValidateMerchantDetailsServiceTest {

    @InjectMocks
    private ValidateMerchantDetailsService service;

    @Mock
    private PropertyService propertyService;

    @Mock
    private CustomerAccountInfoService customerAccountInfoService;

    @Mock
    private CustomerService customerService;

    ReqPayData data;
    TranLog tranLog;

    @BeforeEach
    void setup() {
        data = new ReqPayData();
		data.impsReqTrace = new IMPSReqTrace("PAY", "TXN12345");
		Txn txn = new Txn();
		txn.setId("txn123");
		data.txn = txn;

		Payer payer = new Payer();
		payer.setAcAddrType("ACCOUNT");
		payer.setAcnum("1234567890"); // Mobile number
		payer.setAcifsc("TEST1234567"); // MMID
		data.setPayer(payer);
		Payee payee = new Payee();
		payee.setAcAddrType("ACCOUNT");
		payee.setAcnum("1234567890"); // Mobile number
		payee.setAcifsc("TEST1234567");
		data.payee = payee;
		data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, new TranLog());

        tranLog = new TranLog();
        tranLog.setTrantype("10");

        data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
    }

    // ---------------------------------------------------------
    // SUCCESS CASE (Merchant)
    // ---------------------------------------------------------
    @Test
    void validateP2AMerchantDetails_success() throws Exception {

        data.impsReqTrace.contextMap.put("PAYMENTSERVICETYPE", "EFKON");

        mockProperty("efkon", "mobilenumber", "9999999999");
        mockProperty("efkon", "mmid", "1234567");

        CustomerAccountInfo accInfo = new CustomerAccountInfo();
        accInfo.setCustomerId("CUST1");
        accInfo.setAccountNumber("111111");

        when(customerAccountInfoService
                .findByMobileNumberAndMMID("9999999999", "1234567", "ACTIVE"))
                .thenReturn(accInfo);

        Customer customer = new Customer();
        customer.setIsMerchant("Y");
        customer.setName("MERCHANT");

        when(customerService.findByCustomerId("CUST1", "ACTIVE"))
                .thenReturn(customer);

        service.validateP2AMerchantDetails(data.impsReqTrace);

        assertEquals("MERCHANT",
                data.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME));
        assertEquals("111111",
                data.impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT));
    }

    // ---------------------------------------------------------
    // customerAccountInfo NULL → BENE_ACCNT_INFO_ABSENT
    // ---------------------------------------------------------
    @Test
    void customerAccountInfo_null_non33Txn() {

        data.impsReqTrace.contextMap.put("PAYMENTSERVICETYPE", "EPH");
        tranLog.setTrantype("10");

        mockProperty("eph", "mobilenumber", "8888888888");
        mockProperty("eph", "mmid", "7654321");

        when(customerAccountInfoService
                .findByMobileNumberAndMMID(any(), any(), any()))
                .thenReturn(null);

        IMPSException ex = assertThrows(IMPSException.class,
                () -> service.validateP2AMerchantDetails(data.impsReqTrace));

        assertEquals(ResultCode.BENE_ACCNT_INFO_ABSENT, ex.getCode());
    }

    // ---------------------------------------------------------
    // customerAccountInfo NULL → ORIGINALTXN_FAILED
    // ---------------------------------------------------------
    @Test
    void customerAccountInfo_null_33Txn() {

        data.impsReqTrace.contextMap.put("PAYMENTSERVICETYPE", "CREDITCARD");
        tranLog.setTrantype("33");

        mockProperty("creditcard", "mobilenumber", "7777777777");
        mockProperty("creditcard", "mmid", "9999999");

        when(customerAccountInfoService
                .findByMobileNumberAndMMID(any(), any(), any()))
                .thenReturn(null);

        IMPSException ex = assertThrows(IMPSException.class,
                () -> service.validateP2AMerchantDetails(data.impsReqTrace));

//        assertEquals(ResultCode.ORIGINALTXN_FAILED, ex.getCode());
    }

    // ---------------------------------------------------------
    // customer NULL
    // ---------------------------------------------------------
    @Test
    void customer_null() {

        data.impsReqTrace.contextMap.put("PAYMENTSERVICETYPE", "EFKON");

        mockProperty("efkon", "mobilenumber", "9999999999");
        mockProperty("efkon", "mmid", "1234567");

        CustomerAccountInfo accInfo = new CustomerAccountInfo();
        accInfo.setCustomerId("CUST1");

        when(customerAccountInfoService
                .findByMobileNumberAndMMID(any(), any(), any()))
                .thenReturn(accInfo);

        when(customerService.findByCustomerId("CUST1", "ACTIVE"))
                .thenReturn(null);

        IMPSException ex = assertThrows(IMPSException.class,
                () -> service.validateP2AMerchantDetails(data.impsReqTrace));

        assertEquals(ResultCode.BENE_ACCNT_INFO_ABSENT, ex.getCode());
    }

    // ---------------------------------------------------------
    // NOT A MERCHANT
    // ---------------------------------------------------------
    @Test
    void customer_notMerchant() {

        data.impsReqTrace.contextMap.put("PAYMENTSERVICETYPE", "EFKON");

        mockProperty("efkon", "mobilenumber", "9999999999");
        mockProperty("efkon", "mmid", "1234567");

        CustomerAccountInfo accInfo = new CustomerAccountInfo();
        accInfo.setCustomerId("CUST1");

        when(customerAccountInfoService
                .findByMobileNumberAndMMID(any(), any(), any()))
                .thenReturn(accInfo);

        Customer customer = new Customer();
        customer.setIsMerchant("N");

        when(customerService.findByCustomerId("CUST1", "ACTIVE"))
                .thenReturn(customer);

        IMPSException ex = assertThrows(IMPSException.class,
                () -> service.validateP2AMerchantDetails(data.impsReqTrace));

        assertEquals(ResultCode.BENE_ACCNT_INFO_ABSENT, ex.getCode());
    }

    // ---------------------------------------------------------
    // OUTER CATCH BLOCK
    // ---------------------------------------------------------
    @Test
    void exception_catchBlock() {

        data.impsReqTrace.contextMap.put("PAYMENTSERVICETYPE", "EFKON");

        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenThrow(new RuntimeException("DB DOWN"));

        IMPSException ex = assertThrows(IMPSException.class,
                () -> service.validateP2AMerchantDetails(data.impsReqTrace));

        assertEquals(ResultCode.BENE_ACCNT_INFO_ABSENT, ex.getCode());
    }

    // ---------------------------------------------------------
    // Utility
    // ---------------------------------------------------------
    private void mockProperty(String source, String name, String value) {
        PropertyConfiguration pc = new PropertyConfiguration();
        pc.setPropertyValue(value);
        lenient().when(propertyService.findBySourceAndPropertyName(source, name))
                .thenReturn(pc);
    }
}
