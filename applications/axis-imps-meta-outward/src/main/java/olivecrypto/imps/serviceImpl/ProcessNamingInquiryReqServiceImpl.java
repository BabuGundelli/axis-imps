package olivecrypto.imps.serviceImpl;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.p2a.service.P2AOffUsNamingInquiryRequest;
import olivecrypto.imps.p2a.service.P2AOnUsNamingInquiryRequest;
import olivecrypto.imps.p2p.service.P2POffUsNamingInquiryRequest;
import olivecrypto.imps.p2p.service.P2POnUsNamingInquiryRequest;
import olivecrypto.imps.service.ProcessNamingInquiryReqService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.OutwardUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
@Service
@Slf4j
public class ProcessNamingInquiryReqServiceImpl extends PublishResponseService implements ProcessNamingInquiryReqService {

	OutwardUtil outwardUtil;
	PropertyService propertyservice;
	P2AOnUsNamingInquiryRequest onUsNamingInquiryRequest;
	P2AOffUsNamingInquiryRequest offUsNamingInquiryRequest;
	P2POnUsNamingInquiryRequest p2POnUsNamingInquiryRequest;
	P2POffUsNamingInquiryRequest p2POffUsNamingInquiryRequest;
	
	public ProcessNamingInquiryReqServiceImpl(OutwardUtil outwardUtil, PropertyService propertyservice,
			P2AOnUsNamingInquiryRequest onUsNamingInquiryRequest,P2AOffUsNamingInquiryRequest offUsNamingInquiryRequest,
			P2POnUsNamingInquiryRequest p2POnUsNamingInquiryRequest,P2POffUsNamingInquiryRequest p2POffUsNamingInquiryRequest) {
		this.outwardUtil = outwardUtil;
		this.propertyservice = propertyservice;
		this.onUsNamingInquiryRequest = onUsNamingInquiryRequest;
		this.offUsNamingInquiryRequest = offUsNamingInquiryRequest;
		this.p2POffUsNamingInquiryRequest = p2POffUsNamingInquiryRequest;
		this.p2POnUsNamingInquiryRequest = p2POnUsNamingInquiryRequest;
	}
	
	@Override
	public void processNamingInquiryRequest(P2ANamingInquiryRequest req){
		try {
			log.info("{}::{} ReqValAdd processing request id:{}",req.reqTrace.apiName, req.reqTrace.txnId, req.requestid);
			String[] bankrrn = outwardUtil.getRRN();
			String nbin = (String) req.reqTrace.contextMap.get(ReqTraceFields.NBIN);
			req.reqTrace.contextMap.put(ReqTraceFields.RRN, bankrrn[0]);
			req.reqTrace.contextMap.put(ReqTraceFields.STAN, bankrrn[1]);
			String axisnbin = propertyservice.find("imps", "axisbin").getPropertyValue();
			if(axisnbin.equals(nbin)) {
				onUsNamingInquiryRequest.processOnUsNamingInquiryReq(req);
			}
			else {
				offUsNamingInquiryRequest.processOffUsNamingInquiryRequest(req);
			}
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing P2A Naming inquiry Request:{}", req.reqTrace.apiName, req.reqTrace.txnId, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		} 
	}
    @Override
	public void processNamingInquiryRequest(P2PNamingEnquiryRequest req) {
		try {
			log.info("{}::{} ReqValAdd processing request id:{}",req.reqTrace.apiName, req.reqTrace.txnId, req.requestid);
			String nbin = req.benemmid.substring(0, 4);
			req.reqTrace.contextMap.put(ReqTraceFields.NBIN, nbin);
			String[] getrrn = outwardUtil.getRRN();
			req.reqTrace.contextMap.put(ReqTraceFields.RRN, getrrn[0]);
			req.reqTrace.contextMap.put(ReqTraceFields.STAN, getrrn[1]);
			String axisnbin = propertyservice.findBySourceAndPropertyName("imps", "axisbin").getPropertyValue();
			if (axisnbin.equals(nbin)) {
				p2POnUsNamingInquiryRequest.processP2POnUsNamingInquiryReq(req);
			}else {
				p2POffUsNamingInquiryRequest.processP2POffUsNamingInquiryReq(req);
			}
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing P2P Naming inquiry Request:{}", req.reqTrace.apiName, req.reqTrace.txnId, e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		} 
	}
	
}
