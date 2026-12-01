package olivecrypto.imps.req.controller;

import java.text.ParseException;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.checkstatus.service.P2ACheckStatusService;
import olivecrypto.imps.checkstatus.service.P2PCheckStatusService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.connector.OldFinConnector;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.ServerInfo;
import olivecrypto.imps.util.Util;

@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class CheckStatusController extends CommonResp{
	
	private final ChannelProperties channelProperties;
	P2PCheckStatusService p2pCheckStatusService;
	P2ACheckStatusService p2aCheckStatusService;
	OldFinConnector oldFinConnector;
	
	CheckStatusController(P2ACheckStatusService p2aCheckStatusService, OldFinConnector oldFinConnector,
			P2PCheckStatusService p2pCheckStatusService, ChannelProperties channelProperties) {
		this.oldFinConnector = oldFinConnector;
		this.p2aCheckStatusService = p2aCheckStatusService;
		this.p2pCheckStatusService = p2pCheckStatusService;
		this.channelProperties = channelProperties;
	}
	
	@RequestMapping(value = "/impsp2a", params = "REQUEST_TYPE=C", method = {RequestMethod.POST, RequestMethod.GET})
	public @ResponseBody DeferredResult<Object> processP2ACheckStatus(//@RequestParam Map<String, Object> params,
	        @RequestParam("MOB_SERVICE_PROVIDER_ID") String mobileServicePvdId,
	        @RequestParam("REQUEST_ID") String requestId,
	        @RequestParam("REQUEST_TYPE") String requestType,
	        @RequestParam("REMITTOR_MOBILE_NUMBER") String remittorMobileNumber,
	        @RequestParam("REMITTOR_MMID") String remittorMmid,
	        @RequestParam(value = "CHECKSUM", required = false) String checkSum,
			HttpServletRequest request) throws ParseException {
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		String ip = request.getRemoteHost();
		log.info("Request landed successfully, requestid: {}, requestType: {}, ip: {}", requestId, requestType, ip);
		DeferredResult<Object> dr = new DeferredResult<>(Long.valueOf(channelProperties.checkStatusTimout()),
				CommonResp.getDefaultTimeOut(requestId));
		try {
			IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2ACHECKSTATUS");
			P2ACheckStatus checkStatus = new P2ACheckStatus();
			checkStatus.requestid = requestId;
			checkStatus.txnid = txnid;
			checkStatus.mspid = mobileServicePvdId;
			checkStatus.checksum = checkSum;
			checkStatus.remittermmid = remittorMmid;
			checkStatus.remittermobilenumber = remittorMobileNumber;
			checkStatus.requesttype = requestType;
			checkStatus.ipAddress = ServerInfo.getIpAddress();
			checkStatus.port = ServerInfo.getPort();
			checkStatus.reqTrace = reqTrace;
			String isEncReq ="false";
			p2aCheckStatusService.processP2ACheckStatus(checkStatus, dr, isEncReq);
		} catch (Exception e) {
			log.error("Exception in processP2ACheckStatus details:{}", e);
			String error = sendError(ChannelRespCode.SYSTEM_MALFUNCTION, ChannelTraceFields.SYSTEM_MALFUNCTION);
			dr.setResult(error);
		}
		return dr;
	}

	@RequestMapping(value = "/impsp2p", params = "REQUEST_TYPE=C", method= {RequestMethod.POST,RequestMethod.GET})
	public @ResponseBody DeferredResult<Object> processP2PCheckStatus(@RequestParam("MOB_SERVICE_PROVIDER_ID") String mobileServicePvdId,
			@RequestParam("REQUEST_ID") String requestId,
			@RequestParam("REQUEST_TYPE") String requestType,
			@RequestParam("REMITTOR_MOBILE_NUMBER") String remittorMobileNumber,
			@RequestParam("REMITTOR_MMID") String remittorMmid,
			@RequestParam(value = "CHECKSUM", required=false) String checkSum,
			HttpServletRequest request) throws ParseException {
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		String ip = request.getRemoteHost();
		log.info("Request landed successfully, requestid: {}, requestType: {}, ip: {}", requestId, requestType, ip);
		DeferredResult<Object> dr = new DeferredResult<>(Long.valueOf(channelProperties.checkStatusTimout()),
				CommonResp.getDefaultTimeOut(requestId));
		try {
			IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2PCHECKSTATUS");
			P2PCheckStatus checkStatus = new P2PCheckStatus();
			checkStatus.requestid = requestId;
			checkStatus.txnid = txnid;
			checkStatus.mspid = mobileServicePvdId;
			checkStatus.checksum = checkSum;
			checkStatus.remittermmid = remittorMmid;
			checkStatus.remittermobilenumber = remittorMobileNumber;
			checkStatus.requesttype = requestType;
			checkStatus.ipAddress = ServerInfo.getIpAddress();
			checkStatus.port = ServerInfo.getPort();
			checkStatus.reqTrace = reqTrace;
			String isEncReq ="false";
			p2pCheckStatusService.processP2PCheckStatus(checkStatus, dr, isEncReq);
		} catch (Exception e) {
			log.error("Exception in processP2PCheckStatus details:{}", e);
			String error = sendError(ChannelRespCode.SYSTEM_MALFUNCTION, ChannelTraceFields.SYSTEM_MALFUNCTION);
			dr.setResult(error);
		}
		return dr;
	}
	
}
