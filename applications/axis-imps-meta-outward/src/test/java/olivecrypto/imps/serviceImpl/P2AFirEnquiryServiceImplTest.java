package olivecrypto.imps.serviceImpl;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.serviceImpl.P2AFirEnquiryServiceImpl;
import olivecrypto.imps.util.DateUtils;

@ExtendWith(MockitoExtension.class)
public class P2AFirEnquiryServiceImplTest {

    @InjectMocks
   P2AFirEnquiryServiceImpl service;

    @Mock
    TranLogService tranLogService;

    @Mock
    private TranRequestLogService tranRequestLog;

    @Mock
    private ServiceProviderService providerService;

    private P2AFirEnquiryRequest request;
    private DeferredResult<P2FirResponse> deferredResult;

    @BeforeEach
    void setup() {
        request = new P2AFirEnquiryRequest();
        request.mspid = "MSP001";
        request.requestid = "REQ123";
        request.remittermmid = "MMID123";
        request.remittermobilenumber = "9876543210";
        request.reqTrace = new IMPSReqTrace();

        deferredResult = new DeferredResult<>();
    }

    @Test
    void testProcessP2AFirEnquiry_ValidTranLogFound() {
        ServiceProvider sp = new ServiceProvider();
        TranLog tranLog = new TranLog();
        tranLog.setReconResponseCode("00");

        when(providerService.getByMSPId("MSP001")).thenReturn(sp);
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(any(), any(), any(), any()))
            .thenReturn(tranLog);

        service.processP2AFirEnquiry(request, deferredResult);
    }
    
    @Test
    void testProcessP2AFirEnquiry_ValidTranLogFound1() {
        ServiceProvider sp = new ServiceProvider();
        TranLog tranLog = new TranLog();
        tranLog.setReconResponseCode("00");

        when(providerService.getByMSPId("MSP001")).thenReturn(sp);
        when(tranLogService.findByRequestIdAndRemmitterMMIDAndRemmitterMobileNumber(any(), any(), any()))
            .thenReturn(tranLog);

        service.processP2AFirEnquiry(request, deferredResult);
    }
    
    @Test
    void testProcessP2AFirEnquiry_RequestLogFoundWithin5Hours() {
        ServiceProvider sp = new ServiceProvider();
        TranRequestLog trl = new TranRequestLog();
        trl.setRequestId("REQ123");
        trl.setTxnDate(new Date());
        trl.setStatus(null);

        when(providerService.getByMSPId(any())).thenReturn(sp);
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(any(), any(), any(), any()))
            .thenReturn(null);
        when(tranRequestLog.findByRequestId("REQ123")).thenReturn(trl);

        service.processP2AFirEnquiry(request, deferredResult);

    }
    
    @Test
    void testProcessP2AFirEnquiry_RequestLogFoundOlderThan5Hours() {
        ServiceProvider sp = new ServiceProvider();
        TranRequestLog trl = new TranRequestLog();
        trl.setRequestId("REQ123");
        trl.setTxnDate(DateUtils.addHours(new Date(), -6));
        trl.setStatus(null);

        when(providerService.getByMSPId(any())).thenReturn(sp);
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(any(), any(), any(), any()))
            .thenReturn(null);
        when(tranRequestLog.findByRequestId("REQ123")).thenReturn(trl);

        service.processP2AFirEnquiry(request, deferredResult);

    }
    
    @Test
    void testProcessP2AFirEnquiry_RequestLogFoundWithStatus() {
        ServiceProvider sp = new ServiceProvider();
        TranRequestLog trl = new TranRequestLog();
        trl.setRequestId("REQ123");
        trl.setStatus("00");

        when(providerService.getByMSPId(any())).thenReturn(sp);
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(any(), any(), any(), any()))
            .thenReturn(null);
        when(tranRequestLog.findByRequestId("REQ123")).thenReturn(trl);

        service.processP2AFirEnquiry(request, deferredResult);

    }
    
    @Test
    void testProcessP2AFirEnquiry_RequestLogNotFound() {
        ServiceProvider sp = new ServiceProvider();

        when(providerService.getByMSPId(any())).thenReturn(sp);
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(any(), any(), any(), any()))
            .thenReturn(null);
        when(tranRequestLog.findByRequestId("REQ123")).thenReturn(null);

        service.processP2AFirEnquiry(request, deferredResult);

    }
    
    @Test
    void testProcessP2AFirEnquiry_ExceptionWhileSavingRequestLog() {
        ServiceProvider sp = new ServiceProvider();

        when(providerService.getByMSPId(any())).thenReturn(sp);
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(any(), any(), any(), any()))
            .thenReturn(null);
        when(tranRequestLog.findByRequestId("REQ123")).thenReturn(null);
        doThrow(new RuntimeException("DB error")).when(tranRequestLog).save(any());

        service.processP2AFirEnquiry(request, deferredResult);

    }
    
    @Test
    void testProcessP2AFirEnquiry_ExceptionInMainBlock() {
        when(providerService.getByMSPId(any())).thenThrow(new RuntimeException("Unexpected error"));

        service.processP2AFirEnquiry(request, deferredResult);

    }
    
    @Test
    void testProcessP2AFirEnquiry_ReconResponseCodePresent() {
        TranLog tranLog = new TranLog();
        tranLog.setReconResponseCode("00");

        when(providerService.getByMSPId(any())).thenReturn(new ServiceProvider());
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(any(), any(), any(), any()))
            .thenReturn(tranLog);

        service.processP2AFirEnquiry(request, deferredResult);

    }
    
    @Test
    void testProcessP2AFirEnquiry_ReconResponseCodeNull_ResponseCodePresent() {
        TranLog tranLog = new TranLog();
        tranLog.setReconResponseCode(null);
        tranLog.setResponsecode("91");

        when(providerService.getByMSPId(any())).thenReturn(new ServiceProvider());
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(any(), any(), any(), any()))
            .thenReturn(tranLog);

        service.processP2AFirEnquiry(request, deferredResult);

    }
    
    @Test
    void testProcessP2AFirEnquiry_ReconAndResponseCodeNull() {
        TranLog tranLog = new TranLog();
        tranLog.setReconResponseCode(null);
        tranLog.setResponsecode(null);

        when(providerService.getByMSPId(any())).thenReturn(new ServiceProvider());
        when(tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(any(), any(), any(), any()))
            .thenReturn(tranLog);

        service.processP2AFirEnquiry(request, deferredResult);

    }



    







	


}
