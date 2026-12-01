package olivecrypto.imps.chub.service;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import olivecrypto.imps.chubservice.AsyncConfigChub;
import olivecrypto.imps.chubservice.OliveAsyncTaskExecutor;

import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@ExtendWith(SpringExtension.class)
@Import(AsyncConfigChub.class)
@TestPropertySource(properties = {
        "chub-core=10",
        "chub-max=20",
        "chub-queue-capacity=500"
})
class AsyncConfigChubTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    void getAsyncChubExecutor_success() {

        OliveAsyncTaskExecutor asyncExecutor =
                applicationContext.getBean("CHUBEx", OliveAsyncTaskExecutor.class);

        assertNotNull(asyncExecutor);

        ThreadPoolTaskExecutor executor =
                (ThreadPoolTaskExecutor) asyncExecutor.getThreadPoolTaskExecutor();

        assertNotNull(executor);
        assertEquals(10, executor.getCorePoolSize());
        assertEquals(20, executor.getMaxPoolSize());
        assertEquals(500, executor.getThreadPoolExecutor().getQueue().remainingCapacity()
                + executor.getThreadPoolExecutor().getQueue().size());

        assertTrue(executor.getThreadNamePrefix().startsWith("CHUBEx-"));
    }
}
