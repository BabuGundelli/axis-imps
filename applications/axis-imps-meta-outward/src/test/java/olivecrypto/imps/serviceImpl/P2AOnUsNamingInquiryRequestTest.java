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

import org.jpos.iso.ISOException;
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

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.meta.resp.service.ProcessOnUsP2ACbsResponse;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.serviceImpl.P2AOnUsNamingInquiryRequest;
import olivecrypto.imps.serviceImpl.PrepareISOReq;
import olivecrypto.imps.util.OutwardUtil;

@ExtendWith(MockitoExtension.class)
public class P2AOnUsNamingInquiryRequestTest {

    @InjectMocks
    private P2AOnUsNamingInquiryRequest service;

    @Mock
    private PropertyService propertyService;

    @Mock
    private PrepareISOReq prepareISOReq;
    @Mock
    OutwardUtil outwardUtil; 

    @Mock
    private ResultCodeService resultCodeService;

    @Mock
    private ProcessOnUsP2ACbsResponse onUsCbsResponse;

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
        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.txnid = "TXN123";
        req.beneaccno = "1234567890";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("RRN", "999999999999");
        req.reqTrace.contextMap.put("NBIN", "ABC123");
        req.reqTrace.contextMap.put("DEFERREDRESULT", new DeferredResult<P2AResponse>());
//        ISOMsg isoMsg = mock(ISOMsg.class);
//        when(prepareISOReq.getNameEnq(anyString(), anyString())).thenReturn(isoMsg);

        PropertyConfiguration configuration=new PropertyConfiguration();
        configuration.setSource("imps");
        configuration.setPropertyName("p2a.cbs.pool.mux");
        configuration.setPropertyValue("cbs-host-mux");
        when(propertyService.findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux"))
            .thenReturn(configuration);
        PropertyConfiguration c1=new PropertyConfiguration();
        c1.setSource("imps");
        c1.setPropertyName("p2a.cbs.timeout");
        c1.setPropertyValue("30000");
        when(propertyService.findBySourceAndPropertyName("imps", "p2a.cbs.timeout"))
            .thenReturn(c1);
//		when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
        MUX mockMux = Mockito.mock(MUX.class);
	    doNothing().when(onUsCbsResponse).processOnusP2ACbsNameInquiryResponse(anyString(), eq(req));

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
	        service.processOnUsNamingInquiryReq(req);
	    }
    }

    @Test
    void testProcessOnUsNamingInquiryReq_exception() throws Exception {
        P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.txnid = "TXN123";
        req.beneaccno = "1234567890";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("RRN", "999999999999");
        req.reqTrace.contextMap.put("NBIN", "ABC123");
        req.reqTrace.contextMap.put("DEFERREDRESULT", new DeferredResult<P2AResponse>());
//        ISOMsg isoMsg = mock(ISOMsg.class);
//        when(prepareISOReq.getNameEnq(anyString(), anyString())).thenReturn(isoMsg);

        PropertyConfiguration configuration=new PropertyConfiguration();
        configuration.setSource("imps");
        configuration.setPropertyName("p2a.cbs.pool.mux");
        configuration.setPropertyValue("cbs-host-mux");
        when(propertyService.findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux"))
            .thenReturn(configuration);
        PropertyConfiguration c1=new PropertyConfiguration();
        c1.setSource("imps");
        c1.setPropertyName("p2a.cbs.timeout");
        c1.setPropertyValue("30000");
        when(propertyService.findBySourceAndPropertyName("imps", "p2a.cbs.timeout"))
            .thenReturn(c1);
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
	        service.processOnUsNamingInquiryReq(req);
	    }
    }
    
    @Test
    void test_ISOException_catchBlock() throws Exception {
    	P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
        req.txnid = "TXN123";
        req.beneaccno = "1234567890";
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put("RRN", "999999999999");
        req.reqTrace.contextMap.put("NBIN", "ABC123");
        req.reqTrace.contextMap.put("DEFERREDRESULT", new DeferredResult<P2AResponse>());
        when(prepareISOReq.getNameEnq(anyString(), anyString()))
                .thenThrow(new ISOException("Simulated ISOException"));
		when(env.getProperty("json.enable", Boolean.class, false)).thenReturn(true);
        service.processOnUsNamingInquiryReq(req);

    }


}
