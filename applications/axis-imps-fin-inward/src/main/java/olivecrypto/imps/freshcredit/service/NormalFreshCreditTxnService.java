package olivecrypto.imps.freshcredit.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.falcon.service.FalconVerificationService;
import olivecrypto.imps.falcon.service.FalconinwardpostingService;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/**
 * Processes P2A normal transaction fresh credit flow by performing Falcon verification,
 * account number validation, and initiating CBS account enquiry for further processing.
 */
@Service
@Slf4j
public class NormalFreshCreditTxnService {
	
	InwardUtil inwardUtil;
	PropertyService propertyService;
	FalconinwardpostingService falconInwardPosting;
	PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;
	FalconVerificationService falconVerificationService;
	FreshRequestToCBSService freshRequestToCBSService;

	public NormalFreshCreditTxnService(InwardUtil inwardUtil, PropertyService propertyService,
			FalconinwardpostingService falconInwardPosting,
			PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService,
			FalconVerificationService falconVerificationService, FreshRequestToCBSService freshRequestToCBSService) {
		this.inwardUtil = inwardUtil;
		this.propertyService = propertyService;
		this.falconInwardPosting = falconInwardPosting;
		this.prepareAndSendRespChkTxnService = prepareAndSendRespChkTxnService;
		this.falconVerificationService = falconVerificationService;
		this.freshRequestToCBSService = freshRequestToCBSService;
	}
	/*
	 * Processes P2A normal transaction flow for fresh credit.
	 */
	public void processP2ANormalTxnForfreshCredit(ReqChkTxnData data) {
		UdirVo vo = (UdirVo) data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO);

		try {
			data.impsReqTrace.apiName = data.impsReqTrace.apiName + "_" + "NORMALTXN";
			falconVerificationService.falconVerification(data,vo);
			accountNumberlengthCheck(data);
			data.impsReqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, data.getPayee().getAcnum());
			data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2ANORMALTXN);
			freshRequestToCBSService.processAccEnqRequestToCbs(data, data.getPayee().getAcnum());
		} catch (IMPSException e) {
			log.warn("{}::{} Declining P2A inward fresh normalTxn with errorcode : {} ", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e.getCode());
			processFailureResponse(data,e.getDescription(),e.getCode(),vo);
		} catch (Exception e) {
			log.error("{}::{} Exception for inward P2A normalTxn reqpay::{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}
	/*
	 * Validates beneficiary account number length.
	 */
	public void accountNumberlengthCheck(ReqChkTxnData data) throws IMPSException {
		int beneAccNmbrLength = Integer.parseInt(propertyService.findBySourceAndPropertyName("imps.inward", "bene.account.nmber.length").getPropertyValue());
		if (beneAccNmbrLength >= data.payee.acnum.length()) {
			log.error("{}::{} Invalid account number length: {}", data.impsReqTrace.apiName, data.impsReqTrace.txnId,data.payee.acnum.length());
			throw new IMPSException(ResultCode.INVALID_MAS, "INVALID_ACC_NUMBER");
		}
		data.impsReqTrace.addNewEntry("ACC_NUMBER_VALIDATION_COMPLETED");
	}
	/*
	 * Sends failure UDIR response to NPCI.
	 */	
	private void processFailureResponse(ReqChkTxnData data, String msg, String code,UdirVo vo) {
		data.impsReqTrace.contextMap.put("FAILUREMSG", msg);
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, code);
		vo.getFailureCodes("RET", "120", "UR",ReqTraceFields.FAILURE, "");
		prepareAndSendRespChkTxnService.prepareUdirRespChkTxn(data);
	}
}
