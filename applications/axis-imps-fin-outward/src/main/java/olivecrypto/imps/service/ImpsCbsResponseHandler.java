package olivecrypto.imps.service;

import org.jpos.iso.ISOMsg;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

/**
 * Service class to handle the responses received from CBS for IMPS transactions. 
 * It processes the CBS responses for both P2A and P2P transactions, updates the transaction logs, sends SMS notifications, and routes the responses based on the response codes.
 * This service interacts with various other services such as AxisHandler, CreditAndReversalService, CbsResponseCodeMapService, AxisResponseService, SendResponseService, PaymentPostingService, UpdateImpsTranLog, SMSSenderService, and CbsResponseRoutingService to perform its operations.
 * 
 * @author Olive Team
 *
 */

@Service
@Slf4j
public class ImpsCbsResponseHandler extends PublishResponseService {
	
	PropertyService propertyService;
	AxisHandler axisHandler;
	CreditAndReversalService creditAndReversalService;
	CbsResponseCodeMapService cbsResponseCodeMapService;
	AxisResponseService axisResponseService;
	SendResponseService responseService;
	PaymentPostingService paymentPostingService;
	UpdateImpsTranLog updateImpsTranLog;
	SMSSenderService senderService;
	CbsResponseRoutingService cbsResponseRoutingService;
	
	
	public ImpsCbsResponseHandler(PropertyService propertyService, AxisHandler axisHandler,
			CreditAndReversalService creditAndReversalService, CbsResponseCodeMapService cbsResponseCodeMapService,
			AxisResponseService axisResponseService, SendResponseService responseService,
			PaymentPostingService paymentPostingService,
			UpdateImpsTranLog updateImpsTranLog, SMSSenderService senderService, CbsResponseRoutingService cbsResponseRoutingService) {
		this.propertyService = propertyService;
		this.axisHandler = axisHandler;
		this.creditAndReversalService = creditAndReversalService;
		this.cbsResponseCodeMapService = cbsResponseCodeMapService;
		this.axisResponseService = axisResponseService;
		this.responseService = responseService;
		this.paymentPostingService = paymentPostingService;
		this.updateImpsTranLog = updateImpsTranLog;
		this.senderService = senderService;
		this.cbsResponseRoutingService=cbsResponseRoutingService;
	}

