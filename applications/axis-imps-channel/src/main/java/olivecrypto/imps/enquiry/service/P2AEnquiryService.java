package olivecrypto.imps.enquiry.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.async.DeferredResult;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.MetaConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ServerInfo;
import olivecrypto.imps.vo.ChannelResp;

@Component
@Slf4j
public class P2AEnquiryService extends CommonResp{
	
	ValidateService validateService;
	MessageHandler messageHandler;
	MetaConnector metaConnector;
	private final ChannelProperties channelProperties;
	
	public P2AEnquiryService(ValidateService validateService, MessageHandler messageHandler,
			MetaConnector metaConnector, ChannelProperties channelProperties) {
		this.validateService = validateService;
		this.messageHandler = messageHandler;
		this.metaConnector = metaConnector;
		this.channelProperties=channelProperties;
	}
	
	@Async
	public void processP2AEnquiry(String mob_service_provider_id, String request_id, String request_type,
			String remittor_mobile_number, String remittor_mmid, String checksum, IMPSReqTrace reqTrace,
			DeferredResult<Object> dr, String isEncReq) {
		try {
			log.info("{} :: {} Processing P2AEnquiry Request ", reqTrace.txnId, reqTrace.apiName);
			reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
			P2AEnquiryRequest req = prepareP2AEnquiryRequest(mob_service_provider_id, request_id, request_type,
					remittor_mobile_number, remittor_mmid, checksum, reqTrace);
			processP2AEnquiry(req, dr, isEncReq);
		} catch (Exception e) {
			log.error("{}::{} error while processing P2A Enquiryrequest:{}", reqTrace.txnId, reqTrace.apiName, e);
		}
	}
	
	public void processP2AEnquiry(P2AEnquiryRequest req, DeferredResult<Object> dr, String isEncReq) {
		try {
			req.reqTrace.addNewEntry("VALIDATING SERVICEPROVIDER");
			ServiceProviderDto sp = validateService.verifySeriveProvider(req.mspid, req.reqTrace);
			req.reqTrace.addNewEntry("VALIDATING CHECKSUM");
			if(!validateService.doCheckSumValidaitonP2A(req, sp, dr, isEncReq)) {
				log.warn("{}::{} check sum failure for mspid:{}", req.reqTrace.txnId, req.reqTrace.apiName, req.mspid);
				req.reqTrace.failureMsg = "CHECKSUM_FAILURE";
				req.reqTrace.logTrace(IMPSReqTrace.PROCESS_END);
				return;
			}
			messageHandler.subscribe(req.txnid, Long.valueOf(channelProperties.enquiryTimeOut()), new ResponseListener<Object>() {
				@Override
				public void responseReceived(Object resp) {
					req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					P2AResponse p2aResp = (P2AResponse) resp;
					if ("true".equals(isEncReq)) {
						sendResponseJson(dr, sp, p2aResp);
					} else {
						sendResponseString(dr, sp, p2aResp);
					}
				}

				@Override
				public void expired() {
					log.info("P2AEnquiry API expired Resp --> txnid {}, reqid::{}", req.txnid, req.requestid);
					dr.setResult("true".equals(isEncReq) ? CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE,ChannelTraceFields.TIMEOUT,req.requestid) : CommonResp.getDefaultTimeOut(req.requestid));
				}
			});
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			req.reqTrace.log();
			P2AResponse resp = metaConnector.processP2AEnquiry(req);
			log.debug("Response from the channel for p2aEnquiry request:{} for txnId:{}",Log.toJson(resp), resp.txnId);
//			messageHandler.publish(resp.getTxnId(), resp);
			if (resp != null) {
				if ("N".equalsIgnoreCase(resp.getAck())) {
					log.info("{} :: {} P2AEnquiry request failed due to {} so, publishing the response", resp.txnId, resp.ack, resp.result);
					messageHandler.publish(resp.txnId, resp);
				}
			}
			
		} catch (IMPSException e) {
			log.error("Exception in processP2AEnquiry for txnid:{} :: request_id{} datils:{} ",req.reqTrace.txnId, req.requestid,e.getMessage());
			sendFailureMsg(req, dr, e.getCode(),e.getDescription(), isEncReq);
		}catch (Exception e) {
			log.error("Exception in processP2AEnquiry for txnid:{} :: request_id{} datils:{} ",req.reqTrace.txnId, req.requestid,e.getMessage());
			sendFailureMsg(req, dr, ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError", isEncReq);
			messageHandler.unsubscribe(req.txnid);
			//dr.setResult(sendError(ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError"));
		}
		
	}

