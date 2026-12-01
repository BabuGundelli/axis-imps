package olivecrypto.imps.udir.service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Set;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.CreateIMPSTranLogService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSResponseCode;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.freshcredit.service.FreshCreditHandlerService;
import olivecrypto.imps.freshcredit.service.FreshRequestToCBSService;
import olivecrypto.imps.msg.AdjFlagType;
import olivecrypto.imps.reqchktxn.InwardUdirCheckStatus;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.service.PaymentPostingService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
@Service
@Slf4j
public class InwardUdirCheckStatusService implements InwardUdirCheckStatus {

	@Value("${udirdisputedisable}")
	boolean udirdisputediasable;

	PrepareAndSendRespChkTxnService checkStatusResponseService;

	TranLogService tranLogService;

	AxisHandler axisHandler;

	PropertyService propertyService;

	CbsResponseCodeMapService cbsResponseCodeMapService;
	CreateIMPSTranLogService creatImpsTranLogService;
	FreshCreditHandlerService freshCreditHandlerService;
	FreshRequestToCBSService freshRequestToCbsService;
	PropertyService propertyConfigService;
	PaymentPostingService paymentPostingService;

	@Value("${autoupdate.check.status.mux:cbs-pool-mux}")
	public String muxName;

	public InwardUdirCheckStatusService(PrepareAndSendRespChkTxnService checkStatusResponseService,
			TranLogService tranLogService, AxisHandler axisHandler, PropertyService propertyService,
			CbsResponseCodeMapService cbsResponseCodeMapService, CreateIMPSTranLogService creatImpsTranLogService,
			FreshCreditHandlerService freshCreditHandlerService, FreshRequestToCBSService freshRequestToCbsService,PropertyService propertyConfigService,PaymentPostingService paymentPostingService) {
		this.checkStatusResponseService = checkStatusResponseService;
		this.tranLogService = tranLogService;
		this.axisHandler = axisHandler;
		this.propertyService = propertyService;
		this.cbsResponseCodeMapService = cbsResponseCodeMapService;
		this.creatImpsTranLogService = creatImpsTranLogService;
		this.freshCreditHandlerService = freshCreditHandlerService;
		this.freshRequestToCbsService = freshRequestToCbsService;
		this.propertyConfigService = propertyConfigService;
		this.paymentPostingService = paymentPostingService;
	}