	//Method to process the CBS response for P2A transactions. It checks if the response is null, processes the response code using AxisResponseService, updates the transaction logs, sends SMS notifications, and publishes the response based on the result code and response message. It also handles any exceptions that occur during the processing of the CBS response and publishes a system malfunction response in case of errors.
	public void processCbsResponse(ISOMsg res,P2AOutwardRequest req,  ISOMsg request) {
		try {
			if(res==null) {
				log.info("CBS Response is null");
				publishP2AResponse(ResultCode.ISSUER_INOPERATIVE, "CBS No Response", req);
				return;
			}
			String paymentType = (String)req.reqTrace.contextMap.get("PAYMENTTYPE");
			axisResponseService.processAxisResponse(res.getString(39), req.reqTrace, paymentType, res);
			String rc = (String) req.reqTrace.contextMap.get(ReqTraceFields.RC);
			//RESPONSE CODE MAPPING FOR NEW FINACLE CBS FOR DEBIT TRANSACTION PAYMENT POSTING
			if ("00".equals(res.getString(39)) || "000".equals(res.getString(39))) {
				paymentPostingService.processPaymentPostings(req);
			}
			
			responseService.logOutGoingResponse(req.reqTrace);
			updateImpsTranLog.updateTranLog(req.reqTrace, rc);
			publishP2AResponse(rc,ReqTraceFields.SUCCESS, req);
			senderService.sendSms(req.reqTrace);
		} catch (Exception e) {
			log.error("{} :: {} error while processing cbs response rrn:{}, Error: {}",
					req.reqTrace.txnId, req.reqTrace.apiName, req.reqTrace.custRefId, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}
	
	/*Method to process the CBS response for P2A debit transactions. It checks the response code, processes the response using AxisResponseService, prepares the credit request for the corresponding credit transaction based on the pool type, and sends the credit request to CBS using CreditAndReversalService. 
	It also handles any exceptions that occur during the processing of the CBS response and publishes a system malfunction response in case of errors.*/
	public void processCbsDebitResponse(ISOMsg resp, P2AOutwardRequest req, ISOMsg request, String poolType) {
		try {
			axisResponseService.processAxisResponse(resp.getString(39), req.reqTrace, "p2aoutward", resp);
			req.reqTrace.contextMap.put("AMOUNT", req.amount);
			String rc = (String) req.reqTrace.contextMap.get(ReqTraceFields.RC);
			if(rc==null || !(rc.equals("00")) && !(rc.equals("000"))) {
				publishP2AResponse(rc, (String) req.reqTrace.contextMap.get("FAILUREMSG"), req);
				return;
			}
			//debit pool actype
			String poolAcTypeDebit = propertyService.findBySourceAndPropertyName("onus.debit", "poolactype").getPropertyValue();
			//intracreditpool
			String intraCreditPool = propertyService.findBySourceAndPropertyName("onus.credit", "intrapool").getPropertyValue();
			if("CBSGOOGLE".equalsIgnoreCase(poolType)) {
				ISOMsg isoMsgCredit = axisHandler.getP2AOnusReq("P2A", req.reqTrace, req.remitterAccntNum, req.beneAccntNum, poolAcTypeDebit, "");
				//cbs-google-pool-mux
				String cbsGooglePoolMux = propertyService.findBySourceAndPropertyName("axis.cbs", "cbsgooglepoolmux").getPropertyValue();
				Long	cbsTimeout = Long.parseLong(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout").getPropertyValue());
				creditAndReversalService.processCreditRequests(req, isoMsgCredit, cbsTimeout, cbsGooglePoolMux);
			}
			else if("CBSFINACALE".equalsIgnoreCase(poolType)) {
				ISOMsg isoMsgCredit = axisHandler.getP2AOnusReq("P2A", req.reqTrace, req.remitterAccntNum, req.beneAccntNum, "", intraCreditPool);
				//intracreditpool
				String ccCbspoolMux = propertyService.findBySourceAndPropertyName("cc.cbs", "cbspoolmux").getPropertyValue();
				Long ccCbsTimeout = Long.parseLong(propertyService.findBySourceAndPropertyName("cc.cbs", "cbs_timeout").getPropertyValue());
				creditAndReversalService.processCreditRequests(req, isoMsgCredit, ccCbsTimeout, ccCbspoolMux);

			}
		} catch (Exception e) {
			log.error("{} :: {} error while processing cbs response rrn:{}, Error: {}",
					req.reqTrace.txnId, req.reqTrace.apiName, req.reqTrace.custRefId, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}

	/*Method to process the CBS response for P2A off-us transactions. It checks if the response is null, processes the response code using AxisResponseService, routes the response based on the response code using CbsResponseRoutingService, and publishes the response based on the result code and response message. 
	 * It also handles any exceptions that occur during the processing of the CBS response and publishes a system malfunction response in case of errors.*/
	public void processP2AOffUsCbsResponse(ISOMsg res,P2AOutwardRequest req,  ISOMsg request) {
		try {
			if(res==null) {
				req.reqTrace.addNewEntry("CBSRESP_NULL");
				publishP2AResponse(ResultCode.ISSUER_INOPERATIVE,ReqTraceFields.TIMEOUT, req);
				return;
			}
			if (res.hasField(126)) {
			    req.reqTrace.contextMap.put("CIF_ID", res.getString(126));
			}
			String rc = res.getString(39);
			if ("000".equals(rc)) {
			    rc = "00";
			}
			req.reqTrace.contextMap.put(ReqTraceFields.RC, rc);
			//value addition for axis response code mapping and routing for p2a OFFUS transaction.
			axisResponseService.processAxisResponse(res.getString(39), req.reqTrace, "p2aoutward", res);
			
			cbsResponseRoutingService.checkResponseCode(req.reqTrace, req);
		} catch (Exception e) {
			log.error("{} :: {} error while processing cbs response Error:{}",req.reqTrace.txnId, req.reqTrace.apiName,e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}
	
	/*Method to process the CBS response for P2P transactions. It checks if the response is null, processes the response code using AxisResponseService, updates the transaction logs, sends SMS notifications, and publishes the response based on the result code and response message.*/
	public void processP2PCbsResponse(ISOMsg res,P2POutwardRequest req, ISOMsg request) {
		try {
			if(res==null) {
				req.reqTrace.addNewEntry("CBSRESP_NULL");
				publishP2PResponse(ResultCode.ISSUER_INOPERATIVE,ReqTraceFields.TIMEOUT, req);
				return;
			}
			axisResponseService.processAxisResponse(res.getString(39), req.reqTrace, "p2ponus", res);
			String rc = (String) req.reqTrace.contextMap.get(ReqTraceFields.RC);
			responseService.logOutGoingResponse(req.reqTrace);
			updateImpsTranLog.updateTranLog(req.reqTrace, rc);
			publishP2PResponse(rc,ReqTraceFields.SUCCESS, req);
			senderService.sendSms(req.reqTrace);
		} catch (Exception e) {
			log.error("{}::{} error while processing p2p on us txn, details:{}", req.reqTrace.apiName, req.reqTrace.txnId, e);		}
	}
	/*Method to process the CBS response for P2P off-us transactions. It checks if the response is null, processes the response code using AxisResponseService, routes the response based on the response code using CbsResponseRoutingService, and publishes the response based on the result code and response message.
	*/
	public void processP2POffUsCbsResponse(ISOMsg res,P2POutwardRequest req, ISOMsg request) {
		try {
			if(res==null) {
				req.reqTrace.addNewEntry("CBSRESP_NULL");
				publishP2PResponse(ResultCode.ISSUER_INOPERATIVE,ReqTraceFields.TIMEOUT, req);
				return;
			}
			String rc = res.getString(39);
			if ("000".equals(rc)) {
			    rc = "00";
			}
			req.reqTrace.contextMap.put(ReqTraceFields.RC, rc);
			axisResponseService.processAxisResponse(res.getString(39), req.reqTrace, "p2poutward", res);
			cbsResponseRoutingService.checkP2PResponseCode(req);
		} catch (Exception e) {
			log.error("{} :: {} error while processing cbs response Error: {}",req.reqTrace.txnId, req.reqTrace.apiName, e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}

	}
}