package olivecrypto.imps.eph.service;


import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.fusesource.hawtbuf.ByteArrayInputStream;
import org.javatuples.Pair;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import http.com_tcs_bancs.mo_out_vrtl_acnt_dtl.MOOUTVRTLACNTDTL;
import http.com_tcs_bancs.mo_status.MOSTATUS;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.MimeHeaders;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.ImpsHeadersService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.IMPSGPSHeaders;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.eph.bancs.tcs.com.ptsbt0022crdtacntdervtnwsserviceinterface.PTSBT0022CrdtAcntDervtnResponse;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.GPSUtil;
import olivecrypto.imps.util.JWEMainClient;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

/*
 * This service is responsible for verifying the beneficiary account details with Reliance EPH service. 
 * It constructs the SOAP request, optionally encrypts it, sends it to the configured endpoint, and processes the response to determine if the verification was successful.
 */
@Service
@Slf4j
public class RelianceEphVerificaitonService {

	@Value("${relJioEnqUrl}")
	String relEnqUrl;
	PropertyService propertyService;
	JWEMainClient jWEMainClient;
	private WebClient webClient;
	private RestTemplate restTemplate;
	private ImpsHeadersService headersService;
	// Constructor injection of dependencies
	public RelianceEphVerificaitonService(PropertyService propertyService, @Qualifier("ephRestTemplate") RestTemplate restTemplate,
			JWEMainClient jWEMainClient, @Qualifier("ephWebClient") WebClient webClient, ImpsHeadersService headersService) throws Exception {
		this.propertyService = propertyService;
		this.jWEMainClient = jWEMainClient;
		this.restTemplate = restTemplate;
		this.webClient = webClient;
		this.headersService = headersService;
	}
	// Main method to process the EPH verification
	public String processRelianceEphVerification(IMPSReqTrace impsReqTrace) {

		try {
			String gpsApiEncryptionEnable = propertyService.findBySourceAndPropertyName("gps.api.encryption", "encryption.enable").getPropertyValue();
			String action = propertyService.findBySourceAndPropertyName("reliance", "action.url").getPropertyValue();
			boolean enable = StringUtils.hasText(gpsApiEncryptionEnable)&& Boolean.parseBoolean(gpsApiEncryptionEnable);
			log.info("{}::{} gps api encryption enabled::{}", impsReqTrace.txnId, impsReqTrace.apiName, enable);
			String respXml, data;
			// If encryption is enabled, create SOAP data, encrypt it, and send the encrypted request. Otherwise, create and send the plain SOAP request.
			if (enable) {
				impsReqTrace.addNewEntry("EPH_ENCRYPTION_ENABLED");
				// Create SOAP request data
				data = createSoapData(impsReqTrace);
				log.info("{}::{} EPH REQUEST DATA BEFORE ENCRYPTION:: {}",impsReqTrace.txnId, impsReqTrace.apiName, data);
				String encrytedData = jWEMainClient.encryptSoapRequest(data);
				log.info("{}::{} EPH REQUEST DATA AFTER ENCRYPTION:: ",impsReqTrace.apiName, impsReqTrace.txnId, encrytedData);
				// Send encrypted request to GPS Service and get the encrypted response
				String encryptedRespXml = requestToHost(encrytedData, action, impsReqTrace);
				if(encryptedRespXml == null || encryptedRespXml.isEmpty()) {
					log.info("{}::{} Encrypted response from gps service is null or empty",impsReqTrace.apiName, impsReqTrace.txnId);
					throw new IMPSException(ResultCode.INVALID_MAS, "EPH_VERIFICATION_FAILED");
				}
				// Decrypt the response XML
				respXml = jWEMainClient.decryptSoapResp(encryptedRespXml);
				log.info("{}::{} decrypted the response from gps service  {} ",impsReqTrace.txnId, impsReqTrace.apiName, respXml);
				// Parse the decrypted response XML to extract the relevant details
				PTSBT0022CrdtAcntDervtnResponse resp = parseResponse(respXml);
				if (resp != null) {
					log.info("{}::{} status {}::{}",impsReqTrace.apiName, impsReqTrace.txnId, resp.getMOSTATUS().getSUCCESSFLAG());
					BigInteger respCode = resp.getMOSTATUS().getSUCCESSFLAG();
					if (respCode != null) {
						log.info("{}::{} the result code is:{}", impsReqTrace.apiName,impsReqTrace.txnId, respCode);
						if (respCode.equals(BigInteger.valueOf(1L))) {
							String virtualAcnt = resp.getMOOUTVRTLACNTDTL().getBENACNTREF();
							log.info("{}::{} CUSTOMER ACCOUNT NO {}", impsReqTrace.apiName, impsReqTrace.txnId,resp.getMOOUTVRTLACNTDTL().getBENACNTREF());
							impsReqTrace.contextMap.put("VIRTUAL_ACCNT_NO", virtualAcnt);
							return ResultCode.TXN_SUCESS;
						}else {
							return ResultCode.INVALID_MAS;
						}
					} else {
						return ResultCode.INVALID_MAS;
					}
				} 
				
			} else {
				// If encryption is not enabled, create the SOAP request and send it directly without encryption
				data = createSOAPRequest(impsReqTrace);
				log.info("{}::{} EPH REQUEST :{}", impsReqTrace.apiName, impsReqTrace.txnId, data);
				// Send the SOAP request to the host and get the response XML
				respXml = requestToHost(data, action, impsReqTrace);
				if (respXml != null && !respXml.isEmpty()) {
					log.info("{}::{} EPH RESPONSE :{} ",impsReqTrace.apiName, impsReqTrace.txnId, data);
					// Parse the response XML to extract the relevant details
					Pair<MOOUTVRTLACNTDTL, MOSTATUS> response = readResponse(respXml);
					if (response != null) {
						log.info("{}::{} status ",response.getValue1().getSUCCESSFLAG());
						BigInteger respCode = response.getValue1().getSUCCESSFLAG();
						if (respCode != null) {
							log.info("{}::{} the result code is :{}", impsReqTrace.apiName, impsReqTrace.txnId, respCode);
							// If the response code is 1 indicates success, Otherwise, return an error code.
							if (respCode.equals(new BigInteger("1"))) {
								return ResultCode.TXN_SUCESS;
							} else {
								log.info("{}::{} Montoran Verification responseCode not matching", impsReqTrace.apiName, impsReqTrace.txnId);
								return ResultCode.INVALID_MAS;
							}

						} else {
							log.info("{}::{} Montoran Verification responseCode not received",impsReqTrace.apiName, impsReqTrace.txnId);
							return ResultCode.INVALID_MAS;
						}

					}
				}

			}		
		} catch (Exception e) {
			log.error("{} :: {} Exception in Montoran Verification declining With M1 responsecode {}", impsReqTrace.getTxnId(), impsReqTrace.apiName, e);
			return ResultCode.INVALID_MAS;

		}
		return null;
	}
	
