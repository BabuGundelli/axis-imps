package olivecrypto.imps.namingenquiry.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.async.DeferredResult;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.MetaConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ServiceProviderService;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ServerInfo;
import olivecrypto.imps.vo.ChannelResp;

@Service
@Slf4j
public class NamingEnquiryService extends CommonResp {
	
	MessageHandler messageHandler;
	ServiceProviderService serviceProviderService;
	MetaConnector metaConnector;
	private final ChannelProperties channelProperties;
	ValidateService validateService;
	
	public NamingEnquiryService(MessageHandler messageHandler, ServiceProviderService serviceProviderService,
			MetaConnector metaConnector,ChannelProperties channelProperties, ValidateService validateService) {
		this.messageHandler = messageHandler;
		this.serviceProviderService = serviceProviderService;
		this.metaConnector = metaConnector;
		this.channelProperties=channelProperties;
		this.validateService = validateService;
	}
	
	@Async
	public void processP2PNameInquiry(String mob_service_provider_id, String request_id, String request_type,
			String remittor_mobile_number, String remittor_mmid, String remittor_accnt_num, String remittor_name,
			String bene_mobile_number, String bene_mmid, String amount, String tran_init_channel_name, String remarks,
			String checksum, String customer_id, String external_transaction_id, String debit_customer_id,
			String credit_payer_name, String credit_message, String device_id, String user_data, String session_id, IMPSReqTrace reqTrace, DeferredResult<Object> dr, String isEncReq){
		try {
			reqTrace.addNewEntry("PREPARING REQUEST");
			P2PNamingEnquiryRequest req = prepareP2PRequest(mob_service_provider_id, request_id, request_type,
					remittor_mobile_number, remittor_mmid, remittor_accnt_num, remittor_name, bene_mobile_number,
					bene_mmid, amount, tran_init_channel_name, remarks, checksum, customer_id, external_transaction_id,
					debit_customer_id, credit_payer_name, credit_message, device_id, user_data, reqTrace);
			processP2PNamingEnq(dr, req, isEncReq);
		} catch (Exception e) {
			log.error("Exception in processP2PNameInquiry for txnid:{}",reqTrace.txnId,e);
			dr.setResult("true".equals(isEncReq) ? CommonResp.getDefaultResponse(ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError", request_id) : CommonResp.getTechnicalError());
			reqTrace.failureMsg=e.getMessage();
			reqTrace.addNewEntry("EXCEPTION WHILE PREPARING REQUEST");
			reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			reqTrace.log();
		}

	}

	public void processP2PNamingEnq(DeferredResult<Object> dr,P2PNamingEnquiryRequest req, String isEncReq) {
		try {
			req.reqTrace.addNewEntry("PROCESSING P2PNamingInquiryRequest");
			log.info("{} :: {} processing the P2PNamingInquiryRequest",req.reqTrace.txnId,req.reqTrace.apiName);
			req.reqTrace.addNewEntry("VALIDATING SERVICEPROVIDER");
			ServiceProviderDto sp = verifySeriveProvider(req.mspid,req.reqTrace);
			req.reqTrace.addNewEntry("VALIDATING CHECKSUM");
			if(!validateService.doCheckSumValidaiton(req,sp, dr, isEncReq)) {
				log.warn("{}::{} check sum failure for mspid:{}", req.reqTrace.txnId, req.reqTrace.apiName, req.mspid);
				req.reqTrace.failureMsg = "CHECKSUM_FAILURE";
				req.reqTrace.logTrace(IMPSReqTrace.PROCESS_END);
				return;
			}
			messageHandler.subscribe(req.txnid,Long.valueOf(channelProperties.P2PNamingTimeOut()), new ResponseListener<Object>() {
				@Override
				public void responseReceived(Object resp) {
					P2PResponse p2pResp = (P2PResponse)resp;
					if("true".equals(isEncReq)) {
						ChannelResp channResp = sendResponse(p2pResp.getResponseCode(), p2pResp.getResult(),
								p2pResp.getRequestId(), p2pResp.getRrn(), p2pResp.getTxnDate(),
								p2pResp.getBeneName(), sp.getCheckSumKey(), p2pResp.beneactype,
								p2pResp.remitteractype, p2pResp.remitterNmae, p2pResp.txnId);
						dr.setResult(channResp);
					} else {
						String response=sendResponse(p2pResp.getResponseCode(), p2pResp.getResult(),p2pResp.getRequestId(), p2pResp.getRrn(), p2pResp.getTxnDate(), p2pResp.getBeneName(),sp.getCheckSumKey());
						dr.setResult(response);
					}
				}

				@Override
				public void expired() {	
					req.reqTrace.addNewEntry(IMPSReqTrace.REQ_EXP);
					log.warn("P2PNamingEnquiry API expired Resp --> txnid {}, reqid::{}", req.txnid,req.requestid);
					dr.setResult("true".equals(isEncReq) ? CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE,ChannelTraceFields.TIMEOUT,req.requestid) : CommonResp.getDefaultTimeOut(req.requestid));
				}
			});
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			req.reqTrace.log();
			P2PResponse resp = metaConnector.getP2PReqValAdd(req);
			log.info(" Api response {} for the requestid:{}", Log.toJson(resp),req.requestid);			
		} catch (IMPSException e) {
			log.error("Exception in processP2PNamingEnq for txnid:{} and requestid:{} details:{}",req.txnid,req.requestid,e.getMessage());
			sendFailureMsg(req, dr, e.getCode(), e.getDescription(), isEncReq);
		}catch(Exception e) {
			log.error("Exception in processP2PNamingEnq for txnid:{} and requestid:{} details:{}",req.txnid,req.requestid,e);
			messageHandler.unsubscribe(req.txnid);
			sendFailureMsg(req, dr, ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError", isEncReq);
		}
	}

	private P2PNamingEnquiryRequest prepareP2PRequest(String mob_service_provider_id, String request_id,
			String request_type, String remittor_mobile_number, String remittor_mmid, String remittor_accnt_num,
			String remittor_name, String bene_mobile_number, String bene_mmid, String amount,
			String tran_init_channel_name, String remarks, String checksum, String customer_id,
			String external_transaction_id, String debit_customer_id, String credit_payer_name, String credit_message,
			String device_id, String user_data, IMPSReqTrace reqTrace) {
		P2PNamingEnquiryRequest req = new P2PNamingEnquiryRequest();
		req.reqTrace=reqTrace;
		req.txnid = reqTrace.txnId;
		req.mspid = mob_service_provider_id;
		req.requestid = request_id;
		req.requesttype = request_type;
		req.remittermobilenumber = remittor_mobile_number;
		req.remittermmid = remittor_mmid;
		req.remitteraccntnum = remittor_accnt_num;
		req.remittername = remittor_name;
		req.benemobilenumber = bene_mobile_number;
		req.benemmid = bene_mmid;
		req.amount = amount;
		req.traninitchannelname = tran_init_channel_name;
		req.remarks = remarks;
		req.checksum = checksum;
		req.CUSTOMER_ID = customer_id;
		req.EXTERNAL_TRANSACTION_ID = external_transaction_id;
		req.DEBIT_CUSTOMER_ID = debit_customer_id;
		req.CREDIT_PAYER_NAME = credit_payer_name;
		req.CREDIT_MESSAGE = credit_message;
		req.DEVICE_ID = device_id;
		req.userdata = user_data;
		req.ipAddress=ServerInfo.getIpAddress();
		req.port=ServerInfo.getPort();
		return req;
	}

	private ServiceProviderDto verifySeriveProvider(String mspid,IMPSReqTrace req) throws IMPSException {
		log.info("Processing {} for txnid:{}",req.apiName,req.txnId);
		ServiceProviderDto sp = serviceProviderService.getServiceProviderByMspId(mspid).block();
		if(sp==null) {
			throw new IMPSException(ChannelRespCode.CHECKSUM_VALIDATION_FAILURE,"Check Sum Error");
		}
		req.contextMap.put(ChannelTraceFields.SERVICEPROVIDER, sp);
		return sp;
	}

	
	@Async
	public void processP2ANameInquiry(String mob_service_provider_id, String request_id, String request_type,
			String remittor_mobile_number, String remittor_mmid, String remittor_name, String remittor_accnt_num,
			String bene_accnt_num, String bene_ifsc, String remarks, String tran_init_channel_name, String checksum,
			IMPSReqTrace reqTrace, DeferredResult<Object> dr, String isEncReq) {

		try {
			reqTrace.addNewEntry("PREPARING REQUEST");
			P2ANamingInquiryRequest req = prepareP2aRequest(mob_service_provider_id, request_id, request_type, remittor_mmid,
					remittor_name, remittor_accnt_num, bene_accnt_num, bene_ifsc, remarks, tran_init_channel_name,
					checksum, reqTrace, remittor_mobile_number);
			processP2ANamingEnq(req, dr, isEncReq);
		} catch (Exception e) {
			log.error("Exception in processP2ANameInquiry for txnid:{}",reqTrace.txnId,e);
			dr.setResult("true".equals(isEncReq) ? CommonResp.getDefaultResponse(ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError", request_id) : CommonResp.getTechnicalError());
			reqTrace.failureMsg=e.getMessage();
			reqTrace.addNewEntry("EXCEPTION WHILE PREPARING REQUEST");
			reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			reqTrace.log();
		}

	}

	public void processP2ANamingEnq(P2ANamingInquiryRequest req,DeferredResult<Object> dr, String isEncReq) {           
		try {
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
			log.info("{} :: {} processing the P2ANamingInquiryRequest",req.reqTrace.txnId,req.reqTrace.apiName);
			req.reqTrace.addNewEntry("VALIDATING SERVICEPROVIDER");
			ServiceProviderDto sp = verifySeriveProvider(req.mspid, req.reqTrace);
			if (!validateService.doCheckSumValidaitonP2A(req,sp, dr, isEncReq)) {
				log.warn("{}::{} check sum failure for mspid:{}", req.reqTrace.txnId, req.reqTrace.apiName, req.mspid);
				req.reqTrace.failureMsg = "CHECKSUM_FAILURE";
				req.reqTrace.logTrace(IMPSReqTrace.PROCESS_END);
				return;
			}
			messageHandler.subscribe(req.txnid,Long.valueOf(channelProperties.P2ANamingTimeOut()), new ResponseListener<Object>() {	
				@Override
				public void responseReceived(Object resp) {
					P2AResponse p2aResp = (P2AResponse) resp;
					if ("true".equals(isEncReq)) {
						ChannelResp response = sendResponse(p2aResp.getRc(), p2aResp.getResult(),
								p2aResp.getRequestid(), p2aResp.getRrn(), p2aResp.getTxnDate(),
								p2aResp.getBeneficiaryName(), sp.getCheckSumKey(), p2aResp.beneficiaryActype,
								p2aResp.remitteractype, p2aResp.remitterName, p2aResp.txnId);
						dr.setResult(response);
					} else {
						String response = sendResponse(p2aResp.getRc(), p2aResp.getResult(), p2aResp.getRequestid(),
								p2aResp.getRrn(), p2aResp.getTxnDate(), p2aResp.getBeneficiaryName(),
								sp.getCheckSumKey());
						dr.setResult(response);
					}
				}

				@Override
				public void expired() {	
					req.reqTrace.addNewEntry(IMPSReqTrace.REQ_EXP);
					log.warn("P2ANamingEnquiry API expired Resp --> txnid {}, reqid::{}", req.txnid,req.requestid);
					dr.setResult("true".equals(isEncReq) ? CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE,ChannelTraceFields.TIMEOUT,req.requestid) : CommonResp.getDefaultTimeOut(req.requestid));
				}
			});
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			req.reqTrace.log();
			P2AResponse resp= metaConnector.getP2AReqValAdd(req);
			log.info(" Api response {} for the requestid:{}", Log.toJson(resp),req.requestid);			
		} catch (IMPSException e) {
			log.error("Exception in processP2ANamingEnq for txnid:{} and requestid:{} details:{}",req.txnid,req.requestid,e.getMessage());
			sendFailureMsg(req, dr, e.getCode(), e.getDescription(), isEncReq);
		} catch (Exception e) {
			log.error("Exception in processP2ANamingEnq for txnid:{} and requestid:{} details:{}",req.txnid,req.requestid,e);
			sendFailureMsg(req, dr, ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError", isEncReq);
			messageHandler.unsubscribe(req.txnid);
		}
	}

	public void sendFailureMsg(P2ANamingInquiryRequest req, DeferredResult<Object> dr, String code,
			String description, String isEncReq) {
		if ("true".equals(isEncReq)) {
			ChannelResp response = new ChannelResp();
			response.setResponsecode(code);
			response.setDescription(description);
			response.setRequestid(req.requestid);
			dr.setResult(response);
		} else
			dr.setResult(sendError(code, description));
		req.reqTrace.failureMsg = description;
		req.reqTrace.responsecode = code;
		req.reqTrace.log();
	}

	public void sendFailureMsg(P2PNamingEnquiryRequest req, DeferredResult<Object> dr, String code,
			String description, String isEncReq) {
		if ("true".equals(isEncReq)) {
			ChannelResp response = new ChannelResp();
			response.setResponsecode(code);
			response.setDescription(description);
			response.setRequestid(req.requestid);
			dr.setResult(response);
		} else
			dr.setResult(sendError(code, description));
		req.reqTrace.failureMsg = description;
		req.reqTrace.responsecode = code;
		req.reqTrace.log();
	}

	private P2ANamingInquiryRequest prepareP2aRequest(String mob_service_provider_id, String request_id, String request_type,
			String remittor_mmid, String remittor_name, String remittor_accnt_num, String bene_accnt_num,
			String bene_ifsc, String remarks, String tran_init_channel_name, String checksum, IMPSReqTrace reqTrace, String remittor_mobile_number) {
		P2ANamingInquiryRequest req = new P2ANamingInquiryRequest();
		req.mspid = mob_service_provider_id;
		req.requestid = request_id;
		req.requesttype = request_type;
		req.remittermobilenumber = remittor_mobile_number;
		req.remittermmid = remittor_mmid;
		req.txnid = reqTrace.txnId;
		req.remitteraccno = remittor_accnt_num;
		req.remarks = remarks;
		req.remittername = remittor_name;
		req.beneaccno = bene_accnt_num;
		req.beneifsc = bene_ifsc;
		req.tranchannel = tran_init_channel_name;
		req.checksum = checksum;
		req.txnid = reqTrace.txnId;
		req.reqTrace=reqTrace;
		req.ipAddress=ServerInfo.getIpAddress();
		req.port=ServerInfo.getPort();
		return req;
	}

	public void processP2ARespValAdd(P2AResponse p2aResp, IMPSReqTrace impsReqTrace) {
		try {
			log.info("Processing RespValAddData, for txnid ::{},{}", p2aResp.txnId);
			messageHandler.publish(p2aResp.txnId,p2aResp);
			impsReqTrace.addNewEntry("PUBLISHING  P2ARESPONSE");
			impsReqTrace.responsecode= p2aResp.rc;
		} catch (Exception e) {
			log.error("Exception in RespValAddData , txnId:{}, {}", p2aResp.txnId, e);
			impsReqTrace.addNewEntry("EXCEPTION WHILE PUBLISHING THE P2ARESPONSE");
		}
		impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		impsReqTrace.log();
	}
	
	public void processP2PRespValAdd(P2PResponse p2pResp, IMPSReqTrace impsReqTrace) {
		try {
			log.info("Processing P2P RespValAddData, for txnid ::{},{}", p2pResp.txnId);		
			messageHandler.publish(p2pResp.txnId,p2pResp);
			impsReqTrace.addNewEntry("PUBLISHING THE P2ARESPONSE");
			impsReqTrace.responsecode= p2pResp.responseCode;
		} catch (Exception e) {
			log.error("Exception in P2P RespValAddData , txnId:{}, {}", p2pResp.txnId, e);
		}
		impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		impsReqTrace.log();
	}

}
