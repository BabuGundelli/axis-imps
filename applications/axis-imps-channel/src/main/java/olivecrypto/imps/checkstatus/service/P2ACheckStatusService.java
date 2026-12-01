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
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.vo.ChannelResp;

@Service
@Slf4j
public class P2ACheckStatusService extends CommonResp {
	ValidateService validateService;
	MessageHandler messageHandler;
	FinConnector finConnector;
	private final ChannelProperties channelProperties;

	public P2ACheckStatusService(ValidateService validateService, MessageHandler messageHandler,
			FinConnector finConnector, ChannelProperties channelProperties) {
		this.validateService = validateService;
		this.messageHandler = messageHandler;
		this.finConnector = finConnector;
		this.channelProperties = channelProperties;
	}

	@Async
	public void processP2ACheckStatus(P2ACheckStatus req, DeferredResult<Object> dr, String isEncReq) {
		try {
			ServiceProviderDto sp = validateService.verifyfirSeriveProvider(req.mspid, req.reqTrace);
			req.reqTrace.addNewEntry("SERVICEPROVIDER_VERIFIED");
			if(!validateService.docheckSumValidationP2ACheckStatus(req, sp, dr, isEncReq)) {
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
							P2AResponse p2aresp = (P2AResponse) resp;
							if ("true".equals(isEncReq)) {
								ChannelResp response = sendResponse(p2aresp.getRc(), p2aresp.getResult(),
										StringUtils.hasText(p2aresp.getRequestid())? p2aresp.requestid : req.requestid, p2aresp.getRrn(), p2aresp.getTxnDate(),
										p2aresp.getBeneficiaryName(), sp.getCheckSumKey(), p2aresp.beneficiaryActype,
										p2aresp.remitteractype, p2aresp.remitterName, p2aresp.txnId);
								dr.setResult(response);
								return;
							}
							/**
							 * @Note: please do not take request id from the request while publishing response it always must be p2aResp.requestid
												because there are response checks in fin outward modules 
															serviceProvider.getResponseEnabled().equals("1")			
							 */

							if(p2aresp.getRrn() == null && p2aresp.getTxnDate()==null && p2aresp.getBeneficiaryName()==null) {
								dr.setResult(sendErrorMSP(p2aresp.getRc(), p2aresp.getResult(), p2aresp.requestid));
								return;
							}
							String response = sendResponse(p2aresp.getRc(), p2aresp.getResult(), p2aresp.getRequestid(),p2aresp.getRrn(), p2aresp.getTxnDate(), p2aresp.getBeneficiaryName(),sp.getCheckSumKey());
							dr.setResult(response);
						}

						@Override
						public void expired() {
							log.info("{}::{} P2A CHECKSTATUS API expired Resp ", req.txnid,req.reqTrace.apiName);
							P2AResponse resp= (P2AResponse) req.reqTrace.contextMap.get("ACK_RESP");
							if("true".equals(isEncReq)) {
								dr.setResult(resp==null ? CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE,ChannelTraceFields.TIMEOUT,req.requestid)
										: sendResponse("91", "PROCESSOR DOWN",
										resp.getRequestid(), resp.getRrn(), resp.getTxnDate(),
										"", sp.getCheckSumKey(), resp.beneficiaryActype,
										resp.remitteractype, resp.remitterName, resp.txnId));
								return;
							}
							String response = resp==null?  CommonResp.getDefaultTimeOut(req.requestid) : sendResponse("91", "PROCESSOR DOWN", resp.getRequestid(),
									resp.getRrn(), resp.getTxnDate(), "",
									sp.getCheckSumKey());
							req.reqTrace.addNewEntry(IMPSReqTrace.REQ_EXP);
							dr.setResult(response);
						}
					});
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			req.reqTrace.log();
			P2AResponse resp = finConnector.getP2ACheckStatus(req);
			if(resp != null && !"Y".equals(resp.getAck())) {
				messageHandler.publish(resp.txnId, resp);
			}else if(resp != null && "Y".equals(resp.getAck())) {
				req.reqTrace.contextMap.put("ACK_RESP", resp);
				log.info("{}::{} P2ACheckStatus API ack received from switch", req.txnid, req.reqTrace.apiName);
			}
			log.info("{}::{}  Api response :{} ",req.reqTrace.txnId,req.reqTrace.apiName, Log.toJson(resp));
		} catch (IMPSException e) {
			log.error("{}::{} Exception while processing P2ACheckStatus error:{}", req.txnid,req.reqTrace.apiName, e.getMessage());
			sendFailureMsg(req, dr, e.getCode(), e.getDescription(), isEncReq);
		} catch (Exception e) {
			log.error("{}::{} Exception while processing P2ACheckStatus error:{}", req.txnid,req.reqTrace.apiName, e);
			sendFailureMsg(req, dr, ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError", isEncReq);
			messageHandler.unsubscribe(req.txnid);
		}
	}

	@Async
	public void processP2ACheckStatusResp(P2AResponse resp, IMPSReqTrace reqTrace) {
		try {
			log.info("{}::{} Processing P2ARespCheckStatus ", resp.getTxnId(),reqTrace.apiName);
			messageHandler.publish(resp.getTxnId(), resp);
			reqTrace.addNewEntry("PUBLISHED_P2ACHK_RESP");
			reqTrace.responsecode= resp.rc;
			reqTrace.result= resp.result;
		} catch (Exception e) {
			log.error("{}::{} Exception in Processing P2ARespCheckStatus ", resp.getTxnId(),reqTrace.apiName, e);
			reqTrace.addNewEntry("EXC_PUBLISHING_P2AChkRESP");
		}
		reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		reqTrace.log();
	}
	
	public void sendFailureMsg(P2ACheckStatus req, DeferredResult<Object> dr, String code, String description, String isEncReq) {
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
