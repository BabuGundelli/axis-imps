package olivecrypto.imps.axisbank.efkon;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;

import javax.xml.datatype.DatatypeConfigurationException;

import org.joda.time.DateTime;
import org.w3c.dom.NodeList;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.MimeHeaders;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPHeader;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class EphProcessPayment {

	private String url;

	public EphProcessPayment(String url) {
		this.url = url;
	}

	public String createSOAPRequest() throws Exception {
		MessageFactory messageFactory = MessageFactory.newInstance();
		SOAPMessage soapMessage = messageFactory.createMessage();
		SOAPPart soapPart = soapMessage.getSOAPPart();

		// SOAP Envelope
		SOAPEnvelope envelope = soapPart.getEnvelope();
		envelope.addNamespaceDeclaration("trn", "trnIMPS");
		envelope.addNamespaceDeclaration("tem", "temIMPS");

		// SOAP Body
		SOAPBody soapBody = envelope.getBody();
		writeSoapBody(soapBody);

		soapMessage.saveChanges();

		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		soapMessage.writeTo(bos);

		return new String(bos.toByteArray());
	}

	public void readResponse(String respXml) throws JAXBException, SOAPException, IOException {

		MessageFactory mf = MessageFactory.newInstance();
		MimeHeaders headers = new MimeHeaders();//
		InputStream in = new ByteArrayInputStream(respXml.getBytes());
		// mf.
		SOAPMessage rp = mf.createMessage(headers, in);
		SOAPBody soapBody = rp.getSOAPBody();
		// read.readResponse(soapBody);

		NodeList returnList = soapBody.getElementsByTagName("ProcessDataCIResponse");
		final Unmarshaller um = JAXBContext.newInstance(ProcessDataCIResponse.class).createUnmarshaller();
		ProcessDataCIResponse dd = (ProcessDataCIResponse) um.unmarshal(returnList.item(0));

		Marshaller m = JAXBContext.newInstance(ProcessDataCIResponse.class).createMarshaller();// creaMarshaller();
		StringWriter sw = new StringWriter();

		m.marshal(dd, sw);

		System.out.println(">>>>>>>>>>>.the node name " + sw.toString());
		System.out.println(">>>>>>>>>>>.the node name " + dd);
		System.out.println("Response:" + dd.getProcessDataCIResult().getRESPCODE());
		System.out.println(">>>>>>>>>>>.the node name " + dd.getProcessDataCIResult().getRESPDESC());
	}

	public void writeHeaders(SOAPHeader soapHeader) throws JAXBException, DatatypeConfigurationException {

		JIOHeader theader = new JIOHeader();
		theader.setChannelId("MBB");
		theader.setRequestUUID("123567");
		theader.setServiceRequestId("AE.MBB.FIN.SDBSP.001");
		theader.setServiceRequestVersion("1.0");

		final Marshaller marshaller = JAXBContext.newInstance(JIOHeader.class).createMarshaller();

		marshaller.marshal(theader, soapHeader);

	}

	public void writeSoapBody(SOAPBody soapBody) throws JAXBException, DatatypeConfigurationException {
		DateTime dt = new DateTime();
		GregorianCalendar cal = dt.toGregorianCalendar();
		ProcessDataCI request = new ProcessDataCI();
		ObjTRNREQ req = new ObjTRNREQ();
		req.setAPIVERSION("V1.0");
		req.setBANKID("211");
		req.setCHANNELID("IMPSIPC");
		req.setCRPRTCODE("C125");
		req.setDEVICEID("DEF");
		req.setLOCALEID("IND");
		req.setMAC("SELF");
		req.setMODEOFOPERATION("SYSTEM");
		// req.setMSISDN(value);
		req.setNEWSTATUSCODE("000");
		// req.setORIGTXNDETAILS(value);
		req.setRUNMODE("Real");
		req.setMSISDN("919987900012");
		req.setSTAN("12345");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1 = new SimpleDateFormat("hh:mm:ss");
		Date d = new Date();
		req.setTRANSMISSIONDATE(sdf2.format(d));

		req.setTXNDATE(sdf.format(d));
		req.setTXNSUBTYPE("IMPS");
		req.setTXNTIME(sdf1.format(d));
		req.setTXNTYPE("PAYMENT");
		req.setVIRTUALACCNT("000634001005546");
		req.setSenderIfsc("PUNB0329700000");
		req.setSenderName("E PAYMENT HARYANA TREASURY BAWANI");
		req.setCurrency("INR");
		req.setBeneAccountNumber("3297002200000010");
		req.setBeneIfsc("UTIB0BHIW01");
		req.setAmount("100");
		req.setUtr("PUNB0329700000");
		request.setObjTRNREQ(req);
		final Marshaller mdmarshhlere = JAXBContext.newInstance(ProcessDataCI.class).createMarshaller();
		mdmarshhlere.marshal(request, soapBody);

	}

	public String requestToHost(String reqXML, String action) throws Exception {

		URL oURL = new URL(url);
		// HttpsURLConnection con = (HttpsURLConnection) oURL.openConnection();
		HttpURLConnection con = (HttpURLConnection) oURL.openConnection();
		con.setRequestMethod("POST");
		con.setRequestProperty("Content-type", "text/xml; charset=UTF-8");
		con.setDoOutput(true);
		con.setRequestProperty("SOAPAction", action);
		OutputStream reqStream = con.getOutputStream();
		reqStream.write(reqXML.getBytes());

		log.info("", con.getHeaderFields());
		System.out.println(con.toString());

		InputStream resStream = con.getInputStream();

		byte[] byteBuf = new byte[10240];
		int len = resStream.read(byteBuf);
		System.out.println("new" + new String(byteBuf));
		return new String(byteBuf);
	}
}
