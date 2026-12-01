package olivecrypto.imps.enquiry.service;
 
import java.util.Date;
 
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.service.ProcessP2AFirEnquiryReq;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtils;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
 
@Service
@Slf4j
public class ProcessP2AFirEnquiryReqImpl extends PublishResponseService implements ProcessP2AFirEnquiryReq {
 
    TranRequestLogService tranRequestLogService;
	
	public ProcessP2AFirEnquiryReqImpl(TranRequestLogService tranRequestLogService) {
		this.tranRequestLogService=tranRequestLogService;
	}
 
	@Override
	public void processP2AFirEnquiryRequest(P2AFirEnquiryRequest req) {
		try {
			TranLog tranLog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);		
			if (tranLog == null) {
				TranRequestLog reqLog = (TranRequestLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANREQUESTLOG);
				if (reqLog != null) {
					req.reqTrace.addNewEntry("RECORD FOUND IN TBL_IMPS_REQUESTLOG");
					if (reqLog.getStatus() == null) {
						log.info("Request Log status is null for RequestId:" + reqLog.getRequestId());
						if (new Date().before(DateUtils.addHours(reqLog.getTxnDate(), 5))) {
							log.info("Date is before 5 hrs of txn Date of requestlog, sending 91.. requestId: "+ reqLog.getRequestId());
							publishP2AFirEnquiryResponse(ResultCode.ISSUER_INOPERATIVE, req);
							return;
						} else {
							req.reqTrace.addNewEntry("DATE IS GREATER THAN 5 HRS OF TXN DATE DECLINED WITH FLD");
							try {
								reqLog.setStatus(ResultCode.DATEGREATERTHAN5HRS);
								tranRequestLogService.save(reqLog);
								log.info("saved in tbl tranlog requestlog");
								req.reqTrace.addNewEntry("SAVED IN TBL_IMPS_REQUESTLOG");
							} catch (Exception e) {
								publishP2AFirEnquiryResponse(ResultCode.SYSTEM_MALFUNCTION, req);
								return;
							}
							publishP2AFirEnquiryResponse(ResultCode.DATEGREATERTHAN5HRS, req);
							return;
						}
					} else {
						req.reqTrace.addNewEntry("STATUS ALREADY PRESENT IN TBL_IMPS_REQUESTLOG");
						publishP2AFirEnquiryResponse(reqLog.getStatus(), req);
						return;
					}
				}
			} else {
				req.reqTrace.contextMap.put(ReqTraceFields.RRN, tranLog.getRrn());
				req.reqTrace.contextMap.put(ReqTraceFields.BENENAME, tranLog.getBenename());
 
				String rc = null;
				rc = tranLog.getReconResponseCode() != null ? tranLog.getReconResponseCode()
						: tranLog.getResponsecode() != null ? tranLog.getResponsecode() : ResultCode.ISSUER_INOPERATIVE;
 
				publishP2AFirEnquiryResponse(rc, req);
			}
		} catch (Exception e) {
			log.error("{}: Exception while processP2AFirEnquiryRequest details:{}", req.requestid, e);
			publishP2AFirEnquiryResponse(ResultCode.SYSTEM_MALFUNCTION, req);
		}
	}
}