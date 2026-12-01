package olivecrypto.imps.reqpay.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.aum.AumService;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.falcon.service.FalconinwardpostingService;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class NormalTxnService {

	ProcessRequestToCbs processRequestToCbs;
	PrepareAndSendRespPayService prepareAndSendRespPayService;
	InwardUtil inwardUtil;
	PropertyService propertyService;
	AumService aumService;
	FalconinwardpostingService falconInwardPosting;

	public NormalTxnService(ProcessRequestToCbs processRequestToCbs,
			PrepareAndSendRespPayService prepareAndSendRespPayService, InwardUtil inwardUtil,
			PropertyService propertyService, AumService aumService, FalconinwardpostingService falconInwardPosting) {
		this.processRequestToCbs = processRequestToCbs;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.inwardUtil = inwardUtil;
		this.propertyService = propertyService;
		this.aumService = aumService;
		this.falconInwardPosting = falconInwardPosting;
	}

	/**
	 * flow of P2A Normal txn from here
	 * 
	 * Falcon Verification -> Account Enquiry -> schemecodes validation -> credit
	 * request to cbs -> update tranlog -> RespPay to NPCI -> CHUB SMS
	 */
	public void processP2ANormalTxn(ReqPayData data) {
		try {
			data.impsReqTrace.apiName = data.impsReqTrace.apiName + "_" + "NORMALTXN";
			boolean falconVerificationSuccess = falconVerification(data); // Verifying the falcon verification is enable or disable and sending request to falcon.
			if(!falconVerificationSuccess) {
				return;
			}
			accountNumberlengthCheck(data);
			data.impsReqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, data.getPayee().getAcnum());
			data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2ANORMALTXN);
			processRequestToCbs.processAccEnqRequestToCbs(data, data.getPayee().getAcnum());
		} catch (IMPSException e) {
			log.warn("{}::{} Declining P2A inward reqpay with errorcode : {} ", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e.getCode());
			processNormalTxn(data, e.getDescription(), e.getCode());
		} catch (Exception e) {
			log.error("{}::{} Exception for inward P2A normalTxn reqpay::{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}

	private boolean falconVerification(ReqPayData data) {
		// From DB checking whether the falcon verification is enable or disable for
		// inward txn.
		// If the value is true then falcon verification is disable and if the value is
		// false then falcon verification is enable for inward txn.
		String falconenable = propertyService.findBySourceAndPropertyName("imps.inward.falcon", "falcon.disable")
				.getPropertyValue();
		if ("true".equalsIgnoreCase(falconenable)) {
			log.info("{}::{} Falcon is disabled. Skipping falcon verification for this txn.", data.impsReqTrace.apiName, data.impsReqTrace.txnId);
		} else {
			String falconResponse = falconInwardPosting.processInwardFalconposting(data.impsReqTrace);
			log.info("{}::{} Falcon response:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, falconResponse);
			if (!"00".equalsIgnoreCase(falconResponse)) {
				processNormalTxn(data, "FALCON_FAILURE", "ZI");
				return false;
				// Falcon sends failure response with FR response code.IMPS Switch sending to
				// NPCI with ZI Response code as BD(Business Decline) and FALCON_FAILURE as
				// message
			}
		}
		return true;
	}

	private void processNormalTxn(ReqPayData data, String msg, String code) {
		data.impsReqTrace.contextMap.put("FAILUREMSG", msg);
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, code);
		prepareAndSendRespPayService.prepareRespPay(data);
	}

	public void accountNumberlengthCheck(ReqPayData data) throws IMPSException {
		int beneAccNmbrLength = Integer.parseInt(propertyService
				.findBySourceAndPropertyName("imps.inward", "bene.account.nmber.length").getPropertyValue());
		if (beneAccNmbrLength >= data.payee.acnum.length()) {
			log.error("{}::{} Invalid account number length: {}", data.impsReqTrace.apiName, data.impsReqTrace.txnId,
					data.payee.acnum.length());
			throw new IMPSException(ResultCode.INVALID_MAS, "INVALID_ACC_NUMBER");
		}
		data.impsReqTrace.addNewEntry("ACC_NUMBER_VALIDATION_COMPLETED");
	}
}
