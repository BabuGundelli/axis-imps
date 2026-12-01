package olivecrypto.imps.req.controller;

import java.time.LocalDate;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.CommonRequest;
import olivecrypto.imps.common.FResult;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.ReqChkTxnStatus;
import olivecrypto.imps.udir.UdirResult;
import olivecrypto.imps.udir.UdirService;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.Util;

@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class UdirController {
	
	UdirService udirService;
	ChannelProperties channelProperties;
	boolean encEnable=false;

	public UdirController(UdirService udirService,ChannelProperties channelProperties) {
		this.udirService = udirService;
		this.channelProperties=channelProperties;
	}

	@GetMapping(value = "/udir")
	public String udirtest() {
		return "Welcome to Udir Application Time is " + LocalDate.now();
	}
	
	@PostMapping(value = "/raisecomplaint",produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody DeferredResult<UdirResult<String>> risecomplaint(@RequestBody RaiseComplaint req) {
		log.info("Request landed on mSwitch/raisecomplaint for requestid{}",req.request_id);
		DeferredResult<UdirResult<String>> dr = new DeferredResult<UdirResult<String>>(Long.valueOf(channelProperties.udirTimeOut()), Result.getTimeout());
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		req.reqTrace = new IMPSReqTrace(txnid, "RAISECOMPLAINT");
		udirService.processComplaintRequest(req, dr,txnid,encEnable);
		log.info("Final API Response :{}", Log.toJson(dr));
		return dr;
	}

	@PostMapping(value = "/udir/checkstatus")
	public @ResponseBody DeferredResult<Result<String>> checkstatus(@RequestBody ReqChkTxnStatus reqchk) {
		log.info("Request landed on mSwitch/raisecomplaint/enc for requestid:{}",reqchk.request_id);
		DeferredResult<Result<String>> dr = new DeferredResult<Result<String>>(Long.valueOf(channelProperties.udirTimeOut()), Result.getTimeout());
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		reqchk.reqTrace = new IMPSReqTrace(txnid, "UDIR_CHECKSTATUS");
		udirService.processUdirCheckStatus(reqchk, dr,txnid,encEnable);
		log.info("Final API Response :{}", Log.toJson(dr));
		return dr;
	}
	
	@PostMapping(value = "/raisecomplaint/enc")
	public @ResponseBody DeferredResult<UdirResult<String>> risecomplaintenc(@RequestBody CommonRequest req, HttpServletRequest request) {
		log.info("Request landed on mSwitch/raisecomplaint/enc for requestid{}",req.requestid);
		Result<String> re=new Result< >();
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		encEnable=true;
		 final DeferredResult<UdirResult<String>> dr=new DeferredResult<UdirResult<String>>(Long.valueOf(channelProperties.udirTimeOut()),re);
		try {
			re.setCode("91");
			re.setResult("TImeout");
			udirService.processRaiseRequestenc(req,dr,txnid,encEnable);
			log.debug("Final API Response :{}",Log.toJson(dr));
			return dr;
		} catch (Exception e) {
			log.error("Exception in risecomplaintenc for requestid:{}, details:{}",req.requestid,e);
		}
		return dr;
	}
	
	/*
	 * This API is used for encrypt the plain request used by Olive
	 */
	@PostMapping(value = "/raisecomplaintenc")
	public @ResponseBody DeferredResult<FResult<String>> encrisecomplaint(@RequestBody RaiseComplaint req,HttpServletRequest request) {
		log.info("Request landed on mSwitch/raisecomplaintenc with body :{}", Log.toJson(req), req.request_id);
		FResult<String> re = new FResult<>();
		re.setCode(ChannelRespCode.ISSUER_INOPERATIVE);
		re.setResult(ChannelTraceFields.TIMEOUT);
		final DeferredResult<FResult<String>> dr = new DeferredResult<FResult<String>>(Long.valueOf(channelProperties.udirTimeOut()), re);
		udirService.encrequest(req, dr, false);
		log.debug("Final API Response :{}", Log.toJson(dr));
		return dr;
	}
	
	/*
	 * This API is used for encrypt the plain request used by Olive
	 */
	@PostMapping(value = "/udir/checkstatusenc")
	public @ResponseBody DeferredResult<Result<String>> enccheckstatus(@RequestBody ReqChkTxnStatus req) {
		log.info("Request landed on mSwitch/udir/checkstatusenc with body :{}", Log.toJson(req), req.request_id);
		Result<String> re = new Result<String>();
		final DeferredResult<Result<String>> dr = new DeferredResult<Result<String>>(Long.valueOf(channelProperties.udirTimeOut()), re);
		re.setCode(ChannelRespCode.ISSUER_INOPERATIVE);
		re.setResult(ChannelTraceFields.TIMEOUT);
		udirService.encCheckStatus(req, dr);
		log.debug("Final API Response :{}", Log.toJson(dr));
		return dr;
	}
	
	@PostMapping(value = "/udir/checkstatus/enc")
	public @ResponseBody DeferredResult<Result<String>> checkstatusenc(@RequestBody CommonRequest reqchk) {
		log.info("Request landed on mSwitch/udir/checkstatusenc with body :{}", Log.toJson(reqchk), reqchk.requestid);
		Result<String> timeout = new Result<String>();
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		encEnable=true;
		timeout.setCode("91");
		timeout.setResult("Timed Out");
		final DeferredResult<Result<String>> dr = new DeferredResult<Result<String>>(30000L, timeout);
		udirService.processUdirCheckStatusenc(reqchk, dr,txnid,encEnable);
		return dr;
	}
	
	/**
	 * this api is used to raise the complaint with AES256 payload
	 * @param req
	 * @param channel
	 * @param requestid
	 * @param httpclientreq
	 * @return
	 */
	@PostMapping(value = "/v1/raisecomplaint",produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody DeferredResult<UdirResult<String>> processRaiseComplaint(@RequestBody RaiseComplaint req, @RequestParam(name = "channel", required = true) String channel,
			@RequestParam(required = true, name = "requestid") String requestid, HttpServletRequest httpclientreq) {
		log.info("Request landed on mSwitch/raisecomplaint for requestid{}, request:{}",req.request_id, Log.toJson(req));
		DeferredResult<UdirResult<String>> dr = new DeferredResult<UdirResult<String>>(Long.valueOf(channelProperties.udirTimeOut()), Result.getTimeout());
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		req.reqTrace = new IMPSReqTrace(txnid, "RAISECOMPLAINT");
		udirService.processComplaintRequest(req, dr,txnid,false);
		log.info("Final API Response :{}", Log.toJson(dr));
		return dr;
	}
	/**
	 * this api is used to check the status of the transaction with AES256 payload
	 * @param reqchk
	 * @param channel
	 * @param requestid
	 * @return
	 */
	@PostMapping(value = "/v1/udir/checkstatus")
	public @ResponseBody DeferredResult<Result<String>> processCheckStatus(@RequestBody ReqChkTxnStatus reqchk, @RequestParam(name = "channel", required = true) String channel,
			@RequestParam(required = true, name = "requestid") String requestid) {
		log.info("Request landed on mSwitch/raisecomplaint/enc for requestid{}:req:{}",reqchk.request_id,Log.toJson(reqchk));
		DeferredResult<Result<String>> dr = new DeferredResult<Result<String>>(Long.valueOf(channelProperties.udirTimeOut()), Result.getTimeout());
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		reqchk.reqTrace = new IMPSReqTrace(txnid, "UDIR_CHECKSTATUS");
		udirService.processUdirCheckStatus(reqchk, dr,txnid,false);
		log.info("Final API Response :{}", Log.toJson(dr));
		return dr;
	}
}
