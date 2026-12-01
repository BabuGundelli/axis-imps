package olivecrypto.imps.fitjee.service;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.MimeHeaders;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.MerchantPaymentStatusService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.Customer;
import olivecrypto.imps.domain.CustomerAccountInfo;
import olivecrypto.imps.domain.MerchantPaymentStatus;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Component
@Scope("prototype")
@Slf4j
public class FitVerification {

	MerchantPaymentStatusService merchantPaymentStatusService;
	private final ImpsProperties impsProperties;
	PropertyService propertyService;

	public FitVerification(ImpsProperties impsProperties, MerchantPaymentStatusService merchantPaymentStatusService,
			PropertyService propertyService) {
		this.impsProperties = impsProperties;
		this.propertyService = propertyService;
		this.merchantPaymentStatusService = merchantPaymentStatusService;
	}

	public int processFitVerificationRequest(IMPSReqTrace impsReqTrace) {

		TranLog tranlog = (TranLog) impsReqTrace.contextMap.get("TRANLOG");
		MerchantPaymentStatus mp = null;
		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
		Date d = new Date();
		mp = new MerchantPaymentStatus();
		String PolicyNo = tranlog.getRemarks();
		String TransExeDate = sdf1.format(d);
		String PolicyPremium = (tranlog.getAmount().intValue() / 100) + "";
		mp.setPolicyamount(PolicyPremium);
		mp.setInstalmentno(PolicyNo);
		mp.setTransexedate(TransExeDate);
		mp.setRequestid(tranlog.getRequestid());
		mp.setRrn(tranlog.getRrn());
		mp.setTxndate(new Date());
		mp.setId(1L);
		this.merchantPaymentStatusService.save(mp);
		try {
			SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
			SOAPConnection soapConnection = soapConnectionFactory.createConnection();
			PropertyConfiguration propertyConfiguration1 = propertyService.findBySourceAndPropertyName("fitjee",
					"fitserveruri");
			String serverURI = propertyConfiguration1.getPropertyValue();
			PropertyConfiguration propertyConfiguration2 = propertyService.findBySourceAndPropertyName("fitjee",
					"fitjeeurl");
			String url = propertyConfiguration2.getPropertyValue();
			PropertyConfiguration propertyConfiguration3 = propertyService.findBySourceAndPropertyName("fitjee",
					"fitjeeaction");
			String soapAction = propertyConfiguration3.getPropertyValue();
			impsReqTrace.contextMap.put("SERVERURI", serverURI);
			log.info("{} :: {} Loaded FITJEE Properties: serverURI={}, url={}, soapAction={}", impsReqTrace.txnId,impsReqTrace.apiName, serverURI, url, soapAction);
			SOAPMessage soapResponse = soapConnection.call(createValidationSOAPRequest(soapAction, tranlog, impsReqTrace), url);
			printSOAPResponse(soapResponse, impsReqTrace);
			return readResponse(soapResponse, impsReqTrace, tranlog, mp);
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing FITJEE Validation request: {}", impsReqTrace.txnId,
					impsReqTrace.apiName, e.getMessage(), e);
			impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
			impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.ISSUER_INOPERATIVE);
			return 0;
		}
	}
	public SOAPMessage createValidationSOAPRequest(String soapAction, TranLog tranLog, IMPSReqTrace impsReqTrace)
			throws Exception {
		try {
			SOAPMessage soapMessage = null;
			log.info("{} :: {} Preparing validation SOAP Request ", impsReqTrace.txnId, impsReqTrace.apiName);
			MessageFactory messageFactory = MessageFactory.newInstance();
			soapMessage = messageFactory.createMessage();
			SOAPPart soapPart = soapMessage.getSOAPPart();
			String serverURI = (String) impsReqTrace.contextMap.get("SERVERURI");
			SOAPEnvelope envelope = soapPart.getEnvelope();
			envelope.addNamespaceDeclaration("imp", serverURI);
			SOAPBody soapBody = envelope.getBody();
			SOAPElement soapBodyElem = soapBody.addChildElement("IMPSValidationService", "imp");
			SOAPElement soapBodyElem1 = soapBodyElem.addChildElement("TxnID", "imp");
			soapBodyElem1.addTextNode(tranLog.getRrn());
			SOAPElement soapBodyElem2 = soapBodyElem.addChildElement("AccountNo", "imp");
			soapBodyElem2.addTextNode(tranLog.getBeneaccountnumber());
			SOAPElement soapBodyElem3 = soapBodyElem.addChildElement("Amount", "imp");
			String txnAmount = (tranLog.getAmount().intValue() / 100) + "";
			soapBodyElem3.addTextNode(txnAmount);
			SOAPElement soapBodyElem4 = soapBodyElem.addChildElement("Remarks", "imp");
			String remarks = tranLog.getRemarks()!=null ? tranLog.getRemarks() : impsProperties.note(); 
			soapBodyElem4.addTextNode(remarks);
			SOAPElement soapBodyElem5 = soapBodyElem.addChildElement("ReqDateTime", "imp");
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
			String date = sdf.format(new Date());
			soapBodyElem5.addTextNode(date);
			SOAPElement soapBodyElem6 = soapBodyElem.addChildElement("Passcode", "imp");
			soapBodyElem6.addTextNode("adkfplj.o1a5a.t&5fy");
			MimeHeaders headers = soapMessage.getMimeHeaders();
			headers.addHeader("SOAPAction", soapAction);
			soapMessage.saveChanges();
			soapMessage.writeTo(System.out);
			impsReqTrace.addNewEntry("SOAP_VALIDATION_REQUEST_CREATED");
			log.info("{} :: {}  SOAP Validation Request created successfully  {}", impsReqTrace.txnId,impsReqTrace.apiName, soapMessage);
			return soapMessage;

		} catch (Exception e) {
			log.error("{}::{} Error while creating Validation SOAP Request :{}", impsReqTrace.txnId, impsReqTrace.apiName,e);
			impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
			return null;
		}
	}

	public int readResponse(SOAPMessage soapResponse, IMPSReqTrace impsReqTrace, TranLog tranlog,
			MerchantPaymentStatus mp) throws SOAPException {
		SOAPBody soapBody = soapResponse.getSOAPBody();
		NodeList nlist = soapBody.getElementsByTagName("IMPSValidationServiceResponse");
		if (nlist.getLength() == 0) {
			log.error("{}::{} No IMPSValidationServiceResponse found", impsReqTrace.txnId, impsReqTrace.apiName);
			return 0;
		}

		Customer customer = new Customer();
		customer.setName("FITJEE");

		CustomerAccountInfo ci = new CustomerAccountInfo();
		ci.setAccountNumber(tranlog.getBeneaccountnumber());

		impsReqTrace.contextMap.put("BENE_CUSTOMER", customer);
		impsReqTrace.contextMap.put("BENE_CUSTOMER_ACCOUNT_INFO", ci);

		Element responseElem = (Element) nlist.item(0);

		NodeList resultNodes = responseElem.getElementsByTagName("IMPSValidationServiceResult");
		if (resultNodes.getLength() == 0) {
			log.error("{} :: {} No IMPSValidationServiceResult found", impsReqTrace.txnId, impsReqTrace.apiName);
			return 0;
		}

		Element resultElem = (Element) resultNodes.item(0);
		String respCode = null;
		NodeList responseNodes = resultElem.getElementsByTagName("Response");
		if (responseNodes.getLength() > 0) {
			respCode = responseNodes.item(0).getTextContent().trim();
		}

		log.info("{} :: {} Validation Response: {}", impsReqTrace.txnId, impsReqTrace.apiName, respCode);

		if (respCode != null) {
			if (!"Y".equals(respCode)) {
				impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.INVALID_MAS);
				mp.setStatus("F");
				return 0;
			}
		} else {
			impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.ISSUER_INOPERATIVE);
			return 0;
		}
		if (mp != null)
			merchantPaymentStatusService.save(mp);
//    TODO: add update here
		if (mp != null)
			impsReqTrace.contextMap.put(ReqTraceFields.MERCHANTPAYMENTSTATUS, mp);
		return 1;
	}

	private void printSOAPResponse(SOAPMessage soapResponse, IMPSReqTrace impsReqTrace) {
		try {
			ByteArrayOutputStream out = new ByteArrayOutputStream();
			soapResponse.writeTo(out);
			String soapResponseString = out.toString(StandardCharsets.UTF_8);
			log.info("{}::{} SOAP Response Message {} :", impsReqTrace.txnId, impsReqTrace.apiName,soapResponseString);
		} catch (Exception e) {
			log.error("{}::{} Error while printing SOAP Response error:{} ", impsReqTrace.txnId, impsReqTrace.apiName, e);
			impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
}
