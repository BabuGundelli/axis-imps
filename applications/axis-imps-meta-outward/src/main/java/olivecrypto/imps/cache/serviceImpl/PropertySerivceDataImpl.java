package olivecrypto.imps.cache.serviceImpl;
 
 
import java.util.List;
 
import org.springframework.stereotype.Service;
  
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cache.service.PropertyServiceData;
import olivecrypto.imps.dao.service.PropertyConfigurationService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.util.Log;
@Service
@Slf4j
public class PropertySerivceDataImpl implements PropertyServiceData {
 
	PropertyConfigurationService propertyConfigService;
	
	public PropertySerivceDataImpl(PropertyConfigurationService propertyConfigService) {
		this.propertyConfigService=propertyConfigService;
	}
	
	@Override
	public List<Object> getAll() {
		List<PropertyConfiguration> list = propertyConfigService.findAll();;
		log.info("PropertyConfiguration details:{}",Log.toJson(list));
		return new java.util.ArrayList<>(list);
	}
	
	@Override
	public String getDetails(String source, String propertyName) {
		PropertyConfiguration propertyConfiguration = propertyConfigService.findProperty(source,propertyName);
		log.debug("propertyConfiguration :{}" ,Log.toJson(propertyConfiguration));
		return propertyConfiguration.getPropertyValue();
	}
	
}