	public void sendFailureMsg(P2AEnquiryRequest req, DeferredResult<Object> dr, String code,String description, String isEncReq) {
		if("true".equals(isEncReq)) {
			ChannelResp response = new ChannelResp();
			response.setResponsecode(code);
			response.setDescription(description);
			response.setRequestid(req.requestid);
			dr.setResult(response);
		} else
			dr.setResult(sendError(code,description));
		req.reqTrace.failureMsg = description;
		req.reqTrace.responsecode = code;
		req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		req.reqTrace.log();
	}

	private P2AEnquiryRequest prepareP2AEnquiryRequest(String mob_service_provider_id, String request_id, String request_type,
			String remittor_mobile_number, String remittor_mmid, String checksum, IMPSReqTrace reqTrace) {
		reqTrace.addNewEntry("REQUEST PREPARING");
		P2AEnquiryRequest req=new P2AEnquiryRequest();
		req.mspid=mob_service_provider_id;
		req.requestid=request_id;
		req.requesttype=request_type;
		req.remittermobilenumber=remittor_mobile_number;
		req.remittermmid=remittor_mmid;
		req.reqTrace=reqTrace;
		req.txnid=reqTrace.getTxnId();
		req.checksum=checksum;
		req.ipAddress=ServerInfo.getIpAddress();
		req.port=ServerInfo.getPort();
		return req;
	}

	public void processP2AEnquiryResponse(P2AResponse p2aResp, IMPSReqTrace impsReqTrace) {
		try {
			log.info("Processing P2AEnquiry Response, for txnid ::{},{}", p2aResp.txnId);
			messageHandler.publish(p2aResp.txnId,p2aResp);
			impsReqTrace.addNewEntry("PUBLISHING  P2A ENQUIRY RESPONSE");
			impsReqTrace.responsecode= p2aResp.rc;
		} catch (Exception e) {
			log.error("Exception in processP2AEnquiryResponse , txnId:{}, {}", p2aResp.txnId, e);
			impsReqTrace.addNewEntry("EXCEPTION WHILE PUBLISHING THE P2ARESPONSE");
		}
		impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		impsReqTrace.log();
	}
	
	public void sendResponseJson(DeferredResult<Object> dr, ServiceProviderDto sp, P2AResponse p2aResp) {
		ChannelResp channelResponse = sendResponse(p2aResp.getRc(), p2aResp.getResult(),
				p2aResp.getRequestid(), p2aResp.getRrn(), p2aResp.getTxnDate(),
				p2aResp.getBeneficiaryName(), sp.getCheckSumKey(), p2aResp.beneficiaryActype,
				p2aResp.remitteractype, p2aResp.remitterName, p2aResp.txnId);
		dr.setResult(channelResponse);
	}

	public void sendResponseString(DeferredResult<Object> dr, ServiceProviderDto sp, P2AResponse p2aResp) {
		String response;
		if (ChannelRespCode.APPROVED.equalsIgnoreCase(p2aResp.getRc())) {
			response = sendResponse(p2aResp.getRc(), p2aResp.getResult(), p2aResp.getRequestid(),
					p2aResp.getRrn(), p2aResp.getTxnDate(), p2aResp.getBeneficiaryName(),
					sp.getCheckSumKey());
		} else {
			response = sendErrorMSP(p2aResp.getRc(), p2aResp.getResult(), p2aResp.requestid);
		}
		dr.setResult(response);
	}
}
