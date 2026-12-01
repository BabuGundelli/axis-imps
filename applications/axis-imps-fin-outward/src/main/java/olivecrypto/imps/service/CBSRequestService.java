package olivecrypto.imps.service;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class CBSRequestService extends PublishResponseService {
	
	AxisHandler axisHandler;
	PropertyService propertyService;
	ImpsCbsResponseHandler cbsResponseHandler;
	GetServiceCharge getServiceCharge;
	CbsResponseCodeMapService cbsResponseCodeMapService;
	FinKillService finKillService;

	
	CBSRequestService(AxisHandler axisHandler, PropertyService propertyService, ImpsCbsResponseHandler cbsResponseHandler, CbsResponseCodeMapService cbsResponseCodeMapService,
			 GetServiceCharge getServiceCharge,FinKillService finKillService) {
		this.axisHandler = axisHandler;
		this.propertyService = propertyService;
		this.cbsResponseHandler = cbsResponseHandler;
		this.getServiceCharge = getServiceCharge;
		this.cbsResponseCodeMapService = cbsResponseCodeMapService;
		this.finKillService=finKillService;
	}
	
	
	//debit request to cbs
	public void processP2AReqToCBS(ISOMsg request, String targetMux, Long cbstimeout, P2AOutwardRequest req) {
		try {
			boolean finKillEnable = Boolean.parseBoolean(propertyService.findBySourceAndPropertyName("outward.fin", "offus.fin.kill.enable").getPropertyValue());
			if (finKillEnable) {
				log.info("{}::{} FIN Kill enabled for offus transactions. Enable value: {}", req.reqTrace.apiName,req.reqTrace.txnId, finKillEnable);
				if (finKillService.checkFinKill(req.reqTrace)) {
					publishP2AResponse(req.reqTrace.responsecode, "INTERNAL PROCESS DECLINED BY FINKILL", req);
					return;
				}
			}		
			MUX mux = QMUX.getMUX(targetMux);
			req.reqTrace.addNewEntry("DEBIT_REQ_TO_CBS");
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					req.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
					req.reqTrace.cbsRc=res.getString(39);
					cbsResponseHandler.processP2AOffUsCbsResponse(res, req, request);
				}
 
				@Override
				public void expired(Object arg0) {
					log.warn("TimedOut fetch Account,CBS timeout txnid: {}", req.reqTrace.txnId);
					req.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
					req.reqTrace.responsecode = ResultCode.TIMEOUT;
					publishP2AResponse(ResultCode.ISSUER_INOPERATIVE,ReqTraceFields.TIMEOUT, req);
				}
			};
			mux.request(request, cbstimeout, rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("ISOException/NotFoundException in processCreditReqToCBS:", e);
			req.reqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.TIMEOUT);
			publishP2AResponse("NF", "CBS MUX Not Found", req);
		}
	}
	
	/* CBS req post method for debit+credit of old finacle for Intra txns*/
	public void processReqToCBS(ISOMsg request, String targetMux, Long cbstimeout, P2AOutwardRequest req) {
		try {
			boolean finKillEnable = Boolean.parseBoolean(propertyService.findBySourceAndPropertyName("outward.fin", "onus.fin.kill.enable").getPropertyValue());
			if (finKillEnable) {
				log.info("{}::{} FIN Kill enabled for onus transactions. Enable value: {}", req.reqTrace.apiName,req.reqTrace.txnId, finKillEnable);
				if (finKillService.checkFinKill(req.reqTrace)) {
					publishP2AResponse(req.reqTrace.responsecode, "INTERNAL PROCESS DECLINED BY FINKILL", req);
					return;
				}
			}
			MUX mux = (MUX)QMUX.getMUX(targetMux);
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					req.reqTrace.cbsRc=res.getString(39);
					req.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
					cbsResponseHandler.processCbsResponse(res, req, request);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("TimedOut fetch Account,CBS timeout txnid: {}", req.reqTrace.txnId);
					req.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
					req.reqTrace.responsecode = ResultCode.TIMEOUT;
					publishP2AResponse(getTimeOutResponse(req.reqTrace),ReqTraceFields.TIMEOUT, req);
				}

			};
			mux.request(request, cbstimeout, rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("ISOException/NotFoundException in processCreditReqToCBS:", e);
			req.reqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.TIMEOUT);
			publishP2AResponse("NF", "CBS MUX Not Found", req);
		} 
	}
	
	/**new finacle debit leg for  intra google txn and credit card txns*/
	public void processDebitReqToCBS(ISOMsg request, String targetMux, Long cbstimeout, P2AOutwardRequest req, String poolType) {
		try {
			boolean finKillEnable = Boolean.parseBoolean(propertyService.findBySourceAndPropertyName("outward.fin", "onus.fin.kill.enable").getPropertyValue());
			if (finKillEnable) {
				log.info("{}::{} FIN Kill enabled for onus transactions. Enable value: {}", req.reqTrace.apiName,req.reqTrace.txnId, finKillEnable);
				if (finKillService.checkFinKill(req.reqTrace)) {
					publishP2AResponse(req.reqTrace.responsecode, "INTERNAL PROCESS DECLINED BY FINKILL", req);
					return;
				}
			}
			MUX mux = QMUX.getMUX(targetMux);
			req.reqTrace.addNewEntry("SEND_DEBIT_REQ_TO_CBS");
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					req.reqTrace.cbsRc=res.getString(39);
					req.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
					cbsResponseHandler.processCbsDebitResponse(res, req, request, poolType);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("TimedOut fetch Account,CBS timeout txnid: {}", req.reqTrace.txnId);
					req.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
					req.reqTrace.responsecode = "R91";
					publishP2AResponse("R91", ReqTraceFields.TIMEOUT, req);
				}
			};
			mux.request(request, cbstimeout, rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("ISOException/NotFoundException in processCreditReqToCBS:", e);
			req.reqTrace.contextMap.put(ReqTraceFields.RC, "NF");
			publishP2AResponse("NF", "CBS MUX Not Found", req);
		} 
	}
	
	/**p2p intra debit& credit leg*/
	public void processP2PReqToCBS(ISOMsg request, String targetMux, Long cbstimeout, P2POutwardRequest req) {
		try {
			MUX mux = (MUX)QMUX.getMUX(targetMux);
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					req.reqTrace.cbsRc=res.getString(39);
					req.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
					cbsResponseHandler.processP2PCbsResponse(res, req, request);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("TimedOut fetch Account,CBS timeout txnid: {}", req.reqTrace.txnId);
					req.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
					req.reqTrace.responsecode = ResultCode.TIMEOUT;
					publishP2PResponse(ResultCode.ISSUER_INOPERATIVE,ReqTraceFields.TIMEOUT, req);
				}
			};
			mux.request(request, cbstimeout, rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("ISOException/NotFoundException in processCreditReqToCBS:", e);
			req.reqTrace.contextMap.put(ReqTraceFields.RC,ResultCode.TIMEOUT);
			publishP2PResponse("NF", "CBS MUX Not Found", req);
		} 
	}
	
	public void processP2POffusDebitToCBS(ISOMsg request, String targetMux, Long cbstimeout, P2POutwardRequest req) {
		try {
			boolean finKillEnable = Boolean.parseBoolean(propertyService.findBySourceAndPropertyName("outward.fin", "offus.fin.kill.enable").getPropertyValue());
			if (finKillEnable) {
				log.info("{}::{} FIN Kill enabled for offus transactions. Enable value: {}", req.reqTrace.apiName,req.reqTrace.txnId, finKillEnable);
				if (finKillService.checkFinKill(req.reqTrace)) {
					publishP2PResponse(req.reqTrace.responsecode, "INTERNAL PROCESS DECLINED BY FINKILL", req);
					return;
				}
			}		
			MUX mux = (MUX)QMUX.getMUX(targetMux);
			req.reqTrace.addNewEntry("SEND_DEBIT_REQ_TO_CBS");
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					req.reqTrace.cbsRc=res.getString(39);
					req.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
					cbsResponseHandler.processP2POffUsCbsResponse(res, req, request);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("TimedOut fetch Account,CBS timeout txnid: {}", req.reqTrace.txnId);
					req.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
					req.reqTrace.responsecode = ResultCode.TIMEOUT;
					publishP2PResponse(ResultCode.ISSUER_INOPERATIVE, ReqTraceFields.TIMEOUT, req);
				}
			};
			mux.request(request, cbstimeout, rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("ISOException/NotFoundException in processCreditReqToCBS:", e);
			req.reqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.ISSUER_INOPERATIVE); //NF responseCode changes to 91
			publishP2PResponse("NF", "CBS MUX Not Found", req); //NF Response code changed to 91
		} 
	}
	
	private String getTimeOutResponse(IMPSReqTrace reqTrace) {
		String paymentType = (String) reqTrace.contextMap.get("PAYMENTTYPE");
		return "p2aoutward".equalsIgnoreCase(paymentType) ? "R91" : "91";
	}
	
}
