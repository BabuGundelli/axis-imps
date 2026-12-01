package olivecrypto.imps.falcon.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/*
 * Performs Falcon fraud verification for outward transactions and validates response status.
 * Handles failure scenarios by publishing appropriate P2A/P2P responses based on transaction type.
 */
@Service
@Slf4j
public class FalconVerificationService extends PublishResponseService {

	PropertyService propertyService;
	FalconOutwardpostingService falconOutwardpostingService;

	public FalconVerificationService(PropertyService propertyService,
			FalconOutwardpostingService falconOutwardpostingService) {
		this.propertyService = propertyService;
		this.falconOutwardpostingService = falconOutwardpostingService;
	}

	public boolean falconVerification(IMPSReqTrace trace) {
		// Check if falcon disable property is true then skip falcon verification
		String falcondisable = propertyService.findBySourceAndPropertyName("imps.outward.falcon", "falcon.disable").getPropertyValue();
		if (Boolean.parseBoolean(falcondisable)) {
			log.info("{} : {} FALCON VERIFICATION IS DISABLED :{}", trace.txnId, trace.apiName,falcondisable);
			return true;
		}
		String falconResponse = falconOutwardpostingService.processOutwardFalconposting(trace);
		if (ResultCode.APPROVED.equals(falconResponse))	return true;
        // falcon response is not 00, then publish failure response to channel and return false
		log.error("{}::{} falcon response failure ", trace.txnId, trace.apiName);
		TranLog tranLog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
		if ("48".equals(tranLog.getTrantype())) {
			P2AOutwardRequest req = (P2AOutwardRequest) trace.contextMap.get("P2AREQPAY");
			publishP2AResponse(ResultCode.FALCON_FAILURE, "FALCON FAILURE", req); 
		} else {
			P2POutwardRequest req = (P2POutwardRequest) trace.contextMap.get("P2PREQPAY");
			publishP2PResponse(ResultCode.FALCON_FAILURE, "FALCON FAILURE", req); 
		}
		return false;
	}
}
