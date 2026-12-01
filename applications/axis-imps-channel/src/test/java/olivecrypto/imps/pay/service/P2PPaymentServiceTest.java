package olivecrypto.imps.pay.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.FinConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.util.CommonResp;

@ExtendWith(MockitoExtension.class)
public class P2PPaymentServiceTest {

    @Mock
    private ValidateService validateService;

    @Mock
    private FinConnector finConnector;

    @Mock
    private MessageHandler messageHandler;

    @Mock
    private IMPSReqTrace reqTrace;

    @InjectMocks
    private P2PPaymentService p2pPaymentService;

    private DeferredResult<String> deferredResult;
    private P2POutwardRequest request;
    private ServiceProviderDto serviceProvider;

    @BeforeEach
    void setUp() {
        deferredResult = new DeferredResult<>();
        request = createSampleP2POutwardRequest();
        serviceProvider = new ServiceProviderDto();
        when(reqTrace.getTxnId()).thenReturn("TXN123");
    }

    @Test
    void testProcessP2PPayRequest_Success() throws IMPSException {
        P2PResponse response = new P2PResponse();
        response.setAck("N");
        response.setTxnId("TXN123");
        response.setResponseCode("00");
        response.setResult("Success");
        response.setRequestId("REQ123");
        response.setRrn("RRN123");
        response.setTxnDate("2025-08-02");
        response.setBeneName("John Doe");
        response.setCheckSum("checksum123");

        when(validateService.verifySeriveProvider(anyString(), any(IMPSReqTrace.class)))
                .thenReturn(serviceProvider);
        doNothing().when(validateService).docheckSumvalidationP2Ppay(any(P2POutwardRequest.class), any(ServiceProviderDto.class));
        when(finConnector.getP2PPayResp(any(P2POutwardRequest.class))).thenReturn(response);
        doNothing().when(messageHandler).subscribe(eq("TXN123"), eq(30000L), any(ResponseListener.class));
        doNothing().when(messageHandler).publish(eq("TXN123"), any(P2PResponse.class));

        // Act
        p2pPaymentService.processP2PPayRequest(
                "SPID123", "REQ123", "P2P", "9876543210", "MMID123", "ACC123", "Alice",
                "8765432109", "MMID456", "1000", "MOBILE", "Test payment", "checksum123",
                "CUST123", "EXT123", "DEBIT123", "Bob", "Credit message", "DEVICE123",
                "userdata", "SESSION123", reqTrace, deferredResult);

        ArgumentCaptor<ResponseListener> listenerCaptor = ArgumentCaptor.forClass(ResponseListener.class);
        verify(messageHandler).subscribe(eq("TXN123"), eq(30000L), listenerCaptor.capture());
        listenerCaptor.getValue().responseReceived(response);

        assertTrue(deferredResult.hasResult());
        String result = deferredResult.getResult().toString();
        assertTrue(result.contains("00")); // Check response code in result
        assertTrue(result.contains("Success"));
       
        verify(messageHandler).publish("TXN123", response);
    }

    @Test
    void testProcessP2PPayRequest_Timeout() throws IMPSException {
        // Arrange
        when(validateService.verifySeriveProvider(anyString(), any(IMPSReqTrace.class)))
                .thenReturn(serviceProvider);
        doNothing().when(validateService).docheckSumvalidationP2Ppay(any(P2POutwardRequest.class), any(ServiceProviderDto.class));
        when(finConnector.getP2PPayResp(any(P2POutwardRequest.class))).thenReturn(null);
        doNothing().when(messageHandler).subscribe(eq("TXN123"), eq(30000L), any(ResponseListener.class));

        p2pPaymentService.processP2PPayRequest(
                "SPID123", "REQ123", "P2P", "9876543210", "MMID123", "ACC123", "Alice",
                "8765432109", "MMID456", "1000", "MOBILE", "Test payment", "checksum123",
                "CUST123", "EXT123", "DEBIT123", "Bob", "Credit message", "DEVICE123",
                "userdata", "SESSION123", reqTrace, deferredResult);

        ArgumentCaptor<ResponseListener> listenerCaptor = ArgumentCaptor.forClass(ResponseListener.class);
        verify(messageHandler).subscribe(eq("TXN123"), eq(30000L), listenerCaptor.capture());
        listenerCaptor.getValue().expired();

        assertTrue(deferredResult.hasResult());
        String result = deferredResult.getResult().toString();
        assertEquals(CommonResp.getDefaultTimeOut("REQ123"), result);
        
    }

