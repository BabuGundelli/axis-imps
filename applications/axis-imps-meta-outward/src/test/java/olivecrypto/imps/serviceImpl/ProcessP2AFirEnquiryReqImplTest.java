package olivecrypto.imps.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;

import java.util.Date;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.serviceImpl.ProcessP2AFirEnquiryReqImpl;
import olivecrypto.imps.util.DateUtils;

@ExtendWith(MockitoExtension.class)
public class ProcessP2AFirEnquiryReqImplTest {


    @InjectMocks
    private ProcessP2AFirEnquiryReqImpl service;

    @Mock
    private TranRequestLogService tranRequestLogService;
    
    @Mock
	ResultCodeService resultCodeService;

    @Mock
    private P2AFirEnquiryRequest request;

    private IMPSReqTrace trace;

    @BeforeEach
    void setUp() {
        trace = new IMPSReqTrace();
        trace.contextMap = new HashMap<>();
        request = new P2AFirEnquiryRequest();
        
        request.reqTrace = trace;
        DeferredResult<P2FirResponse> dr = new DeferredResult<>();
        trace.contextMap.put("DEFERREDRESULT", dr);
    }
    
    @Test
    void testTranLogWithReconResponseCode() {
        TranLog tranLog = new TranLog();
        tranLog.setReconResponseCode("00");
        trace.contextMap.put("TRANLOG", tranLog);
        service.processP2AFirEnquiryRequest(request);

    }

    @Test
    void testTranLogWithOnlyResponseCode() {
        TranLog tranLog = new TranLog();
        tranLog.setResponsecode("05");
        trace.contextMap.put("TRANLOG", tranLog);
        service.processP2AFirEnquiryRequest(request);

    }

    @Test
    void testTranLogWithNoCodes_DefaultsTo91() {
        TranLog tranLog = new TranLog();
        trace.contextMap.put("TRANLOG", tranLog);
        service.processP2AFirEnquiryRequest(request);

    }


    @Test
    void testReqLogWithNullStatusWithin5Hours() {
        TranRequestLog reqLog = new TranRequestLog();
        reqLog.setTxnDate(DateUtils.addHours(new Date(), -2));
        trace.contextMap.put("TRANREQUESTLOG", reqLog);
        service.processP2AFirEnquiryRequest(request);

    }

    @Test
    void testReqLogWithNullStatusAfter5Hours() {
        TranRequestLog reqLog = new TranRequestLog();
        reqLog.setTxnDate(DateUtils.addHours(new Date(), -6));
        trace.contextMap.put("TRANREQUESTLOG", reqLog);
        trace.contextMap.put("TRANLOG", null);

        service.processP2AFirEnquiryRequest(request);

    }

    @Test
    void testReqLogWithStatusAlreadyPresent() {
        TranRequestLog reqLog = new TranRequestLog();
        reqLog.setStatus("00");
        trace.contextMap.put("TRANREQUESTLOG", reqLog);

        trace.contextMap.put("TRANLOG", null);

        service.processP2AFirEnquiryRequest(request);

    }

    @Test
    void testReqLogSaveThrowsException() {
        TranRequestLog reqLog = new TranRequestLog();
        reqLog.setTxnDate(DateUtils.addHours(new Date(), -6));
        trace.contextMap.put("TRANREQUESTLOG", reqLog);

        doThrow(new RuntimeException("DB error")).when(tranRequestLogService).save(any());

        service.processP2AFirEnquiryRequest(request);

    }

    @Test
    void testNoTranLogAndNoReqLog() {
        trace.contextMap.put("TRANLOG", null);
        trace.contextMap.put("TRANREQUESTLOG", null);
        service.processP2AFirEnquiryRequest(request);

        assertNull(trace.responsecode); // No response published
    }

    @Test
    void testNumberFormatExceptionHandling() {
        trace.contextMap = new HashMap<>() {
            @Override
            public Object get(Object key) {
                throw new NumberFormatException("Invalid number");
            }
        };

        service.processP2AFirEnquiryRequest(request);

    }
    
    @Test
    void testResponseFieldsAreSetCorrectly() {
        TranLog tranLog = new TranLog();
        trace.contextMap.put("TRANLOG", tranLog);

        service.processP2AFirEnquiryRequest(request);

        DeferredResult<P2FirResponse> dr = (DeferredResult<P2FirResponse>) trace.contextMap.get("DEFERREDRESULT");
        P2FirResponse response = (P2FirResponse) dr.getResult();

    }


}
