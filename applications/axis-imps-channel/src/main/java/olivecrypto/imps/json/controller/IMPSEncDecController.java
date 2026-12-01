package olivecrypto.imps.json.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.benenamelookup.CommonVo;
import olivecrypto.imps.external.service.ImpsPropertyService;
import olivecrypto.imps.external.service.ServiceProviderService;
import olivecrypto.imps.util.CryptoUtil;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.vo.OutwardRequest;

@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class IMPSEncDecController {

	ServiceProviderService serviceProviderService;
	ImpsPropertyService impsPropertyService;

	/**
	 * @param serviceProviderService
	 * @author BabuGundelli
	 */
	public IMPSEncDecController(ServiceProviderService serviceProviderService, ImpsPropertyService impsPropertyService) {
		this.serviceProviderService = serviceProviderService;
		this.impsPropertyService = impsPropertyService;
	}

	@PostMapping(value = "/imps/enc", consumes = MediaType.APPLICATION_JSON_VALUE, produces = "application/json")
	public CommonVo getEncryptedP2AEncReq(@RequestBody OutwardRequest req, HttpServletRequest httpServletRequest,
			@RequestParam(name = "channel") String channel, @RequestParam(name = "requesttype") String requesttype)
			throws Exception {
		String encKey = serviceProviderService.getServiceProviderByMspId(channel).block().getApienckey();
		log.info("enckey:{}, channel:{}", encKey, channel);
		if(encKey==null || channel==null)
			return null;
		CommonVo vo = new CommonVo();
		vo.setPayload(CryptoUtil.encrypt(Log.toJson(req), encKey));
		vo.setRequestid(req.requestid);
		return vo;
	}
	
	@PostMapping(value = "/imps/dec", consumes = MediaType.TEXT_PLAIN_VALUE, produces = "application/json")
	public String getDecryptedReq(@RequestBody String req, HttpServletRequest httpServletRequest, @RequestParam(name = "channel") String channel) throws Exception {
		String decKey = serviceProviderService.getServiceProviderByMspId(channel)
				.block().getApienckey();
		req = req.replaceAll("\\s", "");
		return CryptoUtil.decrypt(req, decKey);
	}
	
	@GetMapping(value = "/imps/getChannelEncKey")
	public String getChannelEncKey() {
		String key = CryptoUtil.getChannelKey();
		log.debug("IMPS CHANNEL KEY:{}", key);
		return "IMPS CHANNEL KEY "+key;
	}
	/**
	 * 
	 * @param req
	 * @param httpServletRequest
	 * @param channel
	 * @param requestid
	 * @return
	 * @throws Exception
	 * this api is used to encrypt the request payload for udir complaint and checkstatus requests. It takes the request object, channel, and requestid as parameters and returns a CommonVo object containing the encrypted payload and requestid.
	 */
	@PostMapping(value = "/encrypt/util", consumes = MediaType.APPLICATION_JSON_VALUE, produces = "application/json")
	public CommonVo getEncryptedUdirReq(@RequestBody Object req, HttpServletRequest httpServletRequest,
			@RequestParam(name = "channel") String channel, @RequestParam(name = "requestid") String requestid)
			throws Exception {
		String encKey = serviceProviderService.getServiceProviderByMspId(channel).block().getApienckey();
		log.info(" enckey:{}, channel:{}", encKey, channel);
		if(encKey==null || channel==null)
			return null;
		CommonVo vo = new CommonVo();
		vo.setPayload(CryptoUtil.encrypt(Log.toJson(req), encKey));
		vo.setRequestid(requestid);
		return vo;
	}
}