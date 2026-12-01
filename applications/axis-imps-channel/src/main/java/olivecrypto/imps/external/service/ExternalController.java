package olivecrypto.imps.external.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.Generated;
import olivecrypto.imps.dto.PropertyConfigurationDto;
import olivecrypto.imps.dto.ServiceProviderDto;
import reactor.core.publisher.Mono;

@RestController
public class ExternalController {
  @Generated
  private static final Logger log = LoggerFactory.getLogger(olivecrypto.imps.external.service.ExternalController.class);
  
  @Autowired
  ServiceProviderService serviceProviderService;
  
  @Autowired
  ImpsPropertyService impsPropertyService;
  
  @GetMapping({"/getServiceProvider"})
  public Mono<List<ServiceProviderDto>> getServiceProviderDetails() {
    log.info("/getdetails endpoint called");
    return this.serviceProviderService.fetchAllServiceProviders()
      .then(Mono.defer(() -> Mono.just(List.copyOf(this.serviceProviderService.getDataCache().values()))))
      .doOnNext(providers -> log.info("Retrieved {} service providers", Integer.valueOf(providers.size())));
  }
  
  @GetMapping({"/getdetails"})
  public List<PropertyConfigurationDto> getpropertyDetails() {
    log.info("/getdetails endpoint called");
    return this.impsPropertyService.getAll();
  }
}
