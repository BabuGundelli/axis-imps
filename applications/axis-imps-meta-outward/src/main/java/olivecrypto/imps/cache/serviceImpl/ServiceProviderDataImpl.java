package olivecrypto.imps.cache.serviceImpl;
 
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.google.gson.Gson;
 
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cache.service.ServiceProviderData;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.mapper.ServiceProviderMapper;
@Service
@Slf4j
public class ServiceProviderDataImpl implements ServiceProviderData {
 
 
	ServiceProviderService serviceProviderService;
	ServiceProviderMapper serviceProviderMapper;
	
	public ServiceProviderDataImpl(ServiceProviderService serviceProviderService,ServiceProviderMapper serviceProviderMapper) {
		this.serviceProviderService=serviceProviderService;
		this.serviceProviderMapper=serviceProviderMapper;
	}
	
	@Override
	public List<Object> getAllServiceProvoders() {
		
	    List<ServiceProvider> list = serviceProviderService.findAll();
	    log.debug("ServiceProvider details :{} ", new Gson().toJson(list));
	    return new java.util.ArrayList<>(list);
	}
 
	@Override
	public olivecrypto.imps.domain.ServiceProvider getServiceProvider(String mspid) {
	    var serviceProvider = serviceProviderService.getByMSPId(mspid);
	    log.info("serviceProvider :{}", new Gson().toJson(serviceProvider));
	    return serviceProvider;
	}
 
}