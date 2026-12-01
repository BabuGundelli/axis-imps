package olivecrypto.imps.cc.service;
import java.io.IOException;

import javax.xml.namespace.QName;
import javax.xml.transform.TransformerException;

import org.springframework.ws.WebServiceMessage;
import org.springframework.ws.client.core.WebServiceMessageCallback;
import org.springframework.ws.soap.SoapHeader;
import org.springframework.ws.soap.SoapHeaderElement;
import org.springframework.ws.soap.saaj.SaajSoapMessage;
import lombok.extern.slf4j.Slf4j; 
@Slf4j
public class CreditHeader implements WebServiceMessageCallback {

    String action; 

    public CreditHeader(String action) {
        this.action = action;
    }

    @Override
    public void doWithMessage(WebServiceMessage message) throws IOException, TransformerException {
           log.info("WEB service message ::{} action :{} ",message,action);  
    	   SaajSoapMessage soapMessage = (SaajSoapMessage) message;
    	   SoapHeader soapHeader = soapMessage.getSoapHeader();
    	   
    	    QName toQ =new QName("http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices", "PrimeIssuerServices");
    	    SoapHeaderElement toElement = soapHeader.addHeaderElement(toQ);
	        toElement.setText(action);            
    }
}