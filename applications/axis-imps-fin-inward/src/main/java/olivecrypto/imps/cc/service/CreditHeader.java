package olivecrypto.imps.cc.service;
import java.io.IOException;

import javax.xml.namespace.QName;
import javax.xml.transform.TransformerException;

import org.springframework.ws.WebServiceMessage;
import org.springframework.ws.client.core.WebServiceMessageCallback;
import org.springframework.ws.soap.SoapHeader;
import org.springframework.ws.soap.SoapHeaderElement;
import org.springframework.ws.soap.saaj.SaajSoapMessage; 

public class CreditHeader implements WebServiceMessageCallback {

    String action; 

    public CreditHeader(String action) {
        this.action = action;
    }

    @Override
    public void doWithMessage(WebServiceMessage message) throws IOException, TransformerException {
           
    	   System.out.println("************WEB service message :: "+message);
           System.out.println("************WEB service message action :: "+action);
    	   SaajSoapMessage soapMessage = (SaajSoapMessage) message;
    	   SoapHeader soapHeader = soapMessage.getSoapHeader();
    	   
    	    QName toQ =new QName("http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices", "PrimeIssuerServices");
    	    SoapHeaderElement toElement = soapHeader.addHeaderElement(toQ);
	        toElement.setText(action);
	        
	       /* QName actionQ = new QName("http://www.w3.org/2005/08/addressing", "Action", "wsa");
	        SoapHeaderElement actionElement = soapHeader.addHeaderElement(actionQ);
	        actionElement.setText("http://www.bsestarmf.in/2016/01/IStarMFWebService/"+action);*/
	            	
            
    }
}