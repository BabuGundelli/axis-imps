//package olivecrypto.imps.eph.service;
//
//import java.io.IOException;
//
//import javax.xml.namespace.QName;
//import javax.xml.transform.TransformerException;
//
//import org.springframework.ws.WebServiceMessage;
//import org.springframework.ws.client.core.WebServiceMessageCallback;
//import org.springframework.ws.soap.SoapHeader;
//import org.springframework.ws.soap.SoapHeaderElement;
//import org.springframework.ws.soap.SoapHeaderException;
//import org.springframework.ws.soap.saaj.SaajSoapMessage;
//
//import lombok.extern.slf4j.Slf4j;
//@Slf4j
//public class EPFHeader implements WebServiceMessageCallback {
//
//	String action;
//
//	public EPFHeader(String action) {
//		this.action = action;
//	}
//
//	@Override
//	public void doWithMessage(WebServiceMessage message) throws IOException, TransformerException {
//
//		try {
//			log.info("************WEB service message :: " + message);
//			log.info("************WEB service message action :: " + action);
//			SaajSoapMessage soapMessage = (SaajSoapMessage) message;
//			SoapHeader soapHeader = soapMessage.getSoapHeader();
//
//			QName toQ = new QName("http://com.tcs.bancs/PTSBT0022CrdtAcntDervtnWSServiceInterface",
//					"PTSBT0022CrdtAcntDervtnWSServiceHttpSoap11Endpoint");
//			SoapHeaderElement toElement = soapHeader.addHeaderElement(toQ);
//			toElement.setText(action);
//		} catch (SoapHeaderException e) {
//			e.printStackTrace();
//		}
//
//	}
//}