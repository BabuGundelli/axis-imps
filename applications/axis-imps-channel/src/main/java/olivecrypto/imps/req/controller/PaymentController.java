package olivecrypto.imps.req.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.pay.service.P2AFirPaymentService;
import olivecrypto.imps.pay.service.P2APaymentService;
import olivecrypto.imps.pay.service.P2PPaymentService;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Util;

@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class PaymentController extends CommonResp {

	private final ChannelProperties channelProperties;
	P2APaymentService p2aPaymentService;
	P2PPaymentService p2pPaymentService;
	P2AFirPaymentService firPaymentService;

	public PaymentController(P2APaymentService p2aPaymentService, P2PPaymentService p2pPaymentService,
			P2AFirPaymentService firPaymentService, ChannelProperties channelProperties) {
		this.p2aPaymentService = p2aPaymentService;
		this.p2pPaymentService = p2pPaymentService;
		this.firPaymentService = firPaymentService;
		this.channelProperties = channelProperties;
	}

	@RequestMapping(value = "/impsp2a", params = "REQUEST_TYPE=R", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody DeferredResult<Object> processP2A(
			@RequestParam(name = "MOB_SERVICE_PROVIDER_ID") String mobServiceProviderId,
			@RequestParam(name = "REQUEST_ID") String requestId,
			@RequestParam(name = "REQUEST_TYPE") String requestType,
			@RequestParam(name = "REMITTOR_MOBILE_NUMBER") String remittorMobileNumber,
			@RequestParam(name = "REMITTOR_MMID") String remittorMmid,
			@RequestParam(name = "REMITTOR_ACCNT_NUM") String remittorAccntNum,
			@RequestParam(name = "REMITTOR_NAME", required = false) String remittorName,
			@RequestParam(name = "BENE_ACCNT_NUM") String beneAccntNum,
			@RequestParam(name = "BENE_IFSC") String beneIfsc, @RequestParam(name = "AMOUNT") String amount,
			@RequestParam(name = "REMARKS", required = false) String remarks,
			@RequestParam(name = "TRAN_INIT_CHANNEL_NAME", required = false) String tranInitChannelName,
			@RequestParam(name = "CHECKSUM", required = false) String checksum,
			@RequestParam(name = "CHEQUE_DETAILS", required = false) String chequeDetails,
			@RequestParam(name = "BENE_NAME", required = false) String beneName,
			@RequestParam(name = "CUSTOMER_ID", required = false) String customerId,
			@RequestParam(name = "EXTERNAL_TRANSACTION_ID", required = false) String externalTransactionId,
			@RequestParam(name = "DEBIT_CUSTOMER_ID", required = false) String debitCustomerId,
			@RequestParam(name = "CREDIT_PAYER_NAME", required = false) String creditPayerName,
			@RequestParam(name = "CREDIT_MESSAGE", required = false) String creditMessage,
			@RequestParam(name = "DEVICE_ID", required = false) String deviceId,
			@RequestParam(name = "USER_DATA", required = false) String userData,
			@RequestParam(name = "SESSION_ID", required = false) String sessionId,
			@RequestParam(name = "CRN_NUMBER", required = false) String crnNumber,
			@RequestParam(name = "CHEQUE_DATE", required = false) String chequeDate,
			@RequestParam(name = "RPT_CODE", required = false) String rptCode, HttpServletRequest httpclientreq) {
		DeferredResult<Object> dr = new DeferredResult<>(Long.valueOf(channelProperties.P2AReqPayTimeOut()),
				CommonResp.getDefaultTimeOut(requestId));
		log.info("P2A Payement request landed on /mSwitch/impsp2a for requestId:{}", requestId);
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		try {
			IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2A_REQPAY");
			String isEncReq ="false";
			p2aPaymentService.processP2APayRequest(txnid, amount, beneAccntNum, beneIfsc, beneName, checksum,
					chequeDate, chequeDetails, creditMessage, creditPayerName, crnNumber, customerId, debitCustomerId,
					deviceId, externalTransactionId, mobServiceProviderId, remarks, remittorAccntNum, remittorMmid,
					remittorMobileNumber, remittorName, requestId, requestType, sessionId, tranInitChannelName,
					userData, reqTrace, dr, rptCode, isEncReq);
		} catch (Exception e) {
			log.error("Exception in processP2APayRequest details:{}", e);
			String error = sendError(ChannelRespCode.SYSTEM_MALFUNCTION, ChannelTraceFields.SYSTEM_MALFUNCTION);
			dr.setResult(error);
		}
		return dr;

	}

//	P2P Original Payment request from Channels request_type=R

	@RequestMapping(value = "/impsp2p", params = "REQUEST_TYPE=R", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody DeferredResult<Object> processP2PPayRequest(
			@RequestParam(name = "MOB_SERVICE_PROVIDER_ID") String mobserviceproviderid,
			@RequestParam(name = "REQUEST_ID") String requestid,
			@RequestParam(name = "REQUEST_TYPE") String requesttype,
			@RequestParam(name = "REMITTOR_MOBILE_NUMBER") String remittormobilenumber,
			@RequestParam(name = "REMITTOR_MMID") String remittormmid,
			@RequestParam(name = "REMITTOR_ACCNT_NUM", required = false) String remittoraccntnum,
			@RequestParam(name = "REMITTOR_NAME", required = false) String remittorname,
			@RequestParam(name = "BENE_MOBILE_NUMBER", required = false) String benemobilenumber,
			@RequestParam(name = "BENE_MMID", required = false) String benemmid,
			@RequestParam(name = "AMOUNT", required = false) String amount,
			@RequestParam(name = "REMARKS", required = false) String remarks,
			@RequestParam(name = "TRAN_INIT_CHANNEL_NAME", required = false) String traninitchannelname,
			@RequestParam(name = "CUSTOMER_ID", required = false) String customerid,
			@RequestParam(name = "EXTERNAL_TRANSACTION_ID", required = false) String externaltransactionid,
			@RequestParam(name = "DEBIT_CUSTOMER_ID", required = false) String debitcustomerid,
			@RequestParam(name = "CREDIT_PAYER_NAME", required = false) String creditpayername,
			@RequestParam(name = "CREDIT_MESSAGE", required = false) String creditmessage,
			@RequestParam(name = "DEVICE_ID", required = false) String deviceid,
			@RequestParam(name = "USER_DATA", required = false) String userdata,
			@RequestParam(name = "SESSION_ID", required = false) String sessionid,
			@RequestParam(name = "CHECKSUM", required = false) String checksum, HttpServletRequest httpclientreq) {
		DeferredResult<Object> dr = new DeferredResult<>(Long.valueOf(channelProperties.P2PReqPayTimeOut()),
				CommonResp.getDefaultTimeOut(requestid));
		log.info("P2P Payement request landed on /mSwitch/impsp2p for requestId:{}", requestid);
		try {
			String txnid = Util.getBankTxnid(channelProperties.bankname());
			IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2P_REQPAY");
			String isEncReq ="false";
			p2pPaymentService.processP2PPayRequest(txnid, mobserviceproviderid, requestid, requesttype,
					remittormobilenumber, remittormmid, remittoraccntnum, remittorname, benemobilenumber, benemmid,
					amount, traninitchannelname, remarks, checksum, customerid, externaltransactionid, debitcustomerid,
					creditpayername, creditmessage, deviceid, userdata, sessionid, "SAVINGS", reqTrace, dr, isEncReq);
		} catch (Exception e) {
			log.error("Exception in processP2PPayRequest details:{}", e);
			String error = sendError(ChannelRespCode.SYSTEM_MALFUNCTION, ChannelTraceFields.SYSTEM_MALFUNCTION);
			dr.setResult(error);
		}
		return dr;
	}

	@RequestMapping(value = "/impsp2afir", params = "REQUEST_TYPE=R", method = { RequestMethod.POST,RequestMethod.GET })
	public @ResponseBody DeferredResult<Object> processRequest(
			@RequestParam(name = "MOB_SERVICE_PROVIDER_ID") String mobserviceproviderid,
			@RequestParam(name = "REQUEST_ID") String requestid,
			@RequestParam(name = "REQUEST_TYPE") String requesttype,
			@RequestParam(name = "REMITTOR_MOBILE_NUMBER") String remittormobilenumber,
			@RequestParam(name = "REMITTOR_MMID") String remittormmid,
			@RequestParam(name = "REMITTOR_ACCNT_NUM") String remittoraccntnum,
			@RequestParam(name = "REMITTOR_NAME", required = false) String remittorname,
			@RequestParam(name = "BENE_ACCNT_NUM") String beneaccntnum,
			@RequestParam(name = "BENE_IFSC") String beneifsc, @RequestParam(name = "AMOUNT") String amount,
			@RequestParam(name = "REMARKS", required = false) String remarks,
			@RequestParam(name = "TRAN_INIT_CHANNEL_NAME", required = false) String traninitchannelname,
			@RequestParam(name = "IS_FOREIGN_REMITTANCE", required = false, defaultValue = "Y") String isforeignremittance,
			@RequestParam(name = "CORRESPONDENT_BANK_IFSC", required = false) String correspondentbankifsc,
			@RequestParam(name = "RESPONDENT_ACCOUNT_NO", required = false) String respondentaccountno,
			@RequestParam(name = "RESPONDENT_NAME", required = false) String respondentname,
			@RequestParam(name = "ORIGINATOR_NAME", required = false) String originatorname,
			@RequestParam(name = "ORIGINATOR_ID", required = false) String originatorid,
			@RequestParam(name = "ORIGINATOR_ADDRESS", required = false) String originatoraddress,
			@RequestParam(name = "BENEFICIARY_CUSTOMER_NAME", required = false) String beneficiarycustomername,
			@RequestParam(name = "PURPOSE_CODE", required = false) String purposecode,
			@RequestParam(name = "CHECKSUM", required = false) String checksum, HttpServletRequest httpclientreq) {
		DeferredResult<Object> dr = new DeferredResult<>(Long.valueOf(channelProperties.P2AFirReqPayTimeOut()),
				CommonResp.getDefaultTimeOut(requestid));
		log.info("P2AFir Payement request landed on /mSwitch/impsp2afir for requestId:{}", requestid);
		try {
			String txnid = Util.getBankTxnid(channelProperties.bankname());
			IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2A_FIR_REQPAY");
			String isEncReq ="false";
			firPaymentService.processFirPayRequest(txnid, mobserviceproviderid, requestid, requesttype,
					remittormobilenumber, remittormmid, remittoraccntnum, remittorname, beneaccntnum, beneifsc, amount,
					traninitchannelname, remarks, isforeignremittance, correspondentbankifsc, respondentaccountno,
					respondentname, originatorname, originatorid, originatoraddress, beneficiarycustomername,
					purposecode, checksum, reqTrace, dr, isEncReq);
		} catch (Exception e) {
			log.error("Exception in processP2PPayRequest details:{}", e);
			String error=sendError(ChannelRespCode.SYSTEM_MALFUNCTION,ChannelTraceFields.SYSTEM_MALFUNCTION);
			dr.setResult(error);
		}
		return dr;

	}
	
}
