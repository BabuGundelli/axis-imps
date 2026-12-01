package olivecrypto.imps.service;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.chubservice.ChubsmsService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class SMSSenderServiceImpl implements SMSSenderService {

	@Value("${chub.sms.amount:50000}")
	int chubamount;

	ChubsmsService chubSmsService;
	PropertyService propertyService;

	public SMSSenderServiceImpl(PropertyService propertyService, ChubsmsService chubSmsService) {
		this.propertyService = propertyService;
		this.chubSmsService = chubSmsService;
	}

	public void sendSms(IMPSReqTrace impsReqTrace) {
		try {
			
			TranLog tranlog = (TranLog) impsReqTrace.contextMap.get(olivecrypto.imps.util.ReqTraceFields.TRANLOG);
			String servicecharge = (String) impsReqTrace.contextMap.get(ReqTraceFields.SERVICECHARGE);
			String chargesAppliedOrNot = (String) impsReqTrace.contextMap.get(ReqTraceFields.CHARGESAPPLIEDORNOT);
			String responsecodes =propertyService.findBySourceAndPropertyName("chub.sms.enable", "responsecodes").getPropertyValue();
            if(responsecodes!=null) {
			if ("00".equalsIgnoreCase(tranlog.getAuxrc())&& Arrays.asList(responsecodes.split(",")).contains(tranlog.getResponsecode()) && !"4513,4512,6010,6012".contains(tranlog.getMcc())) {
				Integer impsamount = 0;
				if (StringUtils.hasText(servicecharge) && "FEEAPPLIED".equalsIgnoreCase(chargesAppliedOrNot)) {
					String[] split = servicecharge.split("D|INR");
					if (split.length >= 3) {
						String amount = split[3].trim();
						impsamount = tranlog.getAmount() + Integer.parseInt(amount);
					}

				} else {
					impsamount = tranlog.getAmount();
				}
				 if ('O' == tranlog.getTraninfo().toUpperCase().charAt(tranlog.getTraninfo().length() - 1)) {
					try {
						chubSmsService.paymentChubCnfDebit(tranlog, impsamount, impsReqTrace);
					} catch (Exception e) {
						log.info("{}::{} Exception in PaymentChub Configuration for Debit", tranlog.getTxnid(),impsReqTrace.apiName ,e);
					}
					
				} else if ('O' != tranlog.getTraninfo().toUpperCase().charAt(tranlog.getTraninfo().length() - 1)
						&& 'I' != tranlog.getTraninfo().toUpperCase().charAt(tranlog.getTraninfo().length() - 1)) {
					log.info("{}::{} IntraBank Transaction sending Debit sms and email to Remmiter", tranlog.getTxnid(),impsReqTrace.apiName);
					chubSmsService.paymentChubCnfDebit(tranlog, impsamount, impsReqTrace);
					if (tranlog.getAmount() > chubamount) {
						log.info("{}::{} IntraBank Txn sending Credit sms and email to beneficiry",	tranlog.getTxnid(),impsReqTrace.apiName);
						chubSmsService.paymentChubCnfCredit(tranlog, impsReqTrace);
					}

				}
			} else {
				log.info("{}::{}  Response codes not matching respCode :{}", tranlog.getTxnid(),impsReqTrace.apiName, tranlog.getResponsecode());
			}
            }else {
    			log.info("{}::{} ResponseCodes not configured at DB for chub sms",tranlog.getTxnid(),impsReqTrace.apiName);
            }
			impsReqTrace.addNewEntry("SEND_SMS_COMPLETED");
		} catch (NumberFormatException e) {
			log.error("{} :: {} error while sending sms for the customers details:{}", impsReqTrace.apiName,impsReqTrace.txnId, e);
		}

	}

}
