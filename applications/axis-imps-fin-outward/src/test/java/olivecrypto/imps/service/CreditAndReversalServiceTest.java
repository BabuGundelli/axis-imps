package olivecrypto.imps.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.*;

import java.util.HashMap;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@ExtendWith(MockitoExtension.class)
class CreditAndReversalServiceTest {

    @Mock PropertyService propertyService;
    @Mock AxisHandler axisHandler;
    @Mock CbsResponseCodeMapService cbsResponseCodeMapService;
    @Mock AxisResponseService axisResponseService;
    @Mock SendResponseService responseService;
    @Mock PaymentPostingService paymentPostingService;
    @Mock UpdateImpsTranLog updateImpsTranLog;
    @Mock SMSSenderService senderService;
    @Mock MUX mux;
    ISOMsg iso = mock(ISOMsg.class);

    CreditAndReversalService service;

    @BeforeEach
    void setup() {
        service = Mockito.spy(new CreditAndReversalService(
                propertyService,
                axisHandler,
                cbsResponseCodeMapService,
                axisResponseService,
                responseService,
                paymentPostingService,
                updateImpsTranLog,
                senderService
        ));
        CBSResponseCode c= new CBSResponseCode();
        c.setImpsrc("00");
        lenient().when(cbsResponseCodeMapService.findByCbsRc(anyString())).thenReturn(c);
    }

    private ISOMsg iso() throws ISOException {
        ISOMsg msg = new ISOMsg();
        msg.setMTI("1420");
        msg.set(39, "00");
        return msg;
    }

