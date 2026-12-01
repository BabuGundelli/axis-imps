package olivecrypto.imps.serviceImpl;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import java.lang.reflect.Field;
import java.util.HashMap;

import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.web.context.request.async.DeferredResult;

import com.google.gson.Gson;

import olivecrypto.imps.aum.AumService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.meta.resp.service.ProcessOnusP2PCbsResponse;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.serviceImpl.P2POnUsNamingInquiryRequest;
import olivecrypto.imps.serviceImpl.PrepareISOReq;
import olivecrypto.imps.util.OutwardUtil;

@ExtendWith(MockitoExtension.class)
public class P2POnUsNamingInquiryRequestTest {

    @InjectMocks
    private P2POnUsNamingInquiryRequest service;

    @Mock
    private PropertyService propertyService;

    @Mock
    private PrepareISOReq prepareISOReq;
    @Mock
    OutwardUtil outwardUtil; 

    @Mock
    AumService aumService;
    @Mock
    private ResultCodeService resultCodeService;

    @Mock
    private ProcessOnusP2PCbsResponse onUsCbsResponse;

    @Mock
    private Environment env;

    @Mock
    private Gson gson;

    @Mock
    private MUX mux;

    @BeforeEach
    void setup() throws Exception {
        Field envField = PublishResponseService.class.getDeclaredField("env");
        envField.setAccessible(true);
        envField.set(service, env);

        Field gsonField = PublishResponseService.class.getDeclaredField("gson");
        gsonField.setAccessible(true);
        gsonField.set(service, gson);
        

    }

