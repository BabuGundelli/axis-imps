package olivecrypto.imps.axis.handler;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Optional;
import java.util.function.Predicate;

import org.jpos.iso.ISODate;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOSource;
import org.jpos.iso.ISOUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.EntityStanService;
import olivecrypto.imps.dao.service.NBinService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.NBin;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.AccountMaskUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.UtilOutward;

@Service
@Slf4j
public class AxisHandler {
	
	PropertyService propertyService;
	EntityStanService entityStanService;
	NBinService nBinService;
	@Value("${imps.lob.enabled:false}")
	String lobEnabled;

	public AxisHandler(PropertyService propertyService, EntityStanService entityStanService, NBinService nBinService) {
		this.propertyService = propertyService;
		this.entityStanService = entityStanService;
		this.nBinService = nBinService;
	}

	public ISOMsg getP2AOnusReq(String type, IMPSReqTrace reqTrace, String remittorAccountNo, String beneAccountNmbr, String poolAcType, String intrapool)
			throws Exception {
		TranLog tranLog = (TranLog) reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		tranLog.setTraninfo(type);
		tranLog.setDebitaccountnumber(remittorAccountNo);
		tranLog.setRemittoraccountnumber(remittorAccountNo);
		String beneAccntDetails = tranLog.getCreditaccountnumber();
		if (!intrapool.isEmpty())
			log.info("{}::{} Intra Pool AcType :{}", reqTrace.txnId,reqTrace.apiName,AccountMaskUtil.maskAccountNumber(intrapool));
		if ("credit".equals(poolAcType)) {
			beneAccntDetails = propertyService.findBySourceAndPropertyName("ACCOUNTS", "onus.creditpool.ac")
					.getPropertyValue();
			log.info("{}::{} onusCreditpoolAc:{} ",reqTrace.txnId,reqTrace.apiName,AccountMaskUtil.maskAccountNumber(poolAcType));
			tranLog.setCreditaccountnumber(beneAccntDetails);
		} else if ("debit".equals(poolAcType)) {
			remittorAccountNo = propertyService.findBySourceAndPropertyName("ACCOUNTS", "onus.debitpool.ac")
					.getPropertyValue();
            beneAccntDetails = beneAccountNmbr;
			log.info("{}::{} onusDebitpoolAc::",reqTrace.txnId,reqTrace.apiName,AccountMaskUtil.maskAccountNumber(poolAcType));
			tranLog.setDebitaccountnumber(remittorAccountNo);
		} else if ("intradebitpool".equals(intrapool)) {
			beneAccntDetails = propertyService.findBySourceAndPropertyName("INTRAACCOUNT", "intradebitpoolac")
					.getPropertyValue();
			log.info("{}::{} intraCreditpoolAc:{}",reqTrace.txnId,reqTrace.apiName,AccountMaskUtil.maskAccountNumber(intrapool));
			tranLog.setDebitaccountnumber(beneAccntDetails);
		} else if ("intracreditpool".equals(intrapool)) {
			beneAccntDetails = propertyService.findBySourceAndPropertyName("INTRAACCOUNT", "intracreditpoolac")
					.getPropertyValue();
			remittorAccountNo = propertyService.findBySourceAndPropertyName("INTRAACCOUNT", "intradebitpoolac")
					.getPropertyValue();
			log.info("{}::{} intraCreditpoolAc::" + AccountMaskUtil.maskAccountNumber(poolAcType) + " intradebitpoolAc :{}  ",reqTrace.txnId,reqTrace.apiName,AccountMaskUtil.maskAccountNumber(remittorAccountNo));
			tranLog.setCreditaccountnumber(beneAccntDetails);
		}
		reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		//Add LOB if available
		String lob=(String) reqTrace.contextMap.get("LOB");
		return prepareP2aOnUsReq(reqTrace, remittorAccountNo, beneAccntDetails, type,lob);
	}

