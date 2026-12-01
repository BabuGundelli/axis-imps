package olivecrypto.imps.efkon.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.ValidateMerchantDetailsService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/*
 * Service class to process EFKON wallet validation and then forward the request to CBS For fund transfor.
 */
@Service
@Slf4j
public class EfkonService extends PublishResponseService {

	EfkonPaymentPosting efkonPaymentPosting;
	VerifyEfkonWallet efkonWallet;
	AxisOnusGroupService axisOnusGroupService;
	ValidateMerchantDetailsService validateMerchantDetailsService;
	PropertyService propertyService;

	public EfkonService( EfkonPaymentPosting efkonPaymentPosting, ValidateMerchantDetailsService validateMerchantDetailsService,
			VerifyEfkonWallet efkonWallet, AxisOnusGroupService axisOnusGroupService, PropertyService propertyService) {
		this.efkonPaymentPosting = efkonPaymentPosting;
		this .validateMerchantDetailsService = validateMerchantDetailsService;
		this.efkonWallet = efkonWallet;
		this.axisOnusGroupService = axisOnusGroupService;
		this.propertyService = propertyService;
	}

	//Method to process EFKON wallet validation and then forward the request to CBS For fund transfer
	public void processEfkon(P2AOutwardRequest req) {
		try {
			req.reqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, "EFKON");
			//Validate the merchant details for EFKON transaction
			validateMerchantDetailsService.validateP2AMerchantDetails(req);
			//Verify the EFKON wallet with EFKON service
			String efkonResponse = efkonWallet.efkonWalletValidation(req.reqTrace);
			//If EFKON response is not success then prepare the error response and publish to Channels.
			if (!ResultCode.TXN_SUCESS.equalsIgnoreCase(efkonResponse) || efkonResponse == null) {
				log.warn("{} :: {} Efkon response failure.Preparing error response",req.reqTrace.txnId, req.reqTrace.apiName);
				req.reqTrace.addNewEntry("EFKON_FAILURE");
				req.reqTrace.contextMap.put(ReqTraceFields.RC, efkonResponse);
				publishP2AResponse(efkonResponse, "EFKON_FAILURE", req);
			    return;
			} 
			log.info("{} :: {} Efkon response success. Preparing CBS Enquiry Request ",	req.reqTrace.txnId, req.reqTrace.apiName);
		    //If EFKON response is success then forward the request to CBS for fund transfer.
			/***Below property is used for overrding the response code based on type p2aonus/p2aoutward*/		  
		    String type = propertyService.findBySourceAndPropertyName("intra", "efkon.payment.type").getPropertyValue();
		    req.reqTrace.contextMap.put("PAYMENTTYPE", type);
			axisOnusGroupService.processOnusGroup(req);
		} catch(IMPSException e) {
			log.warn("{} :: {} txn failed in EPH Service while processing, Error: {}",req.reqTrace.txnId,req.reqTrace.apiName,e);			
			req.reqTrace.contextMap.put("FAILUREMSG", "VALIDATEMERCHANTDETAILS_FAILED");
			publishP2AResponse(e.getCode(), e.getMessage(), req);
		}
		catch (Exception e) {
			log.error("{} :: {} Exception occurred in EFKON Service while processing, Error: {}",req.reqTrace.txnId,req.reqTrace.apiName,e);			
			req.reqTrace.contextMap.put("FAILUREMSG", e.getMessage());
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);		
		}
	}

}
