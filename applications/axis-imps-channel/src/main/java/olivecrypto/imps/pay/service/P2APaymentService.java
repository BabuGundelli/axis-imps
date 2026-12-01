package olivecrypto.imps.pay.service;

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
import olivecrypto.imps.external.service.ServiceProviderService;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ServerInfo;
import olivecrypto.imps.vo.ChannelResp;

@Service
@Slf4j
public class P2APaymentService extends CommonResp {

	MessageHandler messageHandler;
	ServiceProviderService serviceProviderService;
	FinConnector finConnector;
	ValidateService validateService;
	private final ChannelProperties channelProperties;

	public P2APaymentService(MessageHandler messageHandler, ServiceProviderService serviceProviderService,
			FinConnector finConnector, ValidateService validateService, ChannelProperties channelProperties) {
		this.messageHandler = messageHandler;
		this.serviceProviderService = serviceProviderService;
		this.finConnector = finConnector;
		this.validateService = validateService;
		this.channelProperties = channelProperties;
	}

	@Async
	public void processP2APayRequest(String txnid, String amount, String beneAccntNum, String beneIfsc, String beneName,
			String checksum, String chequeDate, String chequeDetails, String creditMessage, String creditPayerName,
			String crnNumber, String customerId, String debitCustomerId, String deviceId, String externalTransactionId,
			String mobServiceProviderId, String remarks, String remittorAccntNum, String remittorMmid,
			String remittorMobileNumber, String remittorName, String requestId, String requestType, String sessionId,
			String tranInitChannelName, String userData, IMPSReqTrace reqTrace, DeferredResult<Object> dr,
			String rptCode, String isEncReq) {
		reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
		P2AOutwardRequest req = prepareP2APayRequest(txnid, amount, beneAccntNum, beneIfsc, beneName, checksum,
				chequeDate, chequeDetails, creditMessage, creditPayerName, crnNumber, customerId, debitCustomerId,
				deviceId, externalTransactionId, mobServiceProviderId, remarks, remittorAccntNum, remittorMmid,
				remittorMobileNumber, remittorName, requestId, requestType, sessionId, tranInitChannelName, userData,
				rptCode, reqTrace);
		processP2APaymentReq(req, dr, isEncReq);
	}

	public void processP2APaymentReq(P2AOutwardRequest req, DeferredResult<Object> dr, String isEncReq) {
		try {
			ServiceProviderDto sp = validateService.verifySeriveProvider(req.mobServiceProviderId, req.reqTrace);
			req.reqTrace.addNewEntry("SERVICEPROVIDER_VERIFIED");
			req.reqTrace.contextMap.put(ChannelTraceFields.SERVICEPROVIDER, sp);
			if("1".equals(sp.getValidateCheckSum())) {
				if(!validateService.doCheckSumP2AValidaiton(req, sp, dr, isEncReq)) {
					log.warn("{}::{} checksum failure for mspid:{}",req.reqTrace.txnId, req.reqTrace.apiName, req.mobServiceProviderId);
					req.reqTrace.logTrace("CHECKSUM_FAILURE", IMPSReqTrace.PROCESS_END);
					return;
				}
			}
			req.reqTrace.addNewEntry("CHECKSUM_VERIFIED");
			
			messageHandler.subscribe(req.txnid, Long.valueOf(channelProperties.P2AReqPayTimeOut()),
					new ResponseListener<Object>() {
				@Override
				public void responseReceived(Object resp) {
					req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					P2AResponse p2aResp = (P2AResponse) resp;
					if ("true".equals(isEncReq)) {
						ChannelResp response = sendResponse(p2aResp.getRc(), p2aResp.getResult(),
								StringUtils.hasText(p2aResp.requestid)? p2aResp.requestid : req.requestId, p2aResp.getRrn(), p2aResp.getTxnDate(),
								p2aResp.getBeneficiaryName(), sp.getCheckSumKey(), p2aResp.beneficiaryActype,
								p2aResp.remitteractype, p2aResp.remitterName, p2aResp.txnId);
						dr.setResult(response);
						return;
					}
					if(p2aResp.getRrn() == null && p2aResp.getTxnDate()==null && p2aResp.getBeneficiaryName()==null) {
						/**
						 * @Note: please do not take request id from the request while publishing response it always must be p2aResp.requestid
							because there are response checks in fin outward modules 
							serviceProvider.getResponseEnabled().equals("1")			
						 */
						dr.setResult(sendErrorMSP(p2aResp.getRc(), p2aResp.getResult(), p2aResp.requestid));
						return;
					}
					String response = sendResponse(p2aResp.getRc(), p2aResp.getResult(), p2aResp.getRequestid(),
							p2aResp.getRrn(), p2aResp.getTxnDate(), p2aResp.getBeneficiaryName(),
							sp.getCheckSumKey());
					dr.setResult(response);
				}

				@Override
				public void expired() {
					log.info("{}::{} P2APayment API expired Resp ", req.txnid, req.reqTrace.apiName);
					P2AResponse resp= (P2AResponse) req.reqTrace.contextMap.get("ACK_RESP");
					if("true".equals(isEncReq)) {
						dr.setResult(resp==null ? CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE,ChannelTraceFields.TIMEOUT,req.requestId)
								: sendResponse("91", "PROCESSOR DOWN",
								resp.getRequestid(), resp.getRrn(), resp.getTxnDate(),
								resp.getBeneficiaryName(), sp.getCheckSumKey(), resp.beneficiaryActype,
								resp.remitteractype, resp.remitterName, resp.txnId));
						return;
					}
					String response = resp==null?  CommonResp.getDefaultTimeOut(req.requestId) : sendResponse("91", "PROCESSOR DOWN", resp.getRequestid(),
							resp.getRrn(), resp.getTxnDate(), resp.getBeneficiaryName(),
							sp.getCheckSumKey());
					req.reqTrace.addNewEntry(IMPSReqTrace.REQ_EXP);
					dr.setResult(response);
				}
			});
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			req.reqTrace.log();	
			P2AResponse resp = finConnector.getP2AReqPay(req, req.txnid);
			if(resp != null && !"Y".equals(resp.getAck())) {
				messageHandler.publish(resp.txnId, resp);
			}else if(resp != null && "Y".equals(resp.getAck())) {
				req.reqTrace.contextMap.put("ACK_RESP", resp);
				log.info("{}::{} P2APayment API ack received from switch", req.txnid, req.reqTrace.apiName);
			}
			log.info("{}::{} Api response:{}",req.txnid ,req.reqTrace.apiName,Log.toJson(resp));
		} catch (IMPSException e) {
			log.error("{}::{} Exception while processing P2APaymentRequest error:{}",req.reqTrace.txnId,req.reqTrace.apiName, e.getMessage());
			sendFailureMsg(req, dr, e.getCode(), e.getDescription(), isEncReq);
		} catch (Exception e) {
			log.error("{}::{} Exception while processing P2APaymentRequest error:{}",req.reqTrace.txnId,req.reqTrace.apiName, e);
			sendFailureMsg(req, dr, ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError", isEncReq);
		}
	}	

