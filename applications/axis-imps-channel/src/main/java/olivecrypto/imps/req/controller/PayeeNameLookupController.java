package olivecrypto.imps.req.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.benelookup.service.BenelookupService;
import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.benenamelookup.CommonVo;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.Util;

@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class PayeeNameLookupController {


	BenelookupService benelookupService;
	private final ChannelProperties channelProperties;
	
	public PayeeNameLookupController(BenelookupService benelookupService,ChannelProperties channelProperties) {
		this.benelookupService=benelookupService;
		this.channelProperties=channelProperties;
	}
	
	@PostMapping(value = "/payeelookup")
	public @ResponseBody DeferredResult<Result<String>> getpayeename(@RequestBody CommonVo req) {
		log.info("Request landed on /mSwitch/payeelookup with body:{}",Log.toJson(req));
		Result<String> re = new Result<>();
		re.setCode(ChannelRespCode.ISSUER_INOPERATIVE);
		re.setDescription(ChannelTraceFields.TIMEOUT);
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		req.impsReqTrace = new IMPSReqTrace(txnid, "BENENAMELOOKUP");
		final DeferredResult<Result<String>> dr = new DeferredResult<Result<String>>(Long.valueOf(channelProperties.benelookupTimeout()), re);
		benelookupService.processRequest(req, dr);
		return dr;
	}
	
	@PostMapping(value = "/payeelookupenc")
	public @ResponseBody DeferredResult<Result<String>> encry(@RequestBody BeneLookUpRequest req) {
		log.debug("Request landed on /mSwitch/payeelookupenc with body:{}",Log.toJson(req));
		IMPSReqTrace reqTrace = new IMPSReqTrace(req.requestid, "BENENAMELOOKUP");
		Result<String> re = new Result<>();
		re.setCode(ChannelRespCode.ISSUER_INOPERATIVE);
		re.setResult(ChannelTraceFields.TIMEOUT);
		final DeferredResult<Result<String>> dr = new DeferredResult<Result<String>>(Long.valueOf(channelProperties.benelookupTimeout()), re);
		benelookupService.processRequestenc(req, dr,reqTrace);
		return dr;
	}
	
	/**
	 * This method is used to process the payee name lookup request with AES256 payload
	 * @param req BeneLookUpRequest object containing the request details.
	 * @param channel The channel through which the request is made.
	 * @param requestid The unique request ID for tracking.
	 * @return DeferredResult containing the Result object with the response.
	 */
	@PostMapping(value = "/v1/payeelookup")
	public @ResponseBody DeferredResult<Result<String>> processBnlpReq(@RequestBody BeneLookUpRequest req,  @RequestParam(name = "channel", required = true) String channel,
			@RequestParam(required = true, name = "requestid") String requestid) {
		log.info("Request landed on /mSwitch/payeelookup with body:{}",Log.toJson(req));
		Result<String> re = new Result<>();
		re.setCode(ChannelRespCode.ISSUER_INOPERATIVE);
		re.setDescription(ChannelTraceFields.TIMEOUT);
		req.txnid = Util.getBankTxnid(channelProperties.bankname());
		req.impsReqTrace = new IMPSReqTrace(req.txnid, "BENENAMELOOKUP");
		String enc_req = "true";
		final DeferredResult<Result<String>> dr = new DeferredResult<Result<String>>(Long.valueOf(channelProperties.benelookupTimeout()), re);
		benelookupService.processRequest(req, dr, req.impsReqTrace, enc_req);
		return dr;
	}
}
