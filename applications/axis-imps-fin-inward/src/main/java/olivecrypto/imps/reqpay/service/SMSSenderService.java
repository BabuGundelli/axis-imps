package olivecrypto.imps.reqpay.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.chubservice.ChubsmsService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class SMSSenderService {

	@Value("${chub.sms.amount:50000}")
	int chubamount;
	ChubsmsService chubSmsService;
	InwardUtil inwardUtil; 
	PropertyService propertyService;
	
	public SMSSenderService( InwardUtil inwardUtil, PropertyService propertyService, ChubsmsService chubSmsService) {
		this.inwardUtil = inwardUtil;
		this.propertyService = propertyService;
		this.chubSmsService = chubSmsService;
	}


	@Async
	public void sendSms(IMPSReqTrace impsReqTrace) {
		try {
			impsReqTrace.addNewEntry(IMPSReqTrace.TRIGGER_SMS);
			TranLog tranLog=(TranLog)impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			log.info("{}::{} Sending the message SMS SENDER ", impsReqTrace.apiName, impsReqTrace.txnId);
			String responseCode = (String) impsReqTrace.contextMap.get(ReqTraceFields.RC);
			if ("00".equalsIgnoreCase(responseCode) && tranLog.getAmount() > chubamount
					&& 'I' == tranLog.getTraninfo().toUpperCase().charAt(tranLog.getTraninfo().length() - 1)) {
				log.info("{}::{}Sending to Chub Configuration for  Credit SMS && Email:{}", impsReqTrace.apiName,impsReqTrace.txnId, tranLog.getTraninfo());
				chubSmsService.paymentChubCnfCredit(tranLog,impsReqTrace);
			}else {
				log.info("{}::{} SMS not triggered as amount is less than configured limit or response code is not success",impsReqTrace.apiName,impsReqTrace.txnId);
			}
		} catch (Exception e) {
			log.error("{}::{} Exception in PaymentChub Configuration for Credit", impsReqTrace.apiName,	impsReqTrace.txnId, e);
			impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);

		}finally {
			inwardUtil.markAsyncCompleted(impsReqTrace);// To log the trace end for async operations
		}
	}
}
