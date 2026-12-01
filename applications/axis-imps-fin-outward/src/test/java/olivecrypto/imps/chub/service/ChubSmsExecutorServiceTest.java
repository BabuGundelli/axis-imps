package olivecrypto.imps.chub.service;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.chubservice.ChubSmsExecutorService;
import olivecrypto.imps.chubservice.MQueueService;
import olivecrypto.imps.chubservice.OliveAsyncTaskExecutor;

@ExtendWith(MockitoExtension.class)
class ChubSmsExecutorServiceTest {

    @Mock
    private MQueueService mQueueService;

    private ChubSmsExecutorService service;

    private OliveAsyncTaskExecutor oliveExecutor;

    @BeforeEach
    void setUp() {

        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(1);
        taskExecutor.setMaxPoolSize(1);
        taskExecutor.setQueueCapacity(10);
        taskExecutor.initialize();

        oliveExecutor = new OliveAsyncTaskExecutor(taskExecutor, "CHUBEx");

        Map<String, OliveAsyncTaskExecutor> executorMap = new HashMap<>();
        executorMap.put("CHUBEx", oliveExecutor);

        service = new ChubSmsExecutorService(executorMap);

        ReflectionTestUtils.setField(service, "mQueueService", mQueueService);
        ReflectionTestUtils.setField(service, "chubQueueCapacity", 10);
    }

    // ------------------ SUCCESS PATH ------------------
    @Test
    void processChubSms_executorAvailable_sendMessage() {

        service.processChubSms("TEST_SMS");

        verify(mQueueService, times(1)).sendMsgWithMQ("TEST_SMS");
    }

    // ------------------ QUEUE > 50% ------------------
    @Test
    void isChubExecutorsAvailable_queueMoreThanHalf_returnsFalse() {

        ThreadPoolExecutor executor =
                oliveExecutor.getThreadPoolTaskExecutor().getThreadPoolExecutor();

        // Fill queue > 50%
        for (int i = 0; i < 6; i++) {
            executor.getQueue().add(() -> {});
        }

        boolean result = service.isChubExecutorsAvailable("CHUBEx");

        assertFalse(result);
    }

    // ------------------ EXECUTOR NOT FOUND ------------------
    @Test
    void isChubExecutorsAvailable_executorNotFound_returnsTrue() {

        boolean result = service.isChubExecutorsAvailable("UNKNOWN");

        assertTrue(result);
    }

    // ------------------ EXCEPTION PATH ------------------
    @Test
    void isChubExecutorsAvailable_exception_returnsTrue() {

        OliveAsyncTaskExecutor badExecutor = mock(OliveAsyncTaskExecutor.class);
        when(badExecutor.getThreadPoolTaskExecutor())
                .thenThrow(new RuntimeException("Boom"));

        Map<String, OliveAsyncTaskExecutor> map = new HashMap<>();
        map.put("CHUBEx", badExecutor);

        ChubSmsExecutorService svc = new ChubSmsExecutorService(map);
        ReflectionTestUtils.setField(svc, "chubQueueCapacity", 10);

        boolean result = svc.isChubExecutorsAvailable("CHUBEx");

        assertTrue(result);
    }

    // ------------------ QUEUE FULL → SMS NOT SENT ------------------
    @Test
    void processChubSms_executorBusy_doesNotSendMessage() {

        ThreadPoolExecutor executor =
                oliveExecutor.getThreadPoolTaskExecutor().getThreadPoolExecutor();

        for (int i = 0; i < 6; i++) {
            executor.getQueue().add(() -> {});
        }

        service.processChubSms("TEST_SMS");

        verify(mQueueService, never()).sendMsgWithMQ(anyString());
    }
}
