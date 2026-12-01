package olivecrypto.imps.req.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.enquiry.service.P2AEnquiryService;
import olivecrypto.imps.enquiry.service.P2AFirEnquiryService;
import olivecrypto.imps.enquiry.service.P2PEnquiryService;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Util;

@RestController
@Slf4j
@RequestMapping("/mSwitch")
public class EnquiryController {

	P2AEnquiryService p2AEnquiryService;
	P2PEnquiryService p2pEnquiryService;
	P2AFirEnquiryService p2aFirEnquiryService;
	private final ChannelProperties channelProperties;

	public EnquiryController(P2AEnquiryService p2AEnquiryService, P2PEnquiryService p2pEnquiryService,
			P2AFirEnquiryService p2aFirEnquiryService, ChannelProperties channelProperties) {
		this.p2AEnquiryService = p2AEnquiryService;
		this.p2pEnquiryService = p2pEnquiryService;
		this.p2aFirEnquiryService = p2aFirEnquiryService;
		this.channelProperties = channelProperties;
	}

	@RequestMapping(value = "/impsp2a", params = "REQUEST_TYPE=E", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody DeferredResult<Object> processP2AEnquiry(
			@RequestParam(name = "MOB_SERVICE_PROVIDER_ID") String mobServiceProviderId,
			@RequestParam(name = "REQUEST_ID") String requestId,
			@RequestParam(name = "REQUEST_TYPE") String requestType,
			@RequestParam(name = "REMITTOR_MOBILE_NUMBER") String remittorMobileNumber,
			@RequestParam(name = "REMITTOR_MMID") String remittorMmid,
			@RequestParam(name = "CHECKSUM", required = false) String checksum) {
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2A_TRANSACTION_ENQUIRY");
		DeferredResult<Object> dr = new DeferredResult<>(Long.valueOf(channelProperties.enquiryTimeOut()),
				CommonResp.getDefaultTimeOut(requestId));
		String isEncReq ="false";
		p2AEnquiryService.processP2AEnquiry(mobServiceProviderId, requestId, requestType, remittorMobileNumber,remittorMmid, checksum, reqTrace, dr, isEncReq);
		return dr;
	}

	@RequestMapping(value = "/impsp2p", params = "REQUEST_TYPE=E", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody DeferredResult<Object> processP2PEnquiry(
			@RequestParam(name = "MOB_SERVICE_PROVIDER_ID") String mobServiceProviderId,
			@RequestParam(name = "REQUEST_ID") String requestId,
			@RequestParam(name = "REQUEST_TYPE") String requestType,
			@RequestParam(name = "REMITTOR_MOBILE_NUMBER") String remittorMobileNumber,
			@RequestParam(name = "REMITTOR_MMID") String remittorMmid,
			@RequestParam(name = "CHECKSUM", required = false) String checksum) {
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2P_TRANSACTION_ENQUIRY");
		DeferredResult<Object> dr = new DeferredResult<>(Long.valueOf(channelProperties.enquiryTimeOut()),
				CommonResp.getDefaultTimeOut(requestId));
		String isEncReq ="false";
		p2pEnquiryService.processP2Pnquiry(mobServiceProviderId, requestId, requestType, remittorMobileNumber,remittorMmid, checksum, reqTrace, dr, isEncReq);
		return dr;
	}

	@RequestMapping(value = "/impsp2afir", params = "REQUEST_TYPE=E", method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody DeferredResult<Object> processEnquiry(
			@RequestParam(name = "MOB_SERVICE_PROVIDER_ID") String mobServiceProviderId,
			@RequestParam(name = "REQUEST_ID") String requestId,
			@RequestParam(name = "REQUEST_TYPE") String requestType,
			@RequestParam(name = "REMITTOR_MOBILE_NUMBER") String remittorMobileNumber,
			@RequestParam(name = "REMITTOR_MMID") String remittorMmid,
			@RequestParam(name = "CHECKSUM", required = false) String checksum) {
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2AFIR_TRANSACTION_ENQUIRY");
		DeferredResult<Object> dr = new DeferredResult<>(Long.valueOf(channelProperties.enquiryTimeOut()),
				CommonResp.getDefaultTimeOut(requestId));
		String isEncReq ="false";
		p2aFirEnquiryService.processP2AFirEnquiry(mobServiceProviderId, requestId, requestType, remittorMobileNumber,remittorMmid, checksum, reqTrace, dr, isEncReq);
		return dr;
	}
}
