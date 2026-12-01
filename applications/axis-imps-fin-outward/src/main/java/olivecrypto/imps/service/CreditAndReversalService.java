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
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class CreditAndReversalService extends PublishResponseService {
	
	PropertyService propertyService;
	AxisHandler axisHandler;
	CbsResponseCodeMapService cbsResponseCodeMapService;
	AxisResponseService axisResponseService;
	SendResponseService responseService;
	PaymentPostingService paymentPostingService;
	UpdateImpsTranLog updateImpsTranLog;
	SMSSenderService senderService;
	
	public CreditAndReversalService(PropertyService propertyService, AxisHandler axisHandler,
			CbsResponseCodeMapService cbsResponseCodeMapService, AxisResponseService axisResponseService,
			SendResponseService responseService, PaymentPostingService paymentPostingService,
			UpdateImpsTranLog updateImpsTranLog,
			SMSSenderService senderService) {
		this.propertyService = propertyService;
		this.axisHandler = axisHandler;
		this.cbsResponseCodeMapService = cbsResponseCodeMapService;
		this.axisResponseService = axisResponseService;
		this.responseService = responseService;
		this.paymentPostingService = paymentPostingService;
		this.updateImpsTranLog = updateImpsTranLog;
		this.senderService = senderService;
	}

	public void processCreditRequests(P2AOutwardRequest req, ISOMsg isoMsgCredit, Long cbsTimeout, String muxName) {
		processCreditReqToCBS(isoMsgCredit, req, muxName, cbsTimeout);
	}
	
	public void processReversalRequests(P2AOutwardRequest req) {
		String cbsPoolMux = (String) req.reqTrace.contextMap.get("NEW_FINACLE_MUX_NAME");
		ISOMsg revIsoReq =  axisHandler.reverseTransaction(req.reqTrace);
		processReversalReqToCBS(revIsoReq, cbsPoolMux, 30000L, req);
	}
	
	public void processCreditReqToCBS(ISOMsg req, P2AOutwardRequest request, String targetMux, Long cbstimeout) {
		try {
			TranLog tranLog = (TranLog) request.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String servicecharge = (String) request.reqTrace.contextMap.get(ReqTraceFields.SERVICECHARGE);
			String txnAmount = (String) request.reqTrace.contextMap.get(ReqTraceFields.TXNAMOUNT);

			if (servicecharge != null) {
				if (req.getMTI().equals("1420")) {
					servicecharge = servicecharge.replaceAll("D", "C");
				}
				req.set(46, servicecharge);
			}
			if (txnAmount != null) {
				req.set(4, txnAmount);
			}

			String target_Mux = propertyService.findBySourceAndPropertyName("CBS_MUX", "target_mux").getPropertyValue();
			log.info("CbsMuxName is updating in the tranlog::" + targetMux);
			tranLog.setCbsMuxName(target_Mux);
			MUX mux = QMUX.getMUX(target_Mux);
			request.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					request.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					request.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
					processCbsCreditResponse(res, req, request);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("TimedOut fetch Account,CBS timeout txnid: {}", request.reqTrace.txnId);
					request.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
					request.reqTrace.responsecode = ResultCode.TIMEOUT;
					publishP2AResponse(ResultCode.ISSUER_INOPERATIVE,ReqTraceFields.TIMEOUT, request);
				}
			};
			mux.request(req, cbstimeout, rl, req);
		} catch (ISOException | NotFoundException e) {
			log.error("ISOException/NotFoundException in processCreditReqToCBS:", e);
			request.reqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.TIMEOUT);
			publishP2AResponse(ResultCode.TIMEOUT, "CBS MUX Not Found", request);
		}

		catch (Exception e) {
			log.error("Exception in processCreditReqToCBS:", e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, request);
		}
	}
	
	public void processReversalReqToCBS(ISOMsg request, String targetMux, Long cbstimeout, P2AOutwardRequest req) {
		try {
			MUX mux = QMUX.getMUX(targetMux);
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					req.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
					processReversalResponse(res, req, request);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("TimedOut fetch Account,CBS timeout txnid: {}", req.reqTrace.txnId);
					req.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
					req.reqTrace.responsecode = ResultCode.TIMEOUT;
					publishP2AResponse(ResultCode.ISSUER_INOPERATIVE, "", req);
				}
			};
			mux.request(request, cbstimeout, rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("ISOException/NotFoundException in processCreditReqToCBS:", e);
			req.reqTrace.contextMap.put(ReqTraceFields.RC,ResultCode.TIMEOUT);
			publishP2AResponse(ResultCode.TIMEOUT, "CBS MUX Not Found", req);
		} 
	}
	public void processReversalReqToCBS(ISOMsg request, String targetMux, Long cbstimeout, P2POutwardRequest req) {
		try {
			MUX mux = QMUX.getMUX(targetMux);
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					req.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
					processReversalResponse(res, req, request);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("TimedOut fetch Account,CBS timeout txnid: {}", req.reqTrace.txnId);
					req.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
					req.reqTrace.responsecode = ResultCode.TIMEOUT;
					publishP2PResponse(ResultCode.ISSUER_INOPERATIVE, "", req);
				}
			};
			mux.request(request, cbstimeout, rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("ISOException/NotFoundException in processCreditReqToCBS:", e);
			req.reqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.TIMEOUT);
			publishP2PResponse(ResultCode.TIMEOUT, "CBS MUX Not Found", req);
		} 
	}
	
	public void processDebitReversalReqToCBS(ISOMsg request, String targetMux, Long cbstimeout) {
		try {
			MUX mux = QMUX.getMUX(targetMux);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					log.info("Received Debit Reversal cbs response :{}", res);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("TimedOut fetch Account,CBS timeout for Debit Reversal");	
				}
			};
			mux.request(request, cbstimeout, rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("ISOException/NotFoundException in processCreditReqToCBS:", e);
		} 
	}
	
	public void processCbsCreditResponse(ISOMsg googleCreditResp, ISOMsg isoMsgCreditReq, P2AOutwardRequest request) {
		axisResponseService.processAxisResponse(googleCreditResp.getString(39), request.reqTrace, "p2aonus", googleCreditResp);
		TranLog tranLog = (TranLog) request.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		String responseCode = (String)request.reqTrace.contextMap.get(ReqTraceFields.RC);
		tranLog.setResponsecode(responseCode);
		if(responseCode == null)
			responseCode=cbsResponseCodeMapService.findByCbsRc(googleCreditResp.getString(39)).getImpsrc();
		if(!(responseCode.equalsIgnoreCase("00")
				||  responseCode.equalsIgnoreCase("91") ||  responseCode.equalsIgnoreCase("R91") || responseCode.equalsIgnoreCase("A91") || responseCode.equalsIgnoreCase("000")) ) {
			processReversalRequests(request);
			return;
		}
		//As per the bank team confirmation, even if the CBS response is 91 or R91 or A91 we need to consider it as success and post the payment and send the response to NPCI. So, we are not doing reversal for 91 or R91 or A91 response codes.
		if("00".equals(String.valueOf(googleCreditResp.getString(39))) || "000".equals(String.valueOf(googleCreditResp.getString(39)))) {
			
			paymentPostingService.processPaymentPostings(request);
		}
		
		responseService.logOutGoingResponse(request.reqTrace);
		updateImpsTranLog.updateTranLog(request.reqTrace,responseCode);
		senderService.sendSms(request.reqTrace);
		publishP2AResponse(responseCode, "SUCCESS", request);
		request.reqTrace.log();
	}
	
	public void processReversalResponse(ISOMsg res,P2AOutwardRequest req, ISOMsg request) {
		responseService.logOutGoingResponse(req.reqTrace);
		String rc = (String) req.reqTrace.contextMap.get(ReqTraceFields.RC);
		updateImpsTranLog.updateTranLog(req.reqTrace, rc);
		publishP2AResponse(rc, "", req);
		
	}
	public void processReversalResponse(ISOMsg res,P2POutwardRequest req, ISOMsg request) {
		responseService.logOutGoingResponse(req.reqTrace);
		String rc = (String) req.reqTrace.contextMap.get(ReqTraceFields.RC);
		updateImpsTranLog.updateTranLog(req.reqTrace, rc);
		publishP2PResponse(rc, "", req);
		
	}
	
}
