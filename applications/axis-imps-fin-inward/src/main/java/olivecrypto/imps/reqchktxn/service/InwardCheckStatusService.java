package olivecrypto.imps.reqchktxn.service;

import java.util.Date;

import org.joda.time.DateTime;
import org.joda.time.Minutes;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.reqchktxn.InwardCheckStatus;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class InwardCheckStatusService implements InwardCheckStatus {

	AxisHandler axisHandler;
	
	@Value("${check.status.time.differance:180000}")
	long checkStatusTimeDifferance;
	
	TranLogService tranLogService;
	
	PrepareAndSendRespChkTxnService checkStatusResponseService;
	
	PropertyService propertyService;

	public String muxName;
	
	
	@PostConstruct
	public void inti() {
		muxName = propertyService.findBySourceAndPropertyName("imps", "p2a.cbs.pool.mux").getPropertyValue();
	}
	public InwardCheckStatusService( AxisHandler axisHandler, TranLogService tranLogService,
			PrepareAndSendRespChkTxnService checkStatusResponseService, PropertyService propertyService) {
		this.axisHandler = axisHandler;
		this.tranLogService = tranLogService;
		this.checkStatusResponseService = checkStatusResponseService;
		this.propertyService = propertyService;
	}

	@Override
	public void processReqChkTxn(ReqChkTxnData req) {
		try {
			TranLog tranLog = tranLogService.findBytxnId(req.getTxn().getOrgTxnId());
			if(tranLog == null) {
				log.warn("{}::{} Original Transaction not found for txnid:{} ", req.impsReqTrace.apiName, req.impsReqTrace.txnId, req.getTxn().getOrgTxnId());
				return;
			}
			Date txnDate2 = tranLog.getTxndate();
			req.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			if (new Date().compareTo(txnDate2) >= 0 && new Date(System.currentTimeMillis() - 1000 * 60 * 60 * 24).compareTo(txnDate2) <= 0) {
				processEnquiryReqToCbs(req, tranLog);
			} else {
				log.info("{}::{} Orignal Transaction Done before 24 hours not responding to NPCI for ReqChkTxn", req.getTxn().getId(), req.impsReqTrace.apiName);
			}
		} catch (Exception e) {
			log.error("{}::{} Exception in CBS Enquiry for txnid:{} exception:{}", req.impsReqTrace.apiName, req.impsReqTrace.txnId, e);
			req.impsReqTrace.logTrace(e.getMessage());
			}
	}
	
	private void processEnquiryReqToCbs(ReqChkTxnData req, TranLog tranlog) throws ISOException {
		try {
			ISOMsg request = axisHandler.prepareEnquiryRequest(req);
			MUX mux = (MUX) QMUX.getMUX(muxName);
			req.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg response, Object arg1) {
					req.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					req.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE, response.getString(39));
					req.impsReqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(response.getSource());
					req.impsReqTrace.cbsRc= response.getString(39);
					processCbsResponse(req, tranlog, response);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("{}::{} Response not received from the CBS so not Responding to NPCI ", req.impsReqTrace.txnId, req.impsReqTrace.apiName);
					req.impsReqTrace.logTrace("CBS_RESPONSE_EXPIRED");
				}
			};
			mux.request(request, 30000, rl, request);
		} catch (ISOException | NotFoundException e) {
			log.error("{}::{} Exception in processCheckStatus for txnid:{} details:{} ",req.impsReqTrace.apiName, req.impsReqTrace.txnId, e);
			req.impsReqTrace.logTrace(e.getMessage());
		}
	}
	
	
	protected void processCbsResponse(ReqChkTxnData req, TranLog tranLog, ISOMsg response) {
		try {
			if ("000".equals(response.getString(39))) {
				req.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.APPROVED);
			} else if ("119".equals(response.getString(39))) {
				log.info("{}::{} Response not received from cbs configuring as 91", req.impsReqTrace.apiName, req.impsReqTrace.txnId);
				if (tranLog != null) {
					if (isThreeMinutesDifference(tranLog.getTxndate(), checkStatusTimeDifferance,
							req.getTxn().getCustRef())) {
						req.impsReqTrace.addNewEntry("3MIN_DIFFERENCE");
						log.info("{}::{} verifying time difference between ReqPay and ReqCHKtxn , Difference in minutes is : {} rrn : {}", req.impsReqTrace.apiName, req.impsReqTrace.txnId, checkStatusTimeDifferance, req.getTxn().getCustRef());
					} else {
						req.impsReqTrace.addNewEntry("NO_3MIN_DIFFERENCE");
						log.info("{}::{} verifying time difference between ReqPay and ReqCHKtxn , Difference in minutes is : {} rrn : {}", req.impsReqTrace.apiName, req.impsReqTrace.txnId, checkStatusTimeDifferance, req.getTxn().getCustRef());
						req.impsReqTrace.log();
						return;
					}
				}
				
				req.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.ORIGINALTXN_FAILED);
			}
			else return;
			checkStatusResponseService.prepareRespChkTxn(req);
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing cbs response Details::{}", req.impsReqTrace.apiName, req.impsReqTrace.txnId, e);
			req.impsReqTrace.logTrace(e.getMessage());
		} 
		
	}

	public static boolean isThreeMinutesDifference(Date orgtxndate, long timedifferanceMinutes, String rrn) {
        if (orgtxndate == null) {
            throw new IllegalArgumentException("Dates should not be null");
        }
        DateTime StartDate=new DateTime(orgtxndate);
        DateTime endDate = new DateTime();
        Minutes minutes = Minutes.minutesBetween(StartDate, endDate);
        long numberOfMinutes = minutes.getMinutes();
        return numberOfMinutes>timedifferanceMinutes;
    }
}
