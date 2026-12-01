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
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.ServerInfo;
import olivecrypto.imps.vo.ChannelResp;

@Component
@Slf4j
public class P2PEnquiryService extends CommonResp {

	ValidateService validateService;
	MessageHandler messageHandler;
	MetaConnector metaConnector;
	private final ChannelProperties channelProperties;

	public P2PEnquiryService(ValidateService validateService, MessageHandler messageHandler,
			MetaConnector metaConnector, ChannelProperties channelProperties) {
		this.validateService = validateService;
		this.messageHandler = messageHandler;
		this.metaConnector = metaConnector;
		this.channelProperties = channelProperties;
	}

	@Async
	public void processP2Pnquiry(String mobServiceProviderId, String requestId, String requestType,
			String remittorMobileNumber, String remittorMmid, String checksum, IMPSReqTrace reqTrace,
			DeferredResult<Object> dr, String isEncReq) {

		reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
		log.info("{} :: {} Processing P2PEnquiry Request ", reqTrace.txnId, reqTrace.apiName);
		P2PEnquiryRequest req = prepareP2PEnquiryRequest(mobServiceProviderId, requestId, requestType,
				remittorMobileNumber, remittorMmid, checksum, reqTrace);
		processP2pEnquiryReq(req, dr, isEncReq);
	}
	
	public void processP2pEnquiryReq(P2PEnquiryRequest req, DeferredResult<Object> dr, String isEncReq) {
		try {
			req.reqTrace.addNewEntry("VALIDATING SERVICEPROVIDER");
			ServiceProviderDto sp = validateService.verifySeriveProvider(req.mspid, req.reqTrace);
			req.reqTrace.addNewEntry("VALIDATING CHECKSUM");
			if(!validateService.doCheckSumValidationP2P(req, sp, dr, isEncReq)) {
				log.warn("{}::{} check sum failure for mspid:{}", req.reqTrace.txnId, req.reqTrace.apiName, req.mspid);
				req.reqTrace.failureMsg = "CHECKSUM_FAILURE";
				req.reqTrace.logTrace(IMPSReqTrace.PROCESS_END);
				return;
			}
			messageHandler.subscribe(req.txnid, Long.valueOf(channelProperties.enquiryTimeOut()),new ResponseListener<Object>() {
						@Override
						public void responseReceived(Object resp) {
							req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
							P2PResponse p2pResp = (P2PResponse) resp;
							if ("true".equals(isEncReq)) {
								sendResponseJson(dr, sp, p2pResp);
							} else {
								sendResponseString(dr, sp, p2pResp);
							}
						}

						@Override
						public void expired() {
							log.info("P2PEnquiry API expired Resp --> txnid {}, reqid::{}", req.txnid, req.requestid);
							dr.setResult("true".equals(isEncReq) ? CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE,ChannelTraceFields.TIMEOUT,req.requestid) : CommonResp.getDefaultTimeOut(req.requestid));
						}
					});
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			req.reqTrace.log();
			P2PResponse resp = metaConnector.processP2PEnquiry(req);
//			messageHandler.publish(resp.getTxnId(), resp);
			if (resp != null) {
				if ("N".equalsIgnoreCase(resp.getAck())) {
					log.info("{} :: {} P2AEnquiry request failed due to {} so, publishing the response", resp.txnId, resp.ack, resp.result);
					messageHandler.publish(resp.txnId, resp);
				}
			}
		} catch (IMPSException e) {
			log.error("{} :: {} Exception while processing P2PEnquiry Req ", req.reqTrace.txnId, req.reqTrace.apiName);
			sendFailureMsg(req, dr, e.getCode(), e.getDescription(), isEncReq);
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing P2PEnquiry Req ", req.reqTrace.txnId, req.reqTrace.apiName);
			sendFailureMsg(req, dr, ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError", isEncReq);
			messageHandler.unsubscribe(req.txnid);
		//	dr.setResult(sendError(ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError"));
		}
	}

	private P2PEnquiryRequest prepareP2PEnquiryRequest(String mobServiceProviderId, String requestId,
			String requestType, String remittorMobileNumber, String remittorMmid, String checksum,
			IMPSReqTrace reqTrace) {
		reqTrace.addNewEntry("REQUEST PREPARING");
		P2PEnquiryRequest req = new P2PEnquiryRequest();
		req.mspid = mobServiceProviderId;
		req.requestid = requestId;
		req.requesttype = requestType;
		req.remittermobilenumber = remittorMobileNumber;
		req.remittermmid = remittorMmid;
		req.checksum = checksum;
		req.reqTrace = reqTrace;
		req.txnid = reqTrace.txnId;
		req.ipAddress=ServerInfo.getIpAddress();
		req.port=ServerInfo.getPort();
		return req;
	}
	
	public void sendFailureMsg(P2PEnquiryRequest req, DeferredResult<Object> dr, String code,String description, String isEncReq) {
		if("true".equals(isEncReq)) {
			ChannelResp response = new ChannelResp();
			response.setResponsecode(code);
			response.setDescription(description);
			response.setRequestid(req.requestid);
			dr.setResult(response);
		} else
			dr.setResult(sendError(code,description));
		req.reqTrace.failureMsg=description;
		req.reqTrace.responsecode=code;
		req.reqTrace.log();
	}

	public void processP2PEnquiryResponse(P2PResponse p2pResponse, IMPSReqTrace impsReqTrace) {
		try {
			log.info("Processing P2PEnquiryResponse, for txnid ::{},{}", p2pResponse.txnId);
			messageHandler.publish(p2pResponse.txnId,p2pResponse);
			impsReqTrace.addNewEntry("PUBLISHING  P2PENQUIRYRESPONSE");
			impsReqTrace.responsecode= p2pResponse.responseCode;
		} catch (Exception e) {
			log.error("Exception in processP2PEnquiryResponse , txnId:{}, {}", p2pResponse.txnId, e);
			impsReqTrace.addNewEntry("EXCEPTION WHILE PUBLISHING THE P2PENQUIRYRESPONSE");
		}
		impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		impsReqTrace.log();
	}
	
	public void sendResponseJson(DeferredResult<Object> dr, ServiceProviderDto sp, P2PResponse resp) {
		ChannelResp channelResponse = sendResponse(resp.getResponseCode(), resp.getResult(),
				resp.getRequestId(), resp.getRrn(), resp.getTxnDate(),
				resp.getBeneName(), sp.getCheckSumKey(), resp.beneactype,
				resp.remitteractype, resp.remitterNmae, resp.txnId);
		dr.setResult(channelResponse);
	}

	public void sendResponseString(DeferredResult<Object> dr, ServiceProviderDto sp, P2PResponse resp) {
		String response;
		if (ChannelRespCode.APPROVED.equalsIgnoreCase(resp.getResponseCode())) {
			response = sendResponse(resp.getResponseCode(), resp.getResult(), resp.getRequestId(),
					resp.getRrn(), resp.getTxnDate(), resp.getBeneName(),
					sp.getCheckSumKey());
		} else {
			response = sendErrorMSP(resp.getResponseCode(), resp.getResult(), resp.requestId);
		}
		dr.setResult(response);
	}
}
