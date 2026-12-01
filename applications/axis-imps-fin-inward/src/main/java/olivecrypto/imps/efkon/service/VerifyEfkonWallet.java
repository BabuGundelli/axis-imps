package olivecrypto.imps.efkon.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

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
import jakarta.xml.soap.MimeHeaders;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPHeader;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import lombok.extern.slf4j.Slf4j;
import ns3.AccValidationDetailRecord;
import ns3.AccValidationDetailResponse;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.MoneyUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class VerifyEfkonWallet {

	private WebClient webClient;
	private RestTemplate restTemplate;
	PropertyService propertyService;
	

	public VerifyEfkonWallet(PropertyService propertyService, @Qualifier("efkonRestTemplate") RestTemplate restTemplate, @Qualifier("efkonWebClient") WebClient webClient) {
		this.propertyService = propertyService;
		this.restTemplate = restTemplate;
		this.webClient = webClient;
	}
		// Efkon Account Verification using SOAP request
	public String efkonWalletValidation(IMPSReqTrace impsReqTrace) throws IMPSException {
		try {
			String rc=propertyService.findBySourceAndPropertyName("efkon", "efkon.verification.rc").getPropertyValue();
			TranLog tranlog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			PropertyConfiguration actionEfkon = propertyService.findBySourceAndPropertyName("efkon",
					"efkon.verification.action.url");
			PropertyConfiguration protocalEfkon = propertyService.findBySourceAndPropertyName("efkon",
					"efkon.protocal");
			String action = actionEfkon.getPropertyValue();
			String protocoltype = protocalEfkon.getPropertyValue();
			
			String data = createSOAPRequest(tranlog, impsReqTrace);
			log.info("{}::{} Verification Request Sending to EFKON :{}", impsReqTrace.txnId, impsReqTrace.apiName,data);
			String respXml = requestToHost(data, action, protocoltype, impsReqTrace);
			log.info("{}::{} Verification Response from EFKON :{}", impsReqTrace.txnId, impsReqTrace.apiName, respXml);			
            if(respXml==null) {
    			log.info("{}::{} Verification Response from EFKON :{}", impsReqTrace.txnId, impsReqTrace.apiName, respXml);
				throw new IMPSException(rc, "EFKON NULL RESPONSE");
            }
			AccValidationDetailResponse response = readResponse(respXml);

			if (response != null) {
				var respCode = response.getErrCode();
				log.info("{}::{} EKON VERIFICAITON the result code :{} for  RRN :{}", impsReqTrace.txnId,impsReqTrace.apiName,respCode, tranlog.getRrn());
				 rc = translateResponseCode(respCode);
				 if("00".equals(rc)) {
					 return ResultCode.TXN_SUCESS;
				 }
				 throw new IMPSException(rc, "EFKON VERIFICATION FAILED");
			} else {
				log.info("{}::{} EKON VERIFICAITON the response :{} for RRN :{}", impsReqTrace.txnId,
						impsReqTrace.apiName, tranlog.getRrn(), response);
				throw new IMPSException(rc, "EFKON VERIFICATION FAILED");
			}
		}  catch(IMPSException e) {
			throw e;
		}
		catch (Exception e) {
			log.error("EXCEPTION WHILE EFKON VERIFICATION {}", e);
			return ResultCode.SYSTEM_MALFUNCTION;
		}
	}
	// Efkon Response code convertion
	private String translateResponseCode(String code) {

		if (code.equals("000"))
			return "00";
		else if (code.equals("501"))
			return "M5";
		else if (code.equals("502"))
			return "M1";
		else if (code.equals("503"))
			return "M1";
		else if (code.equals("504"))
			return "M1";
		else if (code.equals("505"))
			return "M2";
		else if (code.equals("507"))
			return "M2";
		return "91";
	}

	private String createSOAPRequest(TranLog tranlog, IMPSReqTrace impsReqTrace) throws Exception {
		try {
			MessageFactory messageFactory = MessageFactory.newInstance();
			SOAPMessage soapMessage = messageFactory.createMessage();
			SOAPPart soapPart = soapMessage.getSOAPPart();

			String namespace = "axis";
			String namespaceURI = "http://www.axisbank.com";

			SOAPEnvelope envelope = soapPart.getEnvelope();
			envelope.addNamespaceDeclaration(namespace, namespaceURI);
			SOAPHeader soapHeader = envelope.getHeader();
			writeHeaders(soapHeader, tranlog);
			SOAPBody soapBody = envelope.getBody();
			writeSoapBody(soapBody, tranlog, namespace, namespaceURI);
			MimeHeaders headers = soapMessage.getMimeHeaders();
			headers.addHeader("SoapAction", "http://tempuri.org/IEEPH/ProcessEPHAV");
			soapMessage.saveChanges();
			soapMessage.writeTo(System.out);
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			soapMessage.writeTo(bos);
			return bos.toString(StandardCharsets.UTF_8);

		} catch (Exception e) {
			log.error("{}::{} Exception at efkon details::{}", impsReqTrace.apiName, impsReqTrace.txnId, e);
			return null;
		}
	}

	public AccValidationDetailResponse readResponse(String respXml) throws Exception {

	    DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
	    dbFactory.setNamespaceAware(true);

	    // Secure XML parsing
	    dbFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
	    dbFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
	    dbFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
	    dbFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
	    dbFactory.setExpandEntityReferences(false);

	    DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
	    Document doc = dBuilder.parse(
	            new ByteArrayInputStream(respXml.getBytes(StandardCharsets.UTF_8))
	    );

	    doc.getDocumentElement().normalize();

	    // Read AccValidationDetailResponse
	    NodeList respNodes = doc.getElementsByTagNameNS("*", "AccValidationDetailResponse");
	    if (respNodes.getLength() == 0) {
	        return null;
	    }

	    Element respElem = (Element) respNodes.item(0);

	    AccValidationDetailResponse response = new AccValidationDetailResponse();
	    response.setErrCode(getText(respElem, "errCode"));
	    response.setErrDesc(getText(respElem, "errDesc"));

	    // Read AccValidationDetailRecord
	    NodeList recordNodes = respElem.getElementsByTagNameNS("*", "AccValidationDetailRecord");
	    if (recordNodes.getLength() > 0) {
	        Element recordElem = (Element) recordNodes.item(0);

	        AccValidationDetailRecord record = new AccValidationDetailRecord();
	        record.setAccountNumber(getText(recordElem, "AccountNumber"));
	        record.setCustomerName(getText(recordElem, "CustomerName"));
//	        record.setAmount(getText(recordElem, "Amount"));

	        response.setAccValidationDetailRecord(record);
	    }

	    return response;
	}


	private String getText(Element parent, String tag) {
		NodeList nodes = parent.getElementsByTagNameNS("*", tag);
		if (nodes.getLength() > 0) {
			return nodes.item(0).getTextContent();
		}
		return null;
	}

	private void writeHeaders(SOAPHeader soapHeader, TranLog tranLog) throws SOAPException {
		PropertyConfiguration efkonChannelId = propertyService.findBySourceAndPropertyName("efkon",
				"efkon.verification.channelId");
		PropertyConfiguration efkonServiceRequestId = propertyService.findBySourceAndPropertyName("efkon",
				"efkon.requestId");
		PropertyConfiguration efkonVersion = propertyService.findBySourceAndPropertyName("efkon",
				"efkon.verification.version");
		String namespaceURI = "http://www.axisbank.com";
		String prefix = "axis";
		SOAPElement subHeaderElem = soapHeader.addChildElement("subHeader", prefix, namespaceURI);
		SOAPElement requestUUIDElem = subHeaderElem.addChildElement("RequestUUID", prefix, namespaceURI);
		requestUUIDElem.addTextNode(tranLog.getRrn());
		SOAPElement serviceRequestIdElem = subHeaderElem.addChildElement("ServiceRequestId", prefix, namespaceURI);
		serviceRequestIdElem.addTextNode(efkonServiceRequestId.getPropertyValue());
		SOAPElement serviceRequestVersionElem = subHeaderElem.addChildElement("ServiceRequestVersion", prefix,
				namespaceURI);
		serviceRequestVersionElem.addTextNode(efkonVersion.getPropertyValue());
		SOAPElement channelIdElem = subHeaderElem.addChildElement("ChannelId", prefix, namespaceURI);
		channelIdElem.addTextNode(efkonChannelId.getPropertyValue());
	}

	private void writeSoapBody(SOAPBody soapBody, TranLog tranlog, String namespace, String namespaceURI)
			throws SOAPException {
		SOAPElement accValidationRequest = soapBody.addChildElement("AccValidationDetailRequest", namespace);
		SOAPElement accountNumber = accValidationRequest.addChildElement("AccountNumber", namespace);
		accountNumber.addTextNode(tranlog.getBeneaccountnumber());
		SOAPElement amount = accValidationRequest.addChildElement("Amount", namespace);
		String formattedAmount = MoneyUtil.formatAmount((tranlog.getAmount().intValue() / 100.0D) + "");
		amount.addTextNode(formattedAmount);
	}

	String callByWebClient(String reqXML, String action, String url, Long efkonResptimeWait, IMPSReqTrace impsReqTrace)
			throws Exception {
		try {
			String response = webClient.post().uri(url).header("Content-Type", "text/xml; charset=utf-8")
					.header("SOAPAction", action).bodyValue(reqXML).retrieve().bodyToMono(String.class)
					.timeout(Duration.ofSeconds(efkonResptimeWait)).block();
			return response;
		} catch (Exception e) {
			log.error("{}::{} exception while Account verification request to Efkon service details::{}",
					impsReqTrace.txnId, impsReqTrace.apiName, e.getMessage());
			return null;
		}
	}

	String callByRestTemplate(String reqXML, String url, String action) {
	    try {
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

	        return response.getBody().replaceAll("\\r?\\n", "");

	    } catch (Exception e) {
	        log.error("Error calling EFKON host using RestTemplate", e);
	        throw new RuntimeException("EFKON RestTemplate call failed", e);
	    }
	}
	
	public String requestToHost(String reqXML, String action, String protocoltype, IMPSReqTrace impsReqTrace) {
		try {
			String url = propertyService.findBySourceAndPropertyName("efkon", "efkon.url").getPropertyValue();
			Long efkonResptimeWait = Long.parseLong(propertyService.findBySourceAndPropertyName("efkon", "efkon.response.wait.time").getPropertyValue());
			String efkonRestTemplateEnabled = propertyService.findBySourceAndPropertyName("efkon", "efkon.resttemplate.enabled").getPropertyValue();
			if ("true".equalsIgnoreCase(efkonRestTemplateEnabled)) {
				return callByRestTemplate(reqXML, url, action);
			} else {
				return callByWebClient(reqXML, action, url, efkonResptimeWait, impsReqTrace);
			}
		} catch (NumberFormatException e) {
			log.error("{}::{} exception while parsing efkon response wait time::{}", impsReqTrace.txnId,
					impsReqTrace.apiName, e.getMessage());
		} catch (Exception e) {
			log.error("{}::{} exception while Account verification request to Efkon service details::{}", impsReqTrace.txnId,
					impsReqTrace.apiName, e.getMessage());
		}
		return null;
	}
}
