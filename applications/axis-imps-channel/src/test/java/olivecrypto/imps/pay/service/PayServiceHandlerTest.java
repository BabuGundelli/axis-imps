package olivecrypto.imps.pay.service;

import com.google.gson.Gson;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.FinConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ServiceProviderService;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.util.CommonResp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.context.request.async.DeferredResult;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PayServiceHandlerTest {

    @Mock
    private ServiceProviderService serviceProviderService;

    @Mock
    private FinConnector finConnector;

    @Mock
    private ValidateService validateService;

    @Mock
    private MessageHandler messageHandler;

    @Mock
    private IMPSReqTrace reqTrace;

    @InjectMocks
    private PayServiceHandler payServiceHandler;

    private DeferredResult<Object> deferredResult;
    private P2AOutwardRequest p2aRequest;
    private ServiceProviderDto serviceProvider;
    private Gson gson;

    @BeforeEach
    void setUp() {
        deferredResult = new DeferredResult<>();
        p2aRequest = createSampleP2AOutwardRequest();
        serviceProvider = new ServiceProviderDto();
        gson = new Gson();
        payServiceHandler.P2ATimeout = 30000L; // Mock the @Value injection
        when(reqTrace.getTxnId()).thenReturn("TXN123");
    }

    @Test
    void testProcessP2A_Success() throws IMPSException {
        // Arrange
        P2AResponse response = new P2AResponse();
        response.setAck("N");
        response.setTxnId("TXN123");
        response.setRc("00");
        response.setResult("Success");
        response.setRequestid("REQ123");
        response.setRrn("RRN123");
        response.setTxnDate("2025-08-02");
        response.setBeneficiaryName("John Doe");
        response.setCheckSum("checksum123");

        when(validateService.verifySeriveProvider(anyString(), any(IMPSReqTrace.class)))
                .thenReturn(serviceProvider);
        doNothing().when(validateService).doCheckSumP2AValidaiton(any(P2AOutwardRequest.class), any(ServiceProviderDto.class));
        when(finConnector.getP2AReqPay(any(P2AOutwardRequest.class), anyString())).thenReturn(response);
        doNothing().when(messageHandler).subscribe(eq("TXN123"), eq(30000L), any(ResponseListener.class));
        doNothing().when(messageHandler).publish(eq("TXN123"), any(P2AResponse.class));

        // Act
        payServiceHandler.processP2A(p2aRequest, deferredResult);

        // Simulate async response
        ArgumentCaptor<ResponseListener> listenerCaptor = ArgumentCaptor.forClass(ResponseListener.class);
        verify(messageHandler).subscribe(eq("TXN123"), eq(30000L), listenerCaptor.capture());
        assertNotNull(listenerCaptor.getValue(), "ResponseListener should be captured");
        listenerCaptor.getValue().responseReceived(response);

        // Assert
        assertTrue(deferredResult.hasResult(), "DeferredResult should have a result");
        String result = (String) deferredResult.getResult();
        assertTrue(result.contains("00"), "Response should contain success code");
        assertTrue(result.contains("Success"), "Response should contain success message");
        verify(messageHandler).publish("TXN123", response);
    }

    @Test
    void testProcessP2A_Timeout() throws IMPSException {
        // Arrange
        when(validateService.verifySeriveProvider(anyString(), any(IMPSReqTrace.class)))
                .thenReturn(serviceProvider);
        doNothing().when(validateService).doCheckSumP2AValidaiton(any(P2AOutwardRequest.class), any(ServiceProviderDto.class));
        when(finConnector.getP2AReqPay(any(P2AOutwardRequest.class), anyString())).thenReturn(null);
        doNothing().when(messageHandler).subscribe(eq("TXN123"), eq(30000L), any(ResponseListener.class));

        // Act
        payServiceHandler.processP2A(p2aRequest, deferredResult);

        // Simulate timeout
        ArgumentCaptor<ResponseListener> listenerCaptor = ArgumentCaptor.forClass(ResponseListener.class);
        verify(messageHandler).subscribe(eq("TXN123"), eq(30000L), listenerCaptor.capture());
        listenerCaptor.getValue().expired();

        // Assert
        assertTrue(deferredResult.hasResult(), "DeferredResult should have a result");
        Result<?> result = (Result<?>) deferredResult.getResult();
        assertEquals(CommonResp.getDefaultTimeOut("REQ123"), result.getData());
        verifyNoMoreInteractions(messageHandler);
    }

    @Test
    void testProcessP2A_IMPSException() throws IMPSException {
        // Arrange
        IMPSException impsException = new IMPSException("ERR001", "Invalid checksum");
        when(validateService.verifySeriveProvider(anyString(), any(IMPSReqTrace.class)))
                .thenReturn(serviceProvider);
        doThrow(impsException).when(validateService).doCheckSumP2AValidaiton(any(P2AOutwardRequest.class), any(ServiceProviderDto.class));

        // Act
        payServiceHandler.processP2A(p2aRequest, deferredResult);

        // Assert
        assertTrue(deferredResult.hasResult(), "DeferredResult should have a result");
        Result<?> result = (Result<?>) deferredResult.getResult();
        assertEquals("Invalid checksum", result.getData());
        verify(reqTrace, times(3)).addNewEntry(anyString());
        verify(reqTrace).addNewEntry("validate_Serviceprovider");
        verify(reqTrace).addNewEntry("validate_Checksum");
        verify(reqTrace).addNewEntry(IMPSReqTrace.PROCESS_END);
        verify(reqTrace).log();
        verifyNoInteractions(finConnector, messageHandler);
    }

    @Test
    void testProcessP2A_GenericException() throws IMPSException {
        // Arrange
        RuntimeException exception = new RuntimeException("Technical error");
        when(validateService.verifySeriveProvider(anyString(), any(IMPSReqTrace.class)))
                .thenThrow(exception);

        // Act
        payServiceHandler.processP2A(p2aRequest, deferredResult);

        // Assert
        assertTrue(deferredResult.hasResult(), "DeferredResult should have a result");
        Result<?> result = (Result<?>) deferredResult.getResult();
        assertEquals(CommonResp.getTechnicalError(), result.getData());
        verify(reqTrace, times(3)).addNewEntry(anyString());
        verify(reqTrace).addNewEntry("validate_Serviceprovider");
        verify(reqTrace).addNewEntry("TECNICAL ERROR");
        verify(reqTrace).addNewEntry(IMPSReqTrace.PROCESS_END);
        verify(reqTrace).log();
        verifyNoInteractions(finConnector, messageHandler);
    }

    @Test
    void testProcessRespPay_Success() {
        // Arrange
        P2AResponse response = new P2AResponse();
        response.setTxnId("TXN123");
        doNothing().when(messageHandler).publish(eq("TXN123"), any(P2AResponse.class));

        // Act
        payServiceHandler.processRespPay(response, "TXN123");

        // Assert
        verify(messageHandler).publish("TXN123", response);
        verifyNoMoreInteractions(messageHandler);
    }

    @Test
    void testProcessRespPay_Exception() {
        // Arrange
        P2AResponse response = new P2AResponse();
        response.setTxnId("TXN123");
        doThrow(new RuntimeException("Publish error")).when(messageHandler).publish(eq("TXN123"), any(P2AResponse.class));

        // Act
        payServiceHandler.processRespPay(response, "TXN123");

        // Assert
        verify(messageHandler).publish("TXN123", response);
        // Log error is handled internally, no further assertions needed
    }

    @Test
    void testProcessP2PRespPay_Success() {
        // Arrange
        P2PResponse response = new P2PResponse();
        response.setTxnId("TXN123");
        doNothing().when(messageHandler).publish(eq("TXN123"), any(P2PResponse.class));

        // Act
        payServiceHandler.processP2PRespPay(response, "TXN123");

        // Assert
        verify(messageHandler).publish("TXN123", response);
        verifyNoMoreInteractions(messageHandler);
    }

    @Test
    void testProcessP2PRespPay_Exception() {
        // Arrange
        P2PResponse response = new P2PResponse();
        response.setTxnId("TXN123");
        doThrow(new RuntimeException("Publish error")).when(messageHandler).publish(eq("TXN123"), any(P2PResponse.class));

        // Act
        payServiceHandler.processP2PRespPay(response, "TXN123");

        // Assert
        verify(messageHandler).publish("TXN123", response);
        // Log error is handled internally, no further assertions needed
    }

    private P2AOutwardRequest createSampleP2AOutwardRequest() {
        P2AOutwardRequest req = new P2AOutwardRequest();
        req.mobServiceProviderId = "SPID123";
        req.requestId = "REQ123";
        req.txnid = "TXN123";
        req.reqTrace = reqTrace;
        // Set other fields as needed based on P2AOutwardRequest structure
        return req;
    }
}