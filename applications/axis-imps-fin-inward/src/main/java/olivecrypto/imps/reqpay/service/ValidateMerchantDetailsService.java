package olivecrypto.imps.reqpay.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CustomerAccountInfoService;
import olivecrypto.imps.dao.service.CustomerService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.Customer;
import olivecrypto.imps.domain.CustomerAccountInfo;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class ValidateMerchantDetailsService {
	
	PropertyService propertyService;
	CustomerAccountInfoService customerAccountInfoService;
	CustomerService customerService;

	public ValidateMerchantDetailsService(PropertyService propertyService,
			CustomerAccountInfoService customerAccountInfoService, CustomerService customerService) {
		this.propertyService = propertyService;
		this.customerAccountInfoService = customerAccountInfoService;
		this.customerService = customerService;
	}


	public void validateP2AMerchantDetails(IMPSReqTrace impsReqTrace) throws IMPSException {
		try {
			String mobileNumber = null;
			String mmid = null;
			String paymentServiceType = (String)impsReqTrace.contextMap.get("PAYMENTSERVICETYPE");
			String source = null;
			if ("EFKON".equalsIgnoreCase(paymentServiceType)) {
				source = "efkon";
			} else if ("EPH".equalsIgnoreCase(paymentServiceType)) {
				source = "eph";
			} else if ("CREDITCARD".equalsIgnoreCase(paymentServiceType)) {
				source = "creditcard";
			}
			mobileNumber = propertyService.findBySourceAndPropertyName(source, "mobilenumber").getPropertyValue();
			mmid = propertyService.findBySourceAndPropertyName(source, "mmid").getPropertyValue();
			CustomerAccountInfo customerAccountInfo = null;
			TranLog tranLog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			customerAccountInfo = customerAccountInfoService.findByMobileNumberAndMMID(mobileNumber, mmid, "ACTIVE");
			if (customerAccountInfo == null) {
				throwMerchantValidationException();
			} else {
				Customer customer = customerService.findByCustomerId(customerAccountInfo.getCustomerId(), "ACTIVE");
				if (customer == null) {
					throwMerchantValidationException();
				} else {
					if ((customer.getIsMerchant() != null) && (customer.getIsMerchant().equalsIgnoreCase("Y"))) {
						log.info("{}::{} customer is merchant details:{}", impsReqTrace.apiName,
								impsReqTrace.txnId, customer.getIsMerchant());
					} else {
						throwMerchantValidationException();
					}
				}
			    impsReqTrace.contextMap.put(ReqTraceFields.BENENAME, customer.getName());
			    impsReqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, customerAccountInfo.getAccountNumber());
				tranLog.setBenename(customer.getName());
				tranLog.setCreditaccountnumber(customerAccountInfo.getAccountNumber());
				impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
				impsReqTrace.addNewEntry("MERCHANT_VALIDATION_DONE");
			}
		} catch (Exception e) {
			log.error("{}::{} Exception in validatep2amerchant details:{}", impsReqTrace.apiName,impsReqTrace.txnId, e);
			throwMerchantValidationException();
		}
	}
	
	private  void throwMerchantValidationException() throws IMPSException {
		throw new IMPSException(ResultCode.BENE_ACCNT_INFO_ABSENT, "VALIDATE_MERCHANTDETAILS_FAILED");
	}
		
}
