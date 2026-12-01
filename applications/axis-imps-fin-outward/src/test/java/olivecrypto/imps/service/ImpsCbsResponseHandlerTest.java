package olivecrypto.imps.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.HashMap;

import org.jpos.iso.ISOMsg;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class ImpsCbsResponseHandlerTest {

    @InjectMocks
    private ImpsCbsResponseHandler handler;

    @Mock private PropertyService propertyService;
    @Mock private AxisHandler axisHandler;
    @Mock private CreditAndReversalService creditAndReversalService;
    @Mock private CbsResponseCodeMapService cbsResponseCodeMapService;
    @Mock private AxisResponseService axisResponseService;
    @Mock private SendResponseService responseService;
    @Mock private PaymentPostingService paymentPostingService;
    @Mock private UpdateImpsTranLog updateImpsTranLog;
    @Mock private SMSSenderService senderService;
    @Mock private CbsResponseRoutingService cbsResponseRoutingService;

    private IMPSReqTrace trace;
    private P2AOutwardRequest p2aReq;
    private P2POutwardRequest p2pReq;
    private ISOMsg iso;

    @BeforeEach
    void setup() throws Exception {

        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        trace.txnId = "TXN1";
        trace.apiName = "API";

        p2aReq = new P2AOutwardRequest();
        p2aReq.reqTrace = trace;
        p2aReq.amount = "1000";
        p2aReq.remitterAccntNum = "111";
        p2aReq.beneAccntNum = "222";

        p2pReq = new P2POutwardRequest();
        p2pReq.reqTrace = trace;

        iso = new ISOMsg();
        iso.set(39, "00");
        PropertyConfiguration p = new PropertyConfiguration();
        p.setPropertyValue("1000");
        lenient().when(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout")).thenReturn(p);
    }

    // =========================================================
    //  init() method
    // =========================================================

    // =========================================================

    @Test
    void test_processCbsResponse_null() {
        handler.processCbsResponse(null, p2aReq, iso);
        verifyNoInteractions(paymentPostingService);
    }

    // =========================================================
    //  processCbsResponse - SUCCESS
    // =========================================================

    @Test
    void test_processCbsResponse_success() {

        trace.contextMap.put(ReqTraceFields.RC, "00");

        handler.processCbsResponse(iso, p2aReq, iso);

        verify(paymentPostingService).processPaymentPostings(p2aReq);
        verify(responseService).logOutGoingResponse(trace);
        verify(senderService).sendSms(trace);
    }

    // =========================================================
    // 4️⃣ processNewFinicalCbsCreditResponse - NULL
    // =========================================================


    // =========================================================
    // processCbsDebitResponse - RC failure
    // =========================================================

    @Test
    void test_processCbsDebitResponse_failure() {

        trace.contextMap.put(ReqTraceFields.RC, "05");

        handler.processCbsDebitResponse(iso, p2aReq, iso, "CBSGOOGLE");

        verifyNoInteractions(creditAndReversalService);
    }

    // =========================================================
    //  processCbsDebitResponse - CBSGOOGLE
    // =========================================================

    @Test
    void test_processCbsDebitResponse_google() throws Exception {

        trace.contextMap.put(ReqTraceFields.RC, "00");

        when(propertyService.findBySourceAndPropertyName(anyString(), anyString()))
                .thenReturn(mockProperty("VALUE"));

        when(axisHandler.getP2AOnusReq(any(), any(), any(), any(), any(), any()))
                .thenReturn(new ISOMsg());

        handler.processCbsDebitResponse(iso, p2aReq, iso, "CBSGOOGLE");

    }

    // =========================================================
    //  processCbsDebitResponse - CBSFINACALE
    // =========================================================

    @Test
    void test_processCbsDebitResponse_finacle() throws Exception {

        trace.contextMap.put(ReqTraceFields.RC, "00");

        when(propertyService.findBySourceAndPropertyName(anyString(), anyString()))
                .thenReturn(mockProperty("VALUE"));

        when(axisHandler.getP2AOnusReq(any(), any(), any(), any(), any(), any()))
                .thenReturn(new ISOMsg());

        handler.processCbsDebitResponse(iso, p2aReq, iso, "CBSFINACALE");

    }

    // =========================================================
    //  processP2AOffUsCbsResponse - 000 conversion
    // =========================================================

    @Test
    void test_processP2AOffUsCbsResponse_000() throws Exception {

        ISOMsg res = new ISOMsg();
        res.set(39, "000");

        handler.processP2AOffUsCbsResponse(res, p2aReq, iso);

        assertEquals("00", trace.contextMap.get(ReqTraceFields.RC));
        verify(cbsResponseRoutingService).checkResponseCode(trace, p2aReq);
    }

    // =========================================================
    //  processP2PCbsResponse - NULL
    // =========================================================

    @Test
    void test_processP2PCbsResponse_null() {
        handler.processP2PCbsResponse(null, p2pReq, iso);
    }

    // =========================================================
    //  processP2POffUsCbsResponse - SUCCESS
    // =========================================================

    @Test
    void test_processP2POffUsCbsResponse_success() throws Exception {

        ISOMsg res = new ISOMsg();
        res.set(39, "000");

        handler.processP2POffUsCbsResponse(res, p2pReq, iso);

        verify(cbsResponseRoutingService).checkP2PResponseCode(p2pReq);
    }

    // =========================================================
    //  Exception branch coverage
    // =========================================================

    @Test
    void test_processCbsResponse_exception() {

        doThrow(new RuntimeException())
                .when(paymentPostingService).processPaymentPostings(p2aReq);

        handler.processCbsResponse(iso, p2aReq, iso);
    }
    
    
    
    
    @Test
    void test_processP2AOffUsCbsResponse_exception() {

        ISOMsg iso = mock(ISOMsg.class);
        when(iso.getString(39)).thenReturn("00");

        doThrow(new RuntimeException("error"))
                .when(axisResponseService)
                .processAxisResponse(any(), any(), any(), any());

        handler.processP2AOffUsCbsResponse(iso, p2aReq, iso);

        verify(axisResponseService).processAxisResponse(any(), any(), any(), any());
    }
    
    @Test
    void test_processP2AOffUsCbsResponse_null() {

        handler.processP2AOffUsCbsResponse(null, p2aReq, iso);

        verifyNoInteractions(axisResponseService);
    }
    
    @Test
    void test_processP2AOffUsCbsResponse_rc000() {

        ISOMsg iso = mock(ISOMsg.class);
        when(iso.getString(39)).thenReturn("000");

        handler.processP2AOffUsCbsResponse(iso, p2aReq, iso);

        assertEquals("00",
                p2aReq.reqTrace.contextMap.get(ReqTraceFields.RC));

        verify(axisResponseService)
                .processAxisResponse(eq("000"), any(), eq("p2aoutward"), eq(iso));
    }
    
    @Test
    void test_processP2AOffUsCbsResponse_success() {

        ISOMsg iso = mock(ISOMsg.class);
        when(iso.getString(39)).thenReturn("05");

        handler.processP2AOffUsCbsResponse(iso, p2aReq, iso);

        verify(axisResponseService)
                .processAxisResponse(eq("05"), any(), eq("p2aoutward"), eq(iso));

        verify(cbsResponseRoutingService)
                .checkResponseCode(p2aReq.reqTrace, p2aReq);
    }
    @Test
    void test_processP2POnUs_success() {

        ISOMsg iso = mock(ISOMsg.class);
        when(iso.getString(39)).thenReturn("00");

        p2pReq.reqTrace.contextMap.put(ReqTraceFields.RC, "00");

        handler.processP2PCbsResponse(iso, p2pReq, iso);

        verify(axisResponseService)
                .processAxisResponse(eq("00"), any(), eq("p2ponus"), eq(iso));

        verify(responseService).logOutGoingResponse(p2pReq.reqTrace);
        verify(senderService).sendSms(p2pReq.reqTrace);
    }
    @Test
    void test_processP2POnUs_exception() {

        ISOMsg iso = mock(ISOMsg.class);
        when(iso.getString(39)).thenReturn("00");

        doThrow(new RuntimeException("error"))
                .when(responseService)
                .logOutGoingResponse(any());

        handler.processP2PCbsResponse(iso, p2pReq, iso);

        verify(responseService).logOutGoingResponse(any());
    }
    
    @Test
    void test_processP2POffUsCbsResponse_null() {

        handler.processP2POffUsCbsResponse(null, p2pReq, iso);

        verifyNoInteractions(axisResponseService);
    }
    
    @Test
    void test_processP2POffUsCbsResponse_exception() {

        ISOMsg iso = mock(ISOMsg.class);
        when(iso.getString(39)).thenReturn("00");

        doThrow(new RuntimeException("error"))
                .when(axisResponseService)
                .processAxisResponse(any(), any(), any(), any());

        handler.processP2POffUsCbsResponse(iso, p2pReq, iso);

        verify(axisResponseService).processAxisResponse(any(), any(), any(), any());
    }
    private PropertyConfiguration mockProperty(String value) {
        PropertyConfiguration config = new PropertyConfiguration();
        config.setPropertyValue(value);
        return config;
    }
}