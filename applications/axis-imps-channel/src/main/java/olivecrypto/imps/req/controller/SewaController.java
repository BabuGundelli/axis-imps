package olivecrypto.imps.req.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import olivecrypto.imps.external.service.ImpsPropertyService;
import olivecrypto.imps.util.AESUtil;

@RestController
@RequestMapping("/mSwitch")
public class SewaController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	ImpsPropertyService propertyService;

	public SewaController(ImpsPropertyService propertyService) {
		this.propertyService = propertyService;
	}

	@RequestMapping(value = "/home/enc", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String getenc(@RequestParam("username") String username,@RequestParam("password") String password) {
		log.info("/home/enc request username :{} and password :{}", username, password);
		String publickey = propertyService.getPropertyValue("sewa", "key").block();
		String encusername = AESUtil.encryptAES128(username, publickey);
		String encpwd = AESUtil.encryptAES128(password, publickey);
		return "username: " + encusername + " password : " + encpwd;
	}

}
