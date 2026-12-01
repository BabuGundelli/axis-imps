package olivecrypto.imps.chubservice;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ChubService;
import olivecrypto.imps.dao.service.SMSTempletService;
import olivecrypto.imps.domain.SMSTemplet;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.Log;
@Service
@Scope(value="prototype")
@Slf4j
public class ChubSmsServiceImpl  implements ChubsmsService {
	ChubService chubService;
	SMSTempletService smsService;
	MQueueService mQueueService;
	ChubLogService chubLogService;
	ChubSmsExecutorService chubSmsExecutorService;
	
	public ChubSmsServiceImpl(ChubService chubService, SMSTempletService smsService, MQueueService mQueueService,
			ChubLogService chubLogService, ChubSmsExecutorService chubSmsExecutorService) {
		this.chubService = chubService;
		this.smsService = smsService;
		this.mQueueService = mQueueService;
		this.chubLogService = chubLogService;
		this.chubSmsExecutorService = chubSmsExecutorService;
	}

	@Value("${chub.credit.division.id:IMPSFIN}")
	String creditDivision_id;
	@Value("${chub.debit.division.id:IMPSFIN}")
	String debitDivision_id;
	@Value("${chub.credti.eventname:IMPS Credit information}")
	String credit_Eventname;
	@Value("${chub.debit.eventname:IMPS Debit information}")
	String debit_EventName;
	
	@Override
	public void paymentChubCnfCredit(TranLog tranLog,IMPSReqTrace impsReqTrace) {
		//IMPSReqTrace impsReqTrace = data.impsReqTrace;
		String ts=(String)impsReqTrace.contextMap.get("TIMESTAMP");

		try {
			String amount = "";
			if (!isEmpty(tranLog.getAmount().toString())) {
				amount = convertPaisasToRs(tranLog.getAmount().toString());
			}
			String accnum = null;
			if (!isEmpty(tranLog.getCreditaccountnumber()) && tranLog.getCreditaccountnumber().length() > 4) {
				accnum = tranLog.getCreditaccountnumber().substring(tranLog.getCreditaccountnumber().length() - 4);
			}
			// to divide date and time in TxnDate
			String dateTime = "";
			String creditDate = "";
			String creditTime = "";
			if(tranLog.getTxndate()==null) {
				tranLog.setTxndate(DateUtil.getDate(ts));
			}
			if (tranLog.getTxndate() != null) {
				SimpleDateFormat format1 = new SimpleDateFormat("dd-MM-yy");
				SimpleDateFormat format2 = new SimpleDateFormat("dd-MMM-yy");
				SimpleDateFormat format3 = new SimpleDateFormat("HH:mm:ss");
				String date1 = format2.format(tranLog.getTxndate());
				creditTime = format3.format(tranLog.getTxndate());
				Date d1 = format2.parse(date1);
				creditDate = format1.format(d1);
				dateTime = creditDate + " " + creditTime;
			}
			String creditNarr = (!isEmpty(tranLog.getAuxremarks())
					&& tranLog.getAuxremarks().length() > 40 ? tranLog.getAuxremarks().substring(50, 90)
							: tranLog.getAuxremarks()).trim();
			String cusName = "";
			if (!isEmpty(tranLog.getBenename())) {
				cusName = tranLog.getBenename();
			}
			String customerId = "";
			if (!isEmpty(tranLog.getBeneMobileNumber())) {
				customerId = tranLog.getBeneMobileNumber();
			}
			String txnId = "";
			if (!isEmpty(tranLog.getTid())) {
				txnId = tranLog.getTid();
			}
			String cusMob = "";
			List<Object[]> userDetailsList = chubService.findByForAcIdforMobileNo(tranLog.getCreditaccountnumber());
			 String delFlg;
			 String alertType;
			 String emailOrMob = "B";
			 if (!userDetailsList.isEmpty()) {
				 for (Object[] userDetails : userDetailsList) {
					 cusMob = String.valueOf(userDetails[0]);
				     delFlg = String.valueOf(userDetails[1]);
				     alertType=String.valueOf(userDetails[2]);
				     emailOrMob = "S";
				     log.info("{}::{}  Validating del_flg:{}, alert_type:{} , emailOrMob:{}for mobileno:{},txnid:{}",impsReqTrace.apiName, impsReqTrace.txnId, delFlg,alertType,emailOrMob,cusMob,txnId);
					}
				
				
			}
			log.info("{}::{}  After Getting Customer Mobileno from TBL_SMSALERTREG Table based on acId: {}, for mobileNo: {} ",impsReqTrace.apiName, impsReqTrace.txnId,
					tranLog.getCreditaccountnumber(), cusMob);
			String custEmail = "";
			List<String> emailList = chubService.findByForAcIdforEmailId(tranLog.getCreditaccountnumber());
			if (!emailList.isEmpty()) {
				custEmail = emailList.get(0);
			}
			if(!isEmpty(custEmail)) emailOrMob = "E";
			log.info("{}::{}  After Getting Customer Email from cust_email Table based on acId: {} ,email: {} ",impsReqTrace.apiName, impsReqTrace.txnId,
					tranLog.getCreditaccountnumber(), custEmail);
			
			if (isEmpty(cusMob) && isEmpty(custEmail)) {
				log.info("{}::{}  Mobile No is null in tbl_smsalertreg and Email is null in cust_email table",impsReqTrace.apiName, impsReqTrace.txnId,
						txnId);
				return;
			}else if(!isEmpty(custEmail) && !isEmpty(cusMob)) {
				emailOrMob = "B";
				log.info("{}::{}  Sending SMS channel {} i.e for Both email and Mobile number based on foracid", impsReqTrace.apiName, impsReqTrace.txnId,emailOrMob);
			}
			log.info("{}::{}  After Getting Customer Mobileno from TBL_SMSALERTREG Table based on acId: {}, mobileNo: {} ",impsReqTrace.apiName, impsReqTrace.txnId, tranLog.getCreditaccountnumber(), cusMob);
			log.info("Credit SMS Parameters- amount: {},accnum: {},creditDate: {} ,creditTime: {} ,creditNarr: {} ,cusName: {} ,mobileNo: {} ,emailOrMob: {}, for txnId: {},email: {}, txnType:{}", amount, accnum, creditDate, creditTime, creditNarr, cusName, cusMob, txnId, emailOrMob,custEmail, tranLog.getTrantype());
			sendCreditMsg(amount, accnum, dateTime, creditNarr, cusName, customerId, txnId, cusMob, custEmail, "CREDIT", tranLog.getRrn(),emailOrMob);
		} catch (Exception e) {
			log.error("{}::{} Exception while getting Credit parameters",impsReqTrace.apiName, impsReqTrace.txnId, e);
		}
	}
	
