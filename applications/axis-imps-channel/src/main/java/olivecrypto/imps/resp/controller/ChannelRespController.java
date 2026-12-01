package olivecrypto.imps.resp.controller;
 
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.benelookup.service.BenelookupService;
import olivecrypto.imps.benenamelookup.BeneLookUpResponse;
import olivecrypto.imps.checkstatus.service.P2ACheckStatusService;
import olivecrypto.imps.checkstatus.service.P2PCheckStatusService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.enquiry.service.P2AEnquiryService;
import olivecrypto.imps.enquiry.service.P2AFirEnquiryService;
import olivecrypto.imps.enquiry.service.P2PEnquiryService;
import olivecrypto.imps.namingenquiry.service.NamingEnquiryService;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.pay.service.P2AFirPaymentService;
import olivecrypto.imps.pay.service.P2APaymentService;
import olivecrypto.imps.pay.service.P2PPaymentService;
import olivecrypto.imps.udir.UdirResponse;
import olivecrypto.imps.udir.UdirService;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Log;
 
 
@RestController
@Slf4j
public class ChannelRespController {
 
	P2APaymentService p2APaymentService;
	BenelookupService benelookupService;
	NamingEnquiryService namingEnquiryService;
	P2PPaymentService p2pPaymentService;
	P2AFirPaymentService p2AFirPaymentService;
	UdirService udirService;
	P2AEnquiryService p2aEnquiryService;
	P2PEnquiryService p2pEnquiryService;
	P2AFirEnquiryService p2aFirEnquiryService;
	P2ACheckStatusService p2aCheckStatusService;
	P2PCheckStatusService p2pCheckStatusService;
	
