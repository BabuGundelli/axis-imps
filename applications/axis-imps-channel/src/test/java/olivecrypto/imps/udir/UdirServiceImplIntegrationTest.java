package olivecrypto.imps.udir;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.concurrent.CountDownLatch;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.channel.resp.UdirChannelRespService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.FinConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ImpsPropertyService;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.util.Util;
import reactor.core.publisher.Mono;

@SpringBootTest
public class UdirServiceImplIntegrationTest {

    @Autowired
    private UdirService udirService; // Use interface to handle proxy

    @MockBean
    private ImpsPropertyService propertyService;

    @MockBean
    private ValidateService validateService;

    @MockBean
    private MessageHandler messageHandler;

    @MockBean
    private FinConnector finConnector;

    @MockBean
    private UdirChannelRespService channelRespService;

    @Test
    void testProcessComplaintRequest_Success() throws InterruptedException, IMPSException {
        // Arrange
        CountDownLatch latch = new CountDownLatch(1); // To wait for async completion
        String bankTxnid = Util.getBankTxnid("AXB");
        try (MockedStatic<Util> utilMock = Mockito.mockStatic(Util.class)) {
            utilMock.when(() -> Util.getBankTxnid("AXB")).thenReturn("txn123");

            RaiseComplaint request = new RaiseComplaint();
            request.txnid=bankTxnid;
            request.request_id = "req123";
            request.mob_service_provider_id = "sp123";
            request.reqTrace = new IMPSReqTrace();
            DeferredResult<Result<String>> deferredResult = new DeferredResult<>();
            
            // Mock dependencies
            when(validateService.verifySeriveProvider(anyString(), any())).thenReturn(new ServiceProviderDto());
            when(propertyService.getPropertyValue(anyString(), anyString())).thenReturn(Mono.just("true"));
            UdirResponse udirResponse = new UdirResponse();
            udirResponse.setTxnid(bankTxnid);
            udirResponse.setAckflag("N");
            when(finConnector.getComplaintResp(any())).thenReturn(udirResponse);

            // Capture ResponseListener to simulate async response
            ArgumentCaptor<ResponseListener<Object>> listenerCaptor = ArgumentCaptor.forClass(ResponseListener.class);
            doNothing().when(messageHandler).subscribe(eq("txn123"), eq(30000L), listenerCaptor.capture());

            // Set up DeferredResult to signal completion
            deferredResult.onCompletion(latch::countDown);

            // Act
            udirService.processComplaintRequest(request, deferredResult);

            // Wait for async completion
         //   assertTrue(latch.await(5, TimeUnit.SECONDS), "Async operation did not complete within 5 seconds");

            // Assert
            verify(messageHandler).subscribe(eq(bankTxnid), eq(30000L), any(ResponseListener.class));
            verify(finConnector).getComplaintResp(request);
            verify(messageHandler).publish(bankTxnid, udirResponse);

            // Simulate response received
            ResponseListener<Object> listener = listenerCaptor.getValue();
            listener.responseReceived(udirResponse);
            verify(channelRespService).send(udirResponse, deferredResult);
        }
    }
}