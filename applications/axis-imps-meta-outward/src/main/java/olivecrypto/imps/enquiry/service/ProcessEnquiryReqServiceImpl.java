package olivecrypto.imps.enquiry.service;
 
import java.text.SimpleDateFormat;
import java.util.Date;
 
import org.springframework.stereotype.Service;
 
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.service.ProcessEnquiryReq;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtils;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
@Service
@Slf4j
public class ProcessEnquiryReqServiceImpl extends PublishResponseService implements ProcessEnquiryReq {
 
	TranRequestLogService tranRequestLogService;
	
	public ProcessEnquiryReqServiceImpl(TranRequestLogService tranRequestLogService) {
		this.tranRequestLogService=tranRequestLogService;
	}
	@Override
	public void processP2AEnquiryRequest(P2AEnquiryRequest req) {
		try {
			TranLog tranLog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			if (tranLog == null) {
				TranRequestLog findByRequestId = (TranRequestLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANREQUESTLOG);
				if (findByRequestId != null) {
					req.reqTrace.addNewEntry("RECORD FOUND IN TBL_IMPS_REQUESTLOG");
					if (null == findByRequestId.getStatus()) {
						log.info("Request Log status is null for RequestId:{}", findByRequestId.getRequestId());
						if (new Date().before(DateUtils.addHours(findByRequestId.getTxnDate(), 5))) {
							log.info("Date is before 5 hrs of txn Date of requestlog,sending 91..requestId:{}", findByRequestId.getRequestId());
							publishEnquiryResponse(ResultCode.ISSUER_INOPERATIVE, req);
							return;
 
						} else {
							req.reqTrace.addNewEntry("DATE IS GREATER THAN 5 HRS OF TXN DATE DECLINED WITH FLD");
							try {
								findByRequestId.setStatus(ResultCode.DATEGREATERTHAN5HRS);
								tranRequestLogService.save(findByRequestId);
								req.reqTrace.addNewEntry("SAVED IN TBL_IMPS_REQUESTLOG");
							} catch (Exception e) {
								publishEnquiryResponse(ResultCode.SYSTEM_MALFUNCTION, req);
								return;
							}
							publishEnquiryResponse(ResultCode.DATEGREATERTHAN5HRS, req);
							return;
						}
 
					} else {
						publishEnquiryResponse(findByRequestId.getStatus(), req);
						req.reqTrace.addNewEntry("STATUS ALREADY PRESENT IN TBL_IMPS_REQUESTLOG");
						return;
					}
 
				}
			}
			else {
				req.reqTrace.contextMap.put(ReqTraceFields.RRN, tranLog.getRrn());
				req.reqTrace.contextMap.put(ReqTraceFields.BENENAME, tranLog.getBenename());
				String rc = null;
				log.info("{}::{} tranLogReconResponseCode::{}, tranLogResponseCode::{}", req.reqTrace.apiName,
						req.reqTrace.txnId, tranLog.getReconResponseCode(), tranLog.getResponsecode());
				rc = tranLog.getReconResponseCode() != null ? tranLog.getReconResponseCode()
						: tranLog.getResponsecode() != null ? tranLog.getResponsecode() : ResultCode.ISSUER_INOPERATIVE;

				publishEnquiryResponse(rc, req);
			}
		} catch (Exception e) {
			log.error("Exception in P2A Enquiry process for requestid:{} error :{}", req.requestid,e);
			publishEnquiryResponse(ResultCode.SYSTEM_MALFUNCTION, req);
		}
	}			
 
	@Override
	public void processP2PEnquiryRequest(P2PEnquiryRequest req) {
		try {
			TranLog tranLog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyyHHmmss");
			String txnDate = sdf.format(new Date());
			req.reqTrace.contextMap.put("TXNDATE", txnDate);
			String rc=null;
			if (tranLog == null) {
				TranRequestLog findByRequestId = (TranRequestLog) req.reqTrace.contextMap.get("TRANREQUESTLOG");
				if (findByRequestId != null) {
					if (findByRequestId.getStatus()==null) {
						log.info("Request Log status is null for RequestId:" , findByRequestId.getRequestId());
						if (new Date().before(DateUtils.addHours(findByRequestId.getTxnDate(), 5))) {
							log.info("Date is before 5 hrs of txn Date of requestlog,sending 91..requestId:", findByRequestId.getRequestId());
							publishP2PEnquiryResponse(ResultCode.ISSUER_INOPERATIVE, req);
							return;
						} else {
							req.reqTrace.addNewEntry("DATE IS GREATER THAN 5 HRS OF TXN DATE DECLINED WITH FLD");
							try {
								findByRequestId.setStatus(ResultCode.DATEGREATERTHAN5HRS);
								tranRequestLogService.save(findByRequestId);
							} catch (Exception e) {
								log.error("Exception in P2P Enquiry process for requestid:{}", req.requestid);
								publishP2PEnquiryResponse(ResultCode.SYSTEM_MALFUNCTION, req);
								return;
							}
							publishP2PEnquiryResponse(ResultCode.DATEGREATERTHAN5HRS, req);
							return;
						}
 
					} else {
						publishP2PEnquiryResponse(findByRequestId.getStatus(), req);
						req.reqTrace.addNewEntry("STATUS ALREADY PRESENT IN TBL_IMPS_REQUESTLOG");
						return;
					}
 
				}
			}
			else {
				req.reqTrace.contextMap.put(ReqTraceFields.RRN, tranLog.getRrn());
				req.reqTrace.contextMap.put(ReqTraceFields.BENENAME, tranLog.getBenename());
				rc = tranLog.getReconResponseCode() != null ? tranLog.getReconResponseCode()
						: tranLog.getResponsecode() != null ? tranLog.getResponsecode() :ResultCode.ISSUER_INOPERATIVE;
 
			}
			publishP2PEnquiryResponse(rc, req);
		} catch (Exception e) {
			log.error("Exception in P2P Enquiry process for requestid:{} error : {}", req.requestid,e);
			publishP2PEnquiryResponse(ResultCode.SYSTEM_MALFUNCTION, req);
		}
	}
 
}