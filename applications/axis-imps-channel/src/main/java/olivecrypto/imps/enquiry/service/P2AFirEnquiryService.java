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
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.ServerInfo;
import olivecrypto.imps.vo.ChannelResp;

@Component
@Slf4j
public class P2AFirEnquiryService extends CommonResp {

	ValidateService validateService;
	MessageHandler messageHandler;
	MetaConnector metaConnector;
	private final ChannelProperties channelProperties;

	public P2AFirEnquiryService(ValidateService validateService, MessageHandler messageHandler,
			MetaConnector metaConnector, ChannelProperties channelProperties) {
		this.validateService = validateService;
		this.messageHandler = messageHandler;
		this.metaConnector = metaConnector;
		this.channelProperties = channelProperties;
	}
	
	@Async
	public void processP2AFirEnquiry(String mobServiceProviderId, String requestId, String requestType,
			String remittorMobileNumber, String remittorMmid, String checksum, IMPSReqTrace reqTrace,
			DeferredResult<Object> dr, String isEncReq) {
		reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
		log.info("{} :: {} Processing P2AFirEnquiry Request ", reqTrace.txnId, reqTrace.apiName);
		P2AFirEnquiryRequest req = prepareP2AFirEnqRequest(mobServiceProviderId, requestId, requestType,
				remittorMobileNumber, remittorMmid, reqTrace);
		processP2AFirEnquiryReq(req, dr, isEncReq);
	}
	
	public void processP2AFirEnquiryReq(P2AFirEnquiryRequest req, DeferredResult<Object> dr, String isEncReq) {
		try {
			req.reqTrace.addNewEntry("VALIDATING SERVICEPROVIDER");
			ServiceProviderDto sp = validateService.verifySeriveProvider(req.mspid, req.reqTrace);
			req.reqTrace.addNewEntry("VALIDATING CHECKSUM");
			if(!validateService.doCheckSumValidaitonP2AFir(req, sp, dr, isEncReq)) {
				log.warn("{}::{} check sum failure for mspid:{}", req.reqTrace.txnId, req.reqTrace.apiName, req.mspid);
				req.reqTrace.failureMsg = "CHECKSUM_FAILURE";
				req.reqTrace.logTrace(IMPSReqTrace.PROCESS_END);
				return;
			}
			messageHandler.subscribe(req.txnid, Long.valueOf(channelProperties.enquiryTimeOut()),new ResponseListener<Object>() {
						@Override
						public void responseReceived(Object resp) {
							req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
							P2FirResponse p2FirResp = (P2FirResponse) resp;
							if ("true".equals(isEncReq)) {
								sendResponseJson(dr, sp, p2FirResp);
							} else {
								sendResponseString(dr, sp, p2FirResp);
							}
						}

						@Override
						public void expired() {
							log.info("P2AFirEnquiry API expired Resp --> txnid {}, reqid::{}", req.txnid,req.requestid);
							dr.setResult("true".equals(isEncReq) ? CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE,ChannelTraceFields.TIMEOUT,req.requestid) : CommonResp.getDefaultTimeOut(req.requestid));
						}
					});
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			req.reqTrace.log();
			P2FirResponse resp = metaConnector.getStatusP2AFirEnquiry(req);
//			messageHandler.publish(result.getTxnId(), result);
			if (resp != null) {
				if ("N".equalsIgnoreCase(resp.getResult())) {
					log.info("{} :: {} P2AFirEnquiry request failed due to {} so, publishing the response", resp.txnId, resp.getResult(), resp.result);
					messageHandler.publish(resp.txnId, resp);
				}
			}
		} catch (IMPSException e) {
			log.error("{} :: {} Exception while processing P2AFirEnquiry Req ", req.reqTrace.txnId, req.reqTrace.apiName);
			sendFailureMsg(req, dr, e.getCode(), e.getDescription(), isEncReq);
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing P2AFirEnquiry Req ", req.reqTrace.txnId, req.reqTrace.apiName);
			sendFailureMsg(req, dr, ChannelRespCode.SYSTEM_MALFUNCTION,"SystemError", isEncReq);
			messageHandler.unsubscribe(req.txnid);
			//dr.setResult(sendError(ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError"));
		}
	}

	private P2AFirEnquiryRequest prepareP2AFirEnqRequest(String mobServiceProviderId, String requestId,
			String requestType, String remittorMobileNumber, String remittorMmid, IMPSReqTrace reqTrace) {
		reqTrace.addNewEntry("REQUEST PREPARING");
		P2AFirEnquiryRequest req = new P2AFirEnquiryRequest();
		req.mspid = mobServiceProviderId;
		req.requesttype = requestType;
		req.remittermobilenumber = remittorMobileNumber;
		req.remittermmid = remittorMmid;
		req.requestid = requestId;
		req.txnid = reqTrace.getTxnId();
		req.reqTrace = reqTrace;
		req.ipAddress=ServerInfo.getIpAddress();
		req.port=ServerInfo.getPort();
		return req;
	}
	public void sendFailureMsg(P2AFirEnquiryRequest req, DeferredResult<Object> dr, String code,String description, String isEncReq) {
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
	
	public void processP2AFirEnquiryResponse(P2FirResponse firResponse, IMPSReqTrace impsReqTrace) {
		try {
			log.info("Processing P2AFirEnquiryResponse, for txnid ::{},{}", firResponse.txnId);
			messageHandler.publish(firResponse.txnId,firResponse);
			impsReqTrace.addNewEntry("PUBLISHING  P2AFIRENQUIRYRESPONSE");
			impsReqTrace.responsecode= firResponse.rc;
		} catch (Exception e) {
			log.error("Exception in processP2AFirEnquiryResponse , txnId:{}, {}", firResponse.txnId, e);
			impsReqTrace.addNewEntry("EXCEPTION WHILE PUBLISHING THE P2AFIRENQUIRYRESPONSE");
		}
		impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		impsReqTrace.log();
	}
	
	public void sendResponseJson(DeferredResult<Object> dr, ServiceProviderDto sp, P2FirResponse resp) {
		ChannelResp channelResponse = sendResponse(resp.getRc(), resp.getResult(),
				resp.getRequestid(), resp.getRrn(), resp.getTxnDate(),
				resp.getBeneficiaryName(), sp.getCheckSumKey(), resp.beneficiaryActype,
				resp.remitterActype, resp.remitterName, resp.txnId);
		dr.setResult(channelResponse);
	}

	public void sendResponseString(DeferredResult<Object> dr, ServiceProviderDto sp, P2FirResponse resp) {
		String response;
		if (ChannelRespCode.APPROVED.equalsIgnoreCase(resp.getRc())) {
			response = sendResponse(resp.getRc(), resp.getResult(), resp.getRequestid(),
					resp.getRrn(), resp.getTxnDate(), resp.getBeneficiaryName(),
					sp.getCheckSumKey());
		} else {
			response = sendErrorMSP(resp.getRc(), resp.getResult(), resp.requestid);
		}
		dr.setResult(response);
	}
}