    private P2AOutwardRequest p2aReq() {
        P2AOutwardRequest req = new P2AOutwardRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, new TranLog());
        return req;
    }

    // ===============================
    // CREDIT SUCCESS + RESPONSE
    // ===============================
    @Test
    void processCreditReq_success() throws Exception {

        ISOMsg iso = iso();
        P2AOutwardRequest req = p2aReq();

        req.reqTrace.contextMap.put(ReqTraceFields.SERVICECHARGE, "100D");
        req.reqTrace.contextMap.put(ReqTraceFields.TXNAMOUNT, "500");
        lenient().when(propertyService.findBySourceAndPropertyName("axis.cbs", "cbspoolmux")).thenReturn(mockProperty("MUX1"));
        
        PropertyConfiguration prop = mock(PropertyConfiguration.class);
        when(prop.getPropertyValue()).thenReturn("MUX1");
        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenReturn(prop);

        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

            ArgumentCaptor<ISOResponseListener> captor =
                    ArgumentCaptor.forClass(ISOResponseListener.class);

            service.processCreditReqToCBS(iso, req, "MUX1", 5000L);

            verify(mux).request(eq(iso), eq(5000L), captor.capture(), eq(iso));

            ISOResponseListener listener = captor.getValue();

            listener.responseReceived(iso, null);

            verify(service).processCbsCreditResponse(iso, iso, req);
        }
    }

    // ===============================
    // CREDIT EXPIRED
    // ===============================
    @Test
    void processCreditReq_expired() throws Exception {

        ISOMsg iso = iso();
        P2AOutwardRequest req = p2aReq();

        PropertyConfiguration prop = mock(PropertyConfiguration.class);
        when(prop.getPropertyValue()).thenReturn("MUX1");
        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenReturn(prop);

        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

            ArgumentCaptor<ISOResponseListener> captor =
                    ArgumentCaptor.forClass(ISOResponseListener.class);

            service.processCreditReqToCBS(iso, req, "MUX1", 5000L);

            verify(mux).request(eq(iso), eq(5000L), captor.capture(), eq(iso));

            captor.getValue().expired(null);

            verify(service).publishP2AResponse(
                    eq(ResultCode.ISSUER_INOPERATIVE),
                    eq(ReqTraceFields.TIMEOUT),
                    eq(req));
        }
    }

    // ===============================
    // CREDIT NOT FOUND EXCEPTION
    // ===============================
    @Test
    void processCreditReq_notFound() throws Exception {

        ISOMsg iso = iso();
        P2AOutwardRequest req = p2aReq();

        PropertyConfiguration prop = mock(PropertyConfiguration.class);
        when(prop.getPropertyValue()).thenReturn("MUX1");
        when(propertyService.findBySourceAndPropertyName(any(), any()))
                .thenReturn(prop);

        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1"))
                    .thenThrow(new NotFoundException("NF"));

            service.processCreditReqToCBS(iso, req, "MUX1", 5000L);

        }
    }

    // ===============================
    // CREDIT GENERIC EXCEPTION
    // ===============================
    @Test
    void processCreditReq_genericException() throws Exception {

        ISOMsg iso = mock(ISOMsg.class);
        P2AOutwardRequest req = p2aReq();

       lenient(). when(iso.getMTI()).thenThrow(new RuntimeException("Error"));

        service.processCreditReqToCBS(iso, req, "MUX1", 5000L);

        verify(service).publishP2AResponse(
                eq(ResultCode.SYSTEM_MALFUNCTION),
                eq(ReqTraceFields.SYSTEM_MALFUNCTION),
                eq(req));
    }

    // ===============================
    // CBS CREDIT RESPONSE SUCCESS
    // ===============================
    @Test
    void processCbsCreditResponse_success() throws Exception {

        ISOMsg resp = iso();
        P2AOutwardRequest req = p2aReq();

        CBSResponseCode code = mock(CBSResponseCode.class);
        when(code.getImpsrc()).thenReturn("00");
        when(cbsResponseCodeMapService.findByCbsRc(any())).thenReturn(code);

        service.processCbsCreditResponse(resp, resp, req);

        verify(paymentPostingService).processPaymentPostings(req);
        verify(responseService).logOutGoingResponse(req.reqTrace);
        verify(senderService).sendSms(req.reqTrace);
        verify(service).publishP2AResponse(eq("00"), eq("SUCCESS"), eq(req));
    }

    // ===============================
    // CBS CREDIT RESPONSE FAILURE
    // ===============================
    @Test
    void processCbsCreditResponse_failure() throws Exception {

        ISOMsg resp = iso();
        P2AOutwardRequest req = p2aReq();
        lenient().when(propertyService.findBySourceAndPropertyName("axis.cbs", "cbspoolmux")).thenReturn(mockProperty("cbs-pool-mux"));

        CBSResponseCode code = mock(CBSResponseCode.class);
        when(code.getImpsrc()).thenReturn("05");
        lenient().when(cbsResponseCodeMapService.findByCbsRc(any())).thenReturn(code);

        service.processCbsCreditResponse(resp, resp, req);

        verify(service).processReversalRequests(req);
    }

    // ===============================
    // REVERSAL RESPONSE P2A
    // ===============================
    @Test
    void processReversalResponse_P2A() {

        P2AOutwardRequest req = p2aReq();
        req.reqTrace.contextMap.put(ReqTraceFields.RC, "05");

        service.processReversalResponse(null, req, null);

        verify(responseService).logOutGoingResponse(req.reqTrace);
        verify(updateImpsTranLog).updateTranLog(req.reqTrace,"05");
        verify(service).publishP2AResponse(eq("05"), eq(""), eq(req));
    }

    // ===============================
    // REVERSAL RESPONSE P2P
    // ===============================
    @Test
    void processReversalResponse_P2P() {

        P2POutwardRequest req = new P2POutwardRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put(ReqTraceFields.RC, "91");

        service.processReversalResponse(null, req, null);

        verify(responseService).logOutGoingResponse(req.reqTrace);
        verify(updateImpsTranLog).updateTranLog(req.reqTrace,"91");
        verify(service).publishP2PResponse(eq("91"), eq(""), eq(req));
    }
    @Test
    void test_processReversalReqToCBS_P2A_responseReceived() throws Exception {

        P2AOutwardRequest request = new P2AOutwardRequest();
        request.reqTrace = new IMPSReqTrace("","");

        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

            ArgumentCaptor<ISOResponseListener> captor =
                    ArgumentCaptor.forClass(ISOResponseListener.class);

            service.processReversalReqToCBS(iso, "MUX1", 3000L, request);

            verify(mux).request(eq(iso), eq(3000L), captor.capture(), eq(iso));

            // simulate CBS response
            ISOResponseListener listener = captor.getValue();

            ISOMsg response = iso();

            when(axisHandler.getCbsDetailsDetails(any())).thenReturn("IP:PORT");

            listener.responseReceived(response, null);

            verify(responseService).logOutGoingResponse(request.reqTrace);
        }
    }

    // ============================================================
    // 2️⃣ P2A - EXPIRED
    // ============================================================

    @Test
    void test_processReversalReqToCBS_P2A_expired() throws Exception {

        P2AOutwardRequest request = new P2AOutwardRequest();
        request.reqTrace = new IMPSReqTrace("","");

        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

            ArgumentCaptor<ISOResponseListener> captor =
                    ArgumentCaptor.forClass(ISOResponseListener.class);

            service.processReversalReqToCBS(iso, "MUX1", 3000L, request);

            verify(mux).request(eq(iso), eq(3000L), captor.capture(), eq(iso));

            ISOResponseListener listener = captor.getValue();

            listener.expired(null);

            assertEquals(ResultCode.TIMEOUT, request.reqTrace.responsecode);
        }
    }

    // ============================================================
    // 3️⃣ P2A - EXCEPTION
    // ============================================================

    @Test
    void test_processReversalReqToCBS_P2A_exception() throws Exception {

        P2AOutwardRequest request = new P2AOutwardRequest();
        request.reqTrace = new IMPSReqTrace("","");

        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1"))
                    .thenThrow(new NotFoundException("MUX NOT FOUND"));

            service.processReversalReqToCBS(iso, "MUX1", 3000L, request);

            assertEquals("91",
                    request.reqTrace.contextMap.get(ReqTraceFields.RC));
        }
    }

    // ============================================================
    // 4️⃣ P2P - SUCCESS
    // ============================================================

    @Test
    void test_processReversalReqToCBS_P2P_responseReceived() throws Exception {

        P2POutwardRequest request = new P2POutwardRequest();
        request.reqTrace = new IMPSReqTrace("","");

        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

            ArgumentCaptor<ISOResponseListener> captor =
                    ArgumentCaptor.forClass(ISOResponseListener.class);

            service.processReversalReqToCBS(iso, "MUX1", 3000L, request);

            verify(mux).request(eq(iso), eq(3000L), captor.capture(), eq(iso));

            ISOResponseListener listener = captor.getValue();

            ISOMsg response = iso();

            when(axisHandler.getCbsDetailsDetails(any())).thenReturn("IP:PORT");

            listener.responseReceived(response, null);

            verify(responseService).logOutGoingResponse(request.reqTrace);
        }
    }

    // ============================================================
    // 5️⃣ P2P - EXPIRED
    // ============================================================

    @Test
    void test_processReversalReqToCBS_P2P_expired() throws Exception {

        P2POutwardRequest request = new P2POutwardRequest();
        request.reqTrace = new IMPSReqTrace("","");

        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

            ArgumentCaptor<ISOResponseListener> captor =
                    ArgumentCaptor.forClass(ISOResponseListener.class);

            service.processReversalReqToCBS(iso, "MUX1", 3000L, request);

            verify(mux).request(eq(iso), eq(3000L), captor.capture(), eq(iso));

            ISOResponseListener listener = captor.getValue();

            listener.expired(null);

            assertEquals(ResultCode.TIMEOUT, request.reqTrace.responsecode);
        }
    }

    // ============================================================
    // 6️⃣ Debit Reversal - SUCCESS + EXPIRED
    // ============================================================

    @Test
    void test_processDebitReversalReqToCBS_allBlocks() throws Exception {

        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1")).thenReturn(mux);

            ArgumentCaptor<ISOResponseListener> captor =
                    ArgumentCaptor.forClass(ISOResponseListener.class);

            service.processDebitReversalReqToCBS(iso, "MUX1", 3000L);

            verify(mux).request(eq(iso), eq(3000L), captor.capture(), eq(iso));

            ISOResponseListener listener = captor.getValue();

            // simulate success
            listener.responseReceived(new ISOMsg(), null);

            // simulate expired
            listener.expired(null);
        }
    }

    // ============================================================
    // 7️⃣ Debit Reversal - EXCEPTION
    // ============================================================

    @Test
    void test_processDebitReversalReqToCBS_exception() throws Exception {

        try (MockedStatic<QMUX> mocked = mockStatic(QMUX.class)) {

            mocked.when(() -> QMUX.getMUX("MUX1"))
                    .thenThrow(new NotFoundException("NOT FOUND"));

            service.processDebitReversalReqToCBS(iso, "MUX1", 3000L);
        }
    }
    private PropertyConfiguration mockProperty(String value) {
        PropertyConfiguration config = new PropertyConfiguration();
        config.setPropertyValue(value);
        return config;
    }
}