	// This method creates the SOAP request XML string based on the transaction details from the IMPSReqTrace object.
	public String createSOAPRequest(IMPSReqTrace impsReqTrace) throws Exception {
	    TranLog tranLog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
	    MessageFactory messageFactory = MessageFactory.newInstance();
	    SOAPMessage soapMessage = messageFactory.createMessage();
	    SOAPPart soapPart = soapMessage.getSOAPPart();
	    SOAPEnvelope envelope = soapPart.getEnvelope();

	    envelope.addNamespaceDeclaration("pts", "http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface");
	    envelope.addNamespaceDeclaration("mo", "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL");

	    SOAPBody soapBody = envelope.getBody();
	    writeSoapBody(soapBody, tranLog);

	    soapMessage.saveChanges();

	    ByteArrayOutputStream bos = new ByteArrayOutputStream();
	    soapMessage.writeTo(bos);
	    soapMessage.writeTo(System.out); // optional for logging
	    return bos.toString(StandardCharsets.UTF_8);
	}
	
	// This method constructs the SOAP body with the necessary elements and values extracted from the TranLog object.
	private void writeSoapBody(SOAPBody soapBody, TranLog tranLog) throws SOAPException {
	    SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
	    String date = sdf.format(new Date());

	    String moNS = "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL";
	    String ptsNS = "http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface";
	    SOAPElement ptsRoot = soapBody.addChildElement("PTSBT0022CrdtAcntDervtn", "pts", ptsNS);
	    SOAPElement moElem = ptsRoot.addChildElement("MO_INP_VRTL_ACNT_DTL", "mo", moNS);
	    moElem.addChildElement("VRTL_ACNT_NUM","mo").addTextNode(tranLog.getBeneaccountnumber());
	    moElem.addChildElement("BANKREF","mo").addTextNode(tranLog.getBeneifsc());
	    String instrumentId = propertyService.findBySourceAndPropertyName("eph", "instrumentId").getPropertyValue();
	    moElem.addChildElement("INSTRUMENT_ID", "mo").addTextNode(instrumentId);
	    moElem.addChildElement("ACNT_REF", "mo").addTextNode(tranLog.getBeneaccountnumber());
	    moElem.addChildElement("AMT", "mo").addTextNode(new BigDecimal(tranLog.getAmount().intValue()).divide(new BigDecimal("100")).toPlainString());
	    moElem.addChildElement("EXEC_DATE", "mo").addTextNode(date);
	    if (tranLog.getRemittoraccountnumber() != null) {
	        moElem.addChildElement("SNDR_ACNT", "mo").addTextNode(tranLog.getRemittoraccountnumber());
	    } else {
	        moElem.addChildElement("SNDR_ACNT", "mo").addTextNode("   ");
	    }

	    moElem.addChildElement("RSRVD_STR1", "mo").addTextNode(tranLog.getRemittorname());
	}
	
