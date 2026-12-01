package olivecrypto.imps.channel.resp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.common.Result;
import olivecrypto.imps.udir.UdirResponse;

@ExtendWith(MockitoExtension.class)
public class UdirChannelRespServiceTest {

    @InjectMocks
    private UdirChannelRespService udirChannelRespService;

    @Mock
    private UdirResponse udirResponse;

    @Mock
    private DeferredResult<Result<String>> deferredResult;

    @BeforeEach
    void setUp() {
        udirResponse = new UdirResponse();
        udirResponse.setCode("00");
        udirResponse.setTxnid("AXIfdjskgajsagfhsjh23jhqkg");
        udirResponse.setCode("00");
        udirResponse.setResult("SUCCESS");
        udirResponse.setAckflag("TCC");
        udirResponse.setAdjremarks("Compalint");
    }

    @Test
    void testSend_Successful() {
        // Arrange
        Result<String> expectedResult = new Result<>();
        expectedResult.setData(udirResponse);

        // Act
        udirChannelRespService.send(udirResponse, deferredResult);

        // Assert
        verify(deferredResult, times(1)).setResult(any(Result.class));
        verify(deferredResult).setResult(argThat(result -> result.getData().equals(udirResponse)));
    }

    @Test
    void testSend_NullUdirResponse() {
        // Arrange
        UdirResponse nullResponse = null;
        Result<String> expectedResult = new Result<>();
        expectedResult.setData(null);

        // Act
        udirChannelRespService.send(nullResponse, deferredResult);

        // Assert
        verify(deferredResult, times(1)).setResult(any(Result.class));
        verify(deferredResult).setResult(argThat(result -> result.getData() == null));
    }

    @Test
    void testSend_NullDeferredResult() {
        // Act & Assert
        assertThrows(NullPointerException.class, () -> {
            udirChannelRespService.send(udirResponse, null);
        }, "Should throw NullPointerException when DeferredResult is null");
    }

    @Test
    void testSend_ResultObjectCreation() {
        // Act
        udirChannelRespService.send(udirResponse, deferredResult);

        // Assert
        verify(deferredResult, times(1)).setResult(argThat(result -> {
            assertTrue(result instanceof Result, "Result object should be of type Result");
            assertEquals(udirResponse, result.getData(), "Result data should match the provided UdirResponse");
            return true;
        }));
    }
}