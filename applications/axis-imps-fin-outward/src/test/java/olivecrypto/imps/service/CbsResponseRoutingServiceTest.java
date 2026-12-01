package olivecrypto.imps.service;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CBSResponseCodeService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;

@ExtendWith(MockitoExtension.class)
class CbsResponseRoutingServiceTest {

    @Mock ProcessPayService processReqPay;
    @Mock AxisResponseService axisResponseService;
    @Mock CBSResponseCodeService cbsResponseCodeService;

    CbsResponseRoutingService service;

    @BeforeEach
    void setup() {
        service = Mockito.spy(new CbsResponseRoutingService(
                processReqPay,
                axisResponseService,
                cbsResponseCodeService));
    }

    // --------------------------------------------
    // Common helpers
    // --------------------------------------------
    private P2AOutwardRequest getP2AReq(String rc) {
        P2AOutwardRequest req = new P2AOutwardRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put(ReqTraceFields.RC, rc);

        CBSResponseCode code = mock(CBSResponseCode.class);
        lenient().when(code.getDescription()).thenReturn("CBS ERROR");
        req.reqTrace.contextMap.put("CBSRESPONSECODE", code);

        TranLog tranLog = new TranLog();
        tranLog.setTranChannel("MOB");
        tranLog.setMcc("1234");
        req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        return req;
    }

    private P2POutwardRequest getP2PReq(String rc) {
        P2POutwardRequest req = new P2POutwardRequest();
        req.reqTrace = new IMPSReqTrace();
        req.reqTrace.contextMap = new HashMap<>();
        req.reqTrace.contextMap.put(ReqTraceFields.RC, rc);

        CBSResponseCode code = mock(CBSResponseCode.class);
        lenient().when(code.getDescription()).thenReturn("CBS ERROR");
        req.reqTrace.contextMap.put("CBSRESPONSECODE", code);

        TranLog tranLog = new TranLog();
        tranLog.setTranChannel("MOB");
        tranLog.setMcc("1234");
        req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        return req;
    }

    // =====================================================
    // checkResponseCode - FAILURE
    // =====================================================

    @Test
    void checkResponseCode_failure() {

        P2AOutwardRequest req = getP2AReq("05");

        service.checkResponseCode(req.reqTrace, req);

        verify(service).publishP2AResponse(eq("05"), eq("CBS ERROR"), eq(req));
        verify(processReqPay, never()).P2AFIRRequest(any());
        verify(processReqPay, never()).P2AOffUsRequest(any());
    }

    // =====================================================
    // checkResponseCode - SUCCESS FIR
    // =====================================================

    @Test
    void checkResponseCode_success_FIR() {

        P2AOutwardRequest req = getP2AReq("00");
        req.reqTrace.apiName = "P2AFIRREQPAY";

        service.checkResponseCode(req.reqTrace, req);

        verify(processReqPay).P2AFIRRequest(req);
    }

    // =====================================================
    // checkResponseCode - SUCCESS OffUs
    // =====================================================

    @Test
    void checkResponseCode_success_OffUs() {

        P2AOutwardRequest req = getP2AReq("00");
        req.reqTrace.apiName = "OTHER";

        service.checkResponseCode(req.reqTrace, req);

        verify(processReqPay).P2AOffUsRequest(req);
    }

    // =====================================================
    // checkP2PResponseCode - FAILURE
    // =====================================================

    @Test
    void checkP2PResponseCode_failure() {

        P2POutwardRequest req = getP2PReq("12");

        service.checkP2PResponseCode(req);

        verify(service).publishP2PResponse(eq("12"), eq("CBS ERROR"), eq(req));
        verify(processReqPay, never()).P2POffUsRequest(any());
    }

    // =====================================================
    // checkP2PResponseCode - SUCCESS
    // =====================================================

    @Test
    void checkP2PResponseCode_success() {

        P2POutwardRequest req = getP2PReq("00");

        service.checkP2PResponseCode(req);

        verify(processReqPay).P2POffUsRequest(req);
    }

    // =====================================================
    // mccCheck - mcc present
    // =====================================================

    @Test
    void mccCheck_withMccPresent() {

        IMPSReqTrace trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();

        TranLog tranLog = new TranLog();
        tranLog.setMcc("9999");
        tranLog.setTranChannel("MOB");

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        service.mccCheck(trace);

        assertEquals("9999", trace.contextMap.get("mcc"));
    }

    // =====================================================
    // mccCheck - mcc null + INET
    // =====================================================

    @Test
    void mccCheck_mccNull_INET() {

        IMPSReqTrace trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();

        TranLog tranLog = new TranLog();
        tranLog.setMcc(null);
        tranLog.setTranChannel("INET");

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        service.mccCheck(trace);

        assertEquals("4829", trace.contextMap.get("mcc"));
    }

    // =====================================================
    // mccCheck - mcc null + non INET
    // =====================================================

    @Test
    void mccCheck_mccNull_nonINET() {

        IMPSReqTrace trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();

        TranLog tranLog = new TranLog();
        tranLog.setMcc(null);
        tranLog.setTranChannel("ATM");

        trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);

        service.mccCheck(trace);

        assertEquals("4814", trace.contextMap.get("mcc"));
    }
}