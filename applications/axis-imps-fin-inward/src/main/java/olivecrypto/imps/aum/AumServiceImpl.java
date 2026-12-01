package olivecrypto.imps.aum;

import java.io.ByteArrayOutputStream;
import java.io.StringBufferInputStream;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
@Slf4j
@Repository
public class AumServiceImpl implements AumService {

	public String getByMobileNoNbinMas(String channelId, String url1,String mobileNumber,String mmid, String action,IMPSReqTrace impsReqTrace){
		try {
			String data = createSOAPRequest(channelId,mobileNumber, mmid);
			log.info("{}::{} Soap Request:{} to Aum Service for mobileNum:{}, mmid:{} ",impsReqTrace.apiName, impsReqTrace.txnId,data, mobileNumber, mmid);
			String respXml = requestToHost1(data, action, url1);
			AccDetails response = readRespons(respXml);
			log.info("{}::{} Soap Response :{} from Aum service for mmid:{}, mobileNum:{}",impsReqTrace.apiName, impsReqTrace.txnId, respXml,mobileNumber, mmid);

			if (response != null && response.getStatus() != null && StringUtils.hasText(response.getAccountNumber())) {
				if (response.getStatus().startsWith("SUCC"))
					return response.getAccountNumber();
				return null;
			}
		} catch (Exception e) {
			log.error("{}::{} exception while aum service :{}", impsReqTrace.apiName, impsReqTrace.txnId, e);
			
		}
		return null;
	}

	public AccDetails readRespons(String respXml) {
		AccDetails acc = null;
		try {
			log.info("Response Xml>>>>" + respXml);
			DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
			dbFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
			dbFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
			dbFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
			dbFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
			dbFactory.setExpandEntityReferences(false);
			DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
			Document doc = dBuilder.parse(new StringBufferInputStream(respXml));
			doc.getDocumentElement().normalize();
			doc.getDocumentElement().normalize();
			log.info("Root element :" + doc.getDocumentElement().getNodeName());
			NodeList nList = doc.getElementsByTagName("return");
			for (int temp = 0; temp < nList.getLength(); temp++) {
				Node nNode = nList.item(temp);
				log.info("\nCurrent Element :" + nNode.getNodeName());
				if (nNode.getNodeType() == 1) {
					Element eElement = (Element) nNode;
					String status = eElement.getElementsByTagName("Status").item(0).getTextContent() != null
							? eElement.getElementsByTagName("Status").item(0).getTextContent()
							: "";
					String resCode = eElement.getElementsByTagName("Response_Code").item(0).getTextContent() != null
							? eElement.getElementsByTagName("Response_Code").item(0).getTextContent()
							: "";
					if ("001".equalsIgnoreCase(resCode) || "FAILURE".equalsIgnoreCase(status))
						return null;
					String accNum = eElement.getElementsByTagName("Account_Number").item(0).getTextContent() != null
							? eElement.getElementsByTagName("Account_Number").item(0).getTextContent()
							: "";
					String mobileNo = eElement.getElementsByTagName("MobileNumber").item(0).getTextContent() != null
							? eElement.getElementsByTagName("MobileNumber").item(0).getTextContent()
							: "";
					log.info("status:{},resCode:{}, accNum:{}, mobileNo:{}", status, resCode, accNum, mobileNo);
					acc = new AccDetails();
					acc.setAccountNumber(accNum);
					acc.setStatus(status);
					acc.setMobileNumber(mobileNo);
					acc.setResponseCode(resCode);
				}
			}
		} catch (Exception e) {
			log.error("Exception while processing Aum service response:{}", e);
			return null;
		}
		return acc;
	}

	public String createSOAPRequest(String channelId, String mobn, String mmid) throws Exception {
	    MessageFactory messageFactory = MessageFactory.newInstance();
	    SOAPMessage soapMessage = messageFactory.createMessage();
	    SOAPPart soapPart = soapMessage.getSOAPPart();
	    SOAPEnvelope envelope = soapPart.getEnvelope();
	    envelope.addNamespaceDeclaration("urn", "urn:axis-imps-services");

	    SOAPBody soapBody = envelope.getBody();

	    SOAPElement root = soapBody.addChildElement("Get_AcntDtl", "urn");
	    root.addChildElement("ChannelId").addTextNode(channelId);
	    root.addChildElement("MobileNumber").addTextNode(mobn);
	    root.addChildElement("MMID").addTextNode(mmid);

	    soapMessage.saveChanges();

	    ByteArrayOutputStream bos = new ByteArrayOutputStream();
	    soapMessage.writeTo(bos);
	    return bos.toString(StandardCharsets.UTF_8);
	}

	private final WebClient webClient;
	private final RestTemplate restTemplate;
	private final PropertyService propertyService;

	public AumServiceImpl(PropertyService propertyService, @Qualifier("aumRestTemplate") RestTemplate restTemplate, @Qualifier("aumWebClient") WebClient webClient) {
		this.propertyService = propertyService;
	    this.webClient = webClient;
	    this.restTemplate = restTemplate;
	    log.info("Aum Service client initialized");
	}

	public String requestToHost1(String reqXML, String action, String url) {
		try {
			Long timeout = Long.parseLong(
					propertyService.findBySourceAndPropertyName("inward", "aum_response_wait_time").getPropertyValue());

		    String clientType = propertyService
		            .findBySourceAndPropertyName("aum", "resttemplate.enabled")
		            .getPropertyValue();   // webclient or resttemplate

		    if ("true".equalsIgnoreCase(clientType)) {
		        return callByRestTemplate(reqXML, url, timeout);
		    } else {
		        return callByWebClient(reqXML, url, timeout);
		    }
		} catch (Exception e) {
			log.error(" Exception while calling Aum Service:{}", e.getMessage());
			return null;
		}
	}

		public String callByWebClient(String reqXML, String url, Long aumResptimeWait) {
			return webClient.post().uri(url).header("Content-type", "text/xml; charset=ISO-8859-1").bodyValue(reqXML)
					.retrieve().bodyToMono(String.class).map(body -> body.replaceAll("\\r?\\n", ""))
					.block(Duration.ofSeconds(aumResptimeWait));
		}

	

		private String callByRestTemplate(String reqXML, String url, Long timeout) {
			try {
				HttpHeaders headers = new HttpHeaders();
				headers.set("Content-Type", "text/xml; charset=ISO-8859-1");

				HttpEntity<String> requestEntity = new HttpEntity<>(reqXML, headers);

				ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity,
						String.class);

				return response.getBody().replaceAll("\\r?\\n", "");

			} catch (Exception e) {
				log.error("Error calling AUM host using RestTemplate", e);
				throw new RuntimeException("AUM RestTemplate call failed", e);
			}
		}

}
