package olivecrypto.imps.cc.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;

import jakarta.xml.soap.SOAPException;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AcquireTicket;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AcquireTicketResponse;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiry;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiryResponse2;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.PostTransaction;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.PostTransactionResponse;


@Slf4j
public class CreditClient extends WebServiceGatewaySupport {
	
	private String headerKey;
	private String headerValue;
	private int timeOut;
	
	
	
	public int getTimeOut() {
		return timeOut;
	}



	public void setTimeOut(int timeOut) {
		this.timeOut = timeOut;
	}



	public String getHeaderKey() {
		return headerKey;
	}



	public void setHeaderKey(String headerKey) {
		this.headerKey = headerKey;
	}



	public String getHeaderValue() {
		return headerValue;
	}



	public void setHeaderValue(String headerValue) {
		this.headerValue = headerValue;
	}

	@Autowired@Qualifier("messageFactory")
	SaajSoapMessageFactory saajSoapMessageFactory;
	
	public EntityInquiryResponse2 enquiryCreditCard(EntityInquiry enquiry,String url,String action) throws SOAPException {
	log.info(">>>>>>headerkey>>>>"+headerKey);
	log.info(">>>>>>headerValue>>>>"+headerValue);
	    getWebServiceTemplate().setMessageFactory(saajSoapMessageFactory);
	  //  CreditHeader callBack=new CreditHeader(action);
	    EntityInquiryResponse2 response = (EntityInquiryResponse2) getWebServiceTemplate()
	    		.marshalSendAndReceive(url, enquiry,new WsHttpHeaderCallback(headerKey, headerValue, action,timeOut));
	 	return response;
	}
	
	
	
	public AcquireTicketResponse enquiryCreditCard(AcquireTicket enquiry,String url,String action) throws SOAPException {
	
	    getWebServiceTemplate().setMessageFactory(saajSoapMessageFactory);
	   // CreditHeader callBack=new CreditHeader(action);
	    AcquireTicketResponse response = (AcquireTicketResponse) getWebServiceTemplate()
				.marshalSendAndReceive(url, enquiry,new WsHttpHeaderCallback(headerKey, headerValue, action,timeOut));
	 	return response;
	}
	
	public PostTransactionResponse postCreditCard(PostTransaction post,String url,String action) throws SOAPException {
		
	    getWebServiceTemplate().setMessageFactory(saajSoapMessageFactory);
	   // CreditHeader callBack=new CreditHeader(action);
	    PostTransactionResponse response = (PostTransactionResponse) getWebServiceTemplate()
				.marshalSendAndReceive(url, post,new WsHttpHeaderCallback(headerKey, headerValue, action,timeOut));
	 	return response;
	}
	 
}