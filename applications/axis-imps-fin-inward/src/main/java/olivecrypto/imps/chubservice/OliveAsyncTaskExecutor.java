package olivecrypto.imps.chubservice;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

public class OliveAsyncTaskExecutor implements AsyncTaskExecutor,
        InitializingBean, DisposableBean {
	
//	@Value("${threadsize}")
//	public String threadsize;
//	
//	@Value("${queuesize}")
//	public String queuesize;
//	
//	@Value("${threaddump}")
//	public String threaddump;
	

    private Logger log = LoggerFactory.getLogger("olive_thread_pool");

    private final ThreadPoolTaskExecutor executor;
    private String name;

    public OliveAsyncTaskExecutor(ThreadPoolTaskExecutor executor,String name) {
        this.executor = executor;
        this.name=name;
    }

    public ThreadPoolTaskExecutor getThreadPoolTaskExecutor(){
    	return  executor;
    }
    @Override
    public void execute(Runnable task) {
        //executor.execute(task);
    	executor.execute(createWrappedRunnable(task));
    }

    @Override
    public void execute(Runnable task, long startTimeout) {
        executor.execute(createWrappedRunnable(task), startTimeout);
    }

    private <T> Callable<T> createCallable(final Callable<T> task) {
    	final long startTime = System.currentTimeMillis();
    	Callable<T> callable=new Callable<T>() {
 			@Override
			public T call() throws Exception {
				 try {
					    final long queueDuration = System.currentTimeMillis() - startTime;
	                    log.info("Name {} Task {} spent {}ms in queue",name, task, queueDuration);
		                return task.call();
		         } catch (Exception e) {
		                handle(e);
		                throw e;
		         }
			}
		};
		return callable;
    }

    private Runnable createWrappedRunnable(final Runnable task) {
    	final long startTime = System.currentTimeMillis();
        Runnable r=new Runnable() {
	 		@Override
			public void run() {
				 try {
					 
					    final long queueDuration = System.currentTimeMillis() - startTime;
					    if(queueDuration>10)
	                    log.info("Name {} ,Task {} spent {}ms in queue",name, task, queueDuration);
	                    final long runstartTime = System.currentTimeMillis();
		                task.run();
		                final long outTime = System.currentTimeMillis() - runstartTime;
		                if(outTime>30000){
		                	log.info("name {} ,Task {} executed {}ms ",name, task, outTime);
		                }
		            } catch (Exception e) {
		                handle(e);
		         }
 			}
		};
		return r;
    	/*return () -> {
            try {
                task.run();
            } catch (Exception e) {
                handle(e);
            }
        };*/
    }

    protected void handle(Exception e) {
        log.error("Caught async exception", e);
    }
    /**
     * Verify Health every 3 min.
     */
    //@Scheduled(fixedRate= 3*60*1000)
    /*@Scheduled(fixedRate= 30*1000)
    public void hypervisor() {
    	int active= executor.getActiveCount();
    	int queueSize=executor.getThreadPoolExecutor().getQueue().size();
//        long completed= executor.getThreadPoolExecutor().getCompletedTaskCount();
//        long tasks= executor.getThreadPoolExecutor().getTaskCount();
         
        // Reset stalled threads, one at a time to avoid too wide transactions
        if(active>Integer.valueOf(threadsize)) {
        	log.warn("TaskExecutors  {} , {}",executor.getThreadNamePrefix(),executor.getThreadPoolExecutor().toString());
        }
        if((queueSize >= Integer.valueOf(queuesize) )&& Boolean.valueOf(threaddump)==true) {
        	dumpThreadDump();
        }
        
    }*/
    @Override
    public Future<?> submit(Runnable task) {
        return executor.submit(createWrappedRunnable(task));
    }

    @Override
    public <T> Future<T> submit(Callable<T> task) {
        return executor.submit(createCallable(task));
    }

    @Override
    public void destroy() throws Exception {
        if (executor instanceof DisposableBean) {
            DisposableBean bean = (DisposableBean) executor;
            bean.destroy();
        }
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        if (executor instanceof InitializingBean) {
            InitializingBean bean = (InitializingBean) executor;
            bean.afterPropertiesSet();
        }
    }
    
    
    public void  dumpThreadDump() {
        ThreadMXBean threadMxBean = ManagementFactory.getThreadMXBean();
        for (ThreadInfo ti : threadMxBean.dumpAllThreads(true, true)) {
        	log.info(ti.toString());
        }
    }
}
