package olivecrypto.imps.cc.service;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.xml.transform.stream.StreamResult;

import org.jpos.iso.ISOUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.stream.JsonReader;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cc.virtual.post.vo.CreditCardBody;
import olivecrypto.imps.cc.virtual.post.vo.CreditCardHeader;
import olivecrypto.imps.cc.virtual.post.vo.CreditCardMainRequest;
import olivecrypto.imps.cc.virtual.post.vo.CreditCardRequestBody;
import olivecrypto.imps.cc.virtual.post.vo.CreditCardRequestMain;
import olivecrypto.imps.cc.virtual.post.vo.CreditCardResponseMain;
import olivecrypto.imps.cc.virtual.post.vo.CreditCardSubHeader;
import olivecrypto.imps.cc.virtual.post.vo.DecryptionResponse;
import olivecrypto.imps.cc.virtual.post.vo.FetchCardStatusRequest;
import olivecrypto.imps.cc.virtual.post.vo.RequestBody;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.CreditCardTranlogService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CreditCardTranlog;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.falcon.service.SSLUtil;
import olivecrypto.imps.util.GsonUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.ArrayOfString;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiry;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiryRequest;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityInquiryResponse2;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.EntityType;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Header;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Paging;
import olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices.Result;

@Service
@Slf4j
public class EnquiryCreditCard {

	CreditClient creditCardApi;
	TranLogService tranLogService;
	PropertyService propertyService;
	@Resource(name = "jaxb2MarshallerCreditCard")
	Jaxb2Marshaller jaxb2Mashaller;

	@Value("${creditcard.verify.url}")
	public String ccurl;
	@Value("${creditcard.verify.statuss}")
	public String ccCardSatuss;
	@Value("${creditcard.verify.response.print}")
	public boolean printResponse;
	@Value("${creditcard.encryption.key}")
	public String publicKey;
	@Value("${creditcard.verify.requestid:AE.ESB.PRIME.SDBSP.001}")
	public String requestId;
	@Value("${creditcard.verify.requestversion:1.0}")
	public String version;
	@Value("${creditcard.verify.channelid:ESB}")
	public String channelid;
	
	ESBPostUtil fastTagJsonPostUtil;

	CreditCardTranlogService creditcardService;
	
	public EnquiryCreditCard(TranLogService tranLogService, PropertyService propertyService,
		  ESBPostUtil fastTagJsonPostUtil,
			CreditCardTranlogService creditcardService, CreditClient creditCardApi) {
		this.tranLogService = tranLogService;
		this.propertyService = propertyService;
		this.fastTagJsonPostUtil = fastTagJsonPostUtil;
		this.creditcardService = creditcardService;
		this.creditCardApi = creditCardApi;
	}

