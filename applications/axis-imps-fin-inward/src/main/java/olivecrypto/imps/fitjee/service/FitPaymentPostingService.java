package olivecrypto.imps.fitjee.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.stereotype.Service;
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
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class FitPaymentPostingService {

 
  PropertyService propertyService;
  
  public FitPaymentPostingService(PropertyService propertyService) {
	  this.propertyService = propertyService;
  }
  
	public int processFitPaymentPosting(IMPSReqTrace impsReqTrace) {
		TranLog tranLog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		String rc = (String) impsReqTrace.contextMap.get(ReqTraceFields.RC);
		if (tranLog == null || rc == null) {
			log.warn("{} :: {} Either tranLog or RC is null tranLog {} rc {}", impsReqTrace.txnId, impsReqTrace.apiName,
					tranLog, rc);
			return -1;
		}
		SOAPConnection soapConnection = null;
		try {
			SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
			soapConnection = soapConnectionFactory.createConnection();
			PropertyConfiguration propertyConfiguration1 = propertyService.findBySourceAndPropertyName("fitjee",
					"fitserveruri");
			String serverURI = propertyConfiguration1.getPropertyValue();
			PropertyConfiguration propertyConfiguration2 = propertyService.findBySourceAndPropertyName("fitjee",
					"fitjeeurl");
			String url = propertyConfiguration2.getPropertyValue();
			PropertyConfiguration propertyConfiguration3 = propertyService.findBySourceAndPropertyName("fitjee",
					"fitjeeaction");
			String soapAction = propertyConfiguration3.getPropertyValue();
			log.info("{} :: {} url {}  soap action {} ", impsReqTrace.txnId, impsReqTrace.apiName, url, soapAction);
			impsReqTrace.addNewEntry("FITJEE_PAYMENTPOSTING_REQ");
			SOAPMessage soapResponse = soapConnection
					.call(createConfirmationSOAPRequest(soapAction, tranLog, serverURI, impsReqTrace), url);
			if (soapResponse == null) {
				log.error("{} :: {} SOAP response is null {} ", impsReqTrace.txnId, impsReqTrace.apiName, soapResponse);
				return -1;
			}
			printSOAPResponse(soapResponse, impsReqTrace);
			impsReqTrace.addNewEntry("FITJEE_PAYMENTPOSTING_RESPONSE");

			soapConnection.close();
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing soap ", impsReqTrace.txnId, impsReqTrace.apiName, e);
		}
		finally {
			try {
				if (soapConnection != null) {
					soapConnection.close();
				}
			} catch (SOAPException e) {
				log.error("{} :: {} Exception while closing soap connection ", impsReqTrace.txnId,
						impsReqTrace.apiName, e);
			}
		}
		return 1;
	}
  
  SOAPMessage createConfirmationSOAPRequest(String soapAction, TranLog tranLog,String serverURI,IMPSReqTrace impsReqTrace) throws SOAPException, IOException {
	
	  SOAPMessage soapMessage =null;
	try { 
	log.info("{} :: {} Preparing SOAP Request ", impsReqTrace.txnId, impsReqTrace.apiName);
	MessageFactory messageFactory = MessageFactory.newInstance();
	soapMessage = messageFactory.createMessage();
    SOAPPart soapPart = soapMessage.getSOAPPart();
    SOAPEnvelope envelope = soapPart.getEnvelope();
    envelope.addNamespaceDeclaration("imp", serverURI);
    SOAPBody soapBody = envelope.getBody();
    SOAPElement soapBodyElem = soapBody.addChildElement("IMPSConfirmationService", "imp");
    SOAPElement soapBodyElem1 = soapBodyElem.addChildElement("TxnID", "imp");
    soapBodyElem1.addTextNode(tranLog.getRrn());
    SOAPElement soapBodyElem2 = soapBodyElem.addChildElement("TxnNo", "imp");
    soapBodyElem2.addTextNode(tranLog.getRrn());
    SOAPElement soapBodyElem3 = soapBodyElem.addChildElement("AccountNo", "imp");
    soapBodyElem3.addTextNode(tranLog.getBeneaccountnumber());
    SOAPElement soapBodyElem4 = soapBodyElem.addChildElement("Amount", "imp");
    String txnAmount = (tranLog.getAmount().intValue() / 100) + "";
    soapBodyElem4.addTextNode(txnAmount);
    SOAPElement soapBodyElem5 = soapBodyElem.addChildElement("Remarks", "imp");
    soapBodyElem5.addTextNode(tranLog.getRemarks());
    SOAPElement soapBodyElem6 = soapBodyElem.addChildElement("ReqDateTime", "imp");
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
    String date = sdf.format(new Date());
    soapBodyElem6.addTextNode(date);
    SOAPElement soapBodyElem7 = soapBodyElem.addChildElement("Response", "imp");
    soapBodyElem7.addTextNode("Response");
    SOAPElement soapBodyElem8 = soapBodyElem.addChildElement("Passcode", "imp");
    soapBodyElem8.addTextNode("adkfplj.o1a5a.t&5fy");
    MimeHeaders headers = soapMessage.getMimeHeaders();
    headers.addHeader("SOAPAction", soapAction);
    soapMessage.saveChanges();
    log.info("{} :: {}  SOAP Request created successfully  {}",impsReqTrace.txnId,impsReqTrace.apiName, soapMessage);
    return soapMessage;
	}catch (Exception e) {
		log.error("{} :: {} Error while creating SOAP Request {} ",impsReqTrace.txnId,impsReqTrace.apiName,e);
		return null;
	
	}
  }
  
  private void printSOAPResponse(SOAPMessage soapResponse, IMPSReqTrace impsReqTrace) {
	    try {
	        log.info("{} :: {} Started printing SOAP Response", impsReqTrace.txnId, impsReqTrace.apiName);
	        ByteArrayOutputStream out = new ByteArrayOutputStream();
	        soapResponse.writeTo(out);
	        String soapResp= out.toString(StandardCharsets.UTF_8);
	        readResponse(soapResp);
	        log.info("{} :: {} SOAP Response Message {} :",  impsReqTrace.txnId, impsReqTrace.apiName, soapResp);
	    } catch (Exception e) {
	        log.error("{} :: {} Error while printing SOAP Response ",  impsReqTrace.txnId, impsReqTrace.apiName, e);
	    }
	}
  public void readResponse(String respXml) throws Exception {

      MessageFactory mf = MessageFactory.newInstance();
      SOAPMessage soapMessage = mf.createMessage(
              new MimeHeaders(),
              new ByteArrayInputStream(respXml.getBytes(StandardCharsets.UTF_8))
      );
      SOAPBody soapBody = soapMessage.getSOAPBody();

      NodeList responseNodes = soapBody.getElementsByTagNameNS("*", "IMPSConfirmationServiceResponse");
      if (responseNodes.getLength() == 0) {
          log.error("No IMPSConfirmationServiceResponse element found!");
          return;
      }

      Element responseElem = (Element) responseNodes.item(0);

      NodeList resultNodes = responseElem.getElementsByTagNameNS("*", "IMPSConfirmationServiceResult");
      if (resultNodes.getLength() == 0) {
          log.error("No IMPSConfirmationServiceResult element found!");
          return;
      }
      Element resultElem = (Element) resultNodes.item(0);
      String txnId = getTagValue(resultElem, "TxnID");
      String txnNo = getTagValue(resultElem, "TxnNo");
      String accountNo = getTagValue(resultElem, "AccountNo");
      String amount = getTagValue(resultElem, "Amount");
      String remarks = getTagValue(resultElem, "Remarks");
      String response = getTagValue(resultElem, "Response");
      String reqDateTime = getTagValue(resultElem, "ReqDateTime");
      log.info("TxnID: {},TxnNo: {},AccountNo: {}, Amount: {}, Remarks: {},Response: {},ReqDateTime: {}", txnId, txnNo, accountNo, amount, remarks, response, reqDateTime);
  }

  private static String getTagValue(Element parent, String tagName) {
      NodeList list = parent.getElementsByTagNameNS("*", tagName);
      if (list.getLength() > 0 && list.item(0) != null) {
          return list.item(0).getTextContent().trim();
      }
      return null;
  }
  
}