    @Test
    void testProcessP2PPayRequest_IMPSException() throws IMPSException {
        // Arrange
        IMPSException impsException = new IMPSException("ERR001", "Invalid checksum");
        when(validateService.verifySeriveProvider(anyString(), any(IMPSReqTrace.class)))
                .thenReturn(serviceProvider);
        doThrow(impsException).when(validateService).docheckSumvalidationP2Ppay(any(P2POutwardRequest.class), any(ServiceProviderDto.class));

        // Act
        p2pPaymentService.processP2PPayRequest(
                "SPID123", "REQ123", "P2P", "9876543210", "MMID123", "ACC123", "Alice",
                "8765432109", "MMID456", "1000", "MOBILE", "Test payment", "checksum123",
                "CUST123", "EXT123", "DEBIT123", "Bob", "Credit message", "DEVICE123",
                "userdata", "SESSION123", reqTrace, deferredResult);

        assertTrue(deferredResult.hasResult());
        String result = deferredResult.getResult().toString();
        assertTrue(result.contains("ERR001"));
        assertTrue(result.contains("Invalid checksum"));
        verify(reqTrace).addNewEntry("PREPARING_PAY_REQUEST");
        verify(reqTrace).addNewEntry("PROCESS_END");
        verify(reqTrace).log();
        verifyNoInteractions(finConnector, messageHandler);
    }

    @Test
    void testProcessP2PPayRequest_GenericException() throws IMPSException {
        // Arrange
        RuntimeException exception = new RuntimeException("Unexpected error");
        when(validateService.verifySeriveProvider(anyString(), any(IMPSReqTrace.class)))
                .thenThrow(exception);

        // Act
        p2pPaymentService.processP2PPayRequest(
                "SPID123", "REQ123", "P2P", "9876543210", "MMID123", "ACC123", "Alice",
                "8765432109", "MMID456", "1000", "MOBILE", "Test payment", "checksum123",
                "CUST123", "EXT123", "DEBIT123", "Bob", "Credit message", "DEVICE123",
                "userdata", "SESSION123", reqTrace, deferredResult);

        // Assert
        assertTrue(deferredResult.hasResult());
        String result = deferredResult.getResult().toString();
        assertEquals(CommonResp.getTechnicalError(), result);
        verify(reqTrace).addNewEntry("PREPARING_PAY_REQUEST");
        verify(reqTrace).addNewEntry("PROCESS_END");
        verify(reqTrace).log();
        verifyNoInteractions(finConnector, messageHandler);
    }

    private P2POutwardRequest createSampleP2POutwardRequest() {
        P2POutwardRequest req = new P2POutwardRequest();
        req.mobServiceProviderId = "SPID123";
        req.requestId = "REQ123";
        req.requestType = "P2P";
        req.remitterMobileNumber = "9876543210";
        req.remitterMmid = "MMID123";
        req.remitterAccntNum = "ACC123";
        req.remitterName = "Alice";
        req.beneMobileNumber = "8765432109";
        req.beneMmid = "MMID456";
        req.amount = "1000";
        req.tranInitChannelName = "MOBILE";
        req.remarks = "Test payment";
        req.checksum = "checksum123";
        req.customerId = "CUST123";
        req.externalTransactionId = "EXT123";
        req.debitCustomerId = "DEBIT123";
        req.creditPayerName = "Bob";
        req.creditMessage = "Credit message";
        req.deviceId = "DEVICE123";
        req.userData = "userdata";
        req.sessionId = "SESSION123";
        req.txnid = "TXN123";
        return req;
    }
}