	public String processEnquiry(IMPSReqTrace impsReqTrace) {
		try {
			String creditAccountNumber = (String)impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
			String token = propertyService.findBySourceAndPropertyName("CREDITCARD", "TOKEN").getPropertyValue();
			TranLog tranlog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			tranlog.setCreditaccountnumber(creditAccountNumber);
			log.info("{}::{} Crecdit Card >>>>>>>>>>>>>>{} ",impsReqTrace.apiName, impsReqTrace.txnId, tranlog.getBeneaccountnumber() );
			if (tranlog.getBeneaccountnumber().length() == 16 && tranlog.getBeneaccountnumber().startsWith("91")) {
				String virtualCCdisabled = propertyService.findBySourceAndPropertyName("creditcard", "virtual.cc.disabled").getPropertyValue();
				if("true".equalsIgnoreCase(virtualCCdisabled)){
					log.warn("{}::{} As Of now Virtual credit card transactions disabled:{}", impsReqTrace.apiName, impsReqTrace.txnId, virtualCCdisabled);
					return ResultCode.INVALID_MAS;
				}
				log.info("{}::{} VirtualNumber :{}  size : {} rrn : {}", tranlog.getBeneaccountnumber(), tranlog.getBeneaccountnumber().length(), tranlog.getRrn());
				String mobileno = tranlog.getBeneaccountnumber().substring(0, 12);
				log.info("{}::{} Credit card mobileno :: {} ",impsReqTrace.apiName, impsReqTrace.txnId, mobileno);
				String lastfour = tranlog.getBeneaccountnumber().substring(12, 16);
				log.info("{}::{} Credit card last four characters :{}",impsReqTrace.apiName, impsReqTrace.txnId, lastfour);
				CreditCardRequestMain creditRequest = new CreditCardRequestMain();
				CreditCardMainRequest creditcardrmainrequest = new CreditCardMainRequest();
				CreditCardHeader h = new CreditCardHeader();
				CreditCardSubHeader sh = new CreditCardSubHeader();
				sh.requestUUID = tranlog.getRrn() != null ? tranlog.getRrn() : "ESB223434";
				sh.serviceRequestId = requestId;
				sh.serviceRequestVersion = version;
				sh.channelId = channelid;
				h.setSubHeader(sh);
				CreditCardBody b = new CreditCardBody();
				FetchCardStatusRequest fetchCardStatusRequest = new FetchCardStatusRequest();
				CreditCardRequestBody requestBody = new CreditCardRequestBody();
				RequestBody req = new RequestBody();
				req.cardNumber = lastfour;
				req.mobileNumber = mobileno;
				requestBody.requestBody = req;
				log.info("{}::{} Before Encryption data: {}",impsReqTrace.apiName, impsReqTrace.txnId, GsonUtil.getGson().toJson(requestBody));
				fetchCardStatusRequest.encryptedRequest = CreditCardUtil.encryptAES128(GsonUtil.getGson().toJson(requestBody),
						publicKey);
				b.setFetchCardStatusRequest(fetchCardStatusRequest);
				creditcardrmainrequest.header = h;
				creditcardrmainrequest.body = b;
				creditRequest.request = creditcardrmainrequest;
				log.info("{}::{} creditcard.verify.url: {}",impsReqTrace.apiName, impsReqTrace.txnId, ccurl);
				log.info("{}::{} CreditCard Verification Request:{} ",impsReqTrace.apiName, impsReqTrace.txnId, GsonUtil.getGson().toJson(creditRequest));
				SSLUtil.disableSslVerification();
				String response = fastTagJsonPostUtil.jsonPost(GsonUtil.getGson().toJson(creditRequest), ccurl);
				if (response == null) {
					log.info("{}::{}  CREDIT CARD ENQUIRY NO RESPONSE>>>>>>>>>>>",impsReqTrace.apiName, impsReqTrace.txnId);
					tranlog.setResponsecode(ResultCode.INVALID_MAS);// Invalid Beneficiary Mobile Number/MMID
					impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
					return ResultCode.INVALID_MAS;
				}
				JsonReader j = new JsonReader(new StringReader(response));
				j.setLenient(true);
				CreditCardResponseMain creditcardResponse = GsonUtil.getGson().fromJson(j, CreditCardResponseMain.class);
				if (printResponse) {
					log.info("{}::{} Credit Card Response: {}", impsReqTrace.apiName, impsReqTrace.txnId,
							creditcardResponse == null ? "null" : GsonUtil.getGson().toJson(creditcardResponse));	
				}
				if (creditcardResponse != null) {
					String encryptedResponse = creditcardResponse.response.body.fetchCardStatusResponse
							.getEncryptedResponse();
					String decryptAES128 = CreditCardUtil.decryptAES128(encryptedResponse, publicKey);
					ObjectMapper objectMapper = new ObjectMapper();
					DecryptionResponse responseBody = objectMapper.readValue(decryptAES128, DecryptionResponse.class);
					log.info("{}::{} Decryption Response :{} ", impsReqTrace.apiName, impsReqTrace.txnId,GsonUtil.getGson().toJson(responseBody));
					String cardNumber = responseBody.responseBody.record.cardNumber.trim();
					String cardStatus = responseBody.responseBody.record.cardStatus;
					String mobileNumber = responseBody.responseBody.record.mobileNumber;
					String accountSerNumber = responseBody.responseBody.record.accountSerNumber;
					impsReqTrace.contextMap.put(ReqTraceFields.VIRTUALCREDITCARDNUM, cardNumber);
					if (cardStatus != null && isContains(cardStatus)) {
						log.info("{}::{} Storing ESB Response in tbl_imps_Credit_card_tranlog table",impsReqTrace.apiName, impsReqTrace.txnId);
						storeCreditCardTranlog(accountSerNumber, mobileNumber, cardNumber, tranlog.getRrn(),
								tranlog.getAmount(), "00", "CC", impsReqTrace);
						impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
						return "00";
					} else {
						log.info("{}::{} Storing ESB Response in tbl_imps_Credit_card_tranlog table ",impsReqTrace.apiName, impsReqTrace.txnId);
						log.info("{}::{} Card status does not match the configured card status. Received Card Status: {}",
								impsReqTrace.apiName, impsReqTrace.txnId, cardStatus);
						tranlog.setResponsecode(ResultCode.INVALID_MAS);
						storeCreditCardTranlog(accountSerNumber, mobileNumber, cardNumber, tranlog.getRrn(),tranlog.getAmount(), ResultCode.INVALID_MAS, "CC", impsReqTrace);
						impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
						return ResultCode.INVALID_MAS;
					}

				} else {
					log.info("{}::{} Response not Reviced for CreditCard Verification Request",impsReqTrace.apiName, impsReqTrace.txnId);
					tranlog.setResponsecode(ResultCode.INVALID_MAS);
				}
			} else {
				EntityInquiry enq = new EntityInquiry();
				EntityInquiryRequest en = new EntityInquiryRequest();
				Header header = new Header();
				Paging p = new Paging();
				p.setKey("M");
				p.setSize(0);
				header.setMessageID(tranlog.getRrn() + "");
				header.setTicket(ISOUtil.hex2byte((String) token));
				en.setHeader(header);
				List<String> list = new ArrayList<String>();
				list.add(tranlog.getBeneaccountnumber());
				ArrayOfString s1 = new ArrayOfString();
				s1.getString().add(tranlog.getBeneaccountnumber());
				en.setNumbers(s1);
				en.setEntity(EntityType.ACCOUNT);
				en.setReference(67);
				en.setPaging(p);
				enq.setXmlRequest(en);

				String url1 = propertyService.findBySourceAndPropertyName("CREDITCARD", "url")
						.getPropertyValue();

				String soapAction = propertyService.findBySourceAndPropertyName("CREDITCARD", "soapAction")
						.getPropertyValue();

				StringWriter sw1 = new StringWriter();
				jaxb2Mashaller.marshal(enq, new StreamResult(sw1));

				log.info("{}::{} CREDIT CARD ENQUIRY REQUEST  URL  >>>>>>>>>>>{}:{}",impsReqTrace.apiName, impsReqTrace.txnId, url1, new Date());
				log.info("{}::{} CREDIT CARD ENQUIRY REQUEST  ACTION >>>>>>>>>>>{}::{}",impsReqTrace.apiName, impsReqTrace.txnId, soapAction, new Date());
				String xmlString = sw1.toString();
				xmlString = CreditCardUtil.getMaskedAccount(xmlString, tranlog.getBeneaccountnumber());
				log.info("{}::{} CREDIT CARD ENQUIRY REQUEST  >>>>>>>>>>>{}::{}", impsReqTrace.apiName, impsReqTrace.txnId, xmlString, new Date());

				EntityInquiryResponse2 response = creditCardApi.enquiryCreditCard(enq, url1, soapAction);

				if (response == null) {
					tranlog.setResponsecode("MQ");
					impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
					return "MQ";
				}

				if (response != null) {

					StringWriter sw = new StringWriter();
					jaxb2Mashaller.marshal(response, new StreamResult(sw));
					String xmlString1 = sw.toString();
					xmlString1 = CreditCardUtil.getMaskedAccount(xmlString1, tranlog.getBeneaccountnumber());

					Result resultcode = response.getEntityInquiryResult().getResult();

					log.info("{}::{}>>>>>>>>>>>>>>RESULT OF CREDIT CARD >>>>>>>>>>>>>>>>>>>>>{}",impsReqTrace.apiName, impsReqTrace.txnId,resultcode.getCode());
					if (resultcode.getCode() != 0) {
						tranlog.setResponsecode(ResultCode.INVALID_MAS);
						impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
						return ResultCode.INVALID_MAS;

					}else {
						impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
						return ResultCode.TXN_SUCESS;
					}
				}
			}
		} catch (Exception e) {
			log.error("{}::{} Exception while posting enquiry request to creditcard service details:{}",impsReqTrace.txnId, impsReqTrace.apiName, e);
			return ResultCode.INVALID_MAS;
		}
		return null;
	}

