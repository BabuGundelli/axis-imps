package olivecrypto.imps.checkstatus.service;

import java.util.Date;
import java.util.List;
import org.joda.time.DateTime;
import org.joda.time.Minutes;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CycleWiseTimeMappingService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CycleWiseTimeMapping;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.ReconCycleUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

/*
 * This service class will handle the check status request for P2A transactions. 
 * Based on the transaction info in tranlog it will identify the flow as ONUS or OFFUS and process the request accordingly. 
 * For ONUS flow it will prepare and send the Transaction enquire request to CBS and process the response received from CBS. 
 * For OFFUS flow it will check for the time slab in which the request falls and if the request is valid then it will prepare and send the Transaction enquire request to NPCI switch and process the response received from NPCI switch.
 */
@Service
@Slf4j
public class P2AChkStatusHandlerServiceimpl extends PublishResponseService implements P2AChkStatusHandlerService{
	
	CycleWiseTimeMappingService cycleWiseTimeMappingService;
	PrepareAndSendCheckStatusReq prepareAndSendCheckStatusReq;
	TranLogService tranLogService;
	PropertyService propertyService;
	AxisHandler axisHandler;

	public P2AChkStatusHandlerServiceimpl(CycleWiseTimeMappingService cycleWiseTimeMappingService,
			PrepareAndSendCheckStatusReq prepareAndSendCheckStatusReq, TranLogService tranLogService,
			PropertyService propertyService, AxisHandler axisHandler) {
		this.cycleWiseTimeMappingService = cycleWiseTimeMappingService;
		this.prepareAndSendCheckStatusReq = prepareAndSendCheckStatusReq;
		this.tranLogService = tranLogService;
		this.propertyService = propertyService;
		this.axisHandler = axisHandler;
	}
	
