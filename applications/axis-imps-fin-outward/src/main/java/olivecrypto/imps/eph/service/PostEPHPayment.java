package olivecrypto.imps.eph.service;

import java.io.StringWriter;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamWriter;

import org.jpos.iso.ISOUtil;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.MerchantPaymentStatusService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

/*
 * This class is responsible for posting EPH payment to MQ. It will create XML in required format and post to MQ.
 */
@Component
@Scope(value = "prototype")
@Slf4j
public class PostEPHPayment {

	MerchantPaymentStatusService merchantPaymentStatusService;
	EventProducer eventProducer;
	TranLogService tranlogService;
	JmsTemplate jmsTemplete;
	
	@Value("${gps.ssl.enable:false}")
	boolean gspSSLEnabled;

	
	@Value("${acmq.posting.queue.name}")
	public String quename;
	// Constructor injection is used to inject the dependencies of this class.
	PostEPHPayment(@Qualifier("sslGpsTemplate")JmsTemplate jmsTemplete, MerchantPaymentStatusService merchantPaymentStatusService, EventProducer eventProducer, TranLogService tranlogService){
		this.eventProducer = eventProducer;
		this.jmsTemplete = jmsTemplete;
		this.merchantPaymentStatusService = merchantPaymentStatusService;
		this.tranlogService = tranlogService;
	}

	// This method is responsible for posting EPH payment to MQ. It will create XML in required format and post to MQ.
	public String postingEph(IMPSReqTrace impsReqTrace) {
		try {
			processEphRequest(impsReqTrace);
			impsReqTrace.addNewEntry("EPH_PAYMENTPOSTING_COMPLETED");
			return ResultCode.APPROVED;
		} catch (Exception e) {
			log.error("{}::{} EXCEPTION WHILE EPH PAYMENT POSTING {}", impsReqTrace.apiName, impsReqTrace.txnId, e);
			impsReqTrace.contextMap.put("FAILUREMSG", e.getMessage());
		}
		return null;
	}

