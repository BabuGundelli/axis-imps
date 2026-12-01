package olivecrypto.imps.chub.service;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import olivecrypto.imps.chubservice.OliveAsyncTaskExecutor;

class OliveAsyncTaskExecutorTest {

    private ThreadPoolTaskExecutor taskExecutor;
    private OliveAsyncTaskExecutor executor;

    @BeforeEach
    void setUp() {
        taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(1);
        taskExecutor.setMaxPoolSize(1);
        taskExecutor.setQueueCapacity(10);
        taskExecutor.initialize();

        executor = new OliveAsyncTaskExecutor(taskExecutor, "TEST_EXEC");
    }

    // ---------------- CONSTRUCTOR / GETTER ----------------

    @Test
    void getThreadPoolTaskExecutor_success() {
        assertNotNull(executor.getThreadPoolTaskExecutor());
    }

    // ---------------- EXECUTE (Runnable) ----------------

    @Test
    void execute_runnable_success() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        executor.execute(latch::countDown);

        latch.await();
        assertEquals(0, latch.getCount());
    }

    @Test
    void execute_runnable_exceptionHandled() {
        executor.execute(() -> {
            throw new RuntimeException("Boom");
        });
    }

    @Test
    void execute_withTimeout_success() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);

        executor.execute(latch::countDown, 1000);

        latch.await();
        assertEquals(0, latch.getCount());
    }

    // ---------------- SUBMIT (Runnable) ----------------

    @Test
    void submit_runnable_success() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);

        Future<?> future = executor.submit(latch::countDown);

        future.get();
        assertEquals(0, latch.getCount());
    }

    @Test
    void submit_runnable_exception() {
        Future<?> future = executor.submit(() -> {
            throw new RuntimeException("Error");
        });

        assertThrows(Exception.class, future::get);
    }

    // ---------------- SUBMIT (Callable) ----------------

    @Test
    void submit_callable_success() throws Exception {
        Callable<String> task = () -> "SUCCESS";

        Future<String> future = executor.submit(task);

        assertEquals("SUCCESS", future.get());
    }

    @Test
    void submit_callable_exception() {
        Callable<String> task = () -> {
            throw new RuntimeException("Callable Error");
        };

        Future<String> future = executor.submit(task);

        assertThrows(Exception.class, future::get);
    }

    // ---------------- LIFECYCLE METHODS ----------------

    @Test
    void afterPropertiesSet_success() throws Exception {
        executor.afterPropertiesSet(); // delegates safely
    }

    @Test
    void destroy_success() throws Exception {
        executor.destroy(); // delegates safely
    }

    // ---------------- THREAD DUMP ----------------

    @Test
    void dumpThreadDump_success() {
        executor.dumpThreadDump(); // no assertion, just coverage
    }
}