	@Override
	public void processP2ACheckStatusReq(P2ACheckStatus req) {
		String rc = ResultCode.ISSUER_INOPERATIVE;
		TranLog tranLog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		/* ---------------- ONUS FLOW ---------------- */
		if (tranLog != null && "P2A".equalsIgnoreCase(tranLog.getTraninfo())) {
			req.reqTrace.addNewEntry("STARTED_ONUS");
			log.info("{} :: {} processing onus Checkstatus transaction requests", req.reqTrace.apiName,req.reqTrace.txnId);
			if (tranLog.getReconResponseCode() == null && tranLog.getReconResponseMessage() == null) {
				Date txnDate2 = tranLog.getTxndate();
				if (new Date().compareTo(txnDate2) >= 0	&& new Date(System.currentTimeMillis() - 1000 * 60 * 60 * 24).compareTo(txnDate2) <= 0) {
					// If the transaction date is within the last 24 hours and not in the future, proceed with CBS enquire.
					doCbsEnquiry(req);
				} else {
					rc = ResultCode.ISSUER_INOPERATIVE;
	                log.info("{}:{} CBS enquiry not permitted",req.reqTrace.txnId,req.reqTrace.apiName);
					publishCheckResponse(rc, req.reqTrace);
					return;
				}
				
			} else {
				req.reqTrace.addNewEntry("RECON_RESP_ALREADY_PRESENT");
		        log.info("{}::{} Recon response already present",req.reqTrace.txnId,req.reqTrace.apiName);
				publishCheckResponse(rc, req.reqTrace);
				return;
			}
		}else if("P2AO".equals(tranLog.getTraninfo())) {
		/* ---------------- OFFUS FLOW ---------------- */
       if (!("000".equals(tranLog.getAuxrc()) || ResultCode.APPROVED.equals(tranLog.getAuxrc()))) {
    	   req.reqTrace.addNewEntry("AUXRC_NOT_APPROVED");
		   log.info("{} :: {} OFFUS Checkstatus transaction auxrc becomes not approved", req.reqTrace.apiName,req.reqTrace.txnId);
           return;
          }
			req.reqTrace.addNewEntry("STARTED_OFFUS");
			if (tranLog.getReconResponseCode() == null && tranLog.getReconResponseMessage() == null) {
				try {
					Date d = new Date();
					DateTime startDate = new DateTime(tranLog.getTxndate());
					DateTime endDate = new DateTime(d).plusMinutes(1);
					Minutes minutes = Minutes.minutesBetween(startDate, endDate);
					long numberOfMinutes = minutes.getMinutes();
					log.info("diff in minutes:: " + numberOfMinutes);
					boolean slabSelected = false;
					if (numberOfMinutes > 3) {
						List<CycleWiseTimeMapping> cycleList = cycleWiseTimeMappingService.findAll();
						log.info(tranLog.getRrn() + "cycleList.size " + cycleList.size());
						for (CycleWiseTimeMapping cycle : cycleList) {
							Date fromDate = null;
							Date toDate = null;
							fromDate = ReconCycleUtil.getFinalReconDate(tranLog.getTxndate(), cycle.getFrom(),cycle.getDatefrom());
							toDate = ReconCycleUtil.getFinalReconDate(tranLog.getTxndate(), cycle.getTo(),cycle.getDateto());
							log.info("Tranlog txndate:" + tranLog.getTxndate()+ "From Date to compare:" + fromDate + ":to Date to compare:" + toDate);
							if ((tranLog.getTxndate().after(fromDate)) && (tranLog.getTxndate().before(toDate)|| tranLog.getTxndate().compareTo(toDate) == 0)) {
								slabSelected = true;
								log.info( "Slab Selected  is:{}" ,cycle.getCycle());
								if (new Date().after(toDate)) {
									req.reqTrace.addNewEntry("CYCLE_EXPIRED");
				                    log.info("{}: Cycle expired, publishing response", req.reqTrace.txnId);
				                    publishCheckResponse(rc, req.reqTrace);
									return;
								}
								break;
							}
						}
						if (!slabSelected) {
							log.info("{}: CT Request Not Permitted slob not selected,configuring as normal enquiry for rrn:{}",req.reqTrace.txnId,tranLog.getRrn());
							publishCheckResponse(rc, req.reqTrace);
							return;
						}
					} else {
			            log.info("{}::{} NPCI enquiry not allowed (<3 minutes)",req.reqTrace.txnId,req.reqTrace.apiName);
			            publishCheckResponse(rc, req.reqTrace);
						return;
					}
					boolean accTypeChanges = Boolean.parseBoolean(propertyService.find("account.type.validations.enable", "outward.fin").getPropertyValue());
					if (accTypeChanges && StringUtils.hasText(tranLog.getRemitteracctype())) {
						req.reqTrace.contextMap.put("REMITTER_ACCTYPE", tranLog.getRemitteracctype());
					} else {
						log.warn("{}::{} Account Type Validations Disabled :{}",req.reqTrace.txnId,req.reqTrace.apiName,accTypeChanges);
					}
					prepareAndSendCheckStatusReq.prepareAndSendCheckStatusReq(req.reqTrace);
				} catch (Exception e) {
					rc = ResultCode.ISSUER_INOPERATIVE;
					log.error("{}::{} Exception while processing OFFUS ChkStatus :{} " ,req.reqTrace.txnId,req.reqTrace.apiName,e);
					publishCheckResponse(rc, req.reqTrace);
					return;
				}

			} else {
			    log.info("{}::{} OFFUS conditions not met, publishing response",req.reqTrace.txnId,req.reqTrace.apiName);
			    publishCheckResponse(rc, req.reqTrace);
				return;
			}

		}
	}
    // This method will prepare and send the enquiry request to CBS and process the response for ONUS check status flow
	private void doCbsEnquiry(P2ACheckStatus req) {
		try {
			TranLog tranLog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String targetMux = propertyService.findBySourceAndPropertyName("CBS_MUX", "target_mux").getPropertyValue();
			Long cbstimeout = Long.parseLong(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout").getPropertyValue());
			//prepare CBS request for ONUS check status enquire through AxisHandler
			ISOMsg request = axisHandler.prepareEnquiryRequest(tranLog);
			MUX mux = QMUX.getMUX(targetMux);
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void expired(Object arg0) {
					req.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
					req.reqTrace.responsecode = ResultCode.TIMEOUT;
					publishCheckResponse(ResultCode.ISSUER_INOPERATIVE, req.reqTrace);
				}

				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
					req.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
					processCbsCheckstatusResponse(req, res);
				}
			};
			//send request to CBS through MUX and process the response in ISOResponseListener
			mux.request(request, cbstimeout, rl, request);
		} catch (NotFoundException | ISOException e) {
			log.error("{}::{} ISOException/NotFoundException in process Enquiry to CBS:",req.reqTrace.txnId,req.reqTrace.apiName,e);
			req.reqTrace.contextMap.put(ReqTraceFields.RC, "91"); //NF changed to 91 processor timeout.
			publishCheckResponse("91", req.reqTrace); //NF changed to 91 processor timeout.
		}

	}
	// This method will process the response received from CBS for ONUS check status flow and publish the response accordingly
	private void processCbsCheckstatusResponse(P2ACheckStatus req, ISOMsg response) {
		TranLog tranLog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		String rc;
		if (response != null) {
			rc = response.getString(39);
			if ("000".equals(response.getString(39)) || ResultCode.APPROVED.equals(response.getString(39))) {
				rc = ResultCode.APPROVED;
				tranLog.setReconResponseCode(rc);
				tranLog.setReconResponseDate(new Date());
				tranLog.setReconResponseMessage("Transaction Successful");
			} else if ("119".equals(rc)) {
				rc = ResultCode.DATEGREATERTHAN5HRS;
				tranLog.setReconResponseCode(rc);
				tranLog.setReconResponseDate(new Date());
				tranLog.setReconResponseMessage("Transaction Failed");

			} else {
				rc = ResultCode.ISSUER_INOPERATIVE;

			}
			tranLogService.save(tranLog);
			publishCheckResponse(rc, req.reqTrace);
			
		} else {
			rc = ResultCode.ISSUER_INOPERATIVE;
			publishCheckResponse(rc, req.reqTrace);
			return;

		}
		return;
	}
}
