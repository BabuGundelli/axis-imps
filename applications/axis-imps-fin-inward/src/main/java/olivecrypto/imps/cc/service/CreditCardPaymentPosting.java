package olivecrypto.imps.cc.service;

import java.io.StringWriter;
import java.math.BigDecimal;
import java.util.Date;

import javax.xml.transform.stream.StreamResult;

import org.jpos.iso.ISOUtil;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CreditCardTranlogService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Header;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Paging;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.PostTo;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.PostTransaction;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.PostTransactionRequest;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.PostTransactionResponse;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Result;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.TransactionReferenceType;


@Service
@Slf4j
public class CreditCardPaymentPosting {

	CreditClient creditCardApi;
	TranLogService tranLogService;
	PropertyService propertyService;
	CreditCardTranlogService creditCardTranlogService;
	@Resource(name = "jaxb2MarshallerCreditCard")
	Jaxb2Marshaller jaxb2Mashaller;
	public CreditCardPaymentPosting(CreditClient creditCardApi, TranLogService tranLogService,
			PropertyService propertyService, CreditCardTranlogService creditCardTranlogService) {
		this.creditCardApi = creditCardApi;
		this.tranLogService = tranLogService;
		this.propertyService = propertyService;
		this.creditCardTranlogService = creditCardTranlogService;
	}


	public void processPaymentPosting(IMPSReqTrace impsReqTrace) {
		try {
			TranLog tranlog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String creditAccNumber = (String)impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
			tranlog.setCreditaccountnumber(creditAccNumber);
			String beneAccount = null;
			if (tranlog.getBeneaccountnumber().length() == 16 && tranlog.getBeneaccountnumber().startsWith("91")) {
				beneAccount = (String)impsReqTrace.contextMap.get(ReqTraceFields.VIRTUALCREDITCARDNUM);
			}
			String ac = beneAccount != null ? beneAccount : tranlog.getBeneaccountnumber();
			log.info("{}::{} Credit Card number for Posting :{}  for rrn:{} ", impsReqTrace.apiName, impsReqTrace.txnId,
					ac, tranlog.getRrn());

			String amount = new BigDecimal(tranlog.getAmount()).divide(new BigDecimal("100")).toPlainString();
			PostTransaction pt = new PostTransaction();
			PostTransactionRequest en = new PostTransactionRequest();
			Header header = new Header();
			Paging paging = new Paging();
			header.setCorrelationID("");
			header.setMessageID(tranlog.getRrn() + "");
			PropertyConfiguration token = propertyService.findBySourceAndPropertyName("CREDITCARD", "TOKEN");
			header.setTicket(ISOUtil.hex2byte((String) token.getPropertyValue()));
			paging.setKey("C");
			paging.setSize(0);
			en.setReference(TransactionReferenceType.C);

			en.setHeader(header);
			en.setNumber(ac);
			en.setAmount(new BigDecimal(amount));
			en.setCurrency("356");
			en.setPostTo(PostTo.CARD);
			en.setText("IMPS PAYMENT#" + tranlog.getRrn());
			en.setType("PAYMT");
			en.setReason("IP2A");
			en.setTrxnDate("");
			en.setValueDate("");
			pt.setXmlRequest(en);
			String url1 = propertyService.findBySourceAndPropertyName("CREDITCARD", "posting.url").getPropertyValue();

			String soapAction = propertyService.findBySourceAndPropertyName("CREDITCARD", "posting.soap.action")
					.getPropertyValue();

			StringWriter sw = new StringWriter();
			jaxb2Mashaller.marshal(pt, new StreamResult(sw));
			String xmlString = sw.toString();
			xmlString = CreditCardUtil.getMaskedAccount(xmlString, ac);
			log.info("{}::{} : CREDIT CARD PAYMENT POSTING REQUEST {}", impsReqTrace.apiName, impsReqTrace.txnId,
					xmlString + ":" + new Date());
			PostTransactionResponse response = creditCardApi.postCreditCard(pt, url1, soapAction);
			impsReqTrace.addNewEntry("CC_PAYMENTPOSTING_COMPLETED");

			int status = 0;
			Result result = null;
			if (response != null) {
				StringWriter sw1 = new StringWriter();
				jaxb2Mashaller.marshal(response, new StreamResult(sw1));
				String xmlString1 = sw1.toString();
				xmlString1 = CreditCardUtil.getMaskedAccount(xmlString, tranlog.getBeneaccountnumber());
				log.info("{}::{} : CREDIT CARD PAYMENT POSTING RESPONSE {}:{}", impsReqTrace.apiName,
						impsReqTrace.txnId, xmlString1, new Date());
				if (response.getPostTransactionResult().getResult() != null) {
					if (response.getPostTransactionResult().getResult() != null)
						result = response.getPostTransactionResult().getResult();
					status = result != null ? result.getCode() : 0;

					log.info("{}::{} RRN:{} >>>>>>>>>>>>>>>>>>>>>>CREDIT CARD PAYMENT POSTING RESPONSE>>>>>>>>>>>>>>>>>>>>>>>>{}", impsReqTrace.apiName,
							impsReqTrace.txnId,tranlog.getRrn(), status);
				
				} else {
					log.info("{}::{} CREDIT CARD PAYMENT POSTING NO RESPONSE ", impsReqTrace.apiName,
							impsReqTrace.txnId);
				}
			}
		} catch (Exception e) {
			log.error("{}::{} Exception while credit card payment posting details:{}", impsReqTrace.apiName,
					impsReqTrace.txnId, e);
		}

	}
}
