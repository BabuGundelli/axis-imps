package olivecrypto.imps.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.lang.reflect.Field;
import java.util.Date;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.web.context.request.async.DeferredResult;

import com.google.gson.Gson;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.serviceImpl.ProcessEnquiryReqServiceImpl;
import olivecrypto.imps.util.DateUtils;

@ExtendWith(MockitoExtension.class)
class ProcessEnquiryReqServiceImplTest {

    @Spy
    @InjectMocks
    private ProcessEnquiryReqServiceImpl service;
    @Mock
    Environment env;

    @Mock
    private TranRequestLogService tranRequestLogService;
    @Mock
    private PublishResponseService superPublisher;

    private P2AEnquiryRequest req;
    private IMPSReqTrace trace;
    @Mock
    Gson gson;

    @BeforeEach
    void setUp() throws Exception {
        Field publisherField = ProcessEnquiryReqServiceImpl.class.getSuperclass()
            .getDeclaredField("env"); 
        publisherField.setAccessible(true);
        publisherField.set(service, env);
        Field publisherField1 = ProcessEnquiryReqServiceImpl.class.getSuperclass()
                .getDeclaredField("gson"); 
            publisherField1.setAccessible(true);
            publisherField1.set(service, gson);
        req = new P2AEnquiryRequest();
        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        trace.contextMap.put("DEFERREDRESULT", new DeferredResult<>());
        req.reqTrace = trace;
    }

    /** 
     * Case A: no TranLog, but requestLog.status==null, and txnDate < now - 5h 
     * → should publish code "91"
     */
    @Test
    void processP2AEnquiryRequest_before5h_publishes91() {
        // put null TranLog
        trace.contextMap.put("TRANLOG", null);

        // create a TranRequestLog with null status, txnDate = now - 2h
        TranRequestLog log = new TranRequestLog();
        log.setRequestId("R1");
        log.setStatus(null);
        log.setTxnDate(DateUtils.addHours(new Date(), -2));
        trace.contextMap.put("TRANREQUESTLOG", log);

        // spy the publishEnquiryResponse
        doNothing().when(service).publishEnquiryResponse(eq("91"), eq(req));

        service.processP2AEnquiryRequest(req);

        verify(service, times(1)).publishEnquiryResponse("91", req);
        // ensure we never called save for FLD
        verify(tranRequestLogService, never()).save(any());
    }

    /**
     * Case B: no TranLog, requestLog.status==null, txnDate < now - 5h
     * → should save status="FLD" and publish "FLD"
     */
    @Test
    void processP2AEnquiryRequest_after5h_savesAndPublishesFLD() {
        trace.contextMap.put("TRANLOG", null);

        // txnDate = now - 6h
        TranRequestLog log = new TranRequestLog();
        log.setRequestId("R2");
        log.setStatus(null);
        log.setTxnDate(DateUtils.addHours(new Date(), -6));
        trace.contextMap.put("TRANREQUESTLOG", log);

        doNothing().when(service).publishEnquiryResponse(eq("FLD"), eq(req));
        // let save succeed
        doNothing().when(tranRequestLogService).save(log);

        service.processP2AEnquiryRequest(req);

        // after catch: status should have been set on the log
        assertEquals("FLD", log.getStatus());
        verify(tranRequestLogService, times(1)).save(log);
        verify(service, times(1)).publishEnquiryResponse("FLD", req);
    }

    /**
     * Case C: no TranLog, requestLog.status != null
     * → should publish that existing status
     */
    @Test
    void processP2AEnquiryRequest_statusAlreadyPresent_publishesIt() {
        trace.contextMap.put("TRANLOG", null);

        TranRequestLog log = new TranRequestLog();
        log.setRequestId("R3");
        log.setStatus("OK");
        log.setTxnDate(new Date());
        trace.contextMap.put("TRANREQUESTLOG", log);

        doNothing().when(service).publishEnquiryResponse(eq("OK"), eq(req));

        service.processP2AEnquiryRequest(req);

        verify(service).publishEnquiryResponse("OK", req);
        verify(tranRequestLogService, never()).save(any());
    }
    
    @Test
    void processP2AEnquiry_withTranLog_reconResponse_publishesRecon() {
        TranLog tlog = new TranLog();
        tlog.setReconResponseCode("00");
        tlog.setResponsecode("05");
        tlog.setRrn("RRN123");
        trace.contextMap.put("TRANLOG", tlog);

        doNothing().when(service).publishEnquiryResponse("00", req);

        service.processP2AEnquiryRequest(req);

        verify(service).publishEnquiryResponse("00", req);
    }

    @Test
    void processP2AEnquiry_withTranLog_responseCodeOnly_publishesResponse() {
        TranLog tlog = new TranLog();
        tlog.setReconResponseCode(null);
        tlog.setResponsecode("05");
        trace.contextMap.put("TRANLOG", tlog);

        doNothing().when(service).publishEnquiryResponse("05", req);

        service.processP2AEnquiryRequest(req);

        verify(service).publishEnquiryResponse("05", req);
    }

