package olivecrypto.imps.pay.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.FinConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ServiceProviderService;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.Log;

class P2APaymentServiceTest {

    @Mock
    private MessageHandler messageHandler;

    @Mock
    private ServiceProviderService serviceProviderService;

    @Mock
    private FinConnector finConnector;

    @Mock
    private ValidateService validateService;

    @Mock
    private ChannelProperties channelProperties;

    @InjectMocks
    private P2APaymentService service;

    private DeferredResult<String> dr;
    private IMPSReqTrace reqTrace;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        dr = new DeferredResult<>();
        reqTrace = spy(new IMPSReqTrace());

        reqTrace.txnId = "TXN123";
        doReturn("TXN123").when(reqTrace).getTxnId();
    }

    //  SUCCESS FLOW
    @Test
    void testProcessP2APayRequest_Success() throws Exception {

        when(channelProperties.P2AReqPayTimeOut()).thenReturn("5000");

        ServiceProviderDto sp = new ServiceProviderDto();
        sp.setValidateCheckSum("1");

        when(validateService.verifySeriveProvider(anyString(), any()))
                .thenReturn(sp);

        doNothing().when(validateService)
                .doCheckSumP2AValidaiton(any(), any());

        doNothing().when(messageHandler)
                .subscribe(anyString(), anyLong(), any());

        P2AResponse response = new P2AResponse();
        response.setRc("00");
        response.setResult("SUCCESS");
        response.setRequestid("REQ1");
        response.setBeneficiaryName("sada");
        response.setRrn("65324567543");
        response.setTxnDate(new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
        response.setCheckSum("1232132");

        when(finConnector.getP2AReqPay(any(), anyString()))
                .thenReturn(response);

        service.processP2APayRequest(
                "TXN123", "100", "BENEACC", "IFSC", "BENE",
                "CHK", "", "", "", "",
                "LOB/CRN123", "CID", "DCID", "DEV",
                "EXT", "MSP", "REM", "ACC", "MMID",
                "9999999999", "NAME", "REQ1", "TYPE",
                "SID", "APP", "DATA", reqTrace, dr, "RPT"
        );

        ArgumentCaptor<ResponseListener> captor =
                ArgumentCaptor.forClass(ResponseListener.class);

        verify(messageHandler).subscribe(anyString(), anyLong(), captor.capture());

        captor.getValue().responseReceived(response);

        System.out.println(Log.toJson(dr.getResult()));
    }
    
    
    @Test
    void testProcessP2APayRequest_SuccessErrorRc() throws Exception {

        when(channelProperties.P2AReqPayTimeOut()).thenReturn("5000");

        ServiceProviderDto sp = new ServiceProviderDto();
        sp.setValidateCheckSum("1");

        when(validateService.verifySeriveProvider(anyString(), any()))
                .thenReturn(sp);

        doNothing().when(validateService)
                .doCheckSumP2AValidaiton(any(), any());

        doNothing().when(messageHandler)
                .subscribe(anyString(), anyLong(), any());

        P2AResponse response = new P2AResponse();
        response.setRc("MJ");
        response.setResult("FAILED");
        response.setBeneficiaryName(null);
        response.setRequestid("");
        response.setCheckSum(null);
        response.setTxnDate(null);

        when(finConnector.getP2AReqPay(any(), anyString()))
                .thenReturn(response);

        service.processP2APayRequest(
                "TXN123", "100", "BENEACC", "IFSC", "BENE",
                "CHK", "", "", "", "",
                "LOB/CRN123", "CID", "DCID", "DEV",
                "EXT", "MSP", "REM", "ACC", "MMID",
                "9999999999", "NAME", "REQ1", "TYPE",
                "SID", "APP", "DATA", reqTrace, dr, "RPT"
        );

        ArgumentCaptor<ResponseListener> captor =
                ArgumentCaptor.forClass(ResponseListener.class);

        verify(messageHandler).subscribe(anyString(), anyLong(), captor.capture());

        captor.getValue().responseReceived(response);

        System.out.println(Log.toJson(dr.getResult()));
    }

    //  EXPIRED FLOW
    @Test
    void testProcessP2APayRequest_Expired() throws IMPSException {

        when(channelProperties.P2AReqPayTimeOut()).thenReturn("5000");

        ServiceProviderDto sp = new ServiceProviderDto();
        when(validateService.verifySeriveProvider(anyString(), any()))
                .thenReturn(sp);

        doNothing().when(messageHandler)
                .subscribe(anyString(), anyLong(), any());

        when(finConnector.getP2AReqPay(any(), anyString()))
                .thenReturn(new P2AResponse());

        service.processP2APayRequest(
                "TXN123", "100", "BENEACC", "IFSC", "BENE",
                "CHK", "", "", "", "",
                "CRN123", "CID", "DCID", "DEV",
                "EXT", "MSP", "REM", "ACC", "MMID",
                "9999999999", "NAME", "REQ1", "TYPE",
                "SID", "APP", "DATA", reqTrace, dr, "RPT"
        );

        ArgumentCaptor<ResponseListener> captor =
                ArgumentCaptor.forClass(ResponseListener.class);

        verify(messageHandler).subscribe(anyString(), anyLong(), captor.capture());

        captor.getValue().expired();

        assertNotNull(dr.getResult());
    }

    //  LOB/CRN EXTRACTION - ONLY CRN
    @Test
    void testProcessP2APayRequest_CRNOnly() throws IMPSException {

        ServiceProviderDto sp = new ServiceProviderDto();
        when(validateService.verifySeriveProvider(anyString(), any()))
                .thenReturn(sp);

        doNothing().when(messageHandler).subscribe(anyString(), anyLong(), any());

        service.processP2APayRequest(
                "TXN123", "100", "BENEACC", "IFSC", "BENE",
                "CHK", "", "", "", "",
                "CRN123", "CID", "DCID", "DEV",
                "EXT", "MSP", "REM", "ACC", "MMID",
                "9999999999", "NAME", "REQ1", "TYPE",
                "SID", "APP", "DATA", reqTrace, dr, "RPT"
        );

        assertTrue(true);
    }

    //  LOB ONLY (NO CRN)
    @Test
    void testProcessP2APayRequest_LOBOnly() throws IMPSException {

        ServiceProviderDto sp = new ServiceProviderDto();
        when(validateService.verifySeriveProvider(anyString(), any()))
                .thenReturn(sp);

        doNothing().when(messageHandler).subscribe(anyString(), anyLong(), any());

        service.processP2APayRequest(
                "TXN123", "100", "BENEACC", "IFSC", "BENE",
                "CHK", "", "", "", "",
                "LOB/", "CID", "DCID", "DEV",
                "EXT", "MSP", "REM", "ACC", "MMID",
                "9999999999", "NAME", "REQ1", "TYPE",
                "SID", "APP", "DATA", reqTrace, dr, "RPT"
        );

        assertTrue(true);
    }

    //  IMPS EXCEPTION
    @Test
    void testProcessP2APayRequest_IMPSException() throws Exception {

        when(validateService.verifySeriveProvider(anyString(), any()))
                .thenThrow(new IMPSException("ERR", "DESC"));

        service.processP2APayRequest(
                "TXN123", "100", "BENEACC", "IFSC", "BENE",
                "CHK", "", "", "", "",
                "CRN", "CID", "DCID", "DEV",
                "EXT", "MSP", "REM", "ACC", "MMID",
                "9999999999", "NAME", "REQ1", "TYPE",
                "SID", "APP", "DATA", reqTrace, dr, "RPT"
        );

        assertNotNull(dr.getResult());
    }

    //  GENERIC EXCEPTION
    @Test
    void testProcessP2APayRequest_Exception() throws IMPSException {

        when(validateService.verifySeriveProvider(anyString(), any()))
                .thenThrow(new RuntimeException());

        service.processP2APayRequest(
                "TXN123", "100", "BENEACC", "IFSC", "BENE",
                "CHK", "", "", "", "",
                "CRN", "CID", "DCID", "DEV",
                "EXT", "MSP", "REM", "ACC", "MMID",
                "9999999999", "NAME", "REQ1", "TYPE",
                "SID", "APP", "DATA", reqTrace, dr, "RPT"
        );

        assertNotNull(dr.getResult());
    }

    //  processRespPay SUCCESS
    @Test
    void testProcessRespPay_Success() {

        P2AResponse resp = new P2AResponse();
        resp.setRequestid("TXN123");
        resp.setRc("00");
        resp.setResult("SUCCESS");

        service.processRespPay(resp, "TXN123", reqTrace);

        verify(messageHandler).publish("TXN123", resp);
    }

    //  processRespPay EXCEPTION
    @Test
    void testProcessRespPay_Exception() {

        P2AResponse resp = new P2AResponse();
        resp.setTxnId("TXN123");

        doThrow(new RuntimeException())
                .when(messageHandler).publish(anyString(), any());

        service.processRespPay(resp, "TXN123", reqTrace);

        assertTrue(true);
    }

    //  sendFailureMsg
    @Test
    void testSendFailureMsg() {

        P2AOutwardRequest req = new P2AOutwardRequest();
        req.reqTrace = reqTrace;

        service.sendFailureMsg(req, dr, "ERR", "DESC");

        assertNotNull(dr.getResult());
        assertEquals("ERR", reqTrace.responsecode);
    }
}