	// This method reads the SOAP response XML and extracts the MO_OUT_VRTL_ACNT_DTL and MO_STATUS details, returning them as a Pair object.
	public static Pair<MOOUTVRTLACNTDTL, MOSTATUS> readResponse(String respXml)
	        throws SOAPException, IOException {

	    MessageFactory mf = MessageFactory.newInstance();
	    MimeHeaders headers = new MimeHeaders();
	    InputStream in = new ByteArrayInputStream(respXml.trim().getBytes(StandardCharsets.UTF_8));
	    SOAPMessage soapMessage = mf.createMessage(headers, in);

	    SOAPBody soapBody = soapMessage.getSOAPBody();

	    // ===== Parse MO_STATUS =====
	    NodeList statusList = soapBody.getElementsByTagNameNS("*", "MO_STATUS");
	    MOSTATUS moStatus = new MOSTATUS();
	    if (statusList.getLength() > 0 && statusList.item(0) instanceof Element statusElem) {
	        String successFlagText = getChildText(statusElem, "SUCCESS_FLAG");
	        String msgRefText = getChildText(statusElem, "MSG_REF");

	        if (successFlagText != null && !successFlagText.isEmpty()) {
	            moStatus.setSUCCESSFLAG(new BigInteger(successFlagText));
	        }
	        moStatus.setMSGREF(msgRefText);
	    }

	    // ===== Parse MO_OUT_VRTL_ACNT_DTL =====
	    NodeList acctNodes = soapBody.getElementsByTagNameNS("*", "MO_OUT_VRTL_ACNT_DTL");
	    MOOUTVRTLACNTDTL acctDetail = new MOOUTVRTLACNTDTL();

	    if (acctNodes.getLength() > 0 && acctNodes.item(0) instanceof Element outElem) {
	        String benAcntRef = getChildText(outElem, "BEN_ACNT_REF");
	        String benAcntRefTypText = getChildText(outElem, "BEN_ACNT_REF_TYP");

	        acctDetail.setBENACNTREF(benAcntRef);
	        if (benAcntRefTypText != null && !benAcntRefTypText.isEmpty()) {
	            acctDetail.setBENACNTREFTYP(new BigInteger(benAcntRefTypText));
	        }
	    }

	    return new Pair<>(acctDetail, moStatus);
	}

	/**
	 * Helper method to safely extract the text content of a child element
	 */
	private static String getChildText(Element parent, String tagName) {
	    NodeList nodes = parent.getElementsByTagNameNS("*", tagName);
	    if (nodes.getLength() > 0 && nodes.item(0) != null) {
	        return nodes.item(0).getTextContent();
	    }
	    return null;
	}

	// This method sends the SOAP request to the configured endpoint and returns the response as a string. It handles both encrypted and plain requests based on the configuration.
	public String requestToHost(String reqXML, String action, IMPSReqTrace impsReqTrace) {
	    try {
			boolean encryptionEnabled = "true".equalsIgnoreCase(getPropertyValue("gps.api.encryption", "encryption.enable"));
			String url = encryptionEnabled ? getPropertyValue("gps.api.encryption", "url"): getPropertyValue("eph", "url");
	        log.info("EPH Request URL:{}, action:{}, encryptedEnable:{}", url, action, encryptionEnabled);     
	        HttpHeaders headers = getGpsHeaders(action, encryptionEnabled, impsReqTrace);
	        if (Boolean.parseBoolean(getPropertyValue("eph", "eph.resttemplate.enabled"))) {
	            return callRestTemplate(reqXML, url, headers);
	        }
	        return webClient.post().uri(url).headers(header->header.addAll(headers)).bodyValue(reqXML).retrieve().bodyToMono(String.class)
	                        .block(Duration.ofSeconds(Long.parseLong(getPropertyValue("eph", "eph.response.wait.time"))));
	    } catch (Exception e) {
	        log.error("{}::{} - Exception during EPH verification: {}",impsReqTrace.apiName, impsReqTrace.txnId, e.getMessage());
	        return null;
	    }
	}
	
