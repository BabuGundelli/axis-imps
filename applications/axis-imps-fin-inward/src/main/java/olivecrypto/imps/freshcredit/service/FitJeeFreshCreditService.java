package olivecrypto.imps.freshcredit.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.fitjee.service.FitVerification;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/**
 * Handles FitJee fresh credit transactions by performing FitJee verification
 * and initiating CBS credit processing or sending a failure response to NPCI based on the verification result.
 */
@Service
@Slf4j
public class FitJeeFreshCreditService {
	
	FitVerification fitVerification;
	FreshRequestToCBSService freshRequestToCBSService;
	PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;
	
	public FitJeeFreshCreditService(FitVerification fitVerification, FreshRequestToCBSService freshRequestToCBSService,
			PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService) {
		this.fitVerification = fitVerification;
		this.freshRequestToCBSService = freshRequestToCBSService;
		this.prepareAndSendRespChkTxnService = prepareAndSendRespChkTxnService;
	}
	
	public void processFitJee(ReqChkTxnData data) {
		UdirVo vo = (UdirVo) data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO);
		try {
			data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.FITJEE);
			log.info("{} :: {} sending request to fitjee service ", data.impsReqTrace.txnId, data.impsReqTrace.apiName);
			int fitjeeResponse = fitVerification.processFitVerificationRequest(data.impsReqTrace);
			log.info("{}::{} Fitjee response : {}",data.impsReqTrace.txnId, data.impsReqTrace.apiName, fitjeeResponse);
			if (fitjeeResponse != 1) {
				log.warn("{} :: {} Received failure response from fitjee.Preparing error response for RRN: {}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, data.getTxn().getCustRef());
				data.impsReqTrace.contextMap.put("FAILUREMSG","FITJEE_VERFICATION_FAILURE");
				data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.INVALID_MAS);
				vo.getFailureCodes("RET","120", "UR",ReqTraceFields.FAILURE,"");
				prepareAndSendRespChkTxnService.prepareUdirRespChkTxn(data);
				return;
			}
			data.impsReqTrace.addNewEntry("FITJEE_VERIFICATION_RESPONSE");
			log.info("{} :: {} Received response from fitjee. sending credit request to CBS for AccNo: {}, RRN: {}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, data.getPayee().getAcnum(), data.getTxn().getCustRef());
			freshRequestToCBSService.processCreditRequestToCbs(data,data.getPayee().getAcnum(), vo);
		} catch (Exception e) {
			log.error("{} :: {} Exception occurred in FitJeeService while processing RRN: {}, Error: {}",data.impsReqTrace.txnId, data.impsReqTrace.apiName, data.getTxn().getCustRef());
			data.impsReqTrace.responsecode = ResultCode.INVALID_MAS;
			data.impsReqTrace.contextMap.put("FAILUREMSG","FITJEE_VERFICATION_FAILURE");
			vo.getFailureCodes("RET","120", "UR",ReqTraceFields.FAILURE,"");
			prepareAndSendRespChkTxnService.prepareUdirRespChkTxn(data);
		}

	}

}
