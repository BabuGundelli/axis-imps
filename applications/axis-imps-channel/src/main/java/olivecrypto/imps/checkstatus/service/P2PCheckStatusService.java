package olivecrypto.imps.checkstatus.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.async.DeferredResult;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.FinConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.vo.ChannelResp;

@Service
@Slf4j
public class P2PCheckStatusService extends CommonResp{
	ValidateService validateService;
	MessageHandler messageHandler;
	FinConnector finConnector;
	private final ChannelProperties channelProperties;

	public P2PCheckStatusService(ValidateService validateService, MessageHandler messageHandler,
			FinConnector finConnector, ChannelProperties channelProperties) {
		this.validateService = validateService;
		this.messageHandler = messageHandler;
		this.finConnector = finConnector;
		this.channelProperties = channelProperties;
	}
	
	@Async
	public void processP2PCheckStatus(P2PCheckStatus req, DeferredResult<Object> dr, String isEncReq){
		try {
			ServiceProviderDto sp = validateService.verifyfirSeriveProvider(req.mspid, req.reqTrace);
			req.reqTrace.addNewEntry("SERVICEPROVIDER_VERIFIED");
			if(!validateService.docheckSumValidationP2PCheckStatus(req, sp,dr, isEncReq)) {
				log.warn("{}::{} check sum failure for mspid:{}", req.reqTrace.txnId, req.reqTrace.apiName, req.mspid);
				req.reqTrace.failureMsg = "CHECKSUM_FAILURE";
				req.reqTrace.logTrace(IMPSReqTrace.PROCESS_END);
				return;
			}
			req.reqTrace.addNewEntry("CHECKSUM_VERIFIED");
			messageHandler.subscribe(req.txnid, Long.valueOf(channelProperties.checkStatusTimout()),
					new ResponseListener<Object>() {
						@Override
						public void responseReceived(Object resp) {
							req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
							P2PResponse p2pResp = (P2PResponse) resp;
							if ("true".equals(isEncReq)) {
								ChannelResp response = sendResponse(p2pResp.getResponseCode(), p2pResp.getResult(),
										StringUtils.hasText(p2pResp.requestId)? p2pResp.requestId : req.requestid, p2pResp.getRrn(), p2pResp.getTxnDate(),
										p2pResp.getBeneName(), sp.getCheckSumKey(), p2pResp.beneactype,
										p2pResp.remitteractype, p2pResp.remitterNmae, p2pResp.txnId);
								dr.setResult(response);
								return;
							}
							/**
							 * @Note: please do not take request id from the request while publishing
							 *        response it always must be p2aResp.requestid because there are
							 *        response checks in fin outward modules
							 *        serviceProvider.getResponseEnabled().equals("1")
							 */

							if (p2pResp.getRrn() == null && p2pResp.getTxnDate() == null
									&& p2pResp.getBeneName() == null) {
								dr.setResult(sendErrorMSP(p2pResp.getResponseCode(), p2pResp.getResult(),
										p2pResp.requestId));
								return;
							}
							String response = sendResponse(p2pResp.getResponseCode(), p2pResp.getResult(),
									p2pResp.getRequestId(), p2pResp.getRrn(), p2pResp.getTxnDate(),
									p2pResp.getBeneName(), sp.getCheckSumKey());
							dr.setResult(response);
						}

						@Override
						public void expired() {
							log.info("{}::{} P2PCHKSTATUS API expired", req.txnid, req.reqTrace.apiName);
							P2PResponse resp = (P2PResponse) req.reqTrace.contextMap.get("ACK_RESP");
							if ("true".equals(isEncReq)) {
								dr.setResult(resp == null
										? CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE, ChannelTraceFields.TIMEOUT, req.requestid)
										: sendResponse("91", "PROCESSOR DOWN", resp.getRequestId(), resp.getRrn(),
												resp.getTxnDate(), "", sp.getCheckSumKey(), resp.beneactype,
												resp.remitteractype, resp.remitterNmae, resp.txnId));
								return;
							}
							String response = resp == null ? CommonResp.getDefaultTimeOut(req.requestid)
									: sendResponse("91", "PROCESSOR DOWN", resp.getRequestId(), resp.getRrn(),
											resp.getTxnDate(), "", sp.getCheckSumKey());
							req.reqTrace.addNewEntry(IMPSReqTrace.REQ_EXP);
							dr.setResult(response);
						}
					});
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			req.reqTrace.log();
			P2PResponse resp = finConnector.getP2PCheckStatus(req);
			if(resp != null && !"Y".equals(resp.getAck())) {
				messageHandler.publish(resp.txnId, resp);
			}else if(resp != null && "Y".equals(resp.getAck())) {
				req.reqTrace.contextMap.put("ACK_RESP", resp);
				log.info("{}::{} P2PCheckStatus API ack received from switch", req.txnid, req.reqTrace.apiName);
			}
			log.info("{}::{}  Api Response {}",req.txnid,req.reqTrace.apiName,Log.toJson(resp));
		} catch (IMPSException e) {
			log.error("{}::{} Exception while processing P2PCheckStatus error:{}", req.txnid,req.reqTrace.apiName, e.getMessage());
			sendFailureMsg(req, dr, e.getCode(), e.getDescription(), isEncReq);
		} catch (Exception e) {
			log.error("{}::{} Exception while processing P2PCheckStatus error:{}", req.txnid,req.reqTrace.apiName, e);
			messageHandler.unsubscribe(req.txnid);
			sendFailureMsg(req, dr,"96", "SystemError", isEncReq);
		}
	}
	
	@Async
	public void processP2pCheckStatusResp(P2PResponse resp, IMPSReqTrace reqTrace) {
		try {
			log.info("{}::{} Processing P2PRESPCHECKSTATUS ", resp.getTxnId(),reqTrace.apiName);
			messageHandler.publish(resp.getTxnId(), resp);
			reqTrace.addNewEntry("PUBLISHED_P2PCHk_RESP");
			reqTrace.responsecode= resp.responseCode;
			reqTrace.result= resp.result;
		} catch (Exception e) {
			log.error("{}:Exception in P2PRESPCHECKSTATUS error:{}", resp.getTxnId(),reqTrace.apiName, e);
			reqTrace.addNewEntry("EXC_PUBLISHING_P2PChkRESP");
		}
		reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		reqTrace.log();
	}
	
	public void sendFailureMsg(P2PCheckStatus req, DeferredResult<Object> dr, String code, String description, String isEncReq) {
		if("true".equals(isEncReq)) {
			ChannelResp response = new ChannelResp();
			response.setResponsecode(code);
			response.setDescription(description);
			response.setRequestid(req.requestid);
			dr.setResult(response);
		} else
			dr.setResult(sendError(code, description));
		req.reqTrace.failureMsg = description;
		req.reqTrace.responsecode = code;
		req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		req.reqTrace.log();
	}
}