    @Test
    void processP2AEnquiry_withTranLog_noCodes_publishes91() {
        TranLog tlog = new TranLog();
        tlog.setReconResponseCode(null);
        tlog.setResponsecode(null);
        trace.contextMap.put("TRANLOG", tlog);

        doNothing().when(service).publishEnquiryResponse("91", req);

        service.processP2AEnquiryRequest(req);

        verify(service).publishEnquiryResponse("91", req);
    }

    @Test
    void processP2AEnquiry_NumberFormatExceptionHandled() {
        // simulate a NumberFormatException by setting malformed date
        trace.contextMap.put("TRANLOG", null);
        TranRequestLog log = new TranRequestLog();
        log.setStatus(null);
        // force parsing error inside catch by using invalid date string in context? Instead simulate exception
        doThrow(new NumberFormatException("bad format")).when(tranRequestLogService).save(any());
        // set after5h branch
        log.setTxnDate(DateUtils.addHours(new Date(), -6));
        trace.contextMap.put("TRANREQUESTLOG", log);

        doNothing().when(service).publishEnquiryResponse("96", req);

        service.processP2AEnquiryRequest(req);

        verify(service).publishEnquiryResponse("96", req);
    }
    P2PEnquiryRequest p2preq;
    @BeforeEach
    void setUp1() {
    	p2preq = new P2PEnquiryRequest();
        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        trace.contextMap.put("DEFERREDRESULT", new DeferredResult<>());
        p2preq.reqTrace = trace;
    }
    
    @Test
    void whenTranLogNull_andRequestLogNull_publishNullCode() {
    	p2preq.reqTrace.contextMap.put("TRANLOG", null);
        // no TRANREQUESTLOG entry
        doNothing().when(service).publishP2PEnquiryResponse(any(), eq(p2preq));

        service.processP2PEnquiryRequest(p2preq);

    }

    @Test
    void whenBefore5h_publish91() {
    	p2preq.reqTrace.contextMap.put("TRANLOG", null);
        TranRequestLog log = new TranRequestLog();
        log.setRequestId("R1");
        log.setStatus(null);
        log.setTxnDate(DateUtils.addHours(new Date(), -2));
        p2preq.reqTrace.contextMap.put("TRANREQUESTLOG", log);

        doNothing().when(service).publishP2PEnquiryResponse("91", p2preq);

        service.processP2PEnquiryRequest(p2preq);

        verify(service).publishP2PEnquiryResponse("91", p2preq);
    }

    @Test
    void whenAfter5h_savesAndPublishesFLD() {
    	p2preq.reqTrace.contextMap.put("TRANLOG", null);
        TranRequestLog log = new TranRequestLog();
        log.setRequestId("R2");
        log.setStatus(null);
        log.setTxnDate(DateUtils.addHours(new Date(), -6));
        p2preq.reqTrace.contextMap.put("TRANREQUESTLOG", log);

        doNothing().when(tranRequestLogService).save(log);
        doNothing().when(service).publishP2PEnquiryResponse("FLD", p2preq);

        service.processP2PEnquiryRequest(p2preq);

        assertEquals("FLD", log.getStatus());
        verify(tranRequestLogService).save(log);
        verify(service).publishP2PEnquiryResponse("FLD", p2preq);
    }

    @Test
    void whenStatusPresent_publishThat() {
    	p2preq.reqTrace.contextMap.put("TRANLOG", null);
        TranRequestLog log = new TranRequestLog();
        log.setStatus("96");
        p2preq.reqTrace.contextMap.put("TRANREQUESTLOG", log);

        doNothing().when(service).publishP2PEnquiryResponse("96", p2preq);

        service.processP2PEnquiryRequest(p2preq);

        verify(service).publishP2PEnquiryResponse("96", p2preq);
    }

    @Test
    void whenTranLogPresent_publishResponseOrDefault() {
        TranLog tlog = new TranLog();
        tlog.setRrn("R123");
        tlog.setBenename("Alice");
        tlog.setResponsecode(null);
        p2preq.reqTrace.contextMap.put("TRANLOG", tlog);

        doNothing().when(service).publishP2PEnquiryResponse("96", p2preq);

        service.processP2PEnquiryRequest(p2preq);

        verify(service).publishP2PEnquiryResponse("96", p2preq);
    }

    @Test
    void whenExceptionDuringSave_publishes96() {
    	p2preq.reqTrace.contextMap.put("TRANLOG", null);
        TranRequestLog log = new TranRequestLog();
        log.setStatus(null);
        log.setTxnDate(DateUtils.addHours(new Date(), -6));
        p2preq.reqTrace.contextMap.put("TRANREQUESTLOG", log);

        doThrow(new RuntimeException("DB error")).when(tranRequestLogService).save(log);
        doNothing().when(service).publishP2PEnquiryResponse("96", p2preq);

        service.processP2PEnquiryRequest(p2preq);

        verify(service).publishP2PEnquiryResponse("96", p2preq);
    }

   
}