	@Override
	public void processAutoUpdateStatusCheck(ReqChkTxnData data) {
		try {
			if (udirdisputediasable) {
				data.impsReqTrace.addNewEntry("UDIR_DISABLED");
				log.info("{}::{} Udir checkstatus is disabled and processing ", data.impsReqTrace.txnId, data.impsReqTrace.apiName);
				UdirVo vo = new UdirVo();
				vo.getFailureCodes(null, "", "UP", ReqTraceFields.FAILURE, null);
				prepareUdirResp(data, vo);
				return;
			}		
			UdirVo vo = new UdirVo();
			TranLog tranLog = tranLogService.findByRrnAndTxnid(data.txn.orgRrn,data.txn.orgTxnId);
			data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			if (tranLog == null) {
				log.info("{}::{} Original transaction not found in IMPS DB", data.impsReqTrace.txnId,data.impsReqTrace.apiName);
				Date txnDate = Date.from(OffsetDateTime.parse(data.getTxn().getTs()).toInstant());
				if (!isSameDayAndBefore2330(txnDate)) {
					log.info("{}::{} Transaction is not today. Credit not allowed", data.impsReqTrace.txnId,data.impsReqTrace.apiName);
					return;
				}
				tranLog = tranLogService.save(creatImpsTranLogService.createNewTranLog(data));
				data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
				freshCreditHandlerService.processfreshCredit(data, vo);
				return;
			}
			 // Success already available in IMPS DB
			if (ResultCode.TXN_SUCESS.equalsIgnoreCase(tranLog.getAuxrc())|| ResultCode.TXN_SUCESS.equalsIgnoreCase(tranLog.getResponsecode())) {
				log.info("{}::{} Previous success credit response:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName,	tranLog.getResponsecode());
				vo.getSuccessCodes(AdjFlagType.TCC.name(), "102", ResultCode.TXN_SUCESS, ReqTraceFields.SUCCESS, ResultCode.TXN_SUCESS);
				data.impsReqTrace.addNewEntry("SUCCESS_RESP_IN_TRANLOG");
				prepareUdirResp(data, vo);
				return;
			}
			 //Failure already available in IMPS DB
			if (!ResultCode.TXN_SUCESS.equalsIgnoreCase(tranLog.getAuxrc()) && !ResultCode.TXN_SUCESS.equalsIgnoreCase(tranLog.getResponsecode())	&& !ResultCode.TIMEOUT.equalsIgnoreCase(tranLog.getResponsecode())) {
				log.info("{}::{} Previous Failure credit response:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName,	tranLog.getResponsecode());
				vo.getFailureCodes("RET", "120", "UR", "FAILURE", tranLog.getAuxrc());
				data.impsReqTrace.addNewEntry("FAILURE_RESP_IN_TRANLOG");
				prepareUdirResp(data, vo);
				return;
			}
			 // Status not finalized in IMPS DB Check CBS and respond based on CBS status.
			log.info("{}::{} Status not finalized in IMPS DB. Checking CBS Enquiry", data.impsReqTrace.txnId,data.impsReqTrace.apiName);
			postRequestToCbs(data, vo, tranLog);	
		} catch (Exception e) {
			log.error("{}::{} EXCEPTION In Udir Checkstatus::{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}

	}

	private void postRequestToCbs(ReqChkTxnData data, UdirVo vo, TranLog tranLog) {
		try {
			ISOMsg request = axisHandler.prepareEnquiryRequest(data);
			MUX mux = (MUX) QMUX.getMUX(tranLog.getCbsMuxName());
			data.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg res, Object arg1) {
					if(res != null) {
						data.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
						data.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE, res.getString(39));
						data.impsReqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
						processCbsResponse(data, vo);
					}else {
						log.info("{}::{} Response not received from the CBS ", data.impsReqTrace.apiName, data.impsReqTrace.txnId);
						vo.getFailureCodes("", "", "UP",ReqTraceFields.FAILURE, "");
						prepareUdirResp(data, vo);
					}
				}

				@Override
				public void expired(Object arg0) {
					log.warn("{}::{} TimedOut fetch Account,CBS timeout ", data.impsReqTrace.txnId,	data.impsReqTrace.apiName);
					vo.getFailureCodes("", "", "UP",ReqTraceFields.FAILURE, "");
					prepareUdirResp(data, vo);
					data.impsReqTrace.logTrace(IMPSReqTrace.REQ_EXP);
				}
			};
			mux.request(request, 30000, rl, request);
		} catch (ISOException | NotFoundException e) {
			log.error("{}::{} Exception in processUdirCheckStatus for txnid:{} details:{} ", data.impsReqTrace.apiName, data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}


	private void processCbsResponse(ReqChkTxnData data, UdirVo vo) {
		try {
			String respRc = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.CBSRESPONSE);
			TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			CBSResponseCode cbsresp = cbsResponseCodeMapService.findByCbsRc(respRc);
            String impsRc = cbsresp.getImpsrc() != null ? cbsresp.getImpsrc() : "";
			data.impsReqTrace.cbsRc= respRc;
			tranLog.setAuxrc(impsRc);
			if (ResultCode.APPROVED.equalsIgnoreCase(impsRc)) {
				data.impsReqTrace.contextMap.put(ReqTraceFields.RC,impsRc);
				vo.getSuccessCodes(cbsresp.getAdjFlag(), cbsresp.getAdjCode(), ResultCode.APPROVED,ReqTraceFields.SUCCESS, impsRc);
				prepareUdirResp(data, vo);
			} else if (ResultCode.ACCOUNT_BLOCKED.equalsIgnoreCase(impsRc)) {
				log.info("{}::{} Record not found in CBS ",data.impsReqTrace.apiName, data.impsReqTrace.txnId);
				data.impsReqTrace.contextMap.put(ReqTraceFields.RC,impsRc);	
				vo.getFailureCodes("RET", "120", "UR",ReqTraceFields.FAILURE,impsRc);
				prepareUdirResp(data, vo);
			} 	else if (ResultCode.TIMEOUT.equalsIgnoreCase(impsRc)) {
			    vo.getFailureCodes("", "", "UP",ReqTraceFields.FAILURE,impsRc);
			    prepareUdirResp(data, vo);
			}else {
				data.impsReqTrace.contextMap.put(ReqTraceFields.RC,impsRc);	
				vo.getFailureCodes("RET", "120", "UR",ReqTraceFields.FAILURE,impsRc);
				prepareUdirResp(data, vo);	
			}
		} catch (Exception e) {
			log.error("{}::{} Exception in processUdirCheckStatus for txnid:{} details:{} ", data.impsReqTrace.apiName, data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
		
	}

	private void prepareUdirResp(ReqChkTxnData data, UdirVo vo) {
		data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, vo);
		checkStatusResponseService.prepareUdirRespChkTxn(data);

	}

	@Override
	public void processUdirDisputeReqChktxn(ReqChkTxnData req) {
		try {
			TranLog tranlog = tranLogService.findBytxnId(req.txn.orgTxnId);
			if (tranlog == null) {
				log.info("{}::{} Orignal request not received now switch sending Credit Request to CBS preparing CBS Request for txnid:{}", req.getTxn().getId());
			} else if (tranlog != null && tranlog.getAuxrc() == null && "91".equals(tranlog.getResponsecode())) {
				Date txnDate2 = tranlog.getTxndate();
				if (new Date().compareTo(txnDate2) >= 0
						&& new Date(System.currentTimeMillis() - 1000 * 60 * 60 * 24).compareTo(txnDate2) <= 0) {
					processEnquiryReqToCbs(req, tranlog);
				} else {
					log.info("{}::{} ReqchekTxn time is more then one day we are decline", req.impsReqTrace.apiName, req.impsReqTrace.txnId);
				}

			} else {
				log.info("{}::{} Response Code is not 91 so no need to send to cbs::",req.impsReqTrace.apiName, req.impsReqTrace.txnId,tranlog.getResponsecode());
			}
		} catch (ISOException e) {
			log.error("{}::{} Exception e::{}", req.impsReqTrace.apiName, req.impsReqTrace.txnId, e);
			req.impsReqTrace.logTrace(e.getMessage());
		}
	}

	private void processEnquiryReqToCbs(ReqChkTxnData req, TranLog tranlog) throws ISOException {
		try {
			ISOMsg request = axisHandler.prepareEnquiryRequest(req);
			log.info("{}::{} CbsMuxName is updating in the tranlog:: {}",req.impsReqTrace.apiName, req.impsReqTrace.txnId, muxName);
			PropertyConfiguration configuration = propertyService.findBySourceAndPropertyName("UDIR", "autoupdate.check.status.mux");
			MUX mux = (MUX) QMUX.getMUX(configuration.getPropertyValue());
			req.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
			ISOResponseListener rl = new ISOResponseListener() {
				@Override
				public void responseReceived(ISOMsg response, Object arg1) {
					req.impsReqTrace.addNewEntry("CBS_RESPONSE");
					req.impsReqTrace.contextMap.put(ReqTraceFields.CBSRESPONSE, response.getString(39));
					req.impsReqTrace.cbsIpPort= axisHandler.getCbsDetailsDetails(response.getSource());
					processCbsResponse(req, tranlog, response);
				}

				@Override
				public void expired(Object arg0) {
					log.warn("{}::{} TimedOut fetch Account,CBS timeout ", req.impsReqTrace.txnId, req.impsReqTrace.apiName);
					req.impsReqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
				}
			};
			mux.request(request, 30000, rl, request);
		} catch (ISOException | NotFoundException e) {
			log.error("{}::{} Exception in processUdirCheckStatus for txnid:{} details:{} ", req.getTxn().getId(), e);
			req.impsReqTrace.logTrace(e.getMessage());
		}
	}
	
	private void processCbsResponse(ReqChkTxnData req, TranLog tranlog, ISOMsg response) {
		req.impsReqTrace.cbsRc= response.getString(39);
		UdirVo vo = new UdirVo();
		if ("000".equals(response.getString(39))) {
			vo.getSuccessCodes("TCC", "102", "00", ReqTraceFields.SUCCESS, "00");
			processChkTxnResponse(req, tranlog, ResultCode.TXN_SUCESS, vo);
		} else if ("119".equals(response.getString(39))) {
			vo.getFailureCodes("UR", "RET", ResultCode.ORIGINALTXN_FAILED, ReqTraceFields.FAILURE, tranlog.getAuxrc());
			processChkTxnResponse(req, tranlog, ResultCode.ORIGINALTXN_FAILED, vo);

		} else {
			log.info("{}::{}::Response not received from cbs configuring as 91", req.impsReqTrace.apiName, req.impsReqTrace.txnId);
		}
	}
	
	private void processChkTxnResponse(ReqChkTxnData req, TranLog tranlog, String rc, UdirVo vo) {
		log.info("{}::{} checktxn Response from cbs::{}",req.impsReqTrace.apiName, req.impsReqTrace.txnId, rc);
		tranlog.setAuxrc(rc);
		req.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
		req.impsReqTrace.contextMap.put(ReqTraceFields.RC, rc);
		req.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, vo);
		checkStatusResponseService.prepareUdirTxnDisputeRespChkTxn(req);
	}
  
  public boolean isSameDayAndBefore2330(Date txnDate) {
		try {
			String configuredTime = propertyService.findBySourceAndPropertyName("UDIR", "udir.processtime")
					.getPropertyValue(); // 23:30:00
			if (txnDate != null) {
				LocalDate txnLocalDate = txnDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
				LocalDate currentDate = LocalDate.now();
				if (ChronoUnit.DAYS.between(currentDate, txnLocalDate) == 0) {
					String sDate = currentDate.toString() + " " + configuredTime;
					SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
					Date configuredDate = sdf.parse(sDate);
					return (configuredDate.getTime() - txnDate.getTime()) > 0;
				}
			}
		} catch (Exception e) {
			log.error("Exception in isSameDayAndBefore2330 Method: {}", e);
		}
		return false;
	}
	
}
