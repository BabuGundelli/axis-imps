package olivecrypto.imps.config;
 
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
 
@Configuration
public class WebConfig implements WebMvcConfigurer {
 
    private final RequestValidationInterceptor requestValidationInterceptor;
 
    public WebConfig(RequestValidationInterceptor interceptor) {
        this.requestValidationInterceptor = interceptor;
    }
 
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(requestValidationInterceptor)
                .addPathPatterns("/mSwitch/**");
    }
}