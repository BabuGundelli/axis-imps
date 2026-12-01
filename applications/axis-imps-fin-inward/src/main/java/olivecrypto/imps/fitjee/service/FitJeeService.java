package olivecrypto.imps.fitjee.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.reqpay.service.ProcessRequestToCbs;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class FitJeeService {

	ProcessRequestToCbs processRequestToCbs;
	PrepareAndSendRespPayService prepareAndSendRespPayService;
	FitPaymentPostingService fitjeeposting;
	FitVerification fitVerification;

	public FitJeeService(ProcessRequestToCbs processRequestToCbs,
			PrepareAndSendRespPayService prepareAndSendRespPayService, FitPaymentPostingService fitjeeposting,
			FitVerification fitVerification) {
		this.processRequestToCbs = processRequestToCbs;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.fitjeeposting = fitjeeposting;
		this.fitVerification = fitVerification;
	}

	public void processFitJee(ReqPayData data) {
		try {
			data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.FITJEE);
			log.info("{} :: {} sending request to fitjee service ", data.impsReqTrace.txnId, data.impsReqTrace.apiName);
			int fitjeeResponse = fitVerification.processFitVerificationRequest(data.impsReqTrace);
			log.info("{}::{} Fitjee response : {}",data.impsReqTrace.txnId, data.impsReqTrace.apiName, fitjeeResponse);
			if (fitjeeResponse != 1) {
				log.warn("{} :: {} Received failure response from fitjee.Preparing error response for RRN: {}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, data.getTxn().getCustRef());
				prepareAndSendRespPayService.prepareRespPay(data);
				data.impsReqTrace.contextMap.put("FAILUREMSG","FITJEE_VERFICATION_FAILURE");
				data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.INVALID_MAS);
				prepareAndSendRespPayService.prepareRespPay(data);
				return;
			}
			data.impsReqTrace.addNewEntry("FITJEE_VERIFICATION_RESPONSE");
			log.info("{} :: {} Received response from fitjee. sending credit request to CBS for AccNo: {}, RRN: {}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, data.getPayee().getAcnum(), data.getTxn().getCustRef());
			processRequestToCbs.processCreditRequestToCbs(data, data.getPayee().getAcnum());
		
		} catch (Exception e) {
			log.error("{} :: {} Exception occurred in FitJeeService while processing RRN: {}, Error: {}",
					data.impsReqTrace.txnId, data.impsReqTrace.apiName, data.getTxn().getCustRef());
			data.impsReqTrace.responsecode = ResultCode.INVALID_MAS;
			data.impsReqTrace.contextMap.put("FAILUREMSG","FITJEE_VERFICATION_FAILURE");
			prepareAndSendRespPayService.prepareRespPay(data);
		}

	}

}
