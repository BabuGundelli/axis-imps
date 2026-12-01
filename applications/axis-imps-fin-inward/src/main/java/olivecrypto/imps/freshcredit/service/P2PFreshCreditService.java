package olivecrypto.imps.freshcredit.service;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.falcon.service.FalconVerificationService;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.service.P2PPaymentServiceImpl;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/**
 * Handles P2P fresh credit processing by performing Falcon verification,
 * AUM account lookup, account enquiry, scheme validations, CBS credit processing, and UDIR response generation.
 */
@Service
@Slf4j
public class P2PFreshCreditService {
	
	P2PPaymentServiceImpl p2pPaymentServiceImpl;
	PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;
	FalconVerificationService falconVerificationService;
	FreshRequestToCBSService freshRequestToCBSService;
	
	public P2PFreshCreditService(P2PPaymentServiceImpl p2pPaymentServiceImpl,
			PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService,
			FalconVerificationService falconVerificationService, FreshRequestToCBSService freshRequestToCBSService) {
		this.p2pPaymentServiceImpl = p2pPaymentServiceImpl;
		this.prepareAndSendRespChkTxnService = prepareAndSendRespChkTxnService;
		this.falconVerificationService = falconVerificationService;
		this.freshRequestToCBSService=freshRequestToCBSService;
	}

	public void processP2P(ReqChkTxnData data) {
		try {
			UdirVo vo = (UdirVo) data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO);
			// Verifying the falcon verification is enable or disable and sending request to falcon.
			falconVerificationService.falconVerification(data,vo); 
			String accountNo = p2pPaymentServiceImpl.getAcNumberfromAUM(data.impsReqTrace,data.getPayee().getMobileNum(),data.getPayee().getMmid());
			if (accountNo != null && StringUtils.hasText(accountNo)) {
				TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
				tranLog.setBeneaccountnumber(accountNo);
				data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
				data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2PTXN);
				freshRequestToCBSService.processAccEnqRequestToCbs(data, accountNo);
			} else {
				processFailureResponse(data, "AUM_FAILURE", ResultCode.INVALID_MAS, vo);
			}
		} catch (Exception e) {
			log.error("{}::{} Exception for inward p2p reqpay::{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}

	}

	/*
	 * Sending UDIR Response to NPCI
	 */
	private void processFailureResponse(ReqChkTxnData data, String msg, String code,UdirVo vo) {
		data.impsReqTrace.contextMap.put("FAILUREMSG", msg);
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, code);
		vo.getFailureCodes("RET", "120", "UR",ReqTraceFields.FAILURE, "");
		prepareAndSendRespChkTxnService.prepareUdirRespChkTxn(data);
	}

}