	public static boolean validateFlag(String delFlg, String alertType) {
		return "N".equalsIgnoreCase(delFlg) && ("1".equals(alertType) || "3".equals(alertType));
	}
	
	
	public static boolean isEmpty(String val){
		  return val==null || val.trim().length()==0;
	  }
	
	public static String convertPaisasToRs(String paisas) {
		String displayAmount = (new BigDecimal(paisas)).movePointLeft(2).toPlainString();
		return displayAmount;
	}
	 
	public void sendCreditMsg(String amount, String accnum, String dateTime, String creditNarr, String cusName,
			String customerId, String txnId, String cusMob, String custEmail, String tranType, String rrn, String emailOrMob) {
		SMSTemplet s = smsService.findBySourceAndMessagekey("IMPS", tranType + "_MSG");
		log.info("{}  Credit SMS Templete :{} ", txnId, Log.toJson(s));
		if (s != null && s.getChebId() != null) {
			MQueueReq req = mQueueService.prepareMQueueReq("Axis-IMPS-cheb", s.getChebId(),emailOrMob, cusMob,credit_Eventname,creditDivision_id); //Need to handle checks for Email if it emplty
			ChubLogData logdata = new ChubLogData();
			logdata.mobileno = cusMob;
			logdata.accountno = accnum; 
			logdata.templateid = s.getChebId();
			logdata.timestamp = req.logInfo.msgGenTime;
			logdata.transid = req.context.transId;
			logdata.rrn = rrn;
			req.collection.get(0).data.custom.amount=amount;
			req.collection.get(0).data.custom.AccountNo=accnum.substring(accnum.length()-4);
			req.collection.get(0).data.custom.Debit_Date= dateTime.split(" ")[0];
			req.collection.get(0).data.custom.Debit_Time=dateTime.split(" ")[1];
			log.info("{}::{}  Credit Naration"+creditNarr+" length :",creditNarr.length());
			req.collection.get(0).data.custom.Narration=creditNarr.length()>30?creditNarr.substring(0,30):creditNarr;
			req.collection.get(0).data.toEmailId=custEmail;
			chubLogService.chubLogData(logdata);
			chubSmsExecutorService.processChubSms(Log.toJson(req));
	}else{
		log.info("{} {} No SMS is required to sent",txnId);
	}
	}
		
}