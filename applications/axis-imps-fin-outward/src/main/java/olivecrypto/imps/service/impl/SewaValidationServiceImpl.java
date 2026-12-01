package olivecrypto.imps.service.impl;


import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.service.SewaValidationService;
import olivecrypto.imps.util.AESUtil;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.SewaVo;

/*
 * This class is used to validate the username and password for Sewa service. 
 * It decrypts the username and password using AES encryption and compares it with the values stored in the database. 
 * If the credentials are valid, it returns "IMPS SWITCH" else it returns "INVALID CREDENTIALS". 
 * In case of any exception, it returns "ERROR".
 */
@Slf4j
@Service
public class SewaValidationServiceImpl implements SewaValidationService{

	PropertyService propertyService	;
	String cusern;
	String cpassword;
	String publickey;
	
	public SewaValidationServiceImpl(PropertyService propertyService) {
		this.propertyService=propertyService;
	}
	
	@PostConstruct
	public void init() {
		 cusern = propertyService.findBySourceAndPropertyName("sewa", "username").getPropertyValue();
		 cpassword =propertyService.findBySourceAndPropertyName("sewa", "password").getPropertyValue();
		 publickey =propertyService.findBySourceAndPropertyName("sewa", "key").getPropertyValue();
	}

	@Override
	public String processSewa(String username, String password) {
		log.info("Sewa request process username:{} and password:{}", username, password);
		try {
			username = username.trim().replaceAll("\\s", "");
			password = password.trim().replaceAll("\\s", "");
			String user = AESUtil.decryptAES128(username, publickey);
			String pwd = AESUtil.decryptAES128(password, publickey);
			SewaVo swenc = new SewaVo(username, password);
			log.info("Encryption request: {}", Log.toJson(swenc));
			SewaVo swe = new SewaVo(user, pwd);
			log.info("Plain request: {}", Log.toJson(swe));
			if (cusern.equalsIgnoreCase(user) && cpassword.equalsIgnoreCase(pwd)) {
				log.info("Returning response: IMPS SWITCH");
				return "IMPS SWITCH";
			} else {
				log.info("Username and Password do not match.");
				return "INVALID CREDENTIALS";
			}
		} catch (Exception e) {
			log.error("Exception in SewaValidationService details: {}", e.getMessage(), e);
			return "ERROR";
		}
	}

}