	public void storeCreditCardTranlog(String virtualnumber, String mobile, String cardNumber, String rrn,
			Integer amount, String responcecode, String string, IMPSReqTrace impsReqTrace) {

		try {
			CreditCardTranlog cTnlog = new CreditCardTranlog();
			cTnlog.setAmount(String.valueOf(amount));
			cTnlog.setCardnumber(cardNumber);
			cTnlog.setVirtualnumber(virtualnumber);
			cTnlog.setVerifyrc(responcecode);
			cTnlog.setMobile(mobile);
			cTnlog.setCreatedate(new Date());
			cTnlog.setUpdatedate(new Date());
			cTnlog.setRrn(rrn);
			creditcardService.save(cTnlog);
		} catch (Exception e) {
			log.error("{}::{} Exception in storeCreditCardTranlog details::{}", impsReqTrace.apiName, impsReqTrace.txnId, e);
		}

	}

	public boolean isContains(String catdstatus) {
		String[] s = ccCardSatuss.split("\\,");
		String[] arg2 = s;
		int arg3 = s.length;
		for (int arg4 = 0; arg4 < arg3; ++arg4) {
			String string = arg2[arg4];
			if (catdstatus.equals(string)) {
				log.info("Card Status accepted");
				return true;
			}
		}
		return false;
	}

}
