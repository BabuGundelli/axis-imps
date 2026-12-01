package olivecrypto.imps.reqpay.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.reqpay.FirPaymentService;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class FirPaymentServiceImpl implements FirPaymentService{
	
	ProcessRequestToCbs processRequestToCbs;

	PrepareAndSendRespPayService prepareAndSendRespPayService;

	FirPaymentServiceImpl(ProcessRequestToCbs processRequestToCbs,
			PrepareAndSendRespPayService prepareAndSendRespPayService) {
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.processRequestToCbs = processRequestToCbs;
	}
	/**flow of fir txn from here
	 * 
	 * Account Enquiry -> schemecodes validation -> credit request to cbs -> update tranlog -> RespPay to Npci
	 */
	@Override
	public void processFirTransaction(ReqPayData data) {
		try {
			data.impsReqTrace.apiName = data.impsReqTrace.apiName+"_FIR";
			data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.P2AFIRTXN);
			processRequestToCbs.processAccEnqRequestToCbs(data, data.getPayee().getAcnum());
		} catch (Exception e) {
			log.error("{} :: {} Exception while Sending Enquiry RequestToCbs for FIR transaction {}:", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}

	}

}