	@Async
	public void processRespPay(P2AResponse resp, String txnId, IMPSReqTrace impsReqTrace) {
		try {
			impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
			log.info("{}::{} Processing P2A RespPay", txnId, impsReqTrace.apiName);
			messageHandler.publish(resp.txnId, resp);
			impsReqTrace.addNewEntry("PUBLISHED_P2A_RESP");
			impsReqTrace.responsecode= resp.rc;
			impsReqTrace.result= resp.result;
		} catch (Exception e) {
			log.error("{}::{} Exception while P2A RespPay error :{}", txnId,impsReqTrace.apiName, e);
			impsReqTrace.addNewEntry("EXC_PUBLISHING_P2ARESP");
		}
		impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		impsReqTrace.log();
	}

	private P2AOutwardRequest prepareP2APayRequest(String txnid, String amount, String beneAccntNum, String beneIfsc,
			String beneName, String checksum, String chequeDate, String chequeDetails, String creditMessage,
			String creditPayerName, String crnNumber, String customerId, String debitCustomerId, String deviceId,
			String externalTransactionId, String mobServiceProviderId, String remarks, String remittorAccntNum,
			String remittorMmid, String remittorMobileNumber, String remittorName, String requestId, String requestType,
			String sessionId, String tranInitChannelName, String userData,String rptCode, IMPSReqTrace trace) {
		P2AOutwardRequest req = new P2AOutwardRequest();
		req.reqTrace = trace;
		req.txnid = txnid;
		req.amount = amount;
		req.beneAccntNum = beneAccntNum;
		req.beneIfsc = beneIfsc;
		req.beneName = beneName;
		req.checksum = checksum;
		req.chequeDate = chequeDate;
		req.chequeDetails = chequeDetails;
		req.creditMessage = creditMessage;
		req.creditPayerName = creditPayerName;
		req.crnNumber = crnNumber;
		req.customerId = customerId;
		req.debitCustomerId = debitCustomerId;
		req.deviceId = deviceId;
		req.externalTransactionId = externalTransactionId;
		req.mobServiceProviderId = mobServiceProviderId;
		req.remarks = remarks;
		req.remitterAccntNum = remittorAccntNum;
		req.remitterMmid = remittorMmid;
		req.remitterMobileNumber = remittorMobileNumber;
		req.remitterName = remittorName;
		req.requestId = requestId;
		req.requestType = requestType;
		req.sessionId = sessionId;
		req.tranInitChannelName = tranInitChannelName;
		req.userData = userData;
		req.txnid = txnid;
		req.ipAddress = ServerInfo.getIpAddress();
		req.port = ServerInfo.getPort();
		req.rptCode=rptCode;
		req.reqTrace = trace;
		trace.addNewEntry("PREPARED_P2A_REQUEST");
		return req;
	}

	public void sendFailureMsg(P2AOutwardRequest req, DeferredResult<Object> dr, String code, String description, String isEncReq) {
		if("true".equals(isEncReq)) {
			ChannelResp response = new ChannelResp();
			response.setResponsecode(code);
			response.setDescription(description);
			response.setRequestid(req.requestId);
			dr.setResult(response);
		} else
			dr.setResult(sendError(code, description));
		req.reqTrace.failureMsg = description;
		req.reqTrace.responsecode = code;
		req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		req.reqTrace.log();
	}
}