    @Test
    void testProcessOnUsNamingInquiryReq_success() throws Exception {
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.txnid = "TXN123";
        req.benemmid = "1234567890";
        req.benemobilenumber="1234567890";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("RRN", "999999999999");
        req.reqTrace.contextMap.put("NBIN", "ABC123");
        ServiceProvider sp = new ServiceProvider();
		sp.setValidateAccNo("0");
		sp.setMspId("AXISMOB");
		sp.setCheckSumKey(req.checksum);
		sp.setValidateCheckSum(req.checksum);
		sp.setMcc("4814");
		req.reqTrace.contextMap.put("SERVICEPROVIDER", sp);
        req.reqTrace.contextMap.put("DEFERREDRESULT", new DeferredResult<P2PResponse>());
        
        when(propertyService.findBySourceAndPropertyName("this.channelid", "AUM")).thenReturn(mockProp("AXB"));
		when(propertyService.findBySourceAndPropertyName("this.action", "AUM")).thenReturn(mockProp("Inquiry"));
		when(propertyService.findBySourceAndPropertyName("this.url", "AUM")).thenReturn(mockProp("www.aumservice.com"));
//		when(propertyService.findBySourceAndPropertyName("imps", "axisbin")).thenReturn(mockProp("UTIB"));
		when(propertyService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux")).thenReturn(mockProp("cbs-host-mux"));
		when(propertyService.findBySourceAndPropertyName("imps", "p2p.cbs.timeout")).thenReturn(mockProp("10000"));

    	when(aumService.getByMobileNoNbinMas(anyString(), anyString(), anyString(), anyString(), anyString())).thenReturn("1234567890");
//		when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
        MUX mockMux = Mockito.mock(MUX.class);
	    doNothing().when(onUsCbsResponse).processOnusCbsP2PNameInquiryResponse(eq(req), anyString());

	    try (MockedStatic<QMUX> qmuxMock = Mockito.mockStatic(QMUX.class)) {
	        qmuxMock.when(() -> QMUX.getMUX("cbs-host-mux")).thenReturn(mockMux);

	        doAnswer(invocation -> {
	            ISOResponseListener listener = invocation.getArgument(2);
	            ISOMsg isoMsg=new ISOMsg();
	            isoMsg.set(39, "00");
	            isoMsg.set(125, "MockedField125Value");

	            listener.responseReceived(isoMsg, null);
	            return null;
	        }).when(mockMux).request(any(), anyLong(), any(), any());
	        service.processP2POnUsNamingInquiryReq(req);
	    }
    }

    @Test
    void testProcessOnUsNamingInquiryReq_exception() throws Exception {
        P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.txnid = "TXN123";
        req.benemmid = "1234567890";
        req.benemobilenumber="1234567890";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("RRN", "999999999999");
        req.reqTrace.contextMap.put("NBIN", "ABC123");
        req.reqTrace.contextMap.put("DEFERREDRESULT", new DeferredResult<P2AResponse>());
       ServiceProvider sp = new ServiceProvider();
		sp.setValidateAccNo("0");
		sp.setMspId("AXISMOB");
		sp.setCheckSumKey(req.checksum);
		sp.setValidateCheckSum(req.checksum);
		sp.setMcc("4814");
		req.reqTrace.contextMap.put("SERVICEPROVIDER", sp);
        when(propertyService.findBySourceAndPropertyName("this.channelid", "AUM")).thenReturn(mockProp("AXB"));
		when(propertyService.findBySourceAndPropertyName("this.action", "AUM")).thenReturn(mockProp("Inquiry"));
		when(propertyService.findBySourceAndPropertyName("this.url", "AUM")).thenReturn(mockProp("www.aumservice.com"));
//		when(propertyService.findBySourceAndPropertyName("imps", "axisbin")).thenReturn(mockProp("UTIB"));
		when(propertyService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux")).thenReturn(mockProp("cbs-host-mux"));
		when(propertyService.findBySourceAndPropertyName("imps", "p2p.cbs.timeout")).thenReturn(mockProp("10000"));

    	when(aumService.getByMobileNoNbinMas(anyString(), anyString(), anyString(), anyString(), anyString())).thenReturn("1234567890");
		when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
        MUX mockMux = Mockito.mock(MUX.class);
//	    doNothing().when(onUsCbsResponse).processOnusP2ACbsNameInquiryResponse(anyString(), eq(req));

	    try (MockedStatic<QMUX> qmuxMock = Mockito.mockStatic(QMUX.class)) {
	        qmuxMock.when(() -> QMUX.getMUX("cbs-host-mux")).thenReturn(mockMux);

	        Mockito.doAnswer(invocation -> {
	            ISOResponseListener listener = invocation.getArgument(2);
	            listener.expired(null); 
	            return null;
	        }).when(mockMux).request(any(), anyLong(), any(), any());
	        service.processP2POnUsNamingInquiryReq(req);
	    }
    }
    
    @Test
    void test_ISOException_catchBlock() throws Exception {
    	P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.txnid = "TXN123";
        req.benemobilenumber = "1234567890";
        req.benemmid="1234567890";

        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("RRN", "999999999999");
        req.reqTrace.contextMap.put("NBIN", "ABC123");
        req.reqTrace.contextMap.put("DEFERREDRESULT", new DeferredResult<P2PResponse>());
      ServiceProvider sp = new ServiceProvider();
		sp.setValidateAccNo("0");
		sp.setMspId("AXISMOB");
		sp.setCheckSumKey(req.checksum);
		sp.setValidateCheckSum(req.checksum);
		sp.setMcc("4814");
		req.reqTrace.contextMap.put("SERVICEPROVIDER", sp); 
        when(propertyService.findBySourceAndPropertyName("this.channelid", "AUM")).thenReturn(mockProp("AXB"));
		when(propertyService.findBySourceAndPropertyName("this.action", "AUM")).thenReturn(mockProp("Inquiry"));
		when(propertyService.findBySourceAndPropertyName("this.url", "AUM")).thenReturn(mockProp("www.aumservice.com"));
//		when(propertyService.findBySourceAndPropertyName("imps", "axisbin")).thenReturn(mockProp("UTIB"));
		when(propertyService.findBySourceAndPropertyName("imps", "p2p.cbs.pool.mux")).thenReturn(mockProp("cbs-host-mux"));
		when(propertyService.findBySourceAndPropertyName("imps", "p2p.cbs.timeout")).thenReturn(mockProp("10000"));

    	when(aumService.getByMobileNoNbinMas(anyString(), anyString(), anyString(), anyString(), anyString())).thenReturn("1234567890");
//		when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
        service.processP2POnUsNamingInquiryReq(req);

    }
    
    @Test
    void test_ISOException_aumFail() throws Exception {
    	P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
        req.txnid = "TXN123";
        req.benemobilenumber = "1234567890";
        req.benemmid="1234567890";

        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("RRN", "999999999999");
        req.reqTrace.contextMap.put("NBIN", "ABC123");
        req.reqTrace.contextMap.put("DEFERREDRESULT", new DeferredResult<P2PResponse>());
      ServiceProvider sp = new ServiceProvider();
		sp.setValidateAccNo("0");
		sp.setMspId("AXISMOB");
		sp.setCheckSumKey(req.checksum);
		sp.setValidateCheckSum(req.checksum);
		sp.setMcc("4814");
		req.reqTrace.contextMap.put("SERVICEPROVIDER", sp); 
        when(propertyService.findBySourceAndPropertyName("this.channelid", "AUM")).thenReturn(mockProp("AXB"));
		when(propertyService.findBySourceAndPropertyName("this.action", "AUM")).thenReturn(mockProp("Inquiry"));
		when(propertyService.findBySourceAndPropertyName("this.url", "AUM")).thenReturn(mockProp("www.aumservice.com"));

    	when(aumService.getByMobileNoNbinMas(anyString(), anyString(), anyString(), anyString(), anyString())).thenReturn(null);
		when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
        service.processP2POnUsNamingInquiryReq(req);

    }
    private PropertyConfiguration mockProp(String val) {
		PropertyConfiguration prop = new PropertyConfiguration();
		prop.setPropertyValue(val);
		return prop;
	}

}
