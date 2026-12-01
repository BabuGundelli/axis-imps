package olivecrypto.imps.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CBSResponseCodeService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class CbsResponseRoutingService extends PublishResponseService {

	ProcessPayService processReqPay;
	AxisResponseService axisResponseService;
	CBSResponseCodeService cbsResponseCodeService;

	public CbsResponseRoutingService(ProcessPayService processReqPay,AxisResponseService axisResponseService,CBSResponseCodeService cbsResponseCodeService) {
		this.processReqPay = processReqPay;
		this.axisResponseService = axisResponseService;
		this.cbsResponseCodeService=cbsResponseCodeService;
	}

	public void checkResponseCode(IMPSReqTrace trace, P2AOutwardRequest req) {
		String rc = (String) trace.contextMap.get(ReqTraceFields.RC);
		CBSResponseCode cbs =(CBSResponseCode) trace.contextMap.get("CBSRESPONSECODE");
		mccCheck(req.reqTrace);
		//if CBS response is not successful, publish failure response to respective channel
		if (!"00".equals(rc)) {
			trace.addNewEntry("CBS_FAILED");
			publishP2AResponse(rc,cbs.getDescription(),req);
			return;
		}
		//route to respective service based on API name
		if ("P2AFIRREQPAY".equals(trace.apiName)) {
			//process P2A FIR request
			processReqPay.P2AFIRRequest(req);
		}else {
			//process P2A OffUs request
			processReqPay.P2AOffUsRequest(req);
		}
	}

	public void checkP2PResponseCode(P2POutwardRequest req) {
		String rc = (String) req.reqTrace.contextMap.get(ReqTraceFields.RC);
		CBSResponseCode cbs =(CBSResponseCode) req.reqTrace.contextMap.get("CBSRESPONSECODE");
		
		if (!"00".equals(rc)) {
			req.reqTrace.addNewEntry("CBS_FAILED");
			publishP2PResponse(rc,cbs.getDescription(), req);
			return;
		}
		//MCC Check for P2P transaction before sending request to NPCI
		mccCheck(req.reqTrace);
		//Sending P2POutward Request to NPCI.
		processReqPay.P2POffUsRequest(req);
	}
	
	public void mccCheck(IMPSReqTrace trace) {
	    TranLog tranLog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
	    String mcc = tranLog.getMcc();
	    String channel = tranLog.getTranChannel();
	    String defaultMcc = "4814";
	    if ("INET".equals(channel)) {
	        defaultMcc = "4829";
	    }
	    trace.contextMap.put("mcc", mcc != null ? mcc : defaultMcc);
	}
}
