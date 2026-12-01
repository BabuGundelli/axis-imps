package olivecrypto.imps.efkon.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.axisbank.efkon.ProcessDataCIResponse;
import olivecrypto.imps.axisbank.efkon.ProcessDataCIResult;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.MoneyUtil;
import olivecrypto.imps.util.ReqTraceFields;

/*
 * This class is responsible for posting payment details to Efkon system. 
 * It creates a SOAP request with the transaction details and sends it to the Efkon endpoint. 
 * The response from Efkon is then parsed and logged for further processing.
 */
@Service
@Slf4j
public class EfkonPaymentPosting {
	
	private WebClient webClient;
    private PropertyService propertyService;
	private RestTemplate restTemplate;

	public EfkonPaymentPosting(PropertyService propertyService, @Qualifier("efkonRestTemplate") RestTemplate restTemplate, @Qualifier("efkonWebClient") WebClient webClient) {
		this.propertyService = propertyService;
		this.webClient=webClient;
		this.restTemplate=restTemplate;
	}
	/*
	 *  This method is the entry point for posting payment details to Efkon. 
	 *  It constructs the SOAP request and sends it to the Efkon endpoint.
	 */
	public int efkonPaymentPosting(P2AOutwardRequest req) {
		try {
			String action = propertyService.findBySourceAndPropertyName("efkon","efkon.action.url").getPropertyValue();
			String data = createSOAPRequest(req);
			log.info("{}::{} Payment Posting Request Efkon {}", req.reqTrace.txnId,req.reqTrace.apiName, data);
			requestToHost(data, action, req);
		} catch (Exception e) {
			log.error("{}::{} exception while ekon payment posting {}", req.reqTrace.txnId, req.reqTrace.apiName, e);
			req.reqTrace.contextMap.put("FAILUREMSG", e.getMessage());
		}
		return 0;
	}

	/*
	 * This method constructs the SOAP request XML by creating a SOAP message and populating it with the necessary transaction details extracted from the TranLog object.
	 */
	private String createSOAPRequest(P2AOutwardRequest req) throws Exception {
	    TranLog tranLog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);

	    MessageFactory messageFactory = MessageFactory.newInstance();
	    SOAPMessage soapMessage = messageFactory.createMessage();
	    SOAPPart soapPart = soapMessage.getSOAPPart();
	    SOAPEnvelope envelope = soapPart.getEnvelope();

	    envelope.addNamespaceDeclaration("trn", "trnIMPS");
	    envelope.addNamespaceDeclaration("tem", "temIMPS");

	    SOAPBody soapBody = envelope.getBody();
	    writeSoapBody(soapBody, tranLog, req);

	    soapMessage.saveChanges();

