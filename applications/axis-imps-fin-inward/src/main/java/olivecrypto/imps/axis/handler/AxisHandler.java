package olivecrypto.imps.axis.handler;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Optional;

import org.jpos.iso.ISODate;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOSource;
import org.jpos.iso.ISOUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.NBinService;
import olivecrypto.imps.dao.service.impl.CBSTranlogServiceImpl;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CBSTranlog;
import olivecrypto.imps.domain.NBin;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.udir.service.UdirUtil;
import olivecrypto.imps.util.MoneyUtil;
import olivecrypto.imps.util.PayUtil;
import olivecrypto.imps.util.ReqTraceFields;
@Service
@Slf4j
public class AxisHandler {

	PropertyService propertyService;
	CBSTranlogServiceImpl cbsTranlogMapperServiceImpl;
	NBinService nBinService;
	AxisHandler(PropertyService propertyService,CBSTranlogServiceImpl cbsTranlogMapperServiceImpl,NBinService nbinService){
		this.propertyService = propertyService;
		this.cbsTranlogMapperServiceImpl = cbsTranlogMapperServiceImpl;
		this.nBinService=nbinService;
	}
	public ISOMsg getAccEnqReq(String remittorAccountNo,String stan, IMPSReqTrace impsReqTrace){
		try {
			String paddedBeneAccNmber = ISOUtil.strpad("211", 11) + ISOUtil.strpad(remittorAccountNo.substring(0, 3), 8)
			+ ISOUtil.strpad(remittorAccountNo, 19);
			impsReqTrace.addNewEntry("PREPARING CBS ENQUIRY REQUEST");
			ISOMsg msg = new ISOMsg("1200");
			msg.setMTI("1200");
			msg.set(3, "970000");
			msg.set(11, stan);
			msg.set(4, "0");
			Date date = new Date();
			SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
			String f12 = sf.format(date) + ISODate.getTime(date);
			msg.set(12, f12);
			msg.set(17, sf.format(date));
			msg.set(24, "200");
			msg.set(32, "211");
			msg.set(34, "9870888888");
			msg.set(41, "MSWICTH"); 
			msg.set(42, "IMPSP2MOUT"); 
			msg.set(43, "MCHEK");
			msg.set(49, "INR");
			msg.set(123, "MBK");
			msg.set(102, paddedBeneAccNmber);
			msg.set(125, "01");
			return msg;
		} catch (ISOException e) {
			log.error("{}::{} EXCEPTION WHILE PREPARAING CBS ENQUIRY REQUEST {}", impsReqTrace.apiName, impsReqTrace.txnId, e);
		}
	return null;
	}
	public ISOMsg  p2pInWard(String remittorAccountNumber,String beneAccountNo,IMPSReqTrace impsReqTrace,String custRef,String amountValue,String mmid,String mobNum,String payeeAc,String addType){
		try {
			TranLog tranLog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String remittorAccountNo = ISOUtil.strpad("211", 11)+ISOUtil.strpad(remittorAccountNumber.substring(0,3), 8)+ISOUtil.strpad(remittorAccountNumber,19);
			String beneAccNumber = "  "+ISOUtil.strpad("211",11)+ISOUtil.strpad(beneAccountNo.substring(0, 3),8)+ISOUtil.strpad(beneAccountNo, 19);
			ISOMsg ftreq = getBase(impsReqTrace,custRef,amountValue);
			ftreq.set(3,"400000");
			ftreq.set(42,"IMPSP2PIN");
			String senderMobileNo = tranLog.getRemittorMobileNumber();
			ftreq.set(34,senderMobileNo.substring(2));
			ftreq.set(102,remittorAccountNo);
			ftreq.set(103,beneAccNumber);
			String f125=prepareInward(impsReqTrace,custRef,mmid,mobNum,payeeAc,addType);
			ftreq.set(125,f125);
			tranLog.setAuxremarks(ftreq.getString(125));
			return ftreq;
		} catch (ISOException e) {
			log.error("{}::{} Exception in p2pinward:details::{}", impsReqTrace.apiName,impsReqTrace.txnId, e);
		} 
		return null; 
	}
	public ISOMsg  p2aInWard(String remittorAccountNumber,String beneAccountNumber,IMPSReqTrace impsReqTrace,String custRef,String amountValue,String mmid,String mobNum,String payeeAc,String addType){
		try {
		TranLog tranLog =(TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		String remittorAccountNo = ISOUtil.strpad("211", 11)+ISOUtil.strpad(remittorAccountNumber.substring(0,3), 8)+ISOUtil.strpad(remittorAccountNumber,19);
		String beneAccNumber = "  "+ISOUtil.strpad("211",11)+ISOUtil.strpad(beneAccountNumber.substring(0, 3),8)+ISOUtil.strpad(beneAccountNumber, 19);
		ISOMsg ftreq = getBase(impsReqTrace,custRef,amountValue);
		ftreq.set(3,"400000");
		ftreq.set(42,"IMPSP2AIN");
		String senderMobileNo = tranLog.getRemittorMobileNumber();
		if (tranLog.getRemittormmid() != null) {
			NBin nbin = nBinService.findByNbin(tranLog.getRemittormmid().trim().substring(0, 4));
			if (nbin != null) {
				impsReqTrace.contextMap.put("NBIN_TAB", nbin);
			} else {
				log.warn("{}:{} nbin value not found in tbl_Nbin table :{} ", impsReqTrace.apiName, impsReqTrace.txnId, tranLog.getRemittormmid().trim().substring(0, 4));
			}
		}
		ftreq.set(34,senderMobileNo.substring(2));
		ftreq.set(102,remittorAccountNo);
		ftreq.set(103,beneAccNumber);
		String f125=prepareInward(impsReqTrace,custRef,mmid,mobNum,payeeAc,addType);
		ftreq.set(125,f125);
		tranLog.setAuxremarks(ftreq.getString(125));
		impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		return ftreq;
		}catch (ISOException e) {
			log.error("{}::{} Exception in p2ainward:details::{}", impsReqTrace.apiName, impsReqTrace.txnId, e);
			return null;
		}
	}
	public String prepareInward(IMPSReqTrace impsReqTrace,String custRef,String mmid,String mobNum,String payeeAc,String AddType) {
		try {
			mmid = java.util.Objects.requireNonNullElse(mmid, "");
			mobNum = java.util.Objects.requireNonNullElse(mobNum, "");
			payeeAc = java.util.Objects.requireNonNullElse(payeeAc, "");
			TranLog tranLog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String paymentRefNo = "";
			if (tranLog.getRemarks() != null)
				paymentRefNo = tranLog.getRemarks();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy");
			String date = sdf.format(new Date());
			String rrn = custRef;
			String type = null;
			String tranType = tranLog.getTrantype();
			String debitAcccountNarration = null;
			String creditAccountNarration = null;
			String transactionRemark = null;
			switch (Integer.parseInt(tranType)) {

			case 45: {
				type = "MRT";
				debitAcccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getBeneaccountnumber() + "/" + date;
				creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getRemittorMobileNumber() + "/"	+ paymentRefNo;
				transactionRemark = tranLog.getRemittorMobileNumber() + tranLog.getRemittormmid();
			}
				break;
			case 46: {
				type = "PUL";
				debitAcccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getBenename() + "/" + paymentRefNo;
				creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getRemittoraccountnumber() + "/" + date;
				transactionRemark = tranLog.getRemittorMobileNumber() + tranLog.getRemittormmid();
			}
				break;
			case 47: {
				type = "P2M";
				debitAcccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getBeneaccountnumber() + "/" + date;
				creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getRemittorMobileNumber() + "/"
						+ paymentRefNo;
				transactionRemark = tranLog.getRemittorMobileNumber() + tranLog.getRemittormmid();
			}
				break;
			case 48: {
				String typeSelect = getPAN(AddressType.valueOf(AddType),mmid,mobNum,payeeAc, transactionRemark).substring(6, 7);
				String purposeCode = (String) impsReqTrace.contextMap.get(ReqTraceFields.PURPOSECODE);
				String originatorId = (String) impsReqTrace.contextMap.get("ORIGINATORID");
				if (typeSelect.equals("3"))
					type = "P2U";
				else
					type = "P2A";
				if (purposeCode != null && originatorId != null) {
					debitAcccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getBeneaccountnumber() + "/" + date;
					creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + originatorId + "/" + purposeCode;
					transactionRemark = tranLog.getRemittorMobileNumber() + tranLog.getRemittormmid();
				} else {
					debitAcccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getBeneaccountnumber() + "/" + date;
					creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getRemittorMobileNumber() + "/"
							+ paymentRefNo;
					NBin nbin = (NBin) impsReqTrace.contextMap.get("NBIN_TAB");
					String bankName = tranLog.getTid().substring(0, 3);
					if(nbin!=null){
						bankName = nbin.getName().replaceAll(" ", "");
						if(bankName.length()>8)
							bankName = bankName.substring(0,8);
						
					}
					if (paymentRefNo.length() > 8)
						paymentRefNo = paymentRefNo.substring(0, 8);
					String remittorName = tranLog.getRemittorname();
					if (remittorName.length() >= 8)
						remittorName = remittorName.substring(0, 8);
					creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + remittorName + "/" + bankName + "/"
							+ paymentRefNo;
					transactionRemark = tranLog.getRemittorMobileNumber() + tranLog.getRemittormmid();
				}
			}
				break;
			}
			
			if (debitAcccountNarration != null) {
				if (debitAcccountNarration.length() > 49)
					debitAcccountNarration = debitAcccountNarration.substring(0, 49);
				else
					debitAcccountNarration = padright(debitAcccountNarration, 49, ' ');
			}
			if (creditAccountNarration != null) {
				if (creditAccountNarration.length() > 49)
					creditAccountNarration = creditAccountNarration.substring(0, 49);
				else
					creditAccountNarration = padright(creditAccountNarration, 49, ' ');
			}
			String f125 = debitAcccountNarration + "~" + creditAccountNarration + "~" + transactionRemark;
			return f125;
		} catch (NumberFormatException | ISOException e) {
			log.error("{}::{} Exception {}",impsReqTrace.apiName,impsReqTrace.txnId, e);
		}
		return null; 
	}

	private String prepareInwardUdir(ReqPayData req, String remittorAccountNo, TranLog tranlog ) {
	    String f125 = null;
	    try {
	      String rrn = req.getTxn().getOrgRrn();
	      String debitAcccountNarration = null;
	      String creditAccountNarration = null;
	      String transactionRemark = null;
	      String paymentRefNo = "IMPS";
	      SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy");
	      String date = sdf.format(new Date());
	      debitAcccountNarration = "IMPS/P2A/" + rrn + "/" + tranlog.getBeneaccountnumber() + "/" + date;
	      creditAccountNarration = "IMPS/P2A/" + rrn + "/" + remittorAccountNo + "/" + paymentRefNo;
	      String bankName = tranlog.getTid().substring(0, 3);
	      if (paymentRefNo.length() > 8)
	        paymentRefNo = paymentRefNo.substring(0, 8); 
	      String remittorName = tranlog.getRemittorname();
	      if (remittorName.length() >= 8)
	        remittorName = remittorName.substring(0, 8); 
	      creditAccountNarration = "IMPS/P2A/" + rrn + "/" + remittorName + "/" + bankName + "/" + paymentRefNo;
	      transactionRemark = tranlog.getRemittorMobileNumber() + tranlog.getRemittormmid();
	      if (debitAcccountNarration.length() > 49) {
	        debitAcccountNarration = debitAcccountNarration.substring(0, 49);
	      } else {
	        debitAcccountNarration = padright(debitAcccountNarration, 49, ' ');
	      } 
	      if (creditAccountNarration.length() > 49) {
	        creditAccountNarration = creditAccountNarration.substring(0, 49);
	      } else {
	        creditAccountNarration = padright(creditAccountNarration, 49, ' ');
	      } 
	      f125 = debitAcccountNarration + "~" + creditAccountNarration + "~" + transactionRemark;
	      return f125;
	    } catch (ISOException e) {
	      log.error("Exception in Narration part :{}", (Throwable)e);
	      return f125;
	    } 
	  }
	
	public static String getPAN(AddressType type,String mmid,String mobileNum,String AcNum, String nbin) {	
		if(type.equals(AddressType.MOBILE)) {			
		//String  mmid= mmid.substring(0,4);
		mobileNum=mobileNum.substring(mobileNum.length()-10);
		return mmid + "00100" + mobileNum;
		}
		else {			
			String payerAc = AcNum;
			if(payerAc.length()>10) {
				payerAc =  payerAc.substring(payerAc.length()-10);				
			}
		    return	nbin + "00100" + payerAc;
		}
	}
	
	
	public ISOMsg getBase(IMPSReqTrace impsReqTrace,String custRef,String amountValue) {
		try {
			TranLog tranLog = (TranLog)impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			ISOMsg msg = new ISOMsg("1200");
			msg.setMTI("1200");
			msg.set(3, "400000");
			msg.set(11, custRef);
			if (amountValue != null)
				msg.set(4, MoneyUtil.toPaisa(amountValue));
			Date date = new Date();
			SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
			String f12 = sf.format(date) + ISODate.getTime(date);
			msg.set(12, f12);
			msg.set(14, "1311");
			SimpleDateFormat sf1 = new SimpleDateFormat("yyyyMMdd");
			msg.set(17, sf1.format(date));
			msg.set(24, "200");
			msg.set(32, "211");
			msg.set(41, "MSWICTH"); 
			msg.set(42, "IMPSP2MOUT"); 
			msg.set(43, "MCHEK");
			msg.set(49, "INR");
			msg.set(123, "MBK");
			tranLog.setAuxmid(msg.getString(42));
			tranLog.setAuxrrn(msg.getString(12));
			tranLog.setAuxstan(msg.getString(11));
			tranLog.setAuxtid(msg.getString(41));
			impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			return msg;
		} catch (ISOException e) {
			
		}
		return null;
	}
	
//	public ISOMsg p2pInWard(ReqPayData data, String remittorAccountNo, String beneAccountNo)
//			throws Exception {
//		TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get("TRANLOG");
//		ISOMsg ftreq = getBase(data);
//		ftreq.set(3, "400000");
//		ftreq.set(42, "IMPSP2PIN");
//		String senderMobileNo = tranLog.getRemittorMobileNumber();
//		ftreq.set(34, senderMobileNo.substring(2));
//		ftreq.set(102, remittorAccountNo);
//		ftreq.set(103, beneAccountNo);
//		String f125 = prepareInward(data);
//		ftreq.set(125, f125);
//		tranLog.setAuxremarks(ftreq.getString(125));
//		return ftreq;
//	}

	public static String padright(String s, int len, char c) throws ISOException {
		s = s.trim();
		if (s.length() > len)
			throw new ISOException("invalid len " + s.length() + "/" + len);
		StringBuffer d = new StringBuffer(len);
		d.append(s);
		int fill = len - s.length();
		while (fill-- > 0)
			d.append(c);
		return d.toString();
	}
	
	public ISOMsg prepareEnquiryRequest(ReqChkTxnData data) throws ISOException {
		TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		ISOMsg msg = new ISOMsg("1200");
		msg.setMTI("1200");
		msg.set(3, "910000");
		msg.set(11, tranLog.getAuxstan());
		msg.set(4, (new StringBuilder()).append(tranLog.getAmount()).append("").toString());
		Date date = new Date();
		msg.set(12, tranLog.getAuxrrn());
		SimpleDateFormat sf1 = new SimpleDateFormat("yyyyMMdd");
		msg.set(17, sf1.format(date));
		msg.set(24, "200");
		msg.set(32, "211");
		msg.set(41, tranLog.getAuxtid());
		msg.set(42, tranLog.getAuxmid());
		msg.set(49, "INR");
		msg.set(123, "MBK");
		String debitAccountNumber = tranLog.getDebitaccountnumber();
		if(debitAccountNumber==null) {
			debitAccountNumber=propertyService.findBySourceAndPropertyName("ACCOUNTS", "npcidebitp2aaccount").getPropertyValue();
		}
		String beneAccountNo = tranLog.getCreditaccountnumber();
		String remittorAccountNo = (new StringBuilder()).append(ISOUtil.strpad("211", 11))
				.append(ISOUtil.strpad(debitAccountNumber.substring(0, 3), 8))
				.append(ISOUtil.strpad(debitAccountNumber, 19)).toString();
		String beneAccntDetails = (new StringBuilder()).append("  ").append(ISOUtil.strpad("211", 11))
				.append(ISOUtil.strpad(beneAccountNo.substring(0, 3), 8)).append(ISOUtil.strpad(beneAccountNo, 19))
				.toString();
			msg.set(102, remittorAccountNo);
			msg.set(103, beneAccntDetails);
		String senderMobileNo = tranLog.getRemittorMobileNumber();
		msg.set(34, senderMobileNo.substring(2));
		if (tranLog.getRemarks() != null)
			msg.set(125, tranLog.getRemarks());
		msg.dump(System.out,"ct.. msg");
		return msg;
	}
	
	
	
	public ISOMsg prepareReversalCreditRequest(ReqPayData data, TranLog tranlog) {
		ISOMsg reversalReq = new ISOMsg();
		if (tranlog.getTxnid() == null) {
			log.warn("{}::{} No txnid found in tranlog, cannot prepare reversal request.", data.impsReqTrace.apiName,data.impsReqTrace.txnId);
			return null;
		}
		CBSTranlog cbsTranlog = cbsTranlogMapperServiceImpl.findByTxnid(tranlog.getTxnid());
		if (cbsTranlog == null) {
			log.warn("{}::{} No CBS Tranlog found for txnid: {}", data.impsReqTrace.apiName, data.impsReqTrace.txnId,tranlog.getTxnid());
			return null;
		} else if (StringUtils.hasText(cbsTranlog.getCbsdata())) {

			try {
				ISOMsg debitReq = PayUtil.fromPackedString(cbsTranlog.getCbsdata());
				reversalReq.setMTI("1420");
				reversalReq.set(3, "400000");
				reversalReq.set(4, debitReq.getString(4));
				reversalReq.set(11,debitReq.hasField(11) ?debitReq.getString(11):tranlog.getRrn());
				reversalReq.set(12, debitReq.getString(12));
				reversalReq.set(14, debitReq.getString(14));
				reversalReq.set(17, debitReq.getString(17));
				reversalReq.set(24, "400");
				reversalReq.set(30,ISOUtil.zeropad(debitReq.getString(4),16)+ISOUtil.zeropad(debitReq.getString(4),16));
				reversalReq.set(32, debitReq.getString(32));
				reversalReq.set(34, debitReq.getString(34)); // HardCoded value as per CBS team for reversal request.
				reversalReq.set(39, "   ");
				reversalReq.set(41, debitReq.getString(41));
				reversalReq.set(42, debitReq.getString(42)); // HardCoded value as per CBS team for reversal request.
				reversalReq.set(43, debitReq.getString(43)); // If MSP ID is available in tranlog then send that value
																// in field 43 otherwise send the hardcoded value
																// "MCHEK" as per CBS team for reversal request.
				if (debitReq.hasField(46))
					reversalReq.set(46, debitReq.getString(46).replace("D", "C"));
				
				reversalReq.set(49,"INR");
				String f56 = "1200" + tranlog.getRrn() +debitReq.getString(12) + ISOUtil.zeropad(String.valueOf("211".length()), 2) + "211";
				reversalReq.set(56, f56);
		
				String debitString = ISOUtil.strpad("211", 11) + ISOUtil.strpad(tranlog.getRemittoraccountnumber().substring(0, 3), 8) + ISOUtil.strpad(tranlog.getRemittoraccountnumber(), 19);
				reversalReq.set(102, debitString);
				String creditString = "  " + ISOUtil.strpad("211", 11) + ISOUtil.strpad( tranlog.getCreditaccountnumber().substring(0, 3), 8) + ISOUtil.strpad( tranlog.getCreditaccountnumber(), 19);
				reversalReq.set(103, creditString);
				reversalReq.set(123, debitReq.getString(123)); // Only Three characters allowed here as per CBS team.
				
				String debitAcccountNarration = null, creditAccountNarration = null, transactionRemark = null;
				SimpleDateFormat sdf2 = new SimpleDateFormat("ddMMyy");
				String date2 = sdf2.format(new Date());

				String[] f125 = Optional.ofNullable(tranlog.getAuxremarks()).orElse("").split("\\~");
				debitAcccountNarration =f125.length > 0 ? f125[0] : "";
				creditAccountNarration = "IMPS/" + "P2A" + "/" + tranlog.getRrn() + "/" + tranlog.getRemittoraccountnumber()+"/"+date2;
				
				if (debitAcccountNarration.length() > 49)
					debitAcccountNarration = debitAcccountNarration.substring(0, 49);
				else
					debitAcccountNarration = UdirUtil.padright(debitAcccountNarration, 49, ' ');
				
				if (creditAccountNarration.length() > 49)
					creditAccountNarration = creditAccountNarration.substring(0, 49);
				else
					creditAccountNarration = UdirUtil.padright(creditAccountNarration, 49, ' ');
				
				transactionRemark = f125.length > 2 ? f125[2] : "";
				String rev125 = debitAcccountNarration + "~" + creditAccountNarration + "~" + transactionRemark;
				reversalReq.set(125, rev125);
				if (debitReq.hasField(126))
					reversalReq.set(126, debitReq.getString(126));
				
				if (debitReq.hasField(127))
					reversalReq.set(127, debitReq.getString(127));
				
			} catch (ISOException e) {
				log.error("{}::{} Exception in prepareReversalCreditRequest:details::{}", data.impsReqTrace.apiName,
						data.impsReqTrace.txnId, e);
			} catch (Exception e) {
				log.error("{}::{} Exception in prepareReversalCreditRequest:details::{}", data.impsReqTrace.apiName,
						data.impsReqTrace.txnId, e);
			}
		} else {
			log.warn("{}::{} No CBS data found in CBS Tranlog. Reversal request cannot be prepared.",data.impsReqTrace.apiName, data.impsReqTrace.txnId);
			return null;
		}
		return reversalReq;
	}


	public ISOMsg prepareCBSIso(ReqPayData data, String remittorActNo, TranLog tranlog) {

		ISOMsg msg = null;
		try {
			String remittorAccountNo = ISOUtil.strpad("211", 11) + ISOUtil.strpad(remittorActNo.substring(0, 3), 8) + ISOUtil.strpad(remittorActNo, 19);
			msg = new ISOMsg("1200");
			msg.setMTI("1200");
			msg.set(3, "400000");
			msg.set(11, data.getTxn().getOrgRrn());
			msg.set(4, tranlog.getAmount().toString());
			Date date = new Date();
			SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
			String f12 = sf.format(date) + ISODate.getTime(date);
			msg.set(12, f12);
			msg.set(14, "1311");
			SimpleDateFormat sf1 = new SimpleDateFormat("yyyyMMdd");
			msg.set(17, sf1.format(date));
			msg.set(24, "200");
			msg.set(32, "211");
			msg.set(34, tranlog.getRemittorMobileNumber().substring(2));
			msg.set(41, "MSWICTH");
			msg.set(42, "IMPSP2AIN");
			msg.set(43, "PAY");
			msg.set(49, "INR");
			msg.set(102, remittorAccountNo);
			msg.set(103, tranlog.getBeneaccountnumber());
			msg.set(123, "MBK");
			String f125 = prepareInwardUdir(data, remittorAccountNo, tranlog);
			msg.set(125, f125);

			tranlog.setAuxmid(msg.getString(42));
			tranlog.setAuxrrn(msg.getString(12));
			tranlog.setAuxstan(msg.getString(11));
			tranlog.setAuxtid(msg.getString(41));
			tranlog.setAuxremarks(msg.getString(125));
			return msg;
		} catch (ISOException e) {
			log.error("{}::{} Exception in prepareCBSIso:details::{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, e);
		}
		return msg;
	
	}
	
	public ISOMsg prepareEnquiryRequest(TranLog tranlog) {

		try {
			ISOMsg msg = new ISOMsg("1200");
			msg.setMTI("1200");
			msg.set(3, "910000");
			msg.set(11, tranlog.getAuxstan());
			msg.set(4, (new StringBuilder()).append(tranlog.getAmount()).append("").toString());
			Date date = new Date();
			msg.set(12, tranlog.getAuxrrn());
			SimpleDateFormat sf1 = new SimpleDateFormat("yyyyMMdd");
			msg.set(17, sf1.format(date));
			msg.set(24, "200");
			msg.set(32, "211");
			msg.set(41, tranlog.getAuxtid());
			msg.set(42, tranlog.getAuxmid());
			msg.set(49, "INR");
			msg.set(123, "MBK");

			String debitAccountNumber = tranlog.getDebitaccountnumber();
			if (debitAccountNumber == null) {
				debitAccountNumber = propertyService.findBySourceAndPropertyName("ACCOUNTS", "npcidebitp2aaccount").getPropertyValue();
			}
			String beneAccountNo = tranlog.getBeneaccountnumber();
			String remittorAccountNo = (new StringBuilder()).append(ISOUtil.strpad("211", 11))
					.append(ISOUtil.strpad(debitAccountNumber.substring(0, 3), 8))
					.append(ISOUtil.strpad(debitAccountNumber, 19)).toString();
			String beneAccntDetails = (new StringBuilder()).append("  ").append(ISOUtil.strpad("211", 11))
					.append(ISOUtil.strpad(beneAccountNo.substring(0, 3), 8)).append(ISOUtil.strpad(beneAccountNo, 19))
					.toString();

			msg.set(102, remittorAccountNo);
			msg.set(103, beneAccntDetails);

			String senderMobileNo = tranlog.getRemittorMobileNumber();
			msg.set(34, senderMobileNo.substring(2));
			if (tranlog.getRemarks() != null)
				msg.set(125, tranlog.getRemarks());
			msg.dump(System.out, "ct.. msg");
			return msg;
		} catch (ISOException e) {
			log.error("Exception in CBS enquery :{}", e);
		}
		return null;
	
	}
	
	/***
	 * Get the CBS server ip,port
	 * 
	 * */
	public String getCbsDetailsDetails(ISOSource isoSource) {
		try {
			org.jpos.iso.channel.ASCIIChannel baseChannel = (org.jpos.iso.channel.ASCIIChannel) isoSource;
			java.net.Socket socket = baseChannel.getSocket();
			java.net.InetAddress sourceAddress = socket.getInetAddress();
			int sourcePort = socket.getPort();
			log.info("SOURCEPORT:{}:SOURCEADDRESS:{}", sourcePort, sourceAddress.getHostAddress());
			return sourceAddress.getHostAddress() + ":" + sourcePort;
		} catch (Exception e) {
			log.error("Exception in CBSDETAILSDETAILS :{}", e);
		}
		return null;
	}
	
	public ISOMsg prepareCBSIso(ReqChkTxnData req, TranLog tranlog) {
		ISOMsg msg = null;
		try {
			String remittorAccountNumber = propertyService.findBySourceAndPropertyName("ACCOUNTS", "npcidebitaccount").getPropertyValue();//
			String remittorAccountNo = ISOUtil.strpad("211", 11) + ISOUtil.strpad(remittorAccountNumber.substring(0, 3), 8)
					+ ISOUtil.strpad(remittorAccountNumber, 19);
			// String terminal=deviceDetailsMap.get(DeviceTagNameType.CARD_ACCP_TR_ID);
			String beneAccntDetails = "  " + ISOUtil.strpad("211", 11)
					+ ISOUtil.strpad(tranlog.getBeneaccountnumber().substring(0, 3), 8)
					+ ISOUtil.strpad(tranlog.getBeneaccountnumber(), 19);
			
			msg = new ISOMsg("1200");
			msg.setMTI("1200");
			msg.set(3, "400000");
			msg.set(11, req.getTxn().getOrgRrn());
			msg.set(4, tranlog.getAmount().toString());
			Date date = new Date();
			SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
			String f12 = sf.format(date) + ISODate.getTime(date);
			msg.set(12, f12);
			msg.set(14, "1311");
			SimpleDateFormat sf1 = new SimpleDateFormat("yyyyMMdd");
			msg.set(17, sf1.format(date));
			msg.set(24, "200");
			msg.set(32, "211");
			msg.set(34, tranlog.getRemittorMobileNumber().substring(2));
			msg.set(41, "MSWICTH");
			msg.set(42, "IMPSP2AIN");
			msg.set(43, "MCHEK");
			msg.set(49, "INR");
			msg.set(102, remittorAccountNo);
			msg.set(103, beneAccntDetails);
//			msg.set(103, tranlog.getBeneaccountnumber());
			msg.set(123, "MBK");
			String f125 = prepareInward(req, remittorAccountNo, tranlog);
			msg.set(125, f125);

			tranlog.setAuxmid(msg.getString(42));
			tranlog.setAuxrrn(msg.getString(12));
			tranlog.setAuxstan(msg.getString(11));
			tranlog.setAuxtid(msg.getString(41));
			tranlog.setAuxremarks(msg.getString(125));
			return msg;
		} catch (ISOException e) {
			log.error("{}::{} Exception while Preparing cbs request:details::{}", req.impsReqTrace.apiName, req.impsReqTrace.txnId, e);
		}
		return msg;
	}

	private String prepareInward(ReqChkTxnData req, String remittorAccountNo, TranLog tranlog) {
		String f125 = null;
		try {
			String rrn = req.getTxn().getOrgRrn();
			String debitAcccountNarration = null;
			String creditAccountNarration = null;
			String transactionRemark = null;
			String paymentRefNo ="IMPS";
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy");
			String date = sdf.format(new Date());
			debitAcccountNarration = "IMPS/" + "P2A" + "/" + rrn + "/" + tranlog.getBeneaccountnumber() + "/" + date;

			creditAccountNarration = "IMPS/" + "P2A" + "/" + rrn + "/" + remittorAccountNo + "/" + paymentRefNo;
			String bankName = tranlog.getTid().substring(0, 3);
			if (paymentRefNo.length() > 8)
				paymentRefNo = paymentRefNo.substring(0, 8);
			String remittorName = tranlog.getRemittorname();
			if (remittorName.length() >= 8)
				remittorName = remittorName.substring(0, 8);
			creditAccountNarration = "IMPS/" + "P2A" + "/" + rrn + "/" + remittorName + "/" + bankName + "/"
					+ paymentRefNo;
			transactionRemark = tranlog.getRemittorMobileNumber() + tranlog.getRemittormmid();

			if (debitAcccountNarration.length() > 49)
				debitAcccountNarration = debitAcccountNarration.substring(0, 49);
			else
				debitAcccountNarration = padright(debitAcccountNarration, 49, ' ');
			if (creditAccountNarration.length() > 49)
				creditAccountNarration = creditAccountNarration.substring(0, 49);
			else
				creditAccountNarration = padright(creditAccountNarration, 49, ' ');

			f125 = debitAcccountNarration + "~" + creditAccountNarration + "~" + transactionRemark;

			return f125;
		} catch (ISOException e) {
			log.error("Exception in Narration part :{}", e);
		}
		return f125;
	}

}
