package olivecrypto.imps.aum;
 
import java.io.ByteArrayOutputStream;
import java.io.StringBufferInputStream;
import java.nio.charset.StandardCharsets;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.reactive.function.client.WebClient;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import reactor.netty.http.client.HttpClient;
@Slf4j
@Service
public class AumServiceImpl implements AumService {
 
	public String getByMobileNoNbinMas(String channelId, String url1, P2PNamingEnquiryRequest p2pReq, String action)
			throws Exception {
		String data = createSOAPRequest(channelId, p2pReq.benemobilenumber, p2pReq.benemmid);
		log.info("{}::{} Soap Request:{} to Aum Service for mobileNum:{}, mmid:{} ",p2pReq.reqTrace.apiName, p2pReq.reqTrace.txnId, data, p2pReq.benemobilenumber, p2pReq.benemmid);
		String respXml = requestToHost1(data, action, url1);
		AccDetails response = readRespons(respXml);
		log.info("{}::{} Soap Response :{} from Aum service for mmid:{}, mobileNum:{}",p2pReq.reqTrace.apiName, p2pReq.reqTrace.txnId, respXml, p2pReq.benemobilenumber,p2pReq.benemmid);
 
		if (response != null && response.getStatus() != null && StringUtils.hasText(response.getAccountNumber())) {
			if (response.getStatus().startsWith("SUCC"))
				return response.getAccountNumber();
			return null;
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
			NodeList list = doc.getElementsByTagName("Get_AcntDtlResponse");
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
 
	public AumServiceImpl() {
		this.webClient = createInsecureWebClient();
		log.info("WebClient for Aum Service created");
	}
 
	public String requestToHost1(String reqXML, String action, String url) {
		return webClient
				.post()
				.uri(url)
				.header("Content-type", "text/xml; charset=ISO-8859-1")
				.bodyValue(reqXML)
				.retrieve()
				.bodyToMono(String.class)
				.map(body -> body.replaceAll("\\r?\\n", ""))
				.block();
	}
 
	private WebClient createInsecureWebClient() {
		try {
			SslContext sslContext = SslContextBuilder.forClient().trustManager(InsecureTrustManagerFactory.INSTANCE)
					.build();
 
			HttpClient httpClient = HttpClient.create().secure(sslSpec -> sslSpec.sslContext(sslContext));
 
			return WebClient.builder().clientConnector(new ReactorClientHttpConnector(httpClient)).build();
		} catch (Exception e) {
			log.error("connection failure for aum service");
			throw new RuntimeException("Error building insecure WebClient", e);
		}
	}
}
 