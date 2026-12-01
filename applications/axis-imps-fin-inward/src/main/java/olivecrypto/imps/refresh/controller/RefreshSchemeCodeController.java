package olivecrypto.imps.refresh.controller;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.SchemeCodesService;

/**
 * this controller was only intended for axis bank to refresh the schemcodes, thats why it was in bank layer module
 */

@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class RefreshSchemeCodeController {
	
	SchemeCodesService schemeCodesService;
	
	RefreshSchemeCodeController(@Nullable SchemeCodesService schemeCodesService){
		this.schemeCodesService = schemeCodesService;
	}
	
	@GetMapping("/imps/refreshall/schemeCodes")
	public String refreshAllpropertyconfig() {
		try {
			log.info("/imps/refreshAll api is called to refresh the RefreshSchemeCodes");
			schemeCodesService.refreshAll();
			return "SCHEMECODES REFRESHED SUCCESSFULLY :)";
		} catch (Exception e) {
			log.error("SCHEMECODES REFRESH FAILED:{}",e.getMessage());
			return "SCHEMECODES REFRESH FAILED";
		}
	}
	
}