	    ByteArrayOutputStream bos = new ByteArrayOutputStream();
	    soapMessage.writeTo(bos);
	    soapMessage.writeTo(System.out); // optional print
	    return bos.toString();
	}
	/*
	 * This method constructs the SOAP body with the necessary transaction details extracted from the TranLog object.
	 */
	private void writeSoapBody(SOAPBody soapBody, TranLog tranLog, P2AOutwardRequest req) throws Exception {
	    Date d = new Date();
	    SimpleDateFormat sdfDate = new SimpleDateFormat("yyyyMMdd");
	    SimpleDateFormat sdfDate2 = new SimpleDateFormat("yyyy-MM-dd");
	    SimpleDateFormat sdfTime = new SimpleDateFormat("hh:mm:ss");

	    SOAPElement processDataCI = soapBody.addChildElement("ProcessDataCI", "tem");
	    SOAPElement objTRNREQ = processDataCI.addChildElement("objTRN_REQ", "trn");

	    addChild(objTRNREQ, "API_VERSION", propertyService.findBySourceAndPropertyName("efkon","efkon.posting.version").getPropertyValue());
	    addChild(objTRNREQ, "BANK_ID", propertyService.findBySourceAndPropertyName("efkon","efkon.posting.bankId").getPropertyValue());
	    addChild(objTRNREQ, "LOCALE_ID", propertyService.findBySourceAndPropertyName("efkon","efkon.posting.localId").getPropertyValue());
	    addChild(objTRNREQ, "CHANNEL_ID", propertyService.findBySourceAndPropertyName("efkon","efkon.posting.ChannelId").getPropertyValue());
	    addChild(objTRNREQ, "DEVICE_ID", propertyService.findBySourceAndPropertyName("efkon","efkon.posting.deviceId").getPropertyValue());
	    addChild(objTRNREQ, "VIRTUAL_ACCNT", tranLog.getBeneaccountnumber());
	    addChild(objTRNREQ, "TXN_TYPE", propertyService.findBySourceAndPropertyName("efkon","efkon.posting.type").getPropertyValue());
	    addChild(objTRNREQ, "TXN_SUB_TYPE", propertyService.findBySourceAndPropertyName("efkon","efkon.posting.subtype").getPropertyValue());

	    addChild(objTRNREQ, "TRANSMISSION_DATE", sdfDate2.format(d) + "T" + sdfTime.format(d));
	    addChild(objTRNREQ, "STAN", tranLog.getRrn());
	    addChild(objTRNREQ, "TXN_DATE", sdfDate.format(d));
	    addChild(objTRNREQ, "TXN_TIME", sdfTime.format(d));
	    addChild(objTRNREQ, "Amount", MoneyUtil.formatAmount(tranLog.getAmount().intValue() / 100.0D + ""));
	    addChild(objTRNREQ, "Currency", "INR");
	    addChild(objTRNREQ, "UTR", tranLog.getRrn());
	    addChild(objTRNREQ, "Sender_Name", tranLog.getRemittorname());
	    addChild(objTRNREQ, "Sender_IFSC", tranLog.getRemittormmid());
	    addChild(objTRNREQ, "Bene_IFSC", tranLog.getBeneifsc());
	    addChild(objTRNREQ, "Bene_Account_number", tranLog.getRemittormmid());
	    addChild(objTRNREQ, "MSISDN", tranLog.getRrn());
	    addChild(objTRNREQ, "NEW_STATUS_CODE", "000");
	    addChild(objTRNREQ, "MODE_OF_OPERATION", "SYSTEM");
	    addChild(objTRNREQ, "RUN_MODE", "Real");
	    addChild(objTRNREQ, "USER_CREDENTIALS", "SELF");
	    addChild(objTRNREQ, "MAC", "SELF");
	    addChild(objTRNREQ, "CRPRT_CODE", propertyService.findBySourceAndPropertyName("efkon","efkon.cc.code").getPropertyValue());
	}

	private void addChild(SOAPElement parent, String name, String value) throws SOAPException {
	    SOAPElement child = parent.addChildElement(name, "trn");
	    child.addTextNode(value != null ? value : "");
	}

	/*
	 * This method reads the SOAP response from Efkon and extracts the relevant information to create a ProcessDataCIResponse object.
	 */
	public ProcessDataCIResponse readResponse(String respXml) throws Exception {

	    DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
	    factory.setNamespaceAware(true);

	    DocumentBuilder builder = factory.newDocumentBuilder();
	    Document doc = builder.parse(new ByteArrayInputStream(respXml.getBytes()));

	    NodeList resultNodes = doc.getElementsByTagNameNS("*", "ProcessDataCIResult");
	    if (resultNodes.getLength() == 0) return null;

	    Element resultElem = (Element) resultNodes.item(0);

	    ProcessDataCIResult result = new ProcessDataCIResult();
	    result.setBANKID(getText(resultElem, "BANK_ID"));
	    result.setCHANNELID(getText(resultElem, "CHANNEL_ID"));
	    result.setLOCALEID(getText(resultElem, "LOCALE_ID"));
	    result.setTRANSMISSIONDATE(getText(resultElem, "TRANSMISSION_DATE"));
	    result.setSTAN(getText(resultElem, "STAN"));
	    result.setTXNDATE(getText(resultElem, "TXN_DATE"));
	    result.setTXNTIME(getText(resultElem, "TXN_TIME"));
	    result.setRESPCODE(getText(resultElem, "RESP_CODE"));
	    result.setRESPDESC(getText(resultElem, "RESP_DESC"));
	    result.setTXNREFNO(getText(resultElem, "TXN_REF_NO"));
	    result.setADDITIONALDATA(getText(resultElem, "ADDITIONAL_DATA"));
	    result.setAPIVERSION(getText(resultElem, "API_VERSION"));

	    ProcessDataCIResponse finalResp = new ProcessDataCIResponse();
	    finalResp.setProcessDataCIResult(result);

	    return finalResp;
	}

	private String getText(Element parent, String tag) {
	    NodeList nodes = parent.getElementsByTagNameNS("*", tag);
	    if (nodes.getLength() > 0) {
	        return nodes.item(0).getTextContent();
	    }
	    return null;
	}
	
	// This method sends the SOAP request to the Efkon endpoint using either WebClient or RestTemplate based on the configuration. It also handles the response and any exceptions that may occur during the process.
	public void requestToHost(String reqXML, String action,P2AOutwardRequest req) {
		try {
			String url = propertyService.findBySourceAndPropertyName("efkon", "efkon.url").getPropertyValue();
			String efkonRestTemplateEnabled = propertyService.findBySourceAndPropertyName("efkon", "efkon.resttemplate.enabled").getPropertyValue();
			if (Boolean.parseBoolean(efkonRestTemplateEnabled)) {
				// If RestTemplate is enabled, use it to send the request
			    callByRestTemplate(reqXML, url, req,action);
			    return;
			}
			// Default to WebClient if RestTemplate is not enabled
			callByWebClient(reqXML, action, url, req);
		} catch (NumberFormatException e) {
			log.warn("{}::{} exception while parsing efkon response wait time::{}",req.reqTrace.apiName, req.reqTrace.txnId, e.getMessage());
		} catch (Exception e) {
			log.error("{}::{} exception while Account verification request to Efkon service details::{}", req.reqTrace.txnId,req.reqTrace.apiName, e);
		}
	}
    //post using webClient
	void callByWebClient(String reqXML, String action, String url, P2AOutwardRequest req)
			throws Exception {
		try {
			TranLog tranlog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			Long efkonResptimeWait = Long.parseLong(propertyService.findBySourceAndPropertyName("efkon", "efkon.response.wait.time").getPropertyValue());
			webClient.post().uri(url)
			                .header("SOAPAction", action).header("Content-Type", "text/xml; charset=utf-8")
					        .header("Accept", "text/xml")
					        .bodyValue(reqXML)
					        .retrieve()
					        .bodyToMono(String.class)
					        .timeout(Duration.ofSeconds(efkonResptimeWait))
					        .doOnNext(respXml -> {processEfkonResponse(req, tranlog, respXml);})
					        .doOnError(ex -> log.error("{}::{} Error sending Efkon request: {}", req.reqTrace.txnId,req.reqTrace.apiName, ex.getMessage()))
					        .subscribe();
		} catch (Exception e) {
			log.error("{}::{} exception while ekon payment posting :{}",req.reqTrace.txnId, req.reqTrace.apiName, e);
			req.reqTrace.contextMap.put("FAILUREMSG",  e.getMessage());
		}
	}

	void processEfkonResponse(P2AOutwardRequest req, TranLog tranlog, String respXml) {
		log.info("{}::{} Payment Posting Response Efkon {}", req.reqTrace.txnId, req.reqTrace.apiName, respXml);
		req.reqTrace.addNewEntry("EFKON_PAYMENTPOSTING_RESP");
		try {
		    ProcessDataCIResponse response = readResponse(respXml);
		    if (response != null && response.getProcessDataCIResult() != null) {
		        String respCode = response.getProcessDataCIResult().getRESPCODE();
		        log.info("{}::{} SOAP Response ForEfkon : {}", req.reqTrace.txnId, req.reqTrace.apiName, Log.toJson(response));
		        if (respCode != null) {
		            log.info("{}::{} efkon payment posting result code :{}",req.reqTrace.txnId, req.reqTrace.apiName, respCode);
		        }
		    }
		} catch (Exception ex) {
		    log.error("{}::{} Exception while parsing Efkon response: {}", req.reqTrace.txnId, req.reqTrace.apiName, ex.getMessage());
		}
	}
	
	// RestTemplate Posting 
		void callByRestTemplate(String reqXML, String url,P2AOutwardRequest req, String action) {
		    try {
		    	TranLog tranlog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		        HttpHeaders headers = new HttpHeaders();
		        headers.set("Content-Type", "text/xml; charset=utf-8");
		        headers.set("SOAPAction", action);
		        HttpEntity<String> requestEntity = new HttpEntity<>(reqXML, headers);
				ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity,String.class);
	            processEfkonResponse(req, tranlog, response.getBody().replaceAll("\\r?\\n", ""));
		    } catch (Exception e) {
		        log.error("Error calling EFKON host using RestTemplate", e);
		        throw new RuntimeException("EFKON RestTemplate call failed", e);
		    }
		}
}
