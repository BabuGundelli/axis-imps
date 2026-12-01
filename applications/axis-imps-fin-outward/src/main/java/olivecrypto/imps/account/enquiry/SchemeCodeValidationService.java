package olivecrypto.imps.account.enquiry;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
/*
 * Handles scheme code extraction and classification for account type validation.
 * Uses configured NRE/NRO schemes and delegates validation to AccTypeValidationService.
 */
@Service
@Slf4j
public class SchemeCodeValidationService {
	private Set<String> nreNroSet;
	PropertyService propertyService;
	AccTypeValidationService accTypeService;
	
	public SchemeCodeValidationService(PropertyService propertyService,AccTypeValidationService accTypeService) {
		this.propertyService = propertyService;
		this.accTypeService = accTypeService;
	}

	@PostConstruct
	public void loadNreNroSchemes() {
		String nreAndnro = propertyService.findBySourceAndPropertyName("nre.nro", "schemcode").getPropertyValue();
		nreNroSet = Arrays.stream(nreAndnro.split(",")).map(String::trim).collect(Collectors.toSet());
		log.info("Loaded NRE/NRO scheme codes: {}", nreNroSet);
	}
	// Identifies NRE/NRO or normal scheme and validates account type
	public String accountTypeCheck(IMPSReqTrace trace, String[] nameAndSchema) {
		try {
			String schemeCode = nameAndSchema[0].trim();
			if (nreNroSet.contains(schemeCode)) {
				log.info("{}::{} NRE/NRO Account identified schemecode:{}",trace.txnId,trace.apiName,schemeCode);
				trace.contextMap.put("SCHEMTYPE", schemeCode);
			} else {
				schemeCode = nameAndSchema[2].substring(0, 3);
				trace.contextMap.put("SCHEMTYPE", schemeCode);
			}
			return accTypeService.accountTypeValidations(schemeCode, trace);
		}catch (Exception e) {
			log.error("{}::{} Exception while Account Type Validation ",trace.txnId,trace.apiName);
		}
		return null;
	}
}
