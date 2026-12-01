package olivecrypto.imps.cc.service;

import java.io.StringWriter;
import java.util.Date;

import javax.xml.transform.stream.StreamResult;

import org.apache.commons.lang3.time.DateUtils;
import org.jpos.iso.ISOUtil;
import org.springframework.core.env.Environment;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TokenService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.Token;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AcquireTicket;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AcquireTicketRequest;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AcquireTicketResponse;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AcquireTicketResponse2;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.AuthenticationTicket;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Header;

@Service
@Slf4j
public class TokenGeneration {

	PropertyService propertyService;

	TokenService service;

	CreditClient creditCardApi;

	@Resource(name = "jaxb2MarshallerCreditCard")
	Jaxb2Marshaller jaxb2Mashaller;

	Environment env;

	public TokenGeneration(PropertyService propertyService,
			TokenService service, CreditClient creditCardApi, Jaxb2Marshaller jaxb2Mashaller, Environment env) {
		this.propertyService = propertyService;
		this.service = service;
		this.creditCardApi = creditCardApi;
		this.jaxb2Mashaller = jaxb2Mashaller;
		this.env = env;
	}

	public void generateToken(IMPSReqTrace impsReqTrace) {
		try {
			Token findById = service.findById(Long.valueOf(1L));
			byte[] generatedToken = generateToken(findById, impsReqTrace);
			impsReqTrace.addNewEntry("CC_TOKEN_GENERATED");
			log.info("{}::{} GeneratedToken::{}", impsReqTrace.apiName, impsReqTrace.txnId,	ISOUtil.hexString(generatedToken));
		} catch (Exception e) {
			log.error("{}::{}exception while geenrating token:{}",impsReqTrace.apiName, impsReqTrace.txnId,e);
		}
	}

	public byte[] generateToken(Token token,IMPSReqTrace impsReqTrace) {
		try {
			if (token == null)
				return tokenGeneration(impsReqTrace);
			if (DateUtils.isSameDay(token.getCreatedDate(), new Date())) {
				return token.getToken();
			}
			log.info("{}::{} It is the same date--need to generate token::{}", impsReqTrace.apiName,impsReqTrace.txnId, new Date());

		} catch (Exception e) {
			log.error("{}::{} error while generating token:{}", impsReqTrace.apiName, impsReqTrace.txnId, e);
		}
		return tokenGeneration(impsReqTrace);
	}

	private byte[] tokenGeneration(IMPSReqTrace impsReqTrace) {
		try {
			AcquireTicket enq = new AcquireTicket();
			AcquireTicketRequest en = new AcquireTicketRequest();
			AuthenticationTicket at = new AuthenticationTicket();
			Header header = new Header();
			header.setMessageID("902309902309");
			header.setRequestorID("IMPS");
			en.setHeader(header);
			at.setApplicationName("");
			at.setHostIP("");
			en.setTicket(at);
			enq.setXmlRequest(en);
			String url1 = env.getProperty("ccTokenUrl");
			String soapAction = env.getProperty("ccTokenAction");
			StringWriter sw1 = new StringWriter();
			jaxb2Mashaller.marshal(enq, new StreamResult(sw1));
			log.info("{}::{}::CREDIT CARD ACQUIRETICKET REQUEST  URL::{} ACTION::{} REQUEST::{}>>>>>>>>>>>" + url1,
					soapAction, sw1.toString());
			AcquireTicketResponse response = null;
			response = creditCardApi.enquiryCreditCard(enq, url1, soapAction);
			byte[] ticket = null;
			if (response != null) {
				StringWriter sw = new StringWriter();
				jaxb2Mashaller.marshal(response, new StreamResult(sw));
				log.info("{}:::{} ::TOKEN GENERATION  CARD ACQUIRETICKET RESPONSE>>>>>>>>>>>{}::{}",
						impsReqTrace.apiName, impsReqTrace.txnId, sw.toString(), new Date());
				AcquireTicketResponse2 re = response.getAcquireTicketResult();
				if (re != null) {
					ticket = re.getTicket();
				    Token token2 = new Token();
				    token2.setId(1L);
				    if (ticket != null) {
				      token2.setToken(ticket);
				      token2.setCreatedDate(new Date());
				    } 
				    service.save(token2);
					PropertyConfiguration token = propertyService.findBySourceAndPropertyName("CREDITCARD", "TOKEN");
					token.setPropertyValue(ISOUtil.hexString(re.getTicket()));
					token.setCreatedDate(new Date());
					propertyService.updatePropertyConfiguration(token);
				}
			}
			return ticket;
		} catch (Exception e) {
			log.error("Error while generating token:{}", e);
			return null;
		}
	}

}
