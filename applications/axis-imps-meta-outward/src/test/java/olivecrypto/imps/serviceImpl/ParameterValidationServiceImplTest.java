package olivecrypto.imps.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.lang.reflect.Field;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.web.context.request.async.DeferredResult;

import com.google.gson.Gson;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.serviceImpl.ParameterValidationServiceImpl;

@ExtendWith(MockitoExtension.class)
class ParameterValidationServiceImplTest {

    @Mock
    private Environment env;

    @Mock
    private Gson gson;
    
    @Mock
    private DeferredResult<P2AResponse> dr;

    @BeforeEach
    void setUp() throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
        MockitoAnnotations.openMocks(this);
    }

    private IMPSReqTrace mockTrace() {
        IMPSReqTrace trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        trace.contextMap.put("DEFERREDRESULT", dr);
        trace.contextMap.put("TXN_DATE", "20250726");
        trace.contextMap.put("RRN", "123456");
        trace.apiName = "TEST";
        trace.txnId = "TXN123";
        return trace;
    }

    @Test
    void testParameterValidationP2PNameEnq_success() {
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.reqTrace = mockTrace();

		ServiceProvider sp = new ServiceProvider();
		sp.setValidateAccNo("0");
		sp.setMspId("AXISMOB");
		sp.setCheckSumKey(req.checksum);
		sp.setValidateCheckSum(req.checksum);
		sp.setMcc("4814");
        req.reqTrace.contextMap.put("SERVICEPROVIDER", sp);
        req.remittermobilenumber = "9999999999";

        boolean result = validationService.parameterValidationP2PNameEnq(req);
        assertTrue(result);
        assertEquals("919999999999", req.remittermobilenumber);
    }

    @Test
    void testParameterValidationP2PNameEnq_failure_txnNotPermitted() {
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.reqTrace = mockTrace();

		ServiceProvider sp = new ServiceProvider();
		sp.setValidateAccNo("0");
		sp.setMspId("AXISMOB");
		sp.setCheckSumKey(req.checksum);
		sp.setValidateCheckSum(req.checksum);
		sp.setMcc("4814");
        req.reqTrace.contextMap.put("SERVICEPROVIDER", sp);
        req.remitteraccntnum = "actualAcc";
        req.remittermobilenumber = "9999999999";
        req.remittermmid = "mmid123";

        validationService.parameterValidationP2PNameEnq(req);
    }

    @Test
    void testParameterValidationP2ANameEnq_success() {
        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.reqTrace = mockTrace();

		ServiceProvider sp = new ServiceProvider();
		sp.setValidateAccNo("0");
		sp.setMspId("AXISMOB");
		sp.setCheckSumKey(req.checksum);
		sp.setValidateCheckSum(req.checksum);
		sp.setMcc("4814");
        req.reqTrace.contextMap.put("SERVICEPROVIDER", sp);
        req.remittermobilenumber = "9999999999";

        boolean result = validationService.parameterValidationP2ANameEnq(req);
        assertTrue(result);
        assertEquals("919999999999", req.remittermobilenumber);
    }

    @Test
    void testParameterValidationP2AEnq_mobileFormatting() {
        P2AEnquiryRequest req = new P2AEnquiryRequest();
        req.remittermobilenumber = "8888888888";

        validationService.parameterValidationP2AEnq(req);

        assertEquals("918888888888", req.remittermobilenumber);
    }

    @Test
    void testParameterValidationP2PEnq_mobileFormatting() {
        P2PEnquiryRequest req = new P2PEnquiryRequest();
        req.remittermobilenumber = "7777777777";

        validationService.parameterValidationP2PEnq(req);

        assertEquals("917777777777", req.remittermobilenumber);
    }
    @Spy
    private ParameterValidationServiceImpl validationService;

    @BeforeEach
    void setup() {
        validationService = Mockito.spy(new ParameterValidationServiceImpl());
    }

    @Test
    void test_parameterValidationP2PNameEnq_success_withAXISSUVIDHA() {
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.remitteraccntnum = "1234567890";
        req.remittermmid = "111222";
        req.remittermobilenumber = "9999999999";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();

        ServiceProvider sp = new ServiceProvider();
        sp.setMspId("AXISSUVIDHA");
        sp.setAccountNumber("1234567890");
        sp.setMmid("111222");
        sp.setMobileNo("9999999999");

        req.reqTrace.contextMap.put("SERVICEPROVIDER", sp);

        boolean result = validationService.parameterValidationP2PNameEnq(req);

        assertTrue(result);
        assertEquals("SUVIDHA", req.remittername);
        assertEquals("919999999999", req.remittermobilenumber); // Mobile should be prefixed
    }

    @Test
    void test_parameterValidationP2PNameEnq_failure_invalid_account() throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.remitteraccntnum = "WRONG";
        req.remittermmid = "111222";
        req.remittermobilenumber = "8888888888";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();

        ServiceProvider sp = new ServiceProvider();
        sp.setMspId("AXISSUVIDHA");
        sp.setAccountNumber("1234567890");
        sp.setMmid("111222");
        sp.setMobileNo("8888888888");
        
        req.reqTrace.contextMap.put("SERVICEPROVIDER", sp);
        Field envField = PublishResponseService.class.getDeclaredField("env");
        envField.setAccessible(true);
        envField.set(validationService, env);
        Field gsonf = PublishResponseService.class.getDeclaredField("gson");
        gsonf.setAccessible(true);
        gsonf.set(validationService, gson);

        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);

        boolean result = validationService.parameterValidationP2PNameEnq(req);
        assertFalse(result);
    }

    @Test
    void test_parameterValidationP2ANameEnq_success_withAXISUSSD() {
        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.remitteraccno = "ACC123";
        req.remittermmid = "MM123";
        req.remittermobilenumber = "9999999999";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();

        ServiceProvider sp = new ServiceProvider();
        sp.setMspId("AXISUSSD");
        sp.setAccountNumber("ACC123");
        sp.setMmid("MM123");
        sp.setMobileNo("9999999999");

        req.reqTrace.contextMap.put("SERVICEPROVIDER", sp);

        boolean result = validationService.parameterValidationP2ANameEnq(req);

        assertTrue(result);
        assertEquals("AXISREMIT", req.remittername);
        assertEquals("919999999999", req.remittermobilenumber);
    }

    @Test
    void test_parameterValidationP2ANameEnq_failure_dueToMismatch() throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.remitteraccno = "WRONG";
        req.remittermmid = "MM123";
        req.remittermobilenumber = "7777777777";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();

        ServiceProvider sp = new ServiceProvider();
        sp.setMspId("AXISSUVIDHA");
        sp.setAccountNumber("ACC123");
        sp.setMmid("MM123");
        sp.setMobileNo("7777777777");
        req.reqTrace.contextMap.put("SERVICEPROVIDER", sp);
        Field envField = PublishResponseService.class.getDeclaredField("env");
        envField.setAccessible(true);
        envField.set(validationService, env);
        Field gsonField = PublishResponseService.class.getDeclaredField("gson");
        gsonField.setAccessible(true);
        gsonField.set(validationService, gson);
        when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);

        req.reqTrace.contextMap.put("SERVICEPROVIDER", sp);

        boolean result = validationService.parameterValidationP2ANameEnq(req);
        assertFalse(result);
    }
}