	public ChannelRespController(P2APaymentService p2APaymentService, BenelookupService benelookupService,
			NamingEnquiryService namingEnquiryService, P2PPaymentService p2pPaymentService,
			P2AFirPaymentService p2AFirPaymentService,UdirService udirService, P2AEnquiryService p2aEnquiryService,
			P2PEnquiryService p2pEnquiryService, P2AFirEnquiryService p2aFirEnquiryService,P2ACheckStatusService p2aCheckStatusService,P2PCheckStatusService p2pCheckStatusService) {
		this.p2APaymentService = p2APaymentService;
		this.benelookupService = benelookupService;
		this.namingEnquiryService = namingEnquiryService;
		this.p2pPaymentService = p2pPaymentService;
		this.p2AFirPaymentService = p2AFirPaymentService;
		this.udirService=udirService;
		this.p2aEnquiryService = p2aEnquiryService;
		this.p2pEnquiryService = p2pEnquiryService;
		this.p2aFirEnquiryService = p2aFirEnquiryService;
		this.p2aCheckStatusService=p2aCheckStatusService;
		this.p2pCheckStatusService=p2pCheckStatusService;
	}
	
	
	@PostMapping(value = "/fin/P2ARespPay/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receiveRespPayData(@RequestBody P2AResponse p2aResp,@PathVariable (name="txnId") String txnid) {
		log.info("received P2ARespPay from IMPS switch for txnid ::{},body ::{}",p2aResp.txnId,Log.toJson(p2aResp));
		IMPSReqTrace impsReqTrace= new IMPSReqTrace(p2aResp.txnId, "P2ARESPPAY");
		p2APaymentService.processRespPay(p2aResp, p2aResp.txnId, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
	}
	
 
	@PostMapping(value = "/fin/P2PRespPay/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receiveRespPayData(@RequestBody P2PResponse p2pResp,@PathVariable (name="txnId") String txnid) {
		log.info("received P2PRespPay from IMPS switch for txnid ::{},body ::{}",p2pResp.txnId,Log.toJson(p2pResp));
		IMPSReqTrace impsReqTrace= new IMPSReqTrace(p2pResp.txnId, "P2PRESPPAY");
		p2pPaymentService.processP2PRespPay(p2pResp, p2pResp.txnId, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
	}
	
	@PostMapping(value = "/fin/P2AFirRespPay/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receiveRespPayData(@RequestBody P2FirResponse p2aFirResp,@PathVariable (name="txnId") String txnid) {
		log.info("received P2AFirRespPay from IMPS switch for txnid ::{},body ::{}",p2aFirResp.txnId,Log.toJson(p2aFirResp));
		IMPSReqTrace impsReqTrace= new IMPSReqTrace(p2aFirResp.txnId, "P2AFIRRESPPAY");
		p2AFirPaymentService.processP2AFirRespPay(p2aFirResp, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
	}
	
	@PostMapping(value = "/fin/P2ARespChkStatus/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receiveP2ACheckStatusResponse(@RequestBody P2AResponse p2aResp,@PathVariable (name="txnId") String txnid) {
		log.info("received P2ACheckStatusResp from IMPS switch for txnid ::{},body ::{}",p2aResp.txnId,Log.toJson(p2aResp));
		IMPSReqTrace impsReqTrace = new IMPSReqTrace(p2aResp.txnId, "P2ARESPCHKSTATUS");
		p2aCheckStatusService.processP2ACheckStatusResp(p2aResp, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
	}
	
	@PostMapping(value = "/fin/P2PRespChkStatus/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receiveP2PCheckStatusResponse(@RequestBody P2PResponse p2pResp,@PathVariable (name="txnId") String txnid) {
		log.info("received P2PCheckStatusResp from IMPS switch for txnid ::{},body ::{}",p2pResp.txnId,Log.toJson(p2pResp));
		IMPSReqTrace impsReqTrace = new IMPSReqTrace(p2pResp.txnId, "P2PRESPCHKSTATUS");
		p2pCheckStatusService.processP2pCheckStatusResp(p2pResp, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
	}
	
	
	
	@PostMapping(value = "/outwardMeta/RespBeneDetails/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receiveRespPayData(@RequestBody BeneLookUpResponse beneNameLookupResp,@PathVariable (name="txnId") String txnid) {
		log.info("received beneLookupResponse from IMPS switch for txnid ::{},body ::{}",beneNameLookupResp.txnid,Log.toJson(beneNameLookupResp));
		beneNameLookupResp.impsReqTrace= new IMPSReqTrace(beneNameLookupResp.txnid, "RESPBENEDETAILS");
		benelookupService.processRespBeneNameLookUp(beneNameLookupResp);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
 
	}
	
	@PostMapping(value = "/outwardMeta/P2ARespValAdd/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receiveRespValAdd(@RequestBody P2AResponse p2aResp,@PathVariable (name="txnId") String txnid) {
		log.info("received P2ARespValAdd from IMPS switch for txnid ::{},body ::{}",p2aResp.txnId,Log.toJson(p2aResp));
		IMPSReqTrace impsReqTrace= new IMPSReqTrace(p2aResp.txnId, "P2ARESPVALADD");
		namingEnquiryService.processP2ARespValAdd(p2aResp, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
	}
	
	@PostMapping(value = "/outwardMeta/P2AEnquiryResponse/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receiveP2AEnquiryResponse(@RequestBody P2AResponse response,@PathVariable (name="txnId") String txnid) {
		log.info("received P2AEnquiryResponse from IMPS switch for txnid ::{},body ::{}",response.txnId,Log.toJson(response));
		IMPSReqTrace impsReqTrace = new IMPSReqTrace(response.txnId, "P2AENQUIRYRESPONSE");
		p2aEnquiryService.processP2AEnquiryResponse(response, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
	}
	
	
	@PostMapping(value = "/outwardMeta/P2PEnquiryResponse/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receiveP2PEnquiryResponse(@RequestBody P2PResponse response,@PathVariable (name="txnId") String txnid) {
		log.info("received P2PEnquiryResponse from IMPS switch for txnid ::{},body ::{}",response.txnId,Log.toJson(response));
		IMPSReqTrace impsReqTrace = new IMPSReqTrace(response.txnId, "P2PENQUIRYRESPONSE");
		p2pEnquiryService.processP2PEnquiryResponse(response, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
 
	}
	
	@PostMapping(value = "/outwardMeta/P2AFirEnquiryResponse/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receiveRespValAdd(@RequestBody P2FirResponse response,@PathVariable (name="txnId") String txnid) {
		log.info("received P2AFirEnquiryResponse from IMPS switch for txnid ::{},body ::{}",response.txnId,Log.toJson(response));
		IMPSReqTrace impsReqTrace= new IMPSReqTrace(response.txnId, "P2AFIRENQUIRYRESPONSE");
		p2aFirEnquiryService.processP2AFirEnquiryResponse(response, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
	}
	
	@PostMapping(value = "/outwardMeta/P2PRespValAdd/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receiveP2PRespValAdd(@RequestBody P2PResponse p2pResp,@PathVariable (name="txnId") String txnid) {
		log.info("received P2PRespValAdd from IMPS switch for txnid ::{},body ::{}",p2pResp.txnId,Log.toJson(p2pResp));
		IMPSReqTrace impsReqTrace= new IMPSReqTrace(p2pResp.txnId, "P2PRESPVALADD");
		namingEnquiryService.processP2PRespValAdd(p2pResp, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
	}
	
	@PostMapping(value = "/udir/RespComplaint/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receivedRespComplaint(@RequestBody UdirResponse resp,@PathVariable (name="txnId") String txnid) {
		log.info("Received UDIR RespComplaint from IMPS switch for txnid ::{},body ::{}",resp.getTxnid(),Log.toJson(resp));
		IMPSReqTrace impsReqTrace= new IMPSReqTrace(txnid, "UDIR_RESPCOMPLAINT");
		udirService.processRespComplaint(resp, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
	}
	
	@PostMapping(value = "/udir/RespChkTxn/txnId:{txnId}", consumes = MediaType.APPLICATION_JSON_VALUE)
	public Result<Object> receivedUdirCheckResp(@RequestBody UdirResponse resp,@PathVariable (name="txnId") String txnid) {
		log.info("Received UDIR RespChkTxn from IMPS Switch for txnid ::{},body ::{}",resp.getTxnid(),Log.toJson(resp));
		IMPSReqTrace impsReqTrace= new IMPSReqTrace(txnid, "UDIR_RESPCHKTXN");
		udirService.processUdirRespChkTxn(resp, impsReqTrace);
		return CommonResp.getSuccess(ChannelTraceFields.SUCCESS);
	}
	
}
 
 