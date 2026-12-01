package olivecrypto.imps.axisbank.efkon;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.xml.datatype.DatatypeConfigurationException;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.MimeHeaders;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPHeader;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;

public class EphValidateDetails {

	private String url;

	public EphValidateDetails(String url) {
		this.url = url;
	}

	private String createSOAPRequest() throws Exception {
		MessageFactory messageFactory = MessageFactory.newInstance();
		SOAPMessage soapMessage = messageFactory.createMessage();
		SOAPPart soapPart = soapMessage.getSOAPPart();

		// SOAP Envelope
		String url1 = "http://www.axisbank.com";
		// SOAP Envelope
		SOAPEnvelope envelope = soapPart.getEnvelope();
		envelope.addNamespaceDeclaration("axis", url1);

		SOAPHeader soapHeader = envelope.getHeader();
		writeHeaders(soapHeader);

		// SOAP Body
		SOAPBody soapBody = envelope.getBody();
		writeSoapBody(soapBody);
		soapBody.getFirstChild().setPrefix("axis");

		// soapBody.addNamespaceDeclaration("axis", url1);
		MimeHeaders headers = soapMessage.getMimeHeaders();
		headers.addHeader("SoapAction", "http://tempuri.org/IEEPH/ProcessEPHAV");
		soapMessage.saveChanges();

		soapMessage.writeTo(System.out);
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		soapMessage.writeTo(bos);

		return new String(bos.toByteArray());
	}

	private String requestToHost(String reqXML, String action) throws Exception {

		URL oURL = new URL(url);
		// HttpsURLConnection con = (HttpsURLConnection) oURL.openConnection();
		HttpURLConnection con = (HttpURLConnection) oURL.openConnection();
		con.setRequestMethod("POST");
		con.setRequestProperty("Content-type", "text/xml; charset=utf-8");
		con.setDoOutput(true);
		con.setRequestProperty("SOAPAction", action);
		OutputStream reqStream = con.getOutputStream();
		reqStream.write(reqXML.getBytes());
		InputStream resStream = con.getInputStream();
		byte[] byteBuf = new byte[10240];
		int len = resStream.read(byteBuf);
		System.out.println(new String(byteBuf));
		return new String(byteBuf);
	}

	private void writeHeaders(SOAPHeader soapHeader) throws JAXBException, DatatypeConfigurationException {

		JIOHeader theader = new JIOHeader();
		theader.setChannelId("MBB");
		theader.setRequestUUID("123567");
		theader.setServiceRequestId("AE.MBB.FIN.SDBSP.001");
		theader.setServiceRequestVersion("1.0");

		final Marshaller marshaller = JAXBContext.newInstance(JIOHeader.class).createMarshaller();

		marshaller.marshal(theader, soapHeader);

	}

	public void writeSoapBody(SOAPBody soapBody) throws JAXBException, DatatypeConfigurationException {
		AccValidationDetailRequest request = new AccValidationDetailRequest();
		request.setAccountNumber("15000000002511");
		request.setAmount("200");
		// reqeust.add
		final Marshaller mdmarshhlere = JAXBContext.newInstance(AccValidationDetailRequest.class).createMarshaller();
		mdmarshhlere.marshal(request, soapBody);

	}
}
