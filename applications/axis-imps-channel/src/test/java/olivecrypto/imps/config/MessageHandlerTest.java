package olivecrypto.imps.config;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.timeout;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ExtendWith(MockitoExtension.class)
public class MessageHandlerTest {

    private static final Logger logger = LoggerFactory.getLogger(MessageHandlerTest.class);

    private MessageHandler messageHandler;

    @Mock
    private ResponseListener responseListener;

    private ScheduledExecutorService scheduledExecutorService;

    @BeforeEach
    void setUp() {
        scheduledExecutorService = Executors.newScheduledThreadPool(1);
        messageHandler = new MessageHandler(scheduledExecutorService);
    }

    @Test
    void testSubscribeAndPublish_Success() {
        // Arrange
        String key = "testKey";
        String message = "testMessage";
        long timeout = 1000; // 1 second

        // Act
        messageHandler.subscribe(key, timeout, responseListener);
        messageHandler.publish(key, message);

        // Assert
        verify(responseListener, timeout(2000)).responseReceived(message);
        verify(responseListener, never()).expired();
    }

    @Test
    void testSubscribeAndTimeout() throws InterruptedException {
        // Arrange
        String key = "testKey";
        long timeout = 100; // 100ms for quick test

        // Act
        messageHandler.subscribe(key, timeout, responseListener);
        Thread.sleep(200); // Wait for timeout to trigger

        // Assert
        verify(responseListener, timeout(1000)).expired();
        verify(responseListener, never()).responseReceived(any());
    }

    @Test
    void testSubscribe_NullKey() {
        // Arrange
        String key = null;
        long timeout = 1000;

        // Act
       messageHandler.subscribe(key, timeout, responseListener);

         }

    @Test
    void testSubscribe_NullListener() {
        // Arrange
        String key = "testKey";
        long timeout = 1000;

        // Act
        messageHandler.subscribe(key, timeout, null);

        verify(responseListener, never()).responseReceived(any());
        verify(responseListener, never()).expired();
    }

    @Test
    void testPublish_NoListener() {
        // Arrange
        String key = "testKey";
        String message = "testMessage";

        // Act
      messageHandler.publish(key, message);

        verify(responseListener, never()).responseReceived(any());
        verify(responseListener, never()).expired();
    }

    @Test
    void testPublish_LateResponse() {
        // Arrange
        String key = "testKey";
        String message = "testMessage";
        long timeout = 100;

        // Act
        messageHandler.subscribe(key, timeout, responseListener);
        try {
            Thread.sleep(200); // Wait for timeout
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
         messageHandler.publish(key, message);

        verify(responseListener, timeout(1000)).expired();
        verify(responseListener, never()).responseReceived(any());
    }

    @Test
    void testPublish_WithException() {
        // Arrange
        String key = "testKey";
        String message = "testMessage";
        messageHandler.subscribe(key, 1000, responseListener);
        doThrow(new RuntimeException("Test exception")).when(responseListener).responseReceived(any());

        // Act
     messageHandler.publish(key, message);

        verify(responseListener, times(1)).responseReceived(message);
        verify(responseListener, never()).expired();
    }

    @Test
    void testMultipleSubscriptions() {
        // Arrange
        String key1 = "key1";
        String key2 = "key2";
        String message1 = "message1";
        String message2 = "message2";
        ResponseListener listener1 = mock(ResponseListener.class);
        ResponseListener listener2 = mock(ResponseListener.class);

        // Act
        messageHandler.subscribe(key1, 1000, listener1);
        messageHandler.subscribe(key2, 1000, listener2);
        messageHandler.publish(key1, message1);
        messageHandler.publish(key2, message2);

        // Assert
        verify(listener1, timeout(2000)).responseReceived(message1);
        verify(listener2, timeout(2000)).responseReceived(message2);
        verify(listener1, never()).expired();
        verify(listener2, never()).expired();
    }

    @Test
    void testCancelTimeout() {
        // Arrange
        String key = "testKey";
        long timeout = 1000;
        messageHandler.subscribe(key, timeout, responseListener);

        // Act
        messageHandler.publish(key, "testMessage");

        // Assert
        verify(responseListener, timeout(2000)).responseReceived("testMessage");
        verify(responseListener, never()).expired();
    }
}