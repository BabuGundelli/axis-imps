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
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.reqpay.service.SMSSenderService;
import olivecrypto.imps.util.MoneyUtil;
import olivecrypto.imps.util.ReqTraceFields;
import pdac.ProcessDataCIResponse;
import pdci.ProcessDataCIResult;

@Service
@Slf4j
public class EfkonPaymentPosting {
	
	private WebClient webClient;
	private RestTemplate restTemplate;
    private PropertyService propertyService;
    PrepareAndSendRespPayService prepareAndSendRespPayService;
    SMSSenderService senderService;
    
	public EfkonPaymentPosting(PropertyService propertyService, @Qualifier("efkonRestTemplate") RestTemplate restTemplate, @Qualifier("efkonWebClient") WebClient webClient,
			PrepareAndSendRespPayService prepareAndSendRespPayService, SMSSenderService senderService) {
		this.propertyService = propertyService;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.senderService = senderService;
		this.restTemplate = restTemplate;
		this.webClient = webClient;
	}

	public int efkonPaymentPosting(String accountNumber,IMPSReqTrace impsReqTrace) {
		try {
			PropertyConfiguration efkonAction = propertyService.findBySourceAndPropertyName("efkon",
					"efkon.action.url");
			String action = efkonAction.getPropertyValue();
			PropertyConfiguration protocalEfkon = propertyService.findBySourceAndPropertyName("efkon",
					"efkon.protocal");
			String protocoltype = protocalEfkon.getPropertyValue();
			String data = createSOAPRequest(accountNumber,impsReqTrace);
			log.info("{}::{} Payment Posting Request Efkon {}", impsReqTrace.txnId,	impsReqTrace.apiName, data);
			log.info("{}::{} EFKON_url:{},ACTION:{},PROTOCOL:{}",impsReqTrace.txnId,impsReqTrace.apiName, action, protocoltype);
			requestToHost(data, action,impsReqTrace);
		} catch (Exception e) {
			log.error("{}::{} EXCEPTION WHILE EKON PAYMENT POSTING {}",impsReqTrace.txnId, impsReqTrace.apiName, e);
			impsReqTrace.contextMap.put("FAILUREMSG", e.getMessage());

		}
		return 0;
	}

	private String createSOAPRequest(String accountNumber,IMPSReqTrace impsReqTrace) throws Exception {
	    TranLog tranLog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);

	    MessageFactory messageFactory = MessageFactory.newInstance();
	    SOAPMessage soapMessage = messageFactory.createMessage();
	    SOAPPart soapPart = soapMessage.getSOAPPart();
	    SOAPEnvelope envelope = soapPart.getEnvelope();

	    envelope.addNamespaceDeclaration("trn", "trnIMPS");
	    envelope.addNamespaceDeclaration("tem", "temIMPS");

	    SOAPBody soapBody = envelope.getBody();
	    writeSoapBody(soapBody, tranLog, accountNumber);

	    soapMessage.saveChanges();

