package olivecrypto.imps.refresh.controller;

import org.springframework.cloud.context.scope.refresh.RefreshScope;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.ImpsHeadersService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.data.service.SchemeCodesService;

@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class RefreshConfigController {

	private final PropertyService propertyService;
    private final RefreshScope refreshScope;
    SchemeCodesService schemeCodesService;
    private final ImpsHeadersService headersService;
	
	RefreshConfigController(@Nullable PropertyService propertyService, RefreshScope refreshScope,SchemeCodesService schemeCodesService, @Nullable ImpsHeadersService headersService) {
		this.propertyService = propertyService;
        this.refreshScope = refreshScope;
        this.schemeCodesService=schemeCodesService;
        this.headersService = headersService;
	}

	@GetMapping("/imps/refreshall/configurations")
	public String refreshAllpropertyconfig() {
		try {
			log.info("/imps/refresh COnfigurations api is called to refresh the configured beans");
			propertyService.refreshAll();
			refreshScope.refresh("sslChubTemplate");
			refreshScope.refresh("sslGpsTemplate");
			refreshScope.refresh("chubTemplate");
			return "MQ Beans Refreshed Successfully";
		} catch (Exception e) {
			log.error("failed to reinitiate the beans:{}", e.getMessage());
			return "REFRESHING MQ BEANS FAILED";
		}
	}
	

	@GetMapping("/imps/refreshall/schemeCodes")
	public String refreshAllschemeCodes() {
		try {
			log.info("/imps/refreshAll api is called to refresh the RefreshSchemeCodes");
			schemeCodesService.refreshAll();
			return "SCHEMECODES REFRESHED SUCCESSFULLY :)";
		} catch (Exception e) {
			log.error("SCHEMECODES REFRESH FAILED:{}",e.getMessage());
			return "SCHEMECODES REFRESH FAILED";
		}
	}
	
	@GetMapping("imps/refreshall/impsheaders")
	public String refreshAllImpsHeaders() {
		try {
			log.info("/imps/refresh/impsheaders imps gps headers api is called to refresh header keys");
			headersService.refreshAll();
			return "REFRESHING IMPSHEADERS SUCCESSS";
		} catch (Exception e) {
			log.error("imps/refreshall/impsheaders has been encountered error :{}", e.getMessage());
			return "REFRESHING IMPSHEADERS FAILED";
		}
	}
}
