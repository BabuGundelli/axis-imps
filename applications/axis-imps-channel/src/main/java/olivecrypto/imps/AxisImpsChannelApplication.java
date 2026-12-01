package olivecrypto.imps;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableAsync;
import olivecrypto.imps.util.ChannelProperties;

@SpringBootApplication
@EnableAsync
@EnableConfigurationProperties(ChannelProperties.class)
public class AxisImpsChannelApplication{

	public static void main(String[] args) {
		SpringApplication.run(AxisImpsChannelApplication.class, args);
	}

	

}
