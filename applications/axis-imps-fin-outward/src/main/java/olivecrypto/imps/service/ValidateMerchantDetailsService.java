package olivecrypto.imps.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.CustomerAccountInfoService;
import olivecrypto.imps.dao.service.CustomerService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.Customer;
import olivecrypto.imps.domain.CustomerAccountInfo;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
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

	/*
	 *  This method is used to validate the merchant details for P2A transaction.
	 *  It checks if the mobile number and MMID provided in the request are valid and belong to an active customer.
	 *  If the customer is a merchant, it retrieves the merchant details and updates the transaction log with the beneficiary name and account number.
	 *  If any validation fails, it throws an IMPSException with the appropriate result code.
	 */
	public void validateP2AMerchantDetails(P2AOutwardRequest req) throws IMPSException {
		try {
			String mobileNumber = null;
			String mmid = null;
			String paymentServiceType = (String) req.reqTrace.contextMap.get("PAYMENTSERVICETYPE");
			// Fetching the mobile number and MMID from the properties based on the payment service type
			if ("EFKON".equalsIgnoreCase(paymentServiceType)) {
				mobileNumber = propertyService.findBySourceAndPropertyName("efkon", "mobilenumber").getPropertyValue();
				mmid = propertyService.findBySourceAndPropertyName("efkon", "mmid").getPropertyValue();
			}else if("EPH".equalsIgnoreCase(paymentServiceType)) {
				 mobileNumber = propertyService.findBySourceAndPropertyName("eph", "mobilenumber")
					.getPropertyValue();
				 mmid = propertyService.findBySourceAndPropertyName("eph", "mmid").getPropertyValue();
			}else if("CREDITCARD".equalsIgnoreCase(paymentServiceType)) {
				 mobileNumber = propertyService.findBySourceAndPropertyName("creditcard", "mobilenumber")
					.getPropertyValue();
				 mmid = propertyService.findBySourceAndPropertyName("creditcard", "mmid").getPropertyValue();
			}
			CustomerAccountInfo customerAccountInfo = null;
			TranLog tranLog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			customerAccountInfo = customerAccountInfoService.findByMobileNumberAndMMID(mobileNumber, mmid, "ACTIVE");
			if (customerAccountInfo == null) {
				if (tranLog.getTrantype().equals("33")) {
					throw new IMPSException(ResultCode.ORIGINALTXN_FAILED);
				} else
					throw new IMPSException(ResultCode.BENE_ACCNT_INFO_ABSENT);
			} else {
				Customer customer = customerService.findByCustomerId(customerAccountInfo.getCustomerId(), "ACTIVE");
				if (customer == null) {
					if (tranLog.getTrantype().equals("33")) {
						throw new IMPSException(ResultCode.ORIGINALTXN_FAILED);
					} else {
						throw new IMPSException(ResultCode.BENE_ACCNT_INFO_ABSENT);
					}
				} else {
					if ((customer.getIsMerchant() != null) && (customer.getIsMerchant().equalsIgnoreCase("Y"))) {
						log.info("{}::{} customer is merchant details:{}", req.reqTrace.apiName,
								req.reqTrace.txnId, customer.getIsMerchant());
					} else {
						if (tranLog.getTrantype().equals("33")) {
							throw new IMPSException(ResultCode.ORIGINALTXN_FAILED);
						} else {
							throw new IMPSException(ResultCode.BENE_ACCNT_INFO_ABSENT);
						}
					}
				}
			    req.reqTrace.contextMap.put(ReqTraceFields.BENENAME, customer.getName());
			    req.reqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, customerAccountInfo.getAccountNumber());
				tranLog.setBenename(customer.getName());
				tranLog.setCreditaccountnumber(customerAccountInfo.getAccountNumber());
				req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			}
		} catch (Exception e) {
			log.error("{}::{} Exception in validatep2amerchant details:{}", req.reqTrace.apiName, req.reqTrace.txnId, e);
			throw new IMPSException(ResultCode.BENE_ACCNT_INFO_ABSENT);
		}
	}
}