	public ISOMsg getP2POnusReq(String type,IMPSReqTrace reqTrace, String remittorAccountNumber) throws Exception{
		TranLog tranLog=(TranLog) reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		String remittorAccountNo = ISOUtil.strpad("211",11)+ISOUtil.strpad(remittorAccountNumber.substring(0, 3),8)+ISOUtil.strpad(remittorAccountNumber,19);
	  	tranLog.setDebitaccountnumber(remittorAccountNumber);
	  	tranLog.setRemittoraccountnumber(remittorAccountNumber);
	  	String beneAccntDetails = "  "+ISOUtil.strpad("211",11)+ISOUtil.strpad(tranLog.getBeneaccountnumber().substring(0, 3),8)+ISOUtil.strpad(tranLog.getBeneaccountnumber(), 19);
	  	tranLog.setCreditaccountnumber(tranLog.getBeneaccountnumber());
	  	return prepareP2POnus(reqTrace, remittorAccountNo, beneAccntDetails,type);	
	}
	
	public ISOMsg getP2AOffusReq(IMPSReqTrace reqTrace, String remittorAccountNumber,String beneAccountNo) throws Exception{
		TranLog tranLog=(TranLog) reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		String remittorAccountNo = ISOUtil.strpad("211",11)+ISOUtil.strpad(remittorAccountNumber.substring(0, 3),8)+ISOUtil.strpad(remittorAccountNumber,19);
	  	tranLog.setDebitaccountnumber(remittorAccountNumber);
	  	tranLog.setRemittoraccountnumber(remittorAccountNumber);
	  	String beneAccNo=propertyService.findBySourceAndPropertyName("ACCOUNTS","npcicreditp2aaccount").getPropertyValue();
	  	String beneAccntDetails = "  "+ISOUtil.strpad("211",11)+ISOUtil.strpad(beneAccNo.substring(0, 3),8)+ISOUtil.strpad(beneAccNo, 19);
	  	tranLog.setCreditaccountnumber(beneAccNo);
	  	//Add LOB if available
	  	String lob=(String) reqTrace.contextMap.get("LOB");
		return p2aOutWard(reqTrace, remittorAccountNo, beneAccntDetails,lob);
	}
	// P2A OffUs Outward ISOMsg preparation
	public ISOMsg p2aOutWard(IMPSReqTrace trace, String remittorAccountNo, String beneAccountNo,String lob)
			throws Exception {
		TranLog tranLog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
		ISOMsg ftreq = getBase(trace);
		ftreq.set(3, "400000");
		ftreq.set(42, "IMPSP2AOUT");
		String senderMobileNo = tranLog.getRemittorMobileNumber();
		ftreq.set(34, senderMobileNo.substring(2));
		ftreq.set(102, remittorAccountNo);
		ftreq.set(103, beneAccountNo);
		String f125 = prepareOutward(trace, ftreq);
		ftreq.set(125, f125);
		
		//set rptCode if available
		String rptCode=(String)trace.contextMap.get("RPTCODE");
		if(StringUtils.hasText(rptCode))ftreq.set(126,rptCode);
		
		// Set LOB if available
		if ("true".equals(lobEnabled) && lob != null) {
			ftreq.set(127, lob);
		} else {
			log.info("{}::{} LOB is enabled::{} and LOB value is:{}", trace.apiName, trace.txnId, lobEnabled, lob);
		}
		
		tranLog.setAuxremarks(ftreq.getString(125));
		// 00012345 CHQ 20181003
		String cheqDetails = (String) trace.contextMap.get(ReqTraceFields.CHEQUEDETAILS);
		if (cheqDetails != null) {
			ftreq.set(62, cheqDetails);
		}
		return ftreq;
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
			msg.set(37,impsReqTrace.getCustRefId());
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
	
	public String prepareOutward(IMPSReqTrace trace, ISOMsg msg) throws Exception {
		try {
			TranLog tranLog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
			String paymentRefNo = "";
			if (tranLog.getRemarks() != null)
				paymentRefNo = tranLog.getRemarks();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy");
			String date = sdf.format(new Date());
			String rrn = msg.getString(11);
			String type = null;
			String tranType = tranLog.getTrantype();
			String debitAcccountNarration = null;
			String creditAccountNarration = null;
			String transactionRemark = null;
			switch (Integer.parseInt(tranType)) {

			case 45: {
				type = "MRT";
				debitAcccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getBeneMobileNumber() + "/"
						+ paymentRefNo;
				creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getRemittoraccountnumber() + "/"
						+ date;
				transactionRemark = tranLog.getBeneMobileNumber() + tranLog.getBenemmid();
			}
				break;
			case 46: {
				type = "PUL";
				debitAcccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getBeneaccountnumber() + "/" + date;
				creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getRemittorMobileNumber() + "/"
						+ paymentRefNo;
				transactionRemark = tranLog.getBeneMobileNumber() + tranLog.getBenemmid();
			}
				break;
			case 47: {
				type = "P2M";
				debitAcccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getBeneMobileNumber() + "/"
						+ paymentRefNo;
				creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getRemittoraccountnumber() + "/"
						+ date;
				transactionRemark = tranLog.getBeneMobileNumber() + tranLog.getBenemmid();
			}
				break;
			case 48: {	
					type = "P2A";
					String nbin1 = (String) trace.contextMap.get(ReqTraceFields.NBIN);
					NBin nbin = nBinService.findByNbin(nbin1);
				String purposeCode =  (String) trace.contextMap.get(ReqTraceFields.PURPOSECODE);
				String originatorId = (String) trace.contextMap.get(ReqTraceFields.ORIGINATORID);
				String benName = Optional.ofNullable((String) trace.contextMap.get(ReqTraceFields.BENENAME))
				        .filter(Predicate.not(String::isBlank))
				        .orElse(tranLog.getBenename());

				benName = benName == null ? "" : benName.substring(0, Math.min(benName.length(), 19));
				if (purposeCode != null && originatorId != null) {

					debitAcccountNarration = "IMPS/" + type + "/" + rrn + "/" + originatorId + "/" + purposeCode;
					creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getRemittoraccountnumber() + "/"
							+ date;
					transactionRemark = benName;
				} else {
					if (tranLog.getMspId().equals("ZINKA")) {
						debitAcccountNarration = "IMPS/" + type + "/" + rrn + "/" + paymentRefNo;

						creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getRemittoraccountnumber()
								+ "/" + date;
						transactionRemark = benName;
					} else {
						String beneAc = tranLog.getBeneaccountnumber();
						if (beneAc.length() > 6)
							beneAc = beneAc.substring(beneAc.length() - 6);
						beneAc = "X" + beneAc;
						String bankName = tranLog.getTid().substring(0, 3);
						if (nbin != null) {
							bankName = nbin.getName().replaceAll(" ", "");
							if (bankName.length() > 20)
								bankName = bankName.substring(0, 20);

						}
						if (paymentRefNo.length() > 9)
							paymentRefNo = paymentRefNo.substring(0, 9);
						debitAcccountNarration = "IMPS/" + type + "/" + rrn + "/" + benName + "/" + beneAc;
						creditAccountNarration = "IMPS/" + type + "/" + rrn + "/" + tranLog.getRemittoraccountnumber()
								+ "/" + date;
						transactionRemark = bankName + "/" + paymentRefNo;
					}
				}
			}
				break;
			}
			if (type.equals("47"))
				type = "P2M";
			else if (type.equals("46"))
				type = "PUL";
			if (debitAcccountNarration.length() > 49)
				debitAcccountNarration = debitAcccountNarration.substring(0, 49);
			else
				debitAcccountNarration = UtilOutward.padright(debitAcccountNarration, 49, ' ');
			if (creditAccountNarration.length() > 49)
				creditAccountNarration = creditAccountNarration.substring(0, 49);
			else
				creditAccountNarration = UtilOutward.padright(creditAccountNarration, 49, ' ');
			return debitAcccountNarration + "~" + creditAccountNarration + "~" + transactionRemark;
		} catch (NumberFormatException | ISOException e) {
			log.error("{}::{} In prepareOutward Naration Exception {}", trace.apiName, trace.txnId, e);
		}
		return null;
	}
	
	public ISOMsg getP2POffusReq(IMPSReqTrace reqTrace, String remittorAccountNumber) throws Exception{
		TranLog tranLog=(TranLog) reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		String remittorAccountNo = ISOUtil.strpad("211",11)+ISOUtil.strpad(remittorAccountNumber.substring(0, 3),8)+ISOUtil.strpad(remittorAccountNumber,19);
	  	tranLog.setDebitaccountnumber(remittorAccountNumber);
	  	tranLog.setRemittoraccountnumber(remittorAccountNumber);
	  	String beneAccNo=propertyService.findBySourceAndPropertyName("ACCOUNTS","npcicreditp2aaccount").getPropertyValue();
	  	String beneAccntDetails = "  "+ISOUtil.strpad("211",11)+ISOUtil.strpad(beneAccNo.substring(0, 3),8)+ISOUtil.strpad(beneAccNo, 19);
	  	tranLog.setCreditaccountnumber(beneAccNo);
		return p2pOutWard(reqTrace, remittorAccountNo, beneAccntDetails);
	}

	public ISOMsg p2pOutWard(IMPSReqTrace trace, String remittorAccountNo, String beneAccountNo) throws Exception {
		TranLog tranLog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
		ISOMsg ftreq = getBase(trace);
		ftreq.set(3, "400000");
		ftreq.set(42, "IMPSP2POUT");
		String senderMobileNo = tranLog.getRemittorMobileNumber();
		ftreq.set(34, senderMobileNo.substring(2));
		ftreq.set(102, remittorAccountNo);
		ftreq.set(103, beneAccountNo);
		String f125 = prepareOutward(trace, ftreq);
		ftreq.set(125, f125);
		tranLog.setAuxremarks(ftreq.getString(125));
		return ftreq;
	}



	private ISOMsg getBase(IMPSReqTrace trace) throws Exception {
		TranLog tranLog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);

		ISOMsg msg = new ISOMsg("1200");
		msg.setMTI("1200");
		msg.set(3, "400000");
		msg.set(11, tranLog.getRrn());
		if (tranLog.getAmount() != null)
			msg.set(4, tranLog.getAmount().toString());
		
		Date date = new Date();
		SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
		String f12 = sf.format(date) + ISODate.getTime(date);
		msg.set(12, f12);
		msg.set(14, "1311");
		SimpleDateFormat sf1 = new SimpleDateFormat("yyyyMMdd");
		msg.set(17, sf1.format(date));
		msg.set(24, "200");
		msg.set(32, "211");

		msg.set(41, "MSWICTH"); // 12345678
		msg.set(42, "IMPSP2MOUT");
		String mspId = (String) trace.contextMap.get(ReqTraceFields.MSPID);
		if (mspId != null) {
			String crnNumber = (String) trace.contextMap.get(ReqTraceFields.CRN_NUMBER);
			if (crnNumber != null)
				msg.set(43, mspId + "~" + crnNumber);
			else
				msg.set(43, mspId);

		} else
			msg.set(43, "MCHEK");
		
		String servicecharge=(String)trace.contextMap.get(ReqTraceFields.SERVICECHARGE);
		if (servicecharge != null) {
			msg.set(46, servicecharge);
		}
		msg.set(49, "INR");
		msg.set(123, "MBK");

		tranLog.setAuxmid(msg.getString(42));
		tranLog.setAuxrrn(msg.getString(12));
		tranLog.setAuxstan(msg.getString(11));
		tranLog.setAuxtid(msg.getString(41));
		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		return msg;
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
			log.info("SOURCEPORT:{}:SOURCEADDRESS.GETHOSTADDRESS:{}", sourcePort, sourceAddress.getHostAddress());
			return sourceAddress.getHostAddress() + ":" + sourcePort;
		} catch (Exception e) {
			log.error("Exception in CBSDETAILSDETAILS :{}", e);
		}
		return null;
	}
	
	public ISOMsg prepareP2POnus(IMPSReqTrace reqTrace, String remittorAccountNo, String beneAccountNo, String type1)
			throws Exception {

		TranLog tranLog = (TranLog) reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		ISOMsg ftreq = getBase(reqTrace);
		ftreq.set(3, "400000");
		ftreq.set(42, "IMPSP2P");
		String senderMobileNo = tranLog.getRemittorMobileNumber();
		ftreq.set(34, senderMobileNo.substring(2));
		ftreq.set(102, remittorAccountNo);
		ftreq.set(103, beneAccountNo);
		String f125 = prepareOutward(reqTrace, ftreq);
		ftreq.set(125, f125);
		tranLog.setAuxremarks(ftreq.getString(125));
		return ftreq;

	}

	public ISOMsg prepareP2aOnUsReq(IMPSReqTrace reqTrace, String remittorAccountNo, String beneAccountNo, String type1,String lob)
			throws Exception {
		String[] paddedAccountNumbers = padAccountNumber(remittorAccountNo, beneAccountNo);
		remittorAccountNo = paddedAccountNumbers[0];
		beneAccountNo = paddedAccountNumbers[1];
		ISOMsg ftreq = getBase(reqTrace);
		ftreq.set(3, "400000");
		TranLog tranLog = (TranLog) reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		String senderMobileNo = tranLog.getRemittorMobileNumber();
		ftreq.set(34, senderMobileNo.substring(2));
		ftreq.set(42, type1);
		ftreq.set(102, remittorAccountNo);
		ftreq.set(103, beneAccountNo);
		String f125 = prepareOutward(reqTrace, ftreq);
		ftreq.set(125, f125);
		// Set LOB if available
		if("true".equals(lobEnabled) && lob!=null) {
			ftreq.set(127,lob);
		} else {
			log.info("{}::{} LOB is enabled::{} and LOB value is:{}", reqTrace.apiName, reqTrace.txnId, lobEnabled, lob);
		}
		
		tranLog.setAuxremarks(ftreq.getString(125));
		reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		return ftreq;
	}
	
	public String[] padAccountNumber(String remittorAccountNumber, String beneAccountNumber) {
		String[] paddedAccountNumbers = new String[2];
		// remittorAccountNo
		paddedAccountNumbers[0] = ISOUtil.strpad((String) "211", (int) 11)
				+ ISOUtil.strpad((String) remittorAccountNumber.substring(0, 3), (int) 8)
				+ ISOUtil.strpad((String) remittorAccountNumber, (int) 19);
		// beneAccountNo
		paddedAccountNumbers[1] = "  " + ISOUtil.strpad((String) "211", (int) 11)
				+ ISOUtil.strpad((String) beneAccountNumber.substring(0, 3), (int) 8)
				+ ISOUtil.strpad((String) beneAccountNumber, (int) 19);
		return paddedAccountNumbers;
	}
	
	public ISOMsg reverseTransaction(IMPSReqTrace reqTrace) {

		/*
		 * MessageId: 1420 -- For All Reversal Transaction Message ID Should always be
		 * 1420 Field 011: 0009084697DR -- Seq. No. of the Original Transaction & Txy
		 * type for this record (If original is Credit then in reversal it should be DR
		 * & vise-versa) Field 030: 00000007523351630000000752335163 -- Original Txn Amt
		 * as stated 16 Char + 16 Char
		 * 
		 * Field 056: 12200000090845762010102409030006000000 1. 4 char Message Type
		 * Identifier Hardcode the value as 1220 2. 12 char System Trace Audit No (ISO
		 * supports 6) or RRN of the original message where DCC does not maintain STANS.
		 * 3. 14 char Local Date and Time (ISO supports 12) of the original Transaction
		 * 4. 11 char Acquiring Institution Id (2 char length will precede institution
		 * id)
		 * 
		 * 1220 000014755076 201206080900 0006000000 Reversal Message for Debit Transfer
		 * Transaction
		 * 
		 * MessageId: 1420 Field 003: 480000 Field 004: 0000000000909700 Field 011:
		 * 0014755098DR Field 012: 20120608090000 Field 017: 20120608 Field 024: 400
		 * Field 030: 00000000054122000000000005412200 Field 032: 000000 Field 034:
		 * SUPERWELL Field 049: INR Field 056: 12200000147550762012060809000006000000
		 * Field 102: 211 126 126010200015279 Field 123: BWY Field 125: CR FAILED163838
		 */
		TranLog tranLog = (TranLog) reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		ISOMsg req= (ISOMsg)reqTrace.contextMap.get("DEBIT_ISOMSG");
		ISOMsg reversalReq = (ISOMsg) req.clone();

		try {
			reversalReq.setMTI("1420");
			String f56 = req.getMTI() + req.getString(11) + req.getString(12)
					+ ISOUtil.zeropad(req.getString(32).length() + "", 2) + req.getString(32);
			reversalReq.set(24, "400");
			reversalReq.set(56, f56);
			reversalReq.set(39, "   ");
			reversalReq.set(30, ISOUtil.zeropad(req.getString(4), 16) + ISOUtil.zeropad(req.getString(4), 16));
			if(req.hasField(46)) {
				reversalReq.set(46,req.getString(46).replace("D", "C"));
			}
			String purposeCode = (String) reqTrace.contextMap.get(ReqTraceFields.PURPOSECODE);
			String originatorId = (String) reqTrace.contextMap.get(ReqTraceFields.ORIGINATORID);
			String debitAcccountNarration = null, creditAccountNarration = null, transactionRemark = null;
			// String f125= debitAcccountNarration+"~"+creditAccountNarration+"~"+
			

			if (purposeCode != null && originatorId != null) {
				SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy");
				String date = sdf.format(new Date());
				String[] f125 = reversalReq.getString(125).split("\\~");
				debitAcccountNarration = f125[0];
				// IMPS/Transaction Type(P2A)/RRN/Debit Account Number/Date(DDMMYY)
				creditAccountNarration = "IMPS/" + "P2A" + "/" + reversalReq.getString(11) + "/"
						+ tranLog.getRequestid() + "/" + date + "/" + tranLog.getRemittoraccountnumber();
				if (creditAccountNarration.length() > 49)
					creditAccountNarration = creditAccountNarration.substring(0, 49);
				transactionRemark = f125[2];
				String rev125 = debitAcccountNarration + "~" + creditAccountNarration + "~" + transactionRemark;
				reversalReq.set(125, rev125);
				if(tranLog.getLob()!=null)
					reversalReq.set(127, tranLog.getLob());
				
			} else {

			}
		} catch (ISOException e) {
			log.error("Exception in prepareReversalReq:{}", e);
		}
		return reversalReq;
	}
	
	public ISOMsg prepareEnquiryRequest(TranLog tranLog) throws ISOException {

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
		//msg.set(43, "MCHEK");
		msg.set(49, "INR");
		msg.set(123, "MBK");
		String remittorAccountNumber = tranLog.getRemittoraccountnumber();
		if (remittorAccountNumber == null)
			remittorAccountNumber = tranLog.getDebitaccountnumber();
		String beneAccountNo = tranLog.getCreditaccountnumber();
		String remittorAccountNo = (new StringBuilder()).append(ISOUtil.strpad("211", 11))
				.append(ISOUtil.strpad(remittorAccountNumber.substring(0, 3), 8))
				.append(ISOUtil.strpad(remittorAccountNumber, 19)).toString();
		String beneAccntDetails = (new StringBuilder()).append("  ").append(ISOUtil.strpad("211", 11))
				.append(ISOUtil.strpad(beneAccountNo.substring(0, 3), 8)).append(ISOUtil.strpad(beneAccountNo, 19))
				.toString();

		String mspId = tranLog.getMspId();

		if ("GOOGLE".equals(mspId)) {
			String debitAccountNumber = tranLog.getDebitaccountnumber();

			debitAccountNumber = (new StringBuilder()).append(ISOUtil.strpad("211", 11))
					.append(ISOUtil.strpad(debitAccountNumber.substring(0, 3), 8))
					.append(ISOUtil.strpad(debitAccountNumber, 19)).toString();

			String beneAccountNumber = tranLog.getBeneaccountnumber();
			beneAccountNumber = (new StringBuilder()).append("  ").append(ISOUtil.strpad("211", 11))
					.append(ISOUtil.strpad(beneAccountNumber.substring(0, 3), 8))
					.append(ISOUtil.strpad(beneAccountNumber, 19)).toString();

			msg.set(102, debitAccountNumber);
			msg.set(103, beneAccountNumber);
		} else {
			msg.set(102, remittorAccountNo);
			msg.set(103, beneAccntDetails);
		}

		String senderMobileNo = tranLog.getRemittorMobileNumber();
		msg.set(34, senderMobileNo.substring(2));
		if (tranLog.getRemarks() != null)
			msg.set(125, tranLog.getRemarks());
		return msg;
	}

}
