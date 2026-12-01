package olivecrypto.imps.p2a.service;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.ISOUtil;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.meta.resp.service.ProcessOnUsP2ACbsResponse;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.serviceImpl.PrepareISOReq;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
public class P2AOnUsNamingInquiryRequest extends PublishResponseService{
	private Logger log = LoggerFactory.getLogger(this.getClass());
	
	PropertyService propertyService;
	PrepareISOReq prepareISOReq;
	ResultCodeService resultCodeService;
	ProcessOnUsP2ACbsResponse onUsCbsResponse;
	CbsResponseCodeMapService cbsResponseCodeService;

	
	public P2AOnUsNamingInquiryRequest(PropertyService propertyservice,PrepareISOReq prepareISOReq,ResultCodeService resultCodeService,ProcessOnUsP2ACbsResponse onUsCbsResponse,CbsResponseCodeMapService cbsResponseCodeService) {
		this.propertyService=propertyservice;
		this.prepareISOReq=prepareISOReq;
		this.resultCodeService=resultCodeService;
		this.onUsCbsResponse=onUsCbsResponse;
		this.cbsResponseCodeService = cbsResponseCodeService;
	}
		
	public void processOnUsNamingInquiryReq(P2ANamingInquiryRequest req){
		log.info("{} :: {} Processing P2A namingEnquiry OnUs",req.reqTrace.txnId,req.reqTrace.apiName);
		String rrn = (String)req.reqTrace.contextMap.get(ReqTraceFields.RRN);
		req.reqTrace.addNewEntry("STARTED ONUS");
		try {
			req.reqTrace.contextMap.put("TRANINFO", "P2A");
			String remeAcctNo = ISOUtil.strpad("211", 11) + ISOUtil.strpad(req.beneaccno.substring(0, 3), 8) + ISOUtil.strpad(req.beneaccno, 19);
			req.reqTrace.addNewEntry("CBSREQUEST PREPARATION");
			ISOMsg request = prepareISOReq.getNameEnq(remeAcctNo, rrn);
			if(request==null) {
				req.reqTrace.addNewEntry("CBS REQUEST FAILURE");
				log.info("{} :: {} CBS Request failed",req.reqTrace.txnId,req.reqTrace.apiName);
				publishP2AResponse(ResultCode.INVALID_MAS, "CBS REQUEST FAILED", req);
				req.reqTrace.responsecode=ResultCode.INVALID_MAS;
				req.reqTrace.log();
			    return;
			}
			req.reqTrace.addNewEntry("CBSREQUEST PREPARATION ENDED");
			String targetMux = propertyService.findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux").getPropertyValue();
			log.info("{} :: {} P2A CBS Mux for Naming enquiry is :{}",req.reqTrace.txnId,req.reqTrace.apiName, targetMux);
			long cbsTimeOut = Long.parseLong(propertyService.findBySourceAndPropertyName("imps", "p2a.cbs.timeout").getPropertyValue());
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			MUX mux=(MUX)QMUX.getMUX(targetMux);
			ISOResponseListener rl=new ISOResponseListener() {
		 		@Override
				public void responseReceived(ISOMsg res, Object arg1) {
		 			CBSResponseCode cbsCode = cbsResponseCodeService.findByCbsRc(res.getString(39));
					String rc = (cbsCode != null && cbsCode.getImpsrc() != null) ? cbsCode.getImpsrc(): ResultCode.ISSUER_INOPERATIVE;
		 			req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
		 			String s125 = res.getString(125);
		 			req.reqTrace.contextMap.put(ReqTraceFields.RC, rc);
		 			onUsCbsResponse.processOnusP2ACbsNameInquiryResponse(s125, req);
		 		}
		 		@Override
				public void expired(Object arg0) {
					publishP2AResponse(ResultCode.ISSUER_INOPERATIVE, ReqTraceFields.TIMEOUT, req);
					req.reqTrace.addNewEntry("CBSRESPONSE DECLINED");
					req.reqTrace.log();
				}
			};
		 mux.request(request, cbsTimeOut, rl, request);
		} catch (ISOException | NotFoundException e) {
			log.error("{} :: {} Exception in CBS Naming Enquiry details:{}", req.reqTrace.txnId, req.reqTrace.apiName, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, reason(ResultCode.SYSTEM_MALFUNCTION), req);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		} 
		catch (Exception e) {
			log.error("{} :: {} Exception in CBS Naming Enquiry details:{}", req.reqTrace.txnId, req.reqTrace.apiName, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION,reason(ResultCode.SYSTEM_MALFUNCTION), req);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		} 
	}
}
