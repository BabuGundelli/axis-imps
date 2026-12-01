package olivecrypto.imps.pay.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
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
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ServerInfo;
import olivecrypto.imps.vo.ChannelResp;

@Component
@Slf4j
public class P2PPaymentService extends CommonResp {
	
	ValidateService validateService;
	FinConnector finConnector;
	MessageHandler messageHandler;
	private final ChannelProperties channelProperties;
	
	public P2PPaymentService(ValidateService validateService,FinConnector finConnector,MessageHandler messageHandler,ChannelProperties channelProperties) {
		this.validateService=validateService;
		this.finConnector=finConnector;
		this.messageHandler=messageHandler;
		this.channelProperties=channelProperties;
	}

	@Async
	public void processP2PPayRequest(String txnId,String mobserviceproviderid, String requestid, String requesttype,
			String remittormobilenumber, String remittormmid, String remittoraccntnum, String remittorname,
			String benemobilenumber, String benemmid, String amount, String traninitchannelname, String remarks,
			String checksum, String customerid, String externaltransactionid, String debitcustomerid,
			String creditpayername, String creditmessage, String deviceid, String userdata, String sessionid, String beneacctype,
			IMPSReqTrace reqTrace, DeferredResult<Object> dr, String isEncReq) {
		P2POutwardRequest req=prepareP2PPayRequest(txnId,mobserviceproviderid, requestid, requesttype, remittormobilenumber, remittormmid,
				remittoraccntnum, remittorname, benemobilenumber, benemmid, amount, traninitchannelname, remarks,
				checksum, customerid, externaltransactionid, debitcustomerid, creditpayername, creditmessage,
				deviceid, userdata, sessionid, beneacctype, reqTrace);
		processP2PPaymentRequest(req, dr, isEncReq);
	}
	
	public void processP2PPaymentRequest(P2POutwardRequest req,  DeferredResult<Object> dr, String isEncReq) {
		try {
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
			ServiceProviderDto sp = validateService.verifySeriveProvider(req.mobServiceProviderId, req.reqTrace);
			req.reqTrace.addNewEntry("SERVICEPROVIDER_VERIFIED");
			req.reqTrace.contextMap.put(ChannelTraceFields.SERVICEPROVIDER, sp);
			if("1".equals(sp.getValidateCheckSum())) {
				if(!validateService.doCheckSumP2PValidaiton(req,sp, dr, isEncReq )) {
					log.warn("{}::{} checksum failure for mspid:{}",req.reqTrace.txnId, req.reqTrace.apiName, req.mobServiceProviderId);
					req.reqTrace.logTrace("CHECKSUM_FAILURE", IMPSReqTrace.PROCESS_END);
					return;
				}
			}
			req.reqTrace.addNewEntry("CHECKSUM_VERIFIED");
			
			if (req.beneMobileNumber == null || !StringUtils.hasText(req.beneMobileNumber)) {
				log.info("{} ::{} BENE_MOBILE_NUMBER is null,Need to decline",req.txnid, req.reqTrace.apiName);
				throw new IMPSException("92","BENE_MOBILE_NUMBER NOT PRESENT");
			}
			if (!StringUtils.hasText(req.remitterMobileNumber)) {
			    log.info("{} ::{} remitter MobileNumber is null, Need to decline", req.txnid, req.reqTrace.apiName);
			    throw new IMPSException("RMP", "REMITTOR_MOBILE_NUMBER");
			}
			messageHandler.subscribe(req.txnid, Long.valueOf(channelProperties.P2PReqPayTimeOut()), new ResponseListener<Object>() {
				@Override
				public void responseReceived(Object resp) {
					req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					P2PResponse p2pResp=(P2PResponse) resp;
					if ("true".equals(isEncReq)) {
						ChannelResp response = sendResponse(p2pResp.getResponseCode(), p2pResp.getResult(),
								StringUtils.hasText(p2pResp.requestId)? p2pResp.requestId : req.requestId, p2pResp.getRrn(), p2pResp.getTxnDate(),
								p2pResp.getBeneName(), sp.getCheckSumKey(), p2pResp.beneactype,
								p2pResp.remitteractype, p2pResp.remitterNmae, p2pResp.txnId);
						dr.setResult(response);
						return;
					} /**
 * @Note: please do not take request id from the request while publishing response it always must be p2pResp.requestid
*					because there are response checks in fin outward modules 
*							serviceProvider.getResponseEnabled().equals("1")					
 */
					if(p2pResp.getRrn() == null && p2pResp.getTxnDate()==null && p2pResp.getBeneName()==null) {
						dr.setResult(sendErrorMSP(p2pResp.getResponseCode(), p2pResp.getResult(), p2pResp.requestId));
						return;
					}
					String response=sendResponse(p2pResp.getResponseCode(), p2pResp.getResult(),p2pResp.getRequestId(), p2pResp.getRrn(), p2pResp.getTxnDate(), p2pResp.getBeneName(), sp.getCheckSumKey());
					dr.setResult(response);
				}

				@Override
				public void expired() {
					log.info("{}::{} P2P API expired Resp", req.txnid,req.reqTrace.apiName);
					P2PResponse resp= (P2PResponse) req.reqTrace.contextMap.get("ACK_RESP");
					if("true".equals(isEncReq)) {
						dr.setResult(resp==null ? CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE,ChannelTraceFields.TIMEOUT,req.requestId)
								: sendResponse("91", "PROCESSOR DOWN",
								resp.getRequestId(), resp.getRrn(), resp.getTxnDate(),
								resp.getBeneName(), sp.getCheckSumKey(), resp.beneactype,
								resp.remitteractype, resp.remitterNmae, resp.txnId));
						return;
					}
					String response = resp==null?  CommonResp.getDefaultTimeOut(req.requestId) : sendResponse("91", "PROCESSOR DOWN", resp.getRequestId(),
							resp.getRrn(), resp.getTxnDate(), resp.getBeneName(),
							sp.getCheckSumKey());
					req.reqTrace.addNewEntry(IMPSReqTrace.REQ_EXP);
					dr.setResult(response);
				}
			});
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			req.reqTrace.log();	
			P2PResponse resp = finConnector.getP2PPayResp(req);
			if(resp != null && !"Y".equals(resp.getAck())) {
				messageHandler.publish(resp.txnId, resp);
			}else if(resp != null && "Y".equals(resp.getAck())) {
				req.reqTrace.contextMap.put("ACK_RESP", resp);
				log.info("{}::{} P2PPayment API ack received from switch", req.txnid, req.reqTrace.apiName);
			}
			log.info("{}::{} Api response :{} ",req.txnid,req.reqTrace.apiName ,Log.toJson(resp));		
		} catch (IMPSException e) {
			log.error("{}::{} Exception while processing P2PPaymentReques error:{}",req.reqTrace.txnId,req.reqTrace.apiName, e.getMessage());
			sendFailureMsg(req, dr, e.getCode(), e.getDescription(), isEncReq);
		} catch (Exception e) {
			log.error("{}::{}Exception while processing P2PPaymentRequest error:{}",req.reqTrace.txnId,req.reqTrace.apiName, e);
			sendFailureMsg(req, dr, ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError", isEncReq);
			messageHandler.unsubscribe(req.txnid);
		}
	}

