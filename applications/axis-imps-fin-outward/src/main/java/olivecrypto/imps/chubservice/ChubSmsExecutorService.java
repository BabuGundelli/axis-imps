package olivecrypto.imps.chubservice;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ChubSmsExecutorService {
	

	@Autowired
	@Lazy
	MQueueService mQueueService;
	
	@Value("${chub-queue-capacity:2000}")
	 private int chubQueueCapacity;
	
	private final Map<String, OliveAsyncTaskExecutor> executorMap;
	
	 @Autowired
	    public ChubSmsExecutorService(Map<String, OliveAsyncTaskExecutor> executorMap) {
	       this.executorMap = executorMap;
	  }
	
	
	@Async(value = "CHUBEx")
	public void processChubSms(String line) {
		log.info("Validating the active thread count of CHUBEx Executors");

		if (!isChubExecutorsAvailable("CHUBEx")) {
			return;
		} else {
			// If the active thread count is within limits, send the message to the queue.
			mQueueService.sendMsgWithMQ(line);
			return;
		}
	}
	
	
	public boolean isChubExecutorsAvailable(String executorName) {
        try {
			if (executorMap.containsKey(executorName)) {
			    int queueSize = executorMap.get(executorName).getThreadPoolTaskExecutor().getThreadPoolExecutor().getQueue().size();
			    int activeCount = executorMap.get(executorName).getThreadPoolTaskExecutor().getActiveCount();
			    int queueCapacity = chubQueueCapacity;
				log.info("Executor name:{}, Queue Size:{}, activeCount:{},  queueCapacity:{}",executorName,queueSize,activeCount,queueCapacity);
			    if(queueSize > queueCapacity/2) {
				log.info("As CHUBEx executor activeCount:{} is more than 50% of queueCapacity:{} so stoping sms ",activeCount,queueCapacity);
			    return false;
			    } else {
					log.info("CHUBEx executor activeCount:{}  queueCapacity:{} is normal, so sending sms",activeCount,queueCapacity);
				}
			    return true;
			} else {
				log.info("Executor with name:{} is not found",executorName);
			}
		} catch (Exception e) {
			log.error("Exception in isChubExecutorsAvailable :{} ",e);
		}
		return true;
    }

}