package olivecrypto.imps.freshcredit.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cc.service.EnquiryCreditCard;
import olivecrypto.imps.cc.service.TokenGeneration;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.service.SendResponseService;
import olivecrypto.imps.reqpay.service.ValidateMerchantDetailsService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/**
 * Handles Credit Card fresh credit transactions by validating merchant details,
 * generating tokens, and performing credit card verification before CBS credit processing.
 */
@Service
@Slf4j
public class CreditCardFreshCreditService {
	
	EnquiryCreditCard enquiryCreditCard;
	PropertyService propertyService;
	ValidateMerchantDetailsService validateMerchantDetailsService;
	SendResponseService sendResponseService;
	TokenGeneration tokenGeneration;
	FreshRequestToCBSService freshRequestToCBSService;
	PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;
	
	public CreditCardFreshCreditService(EnquiryCreditCard enquiryCreditCard, PropertyService propertyService,
			ValidateMerchantDetailsService validateMerchantDetailsService, SendResponseService sendResponseService,
			TokenGeneration tokenGeneration, FreshRequestToCBSService freshRequestToCBSService,
			PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService) {
		this.enquiryCreditCard = enquiryCreditCard;
		this.propertyService = propertyService;
		this.validateMerchantDetailsService = validateMerchantDetailsService;
		this.sendResponseService = sendResponseService;
		this.tokenGeneration = tokenGeneration;
		this.freshRequestToCBSService = freshRequestToCBSService;
		this.prepareAndSendRespChkTxnService = prepareAndSendRespChkTxnService;
	}

	public void processCc(ReqChkTxnData data) {
		UdirVo vo = (UdirVo) data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO);
		try {
			data.impsReqTrace.contextMap.put("PAYMENTSERVICETYPE", ReqTraceFields.CREDITCARD);
			validateMerchantDetailsService.validateP2AMerchantDetails(data.impsReqTrace);
			tokenGeneration.generateToken(data.impsReqTrace);
			String ccResponse = enquiryCreditCard.processEnquiry(data.impsReqTrace);
			data.impsReqTrace.addNewEntry("CC_VERIFICATION_COMPLETED");
			if (ResultCode.APPROVED.equalsIgnoreCase(ccResponse)) {
				log.info("{} :: {} CreditCard response success. Preparing CBS Credit request", data.impsReqTrace.txnId, data.impsReqTrace.apiName);
				String benePoolAcc = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
				freshRequestToCBSService.processCreditRequestToCbs(data, benePoolAcc,vo);
			}
			else throw new IMPSException(ccResponse, "CC_VERIFICATION_FAILED");
		}catch(IMPSException e) {
			log.warn("{} :: {} CreditCard response failure.Preparing error response details:{}",data.impsReqTrace.txnId, data.impsReqTrace.apiName, data, e.getDescription());
			sendResponseService.sendResponseToNPCI(data, e.getDescription(), e.getCode(),vo);
		}catch (Exception e) {
			log.error("{} :: {} Exception occurred in CREDITCARD Service while processing Error: {}",data.impsReqTrace.txnId,data.impsReqTrace.apiName,data,e);			
			sendResponseService.sendResponseToNPCI(data,e.getMessage(), ResultCode.INVALID_MAS,vo);
		}
	}


}
