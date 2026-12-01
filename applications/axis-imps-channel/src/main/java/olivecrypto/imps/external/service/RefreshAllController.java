package olivecrypto.imps.external.service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class RefreshAllController {

	private final ImpsPropertyService impsPropertyService;
	private final ServiceProviderService serviceProviderService;

	public RefreshAllController(ImpsPropertyService impsPropertyService,ServiceProviderService serviceProviderService) {
		this.impsPropertyService = impsPropertyService;
		this.serviceProviderService = serviceProviderService;
	}

	//Properties Refresh
	@GetMapping("/refreshall/propertyconfig")
	public String refreshAllPropertyConfig() {
		log.info("RefreshAll PropertyConfig API called");
		impsPropertyService.reloadFromDb();
		return "PROPERTY CONFIG RELOADED FROM DB SUCCESSFULLY";
	}

	//For ServiceProvider Refresh
	@GetMapping("/refreshall/serviceprovider")
	public String refreshAllServiceProvider() {
		log.info("RefreshAll ServiceProvider API called");
		serviceProviderService.refreshAllFromDb();
		return "SERVICE PROVIDER RELOADED FROM DB SUCCESSFULLY";
	}
}