	// This method is responsible for creating XML in required format and post to MQ.
	private void processEphRequest(IMPSReqTrace impsReqTrace) {
		try {
			TranLog tranlog = (TranLog)impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			BigDecimal txnAmount = new BigDecimal(tranlog.getAmount()).divide(new BigDecimal("100"));
			
			SimpleDateFormat sdfDate = new SimpleDateFormat("yyyy-MM-dd");

			StringWriter sw = new StringWriter();
			XMLStreamWriter xsw = XMLOutputFactory.newInstance().createXMLStreamWriter(sw);

			sw.write("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>");
			xsw.writeStartElement("HubPaymentMessage");

			// === Header ===
			xsw.writeStartElement("HubPaymentMsgHdr");
			
			xsw.writeStartElement("MsgTp");
			xsw.writeCharacters("BCTCI");
			xsw.writeEndElement();
			
			xsw.writeStartElement("MsgVs");
			xsw.writeCharacters("V0003");
			xsw.writeEndElement();
			
			xsw.writeStartElement("MsgRef");
			xsw.writeCharacters(tranlog.getRrn());
			xsw.writeEndElement();
			
			xsw.writeStartElement("BrchBICCd");
			xsw.writeCharacters("GAXISINDIA");
			xsw.writeEndElement();
			
			xsw.writeStartElement("Repair");
			xsw.writeCharacters("N");
			xsw.writeEndElement();
			
			xsw.writeStartElement("OpMd");
			xsw.writeCharacters("MQ");
			xsw.writeEndElement();
			
			xsw.writeStartElement("Chnl");
			xsw.writeCharacters("PV");
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // HubPaymentMsgHdr

			// === Data ===
			xsw.writeStartElement("HubPaymentMsgData");
			xsw.writeStartElement("Document");
			xsw.writeStartElement("CstmrCdtTrfInitn");

			// Group Header
			xsw.writeStartElement("GrpHdr");
			
			xsw.writeStartElement("MsgId");
			xsw.writeCharacters(tranlog.getRrn());
			xsw.writeEndElement();
			
			Date d = new Date();
			SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat sdf3 = new SimpleDateFormat("hh:mm:ss");
			// Date d = new Date();
			String d1 = sdf2.format(d) + "T" + sdf3.format(d);
			xsw.writeStartElement("CreDtTm");
			xsw.writeCharacters(d1);
			xsw.writeEndElement();
			
			xsw.writeStartElement("NbOfTxs");
			xsw.writeCharacters("1");
			xsw.writeEndElement();
			
			xsw.writeStartElement("CtrlSum");
			xsw.writeCharacters(txnAmount.toPlainString());
			xsw.writeEndElement();
			
			xsw.writeStartElement("InitgPty");
			xsw.writeStartElement("Id");
			xsw.writeStartElement("OrgId");
			xsw.writeStartElement("BICOrBEI");
			xsw.writeCharacters("UTIB0000248");
			xsw.writeEndElement();
			xsw.writeEndElement();
			xsw.writeEndElement();
			xsw.writeEndElement();
			xsw.writeEndElement(); // GrpHdr

			// Payment Info
			xsw.writeStartElement("PmtInf");
			
			xsw.writeStartElement("PmtInfId");
			xsw.writeCharacters(tranlog.getRrn());
			xsw.writeEndElement();
			
			xsw.writeStartElement("PmtMtd");
			xsw.writeCharacters("TRF");
			xsw.writeEndElement();
			
			xsw.writeStartElement("NbOfTxs");
			xsw.writeCharacters("1");
			xsw.writeEndElement();
			
			xsw.writeStartElement("CtrlSum");
			xsw.writeCharacters(txnAmount.toPlainString());
			xsw.writeEndElement();

			xsw.writeStartElement("PmtTpInf");
			
			xsw.writeStartElement("InstrPrty");
			xsw.writeCharacters("NORM");
			xsw.writeEndElement();
			
			xsw.writeStartElement("LclInstrm");
			
			xsw.writeStartElement("Cd");
			xsw.writeCharacters("NEFT");
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // LclInstrm
			xsw.writeEndElement(); // PmtTpInf

			xsw.writeStartElement("ReqdExctnDt");
			xsw.writeCharacters(sdfDate.format(new Date()));
			xsw.writeEndElement();

			// Debtor
			xsw.writeStartElement("Dbtr");
			
			xsw.writeStartElement("Nm");
			xsw.writeCharacters(tranlog.getRemittorname());
			xsw.writeEndElement();
			
			xsw.writeStartElement("PstlAdr");
			
			xsw.writeStartElement("AdrLine");
			xsw.writeCharacters("3RD FLOOR, PHASE 2, PLOT NO-34");
			xsw.writeEndElement();
			
			xsw.writeStartElement("AdrLine");
			xsw.writeCharacters("SECTOR 44, GURGAON - 122003");
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // PstlAdr
			
			xsw.writeStartElement("Id");
			
			xsw.writeStartElement("OrgId");
			
			xsw.writeStartElement("BICOrBEI");
			xsw.writeCharacters("UTIB0000248");
			xsw.writeEndElement();
			
			xsw.writeEndElement();
			xsw.writeEndElement();
			xsw.writeEndElement(); // Dbtr

			// Debtor Account
			xsw.writeStartElement("DbtrAcct");
			
			xsw.writeStartElement("Id");
			
			xsw.writeStartElement("Othr");
			
			xsw.writeStartElement("Id");
			xsw.writeCharacters(tranlog.getCreditaccountnumber());
			xsw.writeEndElement(); // Id
			
			xsw.writeEndElement(); //Othr
			
			xsw.writeEndElement(); // Id
			
			xsw.writeStartElement("Ccy");
			xsw.writeCharacters("INR");
			xsw.writeEndElement();
			xsw.writeEndElement(); // DbtrAcct

			// Debtor Agent
			xsw.writeStartElement("DbtrAgt");
			xsw.writeStartElement("FinInstnId");
			
			xsw.writeStartElement("BIC");
			xsw.writeCharacters("UTIB0000131");
			xsw.writeEndElement();
			
			xsw.writeStartElement("ClrSysMmbId");
			
			xsw.writeStartElement("MmbId");
			xsw.writeCharacters("UTIB0000131");
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // ClrSysMmbId
			
			xsw.writeStartElement("Nm");
			xsw.writeCharacters("EKO INDIA FINANCIAL SERVICES PVT LTD");
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // FinInstnId
			xsw.writeEndElement(); // DbtrAgt

			// National Specific Section
			xsw.writeStartElement("NtnlSpcfc");
			
			xsw.writeStartElement("AddtnlRgnlDtl");
			
			xsw.writeStartElement("Code");
			xsw.writeCharacters("EXT_REF_REQD");
			xsw.writeEndElement();
			
			xsw.writeStartElement("Dtl");
			xsw.writeCharacters("1");
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // AddtnlRgnlDtl
			
			xsw.writeStartElement("AddtnlRgnlDtl");
			
			xsw.writeStartElement("Code");
			xsw.writeCharacters("PREBKD_FLG");
			xsw.writeEndElement();
			
			xsw.writeStartElement("Dtl");
			xsw.writeCharacters("2");
			xsw.writeEndElement(); 
			
			xsw.writeEndElement();
			xsw.writeEndElement(); // NtnlSpcfc

			// Credit Transfer Info
			xsw.writeStartElement("CdtTrfTxInf");
			
			xsw.writeStartElement("PmtId");
			
			xsw.writeStartElement("InstrId");
			xsw.writeCharacters(tranlog.getRrn());
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // PmtId
			
			xsw.writeStartElement("PmtTpInf");
			xsw.writeStartElement("InstrPrty");
			xsw.writeCharacters("NORM");
			xsw.writeEndElement();
			
			xsw.writeStartElement("LclInstrm");
			
			xsw.writeStartElement("Cd");
			xsw.writeCharacters("NEFT");
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // LclInstrm
			xsw.writeEndElement(); // PmtTpInf
			
			xsw.writeStartElement("Amt");
			
			xsw.writeStartElement("InstdAmt");
			xsw.writeAttribute("Ccy", "INR");
			xsw.writeCharacters(txnAmount.toPlainString());
			xsw.writeEndElement(); // InstdAmt
			xsw.writeEndElement(); // Amt

			// Creditor Agent
			xsw.writeStartElement("CdtrAgt");
			
			xsw.writeStartElement("FinInstnId");
			
			xsw.writeStartElement("BIC");
			xsw.writeCharacters(tranlog.getBeneifsc());
			xsw.writeEndElement();
			
			xsw.writeStartElement("ClrSysMmbId");
			xsw.writeStartElement("MmbId");
			xsw.writeCharacters(tranlog.getBeneifsc());
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // ClrSysMmbId
			
			xsw.writeStartElement("Nm");
			xsw.writeCharacters("IMPS");
			xsw.writeEndElement();
			
			xsw.writeStartElement("PstlAdr");
			
			xsw.writeStartElement("AdrLine");
			xsw.writeCharacters("PAYMENT SYSTEMS GROUP,STATE BANK GITC,CBD BELAPUR,NAVI MUMBAI,");
			xsw.writeEndElement();
			
			xsw.writeStartElement("AdrLine");
			xsw.writeCharacters("SBI CREDIT CARD NEFT");
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // PstlAdr
			xsw.writeEndElement(); // FinInstnId
			xsw.writeEndElement(); // CdtrAgt

			// Creditor
			xsw.writeStartElement("Cdtr");
			
			xsw.writeStartElement("Nm");
			xsw.writeCharacters("IMPS");
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // Cdtr

			// Creditor Account
			xsw.writeStartElement("CdtrAcct");
			
			xsw.writeStartElement("Id");
			
			xsw.writeStartElement("Othr");
			
			xsw.writeStartElement("Id");
			xsw.writeCharacters(tranlog.getBeneaccountnumber());
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // Othr
			
			xsw.writeEndElement(); // Id
			
			xsw.writeStartElement("Ccy");
			xsw.writeCharacters("INR");
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // CdtrAcct

			// Ultimate Creditor
			xsw.writeStartElement("UltmtCdtr");
			
			xsw.writeStartElement("Id");
			
			xsw.writeStartElement("OrgId");
			
			xsw.writeStartElement("BICOrBEI");
			
			xsw.writeCharacters(tranlog.getBeneifsc());
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // OrgId
			
			xsw.writeEndElement(); // Id

			xsw.writeEndElement(); // UltmtCdtr

			// Instructions
			xsw.writeStartElement("InstrForCdtrAgt");
			
			xsw.writeStartElement("Cd");
			xsw.writeCharacters("REQDT");
			xsw.writeEndElement();
			
			xsw.writeStartElement("InstrInf");
			xsw.writeCharacters(sdfDate.format(new Date()));
			xsw.writeEndElement();
			
			xsw.writeEndElement(); // InstrForCdtrAgt
			
			String remarks = "";
			remarks = tranlog.getRemarks();
			if (remarks == null)
				remarks = "";
			String s1 = "IMPS " + remarks;
			StringBuffer sb = new StringBuffer();
			sb.append(ISOUtil.strpad(s1, 35));
			sb.append(ISOUtil.strpad("IMPS", 35));
			
			if (tranlog.getRemittoraccountnumber() != null)
				sb.append(ISOUtil.strpad(tranlog.getRemittoraccountnumber(), 35));
			else
				sb.append(ISOUtil.strpad(" ", 35));
			if (tranlog.getRemittorname() != null)
				sb.append(ISOUtil
						.strpad(tranlog.getRemittorname().length() > 35 ? tranlog.getRemittorname().substring(0, 35)
								: tranlog.getRemittorname(), 35));
			if (tranlog.getRemmiterifsc() != null)
				sb.append(ISOUtil.strpad(tranlog.getRemmiterifsc(), 35));
			else
				sb.append(ISOUtil.strpad(" ", 35));

			xsw.writeStartElement("InstrForDbtrAgt");
			xsw.writeCharacters(sb.toString());
			xsw.writeEndElement();

			xsw.writeEndElement(); // CdtTrfTxInf
			
			xsw.writeEndElement(); // PmtInf
			
			xsw.writeEndElement(); // CstmrCdtTrfInitn
			
			xsw.writeEndElement(); // Document
			
			xsw.writeEndElement(); // HubPaymentMsgData
			
			xsw.writeEndDocument();

			xsw.flush();
			xsw.close();

			String xmlString = sw.toString();

			log.info("{}::{} POST EPH PAYMENT POSTING TO MQ DATA:{} ", impsReqTrace.apiName, impsReqTrace.txnId,
					xmlString);
			log.info("{}::{}  GSP SSL Enable :{} ", impsReqTrace.apiName, impsReqTrace.txnId, gspSSLEnabled);
			// Post to MQ
			if (gspSSLEnabled) {
				// If SSL is enabled, use JmsTemplate to send the message to MQ
				jmsTemplete.convertAndSend(quename, xmlString);
				log.info("{}::{} <<<<<<<<<<<<<<<<<<< PaymentPosting send Succesfully>>>>>>>>>>>>>>>>>>>>>>>>>",
						impsReqTrace.apiName, impsReqTrace.txnId);

			} else {
				// If SSL is not enabled, use the event producer to send the message to MQ
				eventProducer.sendEvent(xmlString);
			}
		} catch (Exception e) {
			log.error("{}::{} EXCEPTION WHILE EPH PAYMENT POSTING:{}", impsReqTrace.apiName, impsReqTrace.txnId, e.getMessage());
			impsReqTrace.contextMap.put("FAILUREMSG", e.getMessage());
		}
	}
	
}

