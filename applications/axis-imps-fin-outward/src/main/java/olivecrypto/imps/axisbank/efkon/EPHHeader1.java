package olivecrypto.imps.axisbank.efkon;

import java.io.IOException;
import java.util.Set;

import javax.xml.namespace.QName;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPHeader;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.ws.handler.MessageContext;
import jakarta.xml.ws.handler.soap.SOAPHandler;
import jakarta.xml.ws.handler.soap.SOAPMessageContext;

 
public class EPHHeader1 implements SOAPHandler<SOAPMessageContext>{
 
   @Override
   public boolean handleMessage(SOAPMessageContext context) {
 
	System.out.println("Client : handleMessage()......");
 
	Boolean isRequest = (Boolean) context.get(MessageContext.MESSAGE_OUTBOUND_PROPERTY);
 
	//if this is a request, true for outbound messages, false for inbound
	if(isRequest){
     
	try{
	        //SOAPMessage soapMsg = context.getMessage();
            //SOAPEnvelope soapEnv = soapMsg.getSOAPPart().getEnvelope();
            //SOAPHeader soapHeader = soapEnv.getHeader();
		    SOAPMessage soapMsg = context.getMessage();
            //if no header, add one
            //if (soapHeader == null){
            //	soapHeader = soapEnv.addHeader();
            //}
		    
		  
		    JAXBElement<String> channelId =  new JAXBElement<String>(new QName("http://tempuri.org/"), String.class, "EPHIAV");
		    JAXBElement<String> requestId =  new JAXBElement<String>(new QName("http://tempuri.org/"), String.class, "AE.MBB.FIN.SDBSP.001");
		    JAXBElement<String> requestUid =  new JAXBElement<String>(new QName("http://tempuri.org/"), String.class, "123");
		    JAXBElement<String> requestVersion =  new JAXBElement<String>(new QName("http://tempuri.org/"), String.class, "15000000002411");
		    
		    SubHeader theader = new SubHeader();
		    theader.setChannelId(channelId);
		    theader.setRequestUUID(requestUid);
		    theader.setServiceRequestId(requestId);
		    theader.setServiceRequestVersion(requestVersion);
		    
            final Marshaller marshaller = JAXBContext.newInstance(SubHeader.class).createMarshaller();
            // adding header because otherwise it's null
           // context.getMessage().getSOAPPart().getEnvelope().addHeader()
            final SOAPHeader soapHeader = context.getMessage().getSOAPPart().getEnvelope().addHeader();//addHeader();
            // marshalling instance (appending) to SOAP header's xml node
            marshaller.marshal(theader, soapHeader);
            soapMsg.writeTo(System.out);
 
 
	   }catch(SOAPException e){
		   System.err.println(e);
	   }catch(IOException e){
		   System.err.println(e);
	   } catch (JAXBException e) {
		   System.err.println(e);
	   }
 
         }
 
	   //continue other handler chain
	   return true;
   }
 
	@Override
	public boolean handleFault(SOAPMessageContext context) {
		return true;
	}
 
	@Override
	public void close(MessageContext context) {
	}
 
	@Override
	public Set<QName> getHeaders() {
		return null;
	}

	
 
}