	private P2POutwardRequest prepareP2PPayRequest(String txnId,String mobserviceproviderid, String requestid, String requesttype,
			String remittormobilenumber, String remittormmid, String remittoraccntnum, String remittorname,
			String benemobilenumber, String benemmid, String amount, String traninitchannelname, String remarks,
			String checksum, String customerid, String externaltransactionid, String debitcustomerid,
			String creditpayername, String creditmessage, String deviceid, String userdata, String sessionid,String beneacctype, IMPSReqTrace trace) {
		P2POutwardRequest req=new P2POutwardRequest();
		req.reqTrace=trace;
		req.txnid=txnId;
		req.mobServiceProviderId=mobserviceproviderid;
		req.requestId=requestid;
		req.requestType=requesttype;
		req.remitterMobileNumber=remittormobilenumber;
		req.remitterMmid=remittormmid;
		req.remitterAccntNum=remittoraccntnum;
		req.remitterName=remittorname;
		req.beneMobileNumber=benemobilenumber;
		req.beneMmid=benemmid;
		req.amount=amount;
		req.checksum=checksum;
		req.tranInitChannelName=traninitchannelname;
		req.remarks=remarks;
		req.customerId=customerid;
		req.externalTransactionId=externaltransactionid;
		req.debitCustomerId=debitcustomerid;
		req.creditPayerName=creditpayername;
		req.creditMessage=creditmessage;
		req.deviceId=deviceid;
		req.userData=userdata;
		req.sessionId=sessionid;
		req.ipAddress=ServerInfo.getIpAddress();
		req.port=ServerInfo.getPort();
		req.reqTrace = trace;
		req.reqTrace.addNewEntry("PREPARED_P2P_REQUEST");
		return req;
	}
	
	@Async
	public void processP2PRespPay(P2PResponse resp, String txnId, IMPSReqTrace impsReqTrace) {
		try {
			impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
			log.info("{}::{} Processing P2P RespPay ",txnId,impsReqTrace.apiName);
			messageHandler.publish(txnId, resp);
			impsReqTrace.addNewEntry("PUBLISHED_P2P_RESP");
			impsReqTrace.responsecode= resp.responseCode;
		} catch (Exception e) {
			impsReqTrace.addNewEntry("EXC_PUBLISHING_P2PRESP");
			log.error("{}: Exception while P2P RespPay error :{}", txnId,impsReqTrace.apiName ,e);
		}
		impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		impsReqTrace.log();
	}
	public void sendFailureMsg(P2POutwardRequest req, DeferredResult<Object> dr, String code, String description, String isEncReq) {
		if("true".equals(isEncReq)) {
			log.warn("transaction got failed:{}",req.requestId);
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
