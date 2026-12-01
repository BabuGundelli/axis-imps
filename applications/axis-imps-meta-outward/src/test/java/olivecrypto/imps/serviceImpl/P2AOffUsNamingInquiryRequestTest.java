package olivecrypto.imps.serviceImpl;

import static org.mockito.Mockito.when;

import java.lang.reflect.Field;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;
import org.springframework.core.env.Environment;
import org.springframework.web.context.request.async.DeferredResult;

import com.google.gson.Gson;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.meta.resp.service.OutwardRequestService;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.serviceImpl.P2AOffUsNamingInquiryRequest;

public class P2AOffUsNamingInquiryRequestTest {

    @Spy
    private PropertyService propConfigService;

    @Mock
    private OutwardRequestService outwardRequestService;

    @Mock
    private Environment env;

    @Mock
    private ImpsProperties impsProperties;

    @Spy
    private PublishResponseService publishResponseService;

    @InjectMocks
    private P2AOffUsNamingInquiryRequest service;

    private P2ANamingInquiryRequest request;

    @BeforeEach
    public void setUp() throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
        MockitoAnnotations.openMocks(this);
        request = new P2ANamingInquiryRequest();
        request.mspid = "AXIS";
        request.requesttype = "N";
        request.requestid = "test10";
        request.tranchannel = "MobileApp";
        request.remittername = "JohnDoe";
        request.remitteraccno = "1234567890";
        request.remittermmid = "MMID123";
        request.remittermobilenumber = "919876543210";
        request.benename = "BeneName";
        request.beneaccno = "0987654321";
        request.beneifsc = "UBIN020366";
        request.remitterifsc = "UTIB0000001";
        request.remarks = "TestTransfer";
        request.txnid = "txn001";
        request.amount = "1000";
        request.checksum = "xyz123";
        request.rptcode = "rpt001";

        IMPSReqTrace trace = new IMPSReqTrace();
        trace.apiName = "P2AAPI";
        trace.txnId = "txn001";
        trace.contextMap = new HashMap<>();
        trace.contextMap.put("RRN", "rrn123");
        trace.contextMap.put("STAN", "stan123");
        trace.contextMap.put("SERVICEPROVIDER", new ServiceProvider("MCC001"));
        trace.contextMap.put("DEFERREDRESULT", new DeferredResult<P2AResponse>());
        trace.contextMap.put("TXN_DATE", "20250726");
        request.reqTrace = trace;

        when(impsProperties.orgId()).thenReturn("ORG123");
        when(impsProperties.note()).thenReturn("TestNote");
        when(impsProperties.remitterIfsc()).thenReturn("UTIB0000001");
        
//        when(env.getProperty(eq("p2a.response.default.status"), eq(String.class), anyString())).thenReturn("SUCCESS");
//        when(env.getProperty(eq("json.enable"), eq(Boolean.class), eq(false))).thenReturn(false);
            Field envField = PublishResponseService.class.getDeclaredField("env");
            envField.setAccessible(true);
            envField.set(service, env);

            when(env.getProperty("p2a.response.default.status", String.class, "FAILURE")).thenReturn("SUCCESS");
            when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
            Field gsonField = PublishResponseService.class.getDeclaredField("gson");
            gsonField.setAccessible(true);
            gsonField.set(service, new Gson());
//            PropertyService mockValue = mock(PropertyService.class);
//            PropertyConfiguration configuration=new PropertyConfiguration();
//            configuration.setPropertyValue("AXIS");
//            when(mockValue.findBySourceAndPropertyName("imps", "bankname")).thenReturn(configuration);
//            PropertyConfiguration configuration1=new PropertyConfiguration();
//            configuration1.setPropertyValue("Bank");
//            PropertyService acquirerMock = mock(PropertyService.class);
//            when(acquirerMock.findBySourceAndPropertyName("imps", "acquirerid")).thenReturn(configuration1);

    }

    @Test
    public void testProcessOffUsNamingInquiryRequest_success() {
//    	PropertyConfiguration configuration=new PropertyConfiguration();
//        configuration.setPropertyValue("AXIS");
//        when(propConfigService.find("imps", "bankname")).thenReturn(configuration);
//        PropertyConfiguration configuration1=new PropertyConfiguration();
//        configuration.setPropertyValue("Bank");
//        when(propConfigService.find("imps", "acquirerid")).thenReturn(configuration1);
        service.processOffUsNamingInquiryRequest(request);
    }

    @Test
    public void testProcessOffUsNamingInquiryRequest_exception() {
        when(propConfigService.find("imps", "bankname")).thenThrow(new RuntimeException("DB error"));
        service.processOffUsNamingInquiryRequest(request);
    }
}

class ServiceProvider extends olivecrypto.imps.domain.ServiceProvider {
    public ServiceProvider(String mcc) {
        this.setMcc(mcc);
    }
}
