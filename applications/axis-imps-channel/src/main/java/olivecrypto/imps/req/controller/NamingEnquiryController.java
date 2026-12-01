package olivecrypto.imps.req.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.namingenquiry.service.NamingEnquiryService;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;
import olivecrypto.imps.util.Util;

@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class NamingEnquiryController extends CommonResp {

	@GetMapping("/home")
	public String get() {
		return "IMPS Switch";
	}
	
	NamingEnquiryService service;
	private final ChannelProperties channelProperties;
	
	public NamingEnquiryController(NamingEnquiryService service,ChannelProperties channelProperties) {
		this.service=service;
		this.channelProperties=channelProperties;
	}
	
	@RequestMapping(value = "/impsp2a",method= {RequestMethod.POST,RequestMethod.GET})
	public @ResponseBody DeferredResult<Object> processNameInquiry(
		    @RequestParam(name = "MOB_SERVICE_PROVIDER_ID") String MOB_SERVICE_PROVIDER_ID,
		    @RequestParam(name = "REQUEST_ID") String REQUEST_ID,
		    @RequestParam(name = "REQUEST_TYPE") String REQUEST_TYPE,
		    @RequestParam(name = "REMITTOR_MOBILE_NUMBER") String REMITTOR_MOBILE_NUMBER,
		    @RequestParam(name = "REMITTOR_MMID") String REMITTOR_MMID,
		    @RequestParam(name = "REMITTOR_ACCNT_NUM") String REMITTOR_ACCNT_NUM,
		    @RequestParam(name = "BENE_ACCNT_NUM") String BENE_ACCNT_NUM,
		    @RequestParam(name = "BENE_IFSC") String BENE_IFSC,
		    @RequestParam(name = "REMITTOR_NAME", required = false) String REMITTOR_NAME,
		    @RequestParam(name = "REMARKS", required = false) String REMARKS,
		    @RequestParam(name = "TRAN_INIT_CHANNEL_NAME", required = false) String TRAN_INIT_CHANNEL_NAME,
		    @RequestParam(name = "CHECKSUM", required = false) String CHECKSUM) {
		 String txnid = Util.getBankTxnid(channelProperties.bankname());
		 IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2A_NAMING_ENQUIRY");
		 DeferredResult<Object> dr = new DeferredResult<Object>(Long.valueOf(channelProperties.P2ANamingTimeOut()),CommonResp.getDefaultTimeOut(REQUEST_ID));
		try {	
			String isEncReq ="false";
			 service.processP2ANameInquiry(MOB_SERVICE_PROVIDER_ID, REQUEST_ID, REQUEST_TYPE, REMITTOR_MOBILE_NUMBER,
					REMITTOR_MMID, REMITTOR_NAME, REMITTOR_ACCNT_NUM, BENE_ACCNT_NUM, BENE_IFSC, REMARKS,
					TRAN_INIT_CHANNEL_NAME, CHECKSUM,reqTrace,dr, isEncReq);
			 
				
		} catch (Exception e) {
			log.error("{} : Exception while processing P2ANameInquiry",REQUEST_ID);
			String error=sendError(ChannelRespCode.SYSTEM_MALFUNCTION,ChannelTraceFields.SYSTEM_MALFUNCTION);
			dr.setResult(error);
		}
		return dr;
	}
	
	@RequestMapping(value = "/impsp2p", params = "REQUEST_TYPE=N", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody DeferredResult<Object> processNameInquiry(@RequestParam(name = "MOB_SERVICE_PROVIDER_ID") String mobServiceProviderId,
		    @RequestParam(name = "REQUEST_ID") String requestId,
		    @RequestParam(name = "REQUEST_TYPE") String requestType,
		    @RequestParam(name = "REMITTOR_MOBILE_NUMBER") String remittorMobileNumber,
		    @RequestParam(name = "REMITTOR_MMID") String remittorMmid,
		    @RequestParam(name = "REMITTOR_ACCNT_NUM", required = false) String remittorAccountNumber,
		    @RequestParam(name = "REMITTOR_NAME", required = false) String remittorName,
		    @RequestParam(name = "BENE_MOBILE_NUMBER", required = false) String beneMobileNumber,
		    @RequestParam(name = "BENE_MMID") String beneMmid,
		    @RequestParam(name = "AMOUNT", required = false) String amount,
		    @RequestParam(name = "REMARKS", required = false) String remarks,
		    @RequestParam(name = "TRAN_INIT_CHANNEL_NAME", required = false) String tranInitChannelName,
		    @RequestParam(name = "CUSTOMER_ID", required = false) String customerId,
		    @RequestParam(name = "EXTERNAL_TRANSACTION_ID", required = false) String externalTransactionId,
		    @RequestParam(name = "DEBIT_CUSTOMER_ID", required = false) String debitCustomerId,
		    @RequestParam(name = "CREDIT_PAYER_NAME", required = false) String creditPayerName,
		    @RequestParam(name = "CREDIT_MESSAGE", required = false) String creditMessage,
		    @RequestParam(name = "DEVICE_ID", required = false) String deviceId,
		    @RequestParam(name = "USER_DATA", required = false) String userData,
		    @RequestParam(name = "SESSION_ID", required = false) String sessionId,
		    @RequestParam(name = "CHECKSUM", required = false) String checksum) {
		
		DeferredResult<Object> dr = new DeferredResult<>(Long.valueOf(channelProperties.P2PNamingTimeOut()), CommonResp.getDefaultTimeOut(requestId));
		String txnid = Util.getBankTxnid(channelProperties.bankname());
		IMPSReqTrace reqTrace = new IMPSReqTrace(txnid, "P2P_NAMING_ENQUIRY");
		reqTrace.contextMap.put("DR", dr);
		try {	
			String isEncReq ="false";
			service.processP2PNameInquiry(mobServiceProviderId, requestId, requestType, remittorMobileNumber,
					remittorMmid, remittorAccountNumber, remittorName, beneMobileNumber, beneMmid, amount,
					tranInitChannelName, remarks, checksum, customerId, externalTransactionId, debitCustomerId,
					creditPayerName, creditMessage, deviceId, userData, sessionId, reqTrace, dr, isEncReq);
			return dr;
		} catch (Exception e) {
			log.error("{} : Exception while processing P2PNameInquiry",requestId);
			String error=sendError(ChannelRespCode.SYSTEM_MALFUNCTION,ChannelTraceFields.SYSTEM_MALFUNCTION);
			dr.setResult(error);
			return dr;
		}
	}
	 
	
}
