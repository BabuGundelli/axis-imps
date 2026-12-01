package olivecrypto.imps.cc.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cc.css.CSSValidationService;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.reqpay.service.ProcessRequestToCbs;
import olivecrypto.imps.reqpay.service.SendResponseService;
import olivecrypto.imps.reqpay.service.ValidateMerchantDetailsService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class CreditCardService{

	ProcessRequestToCbs processRequestToCbs;
	PrepareAndSendRespPayService prepareAndSendRespPayService;
	EnquiryCreditCard enquiryCreditCard;
	PropertyService propertyService;
	ValidateMerchantDetailsService validateMerchantDetailsService;
	SendResponseService sendResponseService;
	TokenGeneration tokenGeneration;
	CSSValidationService cssValidationService;
	
	public CreditCardService(ProcessRequestToCbs processRequestToCbs,
			ValidateMerchantDetailsService validateMerchantDetailsService,
			PrepareAndSendRespPayService prepareAndSendRespPayService, EnquiryCreditCard enquiryCreditCard,
			PropertyService propertyService, SendResponseService sendResponseService, TokenGeneration tokenGeneration,CSSValidationService cssValidationService) {
		this.processRequestToCbs = processRequestToCbs;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.enquiryCreditCard = enquiryCreditCard;
		this.propertyService = propertyService;
		this.validateMerchantDetailsService = validateMerchantDetailsService;
		this.sendResponseService = sendResponseService;
		this.tokenGeneration = tokenGeneration;
		this.cssValidationService=cssValidationService;
	}


	public void processCc(ReqPayData data) {
		try {
			data.impsReqTrace.contextMap.put("PAYMENTSERVICETYPE", ReqTraceFields.CREDITCARD);
			TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			validateMerchantDetailsService.validateP2AMerchantDetails(data.impsReqTrace);
			String newPrimeEnable = propertyService.findBySourceAndPropertyName("imps.creditcard.css.enquiry", "inward.enable").getPropertyValue();
			String beneAccount =tranLog.getBeneaccountnumber();
			boolean isVirtualCC = beneAccount != null && beneAccount.length() == 16 && beneAccount.startsWith("91");
            String ccResponse;
			/*
			 * Use CSS validation when Inward CSS is enabled and either: 1. The transaction
			 * is a normal Credit Card transaction, or 2. It is a Virtual Credit Card
			 * transaction and CSS Virtual CC validation is enabled. Otherwise, proceed with
			 * the existing Credit Card verification flow.
			 */
            if (Boolean.parseBoolean(newPrimeEnable) && (!isVirtualCC || cssValidationService.isCssVirtualCCEnabled())) {
                log.info("{} :: {} CreditCard CSS Prime verification enabled : {}",data.impsReqTrace.txnId,data.impsReqTrace.apiName,newPrimeEnable);
                ccResponse = cssValidationService.processCssPrimeEnquiry(data.impsReqTrace);
            } else {
                tokenGeneration.generateToken(data.impsReqTrace);
                ccResponse = enquiryCreditCard.processEnquiry(data.impsReqTrace);
            }
            if (!validateCcResponse(ccResponse, data)) {
                throw new IMPSException(ccResponse, "CC_VERIFICATION_FAILED");
            }
		}catch(IMPSException e) {
			log.warn("{} :: {} CreditCard response failure.Preparing error response RRN: {}, details:{}",data.impsReqTrace.txnId, data.impsReqTrace.apiName, data.getTxn().getCustRef(), e.getDescription());
			sendResponseService.sendResponseToNpci(data, e.getCode(), e.getDescription());
		}catch (Exception e) {
			log.error("{} :: {} Exception occurred in CREDITCARD Service while processing RRN:{}",data.impsReqTrace.txnId,data.impsReqTrace.apiName,data.getTxn().getCustRef(),e);			
			sendResponseService.sendResponseToNpci(data, ResultCode.INVALID_MAS, e.getMessage());
		}
	}
	private boolean validateCcResponse(String response, ReqPayData data) {
		if (ResultCode.APPROVED.equalsIgnoreCase(response)) {
			log.info("{} :: {} CreditCard response success. Preparing CBS Credit request", data.impsReqTrace.txnId,data.impsReqTrace.apiName);
			String benePoolAcc = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
            data.impsReqTrace.addNewEntry("CC_VERIFICATION_COMPLETED");
			processRequestToCbs.processCreditRequestToCbs(data, benePoolAcc);
			return true;
		}
		return false;
	}

}
