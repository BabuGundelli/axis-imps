package olivecrypto.imps.chubservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
@EnableAsync
public class AsyncConfigChub {
	
	 @Value("${chub-core:200}")
	 private String chubCore;
	 @Value("${chub-max:200}")
	 private String chubMax;
	 @Value("${chub-queue-capacity:2000}")
	 private String chubQueueCapacity;
	 
    @Bean(name="CHUBEx",destroyMethod="destroy")
    public OliveAsyncTaskExecutor getAsyncChubExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(Integer.parseInt(chubCore));
        executor.setMaxPoolSize(Integer.parseInt(chubMax));
        executor.setQueueCapacity(Integer.parseInt(chubQueueCapacity));
        executor.setThreadNamePrefix("CHUBEx-");
        executor.initialize();
        return new OliveAsyncTaskExecutor(executor,"CHUBEx");
    }
    
}