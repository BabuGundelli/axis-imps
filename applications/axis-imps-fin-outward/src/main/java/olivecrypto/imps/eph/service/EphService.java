package olivecrypto.imps.eph.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.ValidateMerchantDetailsService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class EphService extends PublishResponseService {

	RelianceEphVerificaitonService relianceEphVerificaitonService;
	AxisOnusGroupService axisOnusGroupService;
	ValidateMerchantDetailsService validateMerchantDetailsService;
	PropertyService propertyService;

	public EphService(RelianceEphVerificaitonService relianceEphVerificaitonService, ValidateMerchantDetailsService validateMerchantDetailsService,
			AxisOnusGroupService axisOnusGroupService, PropertyService propertyService) {
		this.relianceEphVerificaitonService = relianceEphVerificaitonService;
		this.axisOnusGroupService = axisOnusGroupService;
		this.validateMerchantDetailsService = validateMerchantDetailsService;
		this.propertyService = propertyService;
	}

	public void processEph(P2AOutwardRequest req) {
		try {
			String apiName = req.reqTrace.getApiName();
			req.reqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.EPH);
			validateMerchantDetailsService.validateP2AMerchantDetails(req);
			log.info("{} :: {} Processing EPH validation RRN: {}", req.reqTrace.txnId, apiName,req.reqTrace.custRefId);
			String ephResponse = relianceEphVerificaitonService.processRelianceEphVerification(req.reqTrace);
			if(ephResponse == null) {
				log.warn("{} :: {} EPH response is null",req.reqTrace.txnId, req.reqTrace.apiName);
				req.reqTrace.logTrace("EPH_VERIFICATION_NULL_RESPONSE", IMPSReqTrace.PROCESS_END);
			    return;
			}
			if(!ResultCode.TXN_SUCESS.equals(ephResponse)) {
				log.warn("{} :: {} EPH response failure.Preparing error response",req.reqTrace.txnId, req.reqTrace.apiName);
				req.reqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.INVALID_MAS);
				req.reqTrace.addNewEntry("EPH_VERIFICATION_FAILURE");
				publishP2AResponse(ResultCode.INVALID_MAS, "INVALID_MAS", req);
			    return;
			} 
			log.info("{} :: {} EPH response success. Preparing CBS Enquiry Request ",	req.reqTrace.txnId, req.reqTrace.apiName);
		    req.reqTrace.addNewEntry("EPH_VERIFICATION_RESP");
		    String type = propertyService.findBySourceAndPropertyName("intra", "eph.payment.type").getPropertyValue();
		    req.reqTrace.contextMap.put("PAYMENTTYPE", type);
		    axisOnusGroupService.processOnusGroup(req);
		} 
		catch(IMPSException e) {
			log.warn("{} :: {} txn failed in EPH Service while processing, Error: {}",req.reqTrace.txnId,req.reqTrace.apiName,e.getMessage());			
			req.reqTrace.contextMap.put("FAILUREMSG", "VALIDATEMERCHANTDETAILS_FAILED");
			publishP2AResponse(e.getCode(), e.getMessage(), req);
		}
		catch (Exception e) {
			log.error("{} :: {} Exception occurred in EPH Service while processing Error: {}", req.reqTrace.txnId,req.reqTrace.apiName, e);
			req.reqTrace.responsecode = ResultCode.SYSTEM_MALFUNCTION;
		    publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}
}