	// This method makes a REST call using RestTemplate to send the SOAP request and receive the response. It sets the necessary headers and handles the response accordingly.
	public static BigDecimal getISOAmount(BigDecimal amt, IMPSReqTrace reqTrace) {
		try {
			amt = amt.divide(new BigDecimal(100));
			BigDecimal amt1;
			if (amt.compareTo(BigDecimal.ZERO) < 0) {
				amt1 = amt.negate().setScale(0, BigDecimal.ROUND_HALF_EVEN);
				return amt1;
			} else {
				amt1 = amt.setScale(0, BigDecimal.ROUND_HALF_EVEN);
				return amt1;
			}
		} catch (Exception e) {
			log.error("{}::{} Exception while eph verification:{}",reqTrace.apiName, reqTrace.txnId, e);
			return null;
		}
	}
	
	// This method uses RestTemplate to send the SOAP request to the specified URL and returns the response as a string. It sets the appropriate headers for the SOAP request.
	public static PTSBT0022CrdtAcntDervtnResponse parseResponse(String respXml) throws Exception {
        PTSBT0022CrdtAcntDervtnResponse response = new PTSBT0022CrdtAcntDervtnResponse();

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true); // Important for handling namespaces
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new ByteArrayInputStream(respXml.getBytes(StandardCharsets.UTF_8)));

        Element root = doc.getDocumentElement();

        // Parse MO_STATUS
        NodeList statusList = root.getElementsByTagNameNS("urn:http://com.tcs.bancs/MO_STATUS", "MO_STATUS");
        if (statusList.getLength() > 0) {
            Element statusElem = (Element) statusList.item(0);
            MOSTATUS moStatus = new MOSTATUS();
            NodeList successFlagNodes = statusElem.getElementsByTagNameNS("urn:http://com.tcs.bancs/MO_STATUS", "SUCCESS_FLAG");
            if (successFlagNodes.getLength() > 0) {
                String successFlag = successFlagNodes.item(0).getTextContent();
                if (successFlag != null && !successFlag.isEmpty()) {
                    moStatus.setSUCCESSFLAG(new BigInteger(successFlag.trim()));
                }
            }
            response.setMOSTATUS(moStatus);
        }

        // Parse MO_OUT_VRTL_ACNT_DTL
        NodeList acctList = root.getElementsByTagNameNS("urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL", "MO_OUT_VRTL_ACNT_DTL");
        if (acctList.getLength() > 0) {
            Element acctElem = (Element) acctList.item(0);
            MOOUTVRTLACNTDTL acctDetail = new MOOUTVRTLACNTDTL();

            NodeList benRefNodes = acctElem.getElementsByTagNameNS("urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL", "BEN_ACNT_REF");
            if (benRefNodes.getLength() > 0) {
                acctDetail.setBENACNTREF(benRefNodes.item(0).getTextContent().trim());
            }

            NodeList benRefTypNodes = acctElem.getElementsByTagNameNS("urn:http://com.tcs.bancs/MO_OUT_VRTL_ACNT_DTL", "BEN_ACNT_REF_TYP");
            if (benRefTypNodes.getLength() > 0) {
                String typeText = benRefTypNodes.item(0).getTextContent().trim();
                if (!typeText.isEmpty()) {
                    acctDetail.setBENACNTREFTYP(new BigInteger(typeText));
                }
            }

            response.setMOOUTVRTLACNTDTL(acctDetail);
        }

        return response;
    }

	private void addChild(Document doc, Element parent, String name, String value) {
	    Element child = doc.createElement(name);
	    child.setTextContent(value != null ? value : "");
	    parent.appendChild(child);
	}
	
	/*
	 *  This method constructs the SOAP request XML string manually using DOM APIs, based on the transaction details from the IMPSReqTrace object. 
	 *  It ensures that the namespaces are set correctly and the XML structure matches the expected format.
	 */
	public String createSoapData(IMPSReqTrace impsReqTrace) {
	    try {
	        TranLog tranLog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
	        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
	        String date = sdf.format(new Date());
	        PropertyConfiguration instrumentId = propertyService.findBySourceAndPropertyName("eph", "instrumentId");
	        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
	        dbf.setNamespaceAware(true);
	        DocumentBuilder db = dbf.newDocumentBuilder();
	        Document doc = db.newDocument();

	        Element root = doc.createElementNS(
	            "http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface",
	            "ns2:PTSBT0022CrdtAcntDervtn"
	        );
	        doc.appendChild(root);

	        // Set namespaces in the desired order
	        root.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns",
	            "urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL");
	        root.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:ns2",
	            "http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface");

	        Element moElem = doc.createElement("MO_INP_VRTL_ACNT_DTL");
	        root.appendChild(moElem);

	        addChild(doc, moElem, "VRTL_ACNT_NUM", tranLog.getBeneaccountnumber());
	        addChild(doc, moElem, "BANKREF", tranLog.getBeneifsc());
	        addChild(doc, moElem, "INSTRUMENT_ID", new BigDecimal(instrumentId.getPropertyValue()).toPlainString());
	        addChild(doc, moElem, "ACNT_REF", tranLog.getBeneaccountnumber());
	        addChild(doc, moElem, "AMT", new BigDecimal(tranLog.getAmount().intValue())
	                .divide(new BigDecimal("100")).toPlainString());
	        addChild(doc, moElem, "EXEC_DATE", date);
	        addChild(doc, moElem, "SNDR_ACNT",
	                tranLog.getRemittoraccountnumber() != null ? tranLog.getRemittoraccountnumber() : "   ");
	        addChild(doc, moElem, "RSRVD_STR1", tranLog.getRemittorname());

	        // Use Transformer for serialization
	        TransformerFactory transformerFactory = TransformerFactory.newInstance();
	        Transformer transformer = transformerFactory.newTransformer();
	        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
	        transformer.setOutputProperty(OutputKeys.INDENT, "no");
	        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");

	        StringWriter writer = new StringWriter();
	        writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>");
	        transformer.transform(new DOMSource(doc), new StreamResult(writer));

	        String xmlString = writer.toString().replaceAll(">\\s+<", "><");
	        String fixedRoot = "<ns2:PTSBT0022CrdtAcntDervtn xmlns=\"urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL\" xmlns:ns2=\"http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface\">";
	        xmlString = xmlString.replaceFirst("<ns2:PTSBT0022CrdtAcntDervtn[^>]*>", fixedRoot);

	        return xmlString;

	    } catch (Exception e) {
	        log.error("{}::{} Exception while preparing XML: {}", impsReqTrace.apiName, impsReqTrace.txnId, e);
	        return null;
	    }
	}
	
	// This method uses RestTemplate to send the SOAP request to the specified URL and returns the response as a string. It sets the appropriate headers for the SOAP request.
	private String callRestTemplate(String reqXML, String url, HttpHeaders headers) {
		try {
			return restTemplate.exchange(url, HttpMethod.POST, new HttpEntity<>(reqXML, headers), String.class).getBody();
		} catch (Exception e) {
			log.error("Exception while eph verification :{}", e.getMessage());
			return null;
		}
	}

	public HttpHeaders getGpsHeaders(String action, boolean encryptionEnabled, IMPSReqTrace trace) throws IMPSException {
		HttpHeaders headers = new HttpHeaders();
		headers.set("Content-Type", "text/xml; charset=utf-8");
		headers.set("SOAPAction", action);
		if(encryptionEnabled && "true".equalsIgnoreCase(getPropertyValue("gps.api.encryption", "headers.enabled"))) {
			String clientId = getPropertyValue("gps.api.encryption", "headers.client.id");
			IMPSGPSHeaders header = findValidGpsAuthHeader(clientId, GPSUtil.PRIMARYKEY, trace);
			if (header == null) {
				header = findValidGpsAuthHeader(clientId, GPSUtil.SECONDARYKEY, trace);
			}
			if (header == null || header.clientKey==null) {
				log.warn("{}::{} GPS Headers not found for clientId: {}", trace.apiName, trace.txnId, clientId);
				throw new IMPSException(ResultCode.INVALID_MAS, GPSUtil.NOTFOUND);
			}
			headers.set("Client-id", clientId);
			headers.set("Client-secret", header.clientSecret);
		}
		return headers;
	}

	private IMPSGPSHeaders findValidGpsAuthHeader(String clientId, String clientKey, IMPSReqTrace trace) {
		try {
			IMPSGPSHeaders header = headersService.findByClientIdAndClientKey(clientId, clientKey);
			if (header != null && header.getKeyExpiry() != null && !header.getKeyExpiry().before(new Date())) {
				log.info("{}::{} ::{} included in GPS HEADERs for CLIENTID:{}", trace.apiName, trace.txnId, header.clientKey, clientId);
				return header;
			}
		} catch (Exception e) {
			log.error("{}::{} error while getting gps headers:{}", trace.apiName, trace.txnId, e.getMessage());
		}
		return null;
	}
	public String getPropertyValue(String source, String propertyName) {
		return propertyService.findBySourceAndPropertyName(source, propertyName).getPropertyValue();
	}
}
