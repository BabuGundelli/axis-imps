package olivecrypto.imps.reqpay.service;

import java.net.MalformedURLException;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.aum.AumService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.falcon.service.FalconinwardpostingService;
import olivecrypto.imps.reqpay.P2PPaymentService;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class P2PPaymentServiceImpl implements P2PPaymentService {

	ProcessRequestToCbs processRequestToCbs;
	PrepareAndSendRespPayService prepareAndSendRespPayService;
	InwardUtil inwardUtil;
	PropertyService propertyService;
	AumService aumService;
	FalconinwardpostingService falconInwardPosting;

	P2PPaymentServiceImpl(ProcessRequestToCbs processRequestToCbs,
			PrepareAndSendRespPayService prepareAndSendRespPayService, InwardUtil inwardUtil,
			PropertyService propertyService, AumService aumService, FalconinwardpostingService falconInwardPosting) {
		this.aumService = aumService;
		this.falconInwardPosting = falconInwardPosting;
		this.inwardUtil = inwardUtil;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.processRequestToCbs = processRequestToCbs;
		this.propertyService = propertyService;
	}

	/**
	 * flow of P2P txn from here
	 * 
	 * falcon verification -> getting AccNumber from AUM service -> Account Enquiry
	 * -> schemecodes validation -> credit request to cbs -> update tranlog ->
	 * RespPay to NPCI -> CHUB SMS
	 */

	@Override
	public void processP2PPayment(ReqPayData data) {
		try {

			boolean falconVerificationSuccess = falconVerification(data); // Verifying the falcon verification is enable or disable and sending request to falcon.
			if (!falconVerificationSuccess) {
				return;
			}
			String accountNo = getAcNumberfromAUM(data.impsReqTrace,data.getPayee().getMobileNum(),data.getPayee().getMmid());
			if (accountNo != null && StringUtils.hasText(accountNo)) {
				TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
				tranLog.setBeneaccountnumber(accountNo);
				data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
				data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2PTXN);
				processRequestToCbs.processAccEnqRequestToCbs(data, accountNo);
			} else {
				processNormalTxn(data, "AUM_FAILURE", ResultCode.INVALID_MAS);
			}
		} catch (Exception e) {
			log.error("{}::{} Exception for inward p2p reqpay::{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}

	public boolean falconVerification(ReqPayData data) {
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
				processNormalTxn(data, "FALCON FAILURE", "ZI");
				return false;
				// Falcon sends failure response with FR response code.IMPS Switch sending to
				// NPCI with ZI Response code as BD(Business Decline) and FALCON_FAILURE as
				// message
			}
		}
		return true;
	}

	public String getAcNumberfromAUM(IMPSReqTrace impsReqTrace,String mobileNumber,String mmid) {
		try {
			String channelId = propertyService.findBySourceAndPropertyName("this.channelid", "AUM").getPropertyValue();
			String action = propertyService.findBySourceAndPropertyName("this.action", "AUM").getPropertyValue();
			String url = propertyService.findBySourceAndPropertyName("this.url", "AUM").getPropertyValue();
			log.info("{} :: {} ChannelId :{} url:{} action:{}", impsReqTrace.txnId, impsReqTrace.apiName,
					channelId, url, action);
			impsReqTrace.addNewEntry("CALLING AUM SERVICE");
			return aumService.getByMobileNoNbinMas(channelId, url,mobileNumber,mmid, action,impsReqTrace);
		} catch (MalformedURLException e) {
			log.error("{}::{} Exception for inward p2p reqpay::{}", impsReqTrace.txnId, impsReqTrace.apiName, e);
			return null;
		}
	}

	private void processNormalTxn(ReqPayData data, String msg, String code) {
		data.impsReqTrace.contextMap.put("FAILUREMSG", msg);
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, code);
		prepareAndSendRespPayService.prepareRespPay(data);
	}

}
