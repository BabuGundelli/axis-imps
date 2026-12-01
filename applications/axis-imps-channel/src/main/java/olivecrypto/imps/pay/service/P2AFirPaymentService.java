package olivecrypto.imps.pay.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.async.DeferredResult;

import io.micrometer.common.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.FinConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2Fir.FIRrequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ServerInfo;
import olivecrypto.imps.vo.ChannelResp;

@Service
@Slf4j
public class P2AFirPaymentService extends CommonResp {

	ValidateService validateService;
	MessageHandler messageHandler;
	FinConnector finConnector;
	private final ChannelProperties channelProperties;

	public P2AFirPaymentService(ValidateService validateService, MessageHandler messageHandler,
			FinConnector finConnector, ChannelProperties channelProperties) {
		this.validateService = validateService;
		this.messageHandler = messageHandler;
		this.finConnector = finConnector;
		this.channelProperties = channelProperties;
	}

	@Async
	public void processFirPayRequest(String txnId, String mobserviceproviderid, String requestid, String requesttype,
			String remittormobilenumber, String remittormmid, String remittoraccntnum, String remittorname,
			String beneaccntnum, String beneifsc, String amount, String traninitchannelname, String remarks,
			String isforeignremittance, String correspondentbankifsc, String respondentaccountno, String respondentname,
			String originatorname, String originatorid, String originatoraddress, String beneficiarycustomername,
			String purposecode, String checksum, IMPSReqTrace reqTrace, DeferredResult<Object> dr, String isEncReq) {

		P2AOutwardRequest req = prepareP2APayRequest(txnId, mobserviceproviderid, requestid, requesttype,
				remittormobilenumber, remittormmid, remittoraccntnum, remittorname, beneaccntnum, beneifsc, amount,
				traninitchannelname, remarks, isforeignremittance, correspondentbankifsc, respondentaccountno,
				respondentname, originatorname, originatorid, originatoraddress, beneficiarycustomername, purposecode,
				checksum, reqTrace);
		try {
			// Validate Mandatory Parameters
			if (isforeignremittance.equals("Y")) {
				if (StringUtils.isBlank(correspondentbankifsc) || StringUtils.isBlank(respondentaccountno)
						|| StringUtils.isBlank(respondentname) || StringUtils.isBlank(originatorname)
						|| StringUtils.isBlank(originatorid) || StringUtils.isBlank(originatoraddress)
						|| StringUtils.isBlank(beneficiarycustomername) || StringUtils.isBlank(requestid)
						|| StringUtils.isBlank(purposecode)) {
					log.info("Missing Foreign Inward Remittance Parameters");
					sendFailureMsg(req, dr,"RMP", "MISSING PARAMETER", isEncReq);
					return;
				}
				req.reqTrace.contextMap.put(ChannelTraceFields.ISFOREIGNREMITTANCE, "Y");
			}
			ServiceProviderDto sp = validateService.verifyfirSeriveProvider(req.mobServiceProviderId,reqTrace);
			reqTrace.addNewEntry("SERVICEPROVIDER_VALIDATED");
			if(req.beneAccntNum == null || StringUtils.isBlank(req.beneAccntNum)) {
				log.info("{} ::{} BENE_ACCNT_NUM is null,Need to decline",req.txnid, req.reqTrace.apiName);
				throw new IMPSException("92","BENE_ACCOUNT_NO NOT PRESENT");
			}
			req.reqTrace.contextMap.put(ChannelTraceFields.SERVICEPROVIDER, sp);
			if("1".equals(sp.getValidateCheckSum())) {
				if(!validateService.docheckSumValidationFirPay(req, sp,dr, isEncReq)) {
					log.warn("{}::{} check sum failure for mspid:{}", req.reqTrace.txnId, req.reqTrace.apiName, req.mobServiceProviderId);
					req.reqTrace.failureMsg = "CHECKSUM_FAILURE";
					req.reqTrace.logTrace(IMPSReqTrace.PROCESS_END);
					return;
				}
			}
			reqTrace.addNewEntry("CHECKSUM_VALIDATED");
			messageHandler.subscribe(req.txnid, Long.valueOf(channelProperties.P2AFirReqPayTimeOut()),
					new ResponseListener<Object>() {

						@Override
						public void responseReceived(Object resp) {
							req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
							P2FirResponse firResp = (P2FirResponse) resp;
							if ("true".equals(isEncReq)) {
								ChannelResp response = sendResponse(firResp.getRc(), firResp.getResult(),
										!StringUtils.isEmpty(firResp.getRequestid())? firResp.requestid : req.requestId, firResp.getRrn(), firResp.getTxnDate(),
										firResp.getBeneficiaryName(), sp.getCheckSumKey(), firResp.beneficiaryActype,
										firResp.remitterActype, firResp.remitterName, firResp.txnId);
								dr.setResult(response);
								return;
							} 
/**
 * @Note: please do not take request id from the request while publishing response it always must be p2firResp.requestid
						*	because there are response checks in fin outward modules 
						*				serviceProvider.getResponseEnabled().equals("1")
 */
							
							if(firResp.getRrn() == null && firResp.getTxnDate()==null && firResp.getBeneficiaryName()==null) {
								dr.setResult(sendErrorMSP(firResp.getRc(), firResp.getResult(), firResp.requestid));
								return;
							}
							
							String response = sendResponse(firResp.getRc(), firResp.getResult(), firResp.getRequestid(),
									firResp.getRrn(), firResp.getTxnDate(), firResp.getBeneficiaryName(),
									sp.getCheckSumKey());
							dr.setResult(response);
						}

						@Override
						public void expired() {
							log.info("{}::{} P2AFIR Pay API expired Resp", req.txnid, req.reqTrace.apiName);
							P2FirResponse resp= (P2FirResponse) req.reqTrace.contextMap.get("ACK_RESP");
							if("true".equals(isEncReq)) {
								dr.setResult(resp==null ? CommonResp.getDefaultResponse(ChannelRespCode.ISSUER_INOPERATIVE,ChannelTraceFields.TIMEOUT,req.requestId)
										: sendResponse("91", "PROCESSOR DOWN",
										resp.getRequestid(), resp.getRrn(), resp.getTxnDate(),
										resp.getBeneficiaryName(), sp.getCheckSumKey(), resp.beneficiaryActype,
										resp.remitterActype, resp.remitterName, resp.txnId));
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
			P2FirResponse resp = finConnector.getP2AFirRespPay(req);	
			if(resp != null && !"Y".equals(resp.getAck())) {
				messageHandler.publish(resp.txnId, resp);
			}else if(resp != null && "Y".equals(resp.getAck())) {
				req.reqTrace.contextMap.put("ACK_RESP", resp);
				log.info("{}::{} P2AFIRPayment API ack received from switch", req.txnid, req.reqTrace.apiName);
			}
			log.info("{}::{}  Api response :{}",req.txnid,req.reqTrace.apiName,Log.toJson(resp));
		} catch (IMPSException e) {
			log.error("{}::{}Exception while processing P2AFirPaymentRequest error:{}",req.reqTrace.txnId,req.reqTrace.apiName, e.getMessage());
			sendFailureMsg(req, dr, e.getCode(), e.getDescription(), isEncReq);
		} catch (Exception e) {
			log.error("{}::{} Exception while processing P2AFirPaymentRequest error:{}", req.txnid,	req.reqTrace.apiName, e);
			sendFailureMsg(req, dr, ChannelRespCode.SYSTEM_MALFUNCTION, "SystemError", isEncReq);
			messageHandler.unsubscribe(req.txnid);
		}
	}

	private P2AOutwardRequest prepareP2APayRequest(String txnid, String mobserviceproviderid, String requestid,
			String requesttype, String remittormobilenumber, String remittormmid, String remittoraccntnum,
			String remittorname, String beneaccntnum, String beneifsc, String amount, String traninitchannelname,
			String remarks, String isforeignremittance, String correspondentbankifsc, String respondentaccountno,
			String respondentname, String originatorname, String originatorid, String originatoraddress,
			String beneficiarycustomername, String purposecode, String checksum, IMPSReqTrace reqTrace) {
		P2AOutwardRequest req = new P2AOutwardRequest();
		req.reqTrace = reqTrace;
		req.txnid = txnid;
		req.amount = amount;
		req.beneAccntNum = beneaccntnum;
		req.beneIfsc = beneifsc;
		req.checksum = checksum;
		req.mobServiceProviderId = mobserviceproviderid;
		req.remarks = remarks;
		req.remitterAccntNum = remittoraccntnum;
		req.remitterMmid = remittormmid;
		req.remitterMobileNumber = remittormobilenumber;
		req.remitterName = remittorname;
		req.requestId = requestid;
		req.requestType = requesttype;
		req.tranInitChannelName = traninitchannelname;
		req.remarks = remarks;
		req.fir = prepareFirRequest(isforeignremittance, correspondentbankifsc, respondentaccountno, respondentname,
				originatorname, originatorid, originatoraddress, beneficiarycustomername, purposecode);
		req.ipAddress = ServerInfo.getIpAddress();
		req.port = ServerInfo.getPort();
		reqTrace.addNewEntry("PREPARED_P2AFIR_REQUEST");
		req.reqTrace = reqTrace;
		return req;
	}

	private FIRrequest prepareFirRequest(String isFoeignRemittance, String correspondentBankIfsc,
			String respondentAccountNumber, String respondentName, String originatorName, String originatorId,
			String originatorAddress, String beneficiaryCustomerName, String purposeCode) {
		FIRrequest fir = new FIRrequest();
		fir.isFoeignRemittance = isFoeignRemittance;
		fir.correspondentBankIfsc = correspondentBankIfsc;
		fir.respondentAccountNumber = respondentAccountNumber;
		fir.respondentName = respondentName;
		fir.originatorName = originatorName;
		fir.originatorId = originatorId;
		fir.originatorAddress = originatorAddress;
		fir.beneficiaryCustomerName = beneficiaryCustomerName;
		fir.purposeCode = purposeCode;
		return fir;
	}

	@Async
	public void processP2AFirRespPay(P2FirResponse firResp, IMPSReqTrace impsReqTrace) {
		try {
			log.info("{}::{} Processing P2AFIR RespPay ",firResp.txnId,impsReqTrace.apiName);
			impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
			messageHandler.publish(firResp.getTxnId(), firResp);
			impsReqTrace.addNewEntry("PUBLISHED_P2AFIR_RESP");
			impsReqTrace.responsecode= firResp.rc;
		} catch (Exception e) {
			log.error("{}::{} Exception in processP2AFirRespPay error:{} ", firResp.getTxnId(),impsReqTrace.apiName, e);
			impsReqTrace.addNewEntry("EXC_PUBLISHING_P2AFIRRESP");
		}
		impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		impsReqTrace.log();
	}

	public void sendFailureMsg(P2AOutwardRequest req, DeferredResult<Object> dr, String code, String description, String isEncReq) {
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