	    ByteArrayOutputStream bos = new ByteArrayOutputStream();
	    soapMessage.writeTo(bos);
	    soapMessage.writeTo(System.out); // optional print
	    return bos.toString();
	}

	private void writeSoapBody(SOAPBody soapBody, TranLog tranLog,String accountNumber) throws Exception {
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
	    addChild(objTRNREQ, "VIRTUAL_ACCNT", accountNumber);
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



	public ProcessDataCIResponse readResponse(String respXml) throws Exception {

	    DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
	    factory.setNamespaceAware(true);
	    factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
		factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
		factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
		factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
		factory.setExpandEntityReferences(false);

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


	void callByWebClient(String reqXML, String action, String url,IMPSReqTrace impsReqTrace)
			throws Exception {
		try {
			TranLog tranlog = (TranLog)impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			log.info("{}::{} SOAP Request ForEfkon : {}", impsReqTrace.txnId,impsReqTrace.apiName, reqXML);
			Long efkonResptimeWait = Long.parseLong(propertyService.findBySourceAndPropertyName("efkon", "efkon.response.wait.time").getPropertyValue());
			webClient.post()
	        .uri(url)
	        .header("SOAPAction", action)
	        .header("Content-Type", "text/xml; charset=utf-8")
	        .header("Accept", "text/xml")
	        .bodyValue(reqXML)
	        .retrieve()
	        .bodyToMono(String.class)
	        .timeout(Duration.ofSeconds(efkonResptimeWait))
	        .doOnNext(respXml -> {
	            processEfkonResponse(impsReqTrace, tranlog, respXml);
	        })
	        .doOnError(ex -> log.error("{}::{} Error sending Efkon request: {}",impsReqTrace.txnId, impsReqTrace.apiName, ex.getMessage()))
	        .subscribe();
		} catch (Exception e) {
			log.error("{}::{} EXCEPTION WHILE EKON PAYMENT POSTING::{}",impsReqTrace.txnId, impsReqTrace.apiName, e.getMessage());
			impsReqTrace.contextMap.put("FAILUREMSG",  e.getMessage());
		}
	}

	//Efkon Response
	void processEfkonResponse(IMPSReqTrace impsReqTrace, TranLog tranlog, String respXml) {
		log.info("{}::{} Payment Posting Response Efkon {}", impsReqTrace.txnId,impsReqTrace.apiName, respXml);
		impsReqTrace.addNewEntry("EFKON_PAYMENTPOSTING_COMPLETED");

		try {
		    ProcessDataCIResponse response = readResponse(respXml);
		    if (response != null && response.getProcessDataCIResult() != null) {
		        String respCode = response.getProcessDataCIResult().getRESPCODE();
		        if (respCode != null) {
		            log.info("{}::{} EKON PAYMENT POSTING result code >>> {}: {}",impsReqTrace.txnId, impsReqTrace.apiName, tranlog.getRrn(), respCode);
		        }
		    }
		} catch (Exception ex) {
		    log.error("{}::{} Exception while parsing Efkon response: {}", impsReqTrace.txnId,impsReqTrace.apiName, ex.getMessage(), ex);
		}
	}
	
	// RestTemplate Posting
	void callByRestTemplate(String reqXML, String url,String action,IMPSReqTrace impsReqTrace) {
	    try {
	    	TranLog tranlog = (TranLog)impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
	        HttpHeaders headers = new HttpHeaders();
	        headers.set("Content-Type", "text/xml; charset=utf-8");
	        headers.set("SOAPAction", action);

	        HttpEntity<String> requestEntity = new HttpEntity<>(reqXML, headers);

	        ResponseEntity<String> response = restTemplate.exchange(
	                url,
	                HttpMethod.POST,
	                requestEntity,
	                String.class
	        );
            processEfkonResponse(impsReqTrace, tranlog, response.getBody().replaceAll("\\r?\\n", ""));
	    } catch (Exception e) {
	        log.error("Error calling EFKON host using RestTemplate", e);
	        throw new RuntimeException("EFKON RestTemplate call failed", e);
	    }
	}
	// Verify for request posting with webclient or restTemplate
	public void requestToHost(String reqXML, String action,IMPSReqTrace impsReqTrace) {
		try {
			PropertyConfiguration efkonurl = propertyService.findBySourceAndPropertyName("efkon", "efkon.url");
			String url = efkonurl.getPropertyValue();
			String efkonRestTemplateEnabled = propertyService.findBySourceAndPropertyName("efkon", "efkon.resttemplate.enabled").getPropertyValue();
			if ("true".equalsIgnoreCase(efkonRestTemplateEnabled)) {
				 callByRestTemplate(reqXML, url,action,impsReqTrace);
				 return;
			}
			callByWebClient(reqXML, action, url,impsReqTrace);
		} catch (NumberFormatException e) {
			log.error("{}::{} exception while parsing efkon response wait time::{}",impsReqTrace.apiName, impsReqTrace.txnId, e.getMessage());
		} catch (Exception e) {
			log.error("{}::{} exception while Account verification request to Efkon service details::{}",impsReqTrace.txnId,impsReqTrace.apiName, e.getMessage());
		}
	}
}
