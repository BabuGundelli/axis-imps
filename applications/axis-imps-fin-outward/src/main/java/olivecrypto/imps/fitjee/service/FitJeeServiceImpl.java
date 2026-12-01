package olivecrypto.imps.fitjee.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class FitJeeServiceImpl extends PublishResponseService implements FitJeeService{

	FitVerification fitVerification;
	AxisOnusGroupService axisOnusGroupService;
	PropertyService propertyService;
	
	public FitJeeServiceImpl(PropertyService propertyService,
			FitVerification fitVerification, AxisOnusGroupService axisOnusGroupService) {
		this.fitVerification = fitVerification;
		this.propertyService = propertyService;
		this.axisOnusGroupService = axisOnusGroupService;
	}

	@Override
	public void processFitJee(P2AOutwardRequest req) {
		try {
			int fitjeeResponse = fitVerification.processFitVerificationRequest(req.reqTrace);
			log.info("{} ::{} Fitjee response :{} ",req.reqTrace.txnId, req.reqTrace.apiName,fitjeeResponse);
			req.reqTrace.addNewEntry("FITJEE_VER_COMPLETED");
			if (fitjeeResponse == 1) {
				req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE+" FITJEE");
				req.reqTrace.addNewEntry("SENDING_CREDIT_REQ_CBS");
				req.reqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, "FITJEE");
				String type = propertyService.findBySourceAndPropertyName("intra", "fitjee.payment.type").getPropertyValue();
			    req.reqTrace.contextMap.put("PAYMENTTYPE", type);
				axisOnusGroupService.processOnusGroup(req);
			} else {
				log.warn("{} :: {} Received failure response from fitjee.Preparing error response",req.reqTrace.txnId, req.reqTrace.apiName);
				req.reqTrace.responsecode = ResultCode.INVALID_MAS;
				req.reqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.INVALID_MAS);
				publishP2AResponse(ResultCode.INVALID_MAS, "FITJEE FAILURE", req);
			}
		} catch (Exception e) {
			log.error("{} :: {} Exception occurred in FitJeeService while processing Error: {}",req.reqTrace.txnId, req.reqTrace.apiName,e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}

	}

}
