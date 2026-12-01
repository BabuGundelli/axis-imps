package olivecrypto.imps.cc.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cc.css.CSSValidationService;
import olivecrypto.imps.dao.service.CustomerAccountInfoService;
import olivecrypto.imps.dao.service.CustomerService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.CBSRequestService;
import olivecrypto.imps.service.CreditCardCbsPostingSelector;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.ValidateMerchantDetailsService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class CreditCardService extends PublishResponseService {

	EnquiryCreditCard enquiryCreditCard;
	CreditCardPaymentPosting cardPaymentPosting;
	PropertyService propertyService;
	CustomerAccountInfoService customerAccountInfoService;
	CustomerService customerService;
	CreditCardCbsPostingSelector cardCbsPostingSelector;
	CBSRequestService cbsRequestService;
	AxisOnusGroupService axisOnusGroupService;
	ValidateMerchantDetailsService validateMerchantDetailsService;
	TokenGeneration tokenGeneration;
	CSSValidationService cssValidationService;


	public CreditCardService(EnquiryCreditCard enquiryCreditCard, CreditCardPaymentPosting cardPaymentPosting,
			PropertyService propertyService, CustomerAccountInfoService customerAccountInfoService, ValidateMerchantDetailsService validateMerchantDetailsService,
			CustomerService customerService, CreditCardCbsPostingSelector cardCbsPostingSelector,
			CBSRequestService cbsRequestService, AxisOnusGroupService axisOnusGroupService,TokenGeneration tokenGeneration,CSSValidationService cssValidationService) {
		this.enquiryCreditCard = enquiryCreditCard;
		this.cardPaymentPosting = cardPaymentPosting;
		this.propertyService = propertyService;
		this.customerAccountInfoService = customerAccountInfoService;
		this.customerService = customerService;
		this.cardCbsPostingSelector = cardCbsPostingSelector;
		this.cbsRequestService = cbsRequestService;
		this.axisOnusGroupService = axisOnusGroupService;
		this.validateMerchantDetailsService = validateMerchantDetailsService;
		this.tokenGeneration=tokenGeneration;
		this.cssValidationService=cssValidationService;

	}

	public void processCc(P2AOutwardRequest req) {
		try {
			req.reqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.CREDITCARD);
			TranLog tranLog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			validateMerchantDetailsService.validateP2AMerchantDetails(req);
			String newPrimeEnable=propertyService.findBySourceAndPropertyName("imps.creditcard.css.enquiry", "onus.enable").getPropertyValue();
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
				 log.info("{} :: {} CreditCard CSS Prime verification enabled :{} ", req.reqTrace.txnId, req.reqTrace.apiName,newPrimeEnable);
				 ccResponse = cssValidationService.processCssPrimeEnquiry(req.reqTrace);
			} else {
				tokenGeneration.generateToken(req.reqTrace);
				ccResponse = enquiryCreditCard.processEnquiry(req.reqTrace);
			}
			if (!validateCcResponse(ccResponse, req)) {
				return;
			}
		    req.reqTrace.addNewEntry("CC_VER_COMPLETED");
		    //Validating the Credit Card Finical type for CBS posting
		    cardCbsPostingSelector.finicalValidation(req.reqTrace);
/***Below property is used for overrding the response code based on type p2aonus/p2aoutward*/		  
		    String type = propertyService.findBySourceAndPropertyName("intra", "creditcard.payment.type").getPropertyValue();
		    req.reqTrace.contextMap.put("PAYMENTTYPE", type);
		    axisOnusGroupService.processOnusGroup(req);
		}catch(IMPSException e) {
			log.warn("{} :: {} CreditCard response failure.Preparing error response RRN: {}, details:{}",req.reqTrace.txnId, req.reqTrace.apiName, e.getMessage());
			req.reqTrace.contextMap.put("FAILUREMSG", "VALIDATEMERCHANTDETAILS_FAILED");
			req.reqTrace.contextMap.put(ReqTraceFields.RC, e.getCode());
		    publishP2AResponse(e.getCode(), e.getMessage(), req);
	
		}catch (Exception e) {
			log.error("{} :: {} Exception occurred in CREDITCARD Service while processing Error: {}",req.reqTrace.txnId,req.reqTrace.apiName,e);			
			req.reqTrace.contextMap.put("FAILUREMSG", e.getMessage());
		   publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, e.getMessage(), req);
		}
	}
	private boolean validateCcResponse(String response, P2AOutwardRequest req) {
		if (!ResultCode.APPROVED.equalsIgnoreCase(response)) {
			log.warn("{} :: {} credit card verification failed", req.reqTrace.txnId, req.reqTrace.apiName);
			req.reqTrace.addNewEntry("CC_VERIFICATION_FAILED");
			publishP2AResponse(ResultCode.INVALID_MAS, "INVALID_MAS", req);
			return false;
		}
		return true;
	}

}
