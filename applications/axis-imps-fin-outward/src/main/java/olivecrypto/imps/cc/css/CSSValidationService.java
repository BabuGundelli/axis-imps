package olivecrypto.imps.cc.css;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.AESCryptoUtil;
import olivecrypto.imps.util.GsonUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

/**
 * @author BHARGAVKANDHUKURU
 *
 * Service responsible for performing Credit Card and Virtual Credit
 * Card validation * through the CSS Validation API by preparing and
 * encrypting requests, invoking the CSS service, decrypting and
 * validating responses, and saving Credit Card transaction details for
 * audit and tracking purposes.
 */
@Service
@Slf4j
public class CSSValidationService {

	PropertyService propertyService;
	CssValidationClient cssValidationClient;
	CreateCreditCardTranlogService createCreditCardTranlogService;
	
	public CSSValidationService(PropertyService propertyService, CssValidationClient cssValidationClient,
			CreateCreditCardTranlogService createCreditCardTranlogService) {
		this.propertyService = propertyService;
		this.cssValidationClient = cssValidationClient;
		this.createCreditCardTranlogService = createCreditCardTranlogService;
	}

	/** Performs CSS validation and returns the appropriate IMPS response code. */
	public String processCssPrimeEnquiry(IMPSReqTrace impsReqTrace) {
		try {
			TranLog tranLog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String creditAccount = (String) impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
			tranLog.setCreditaccountnumber(creditAccount);
			validateVirtualCreditCard(tranLog, impsReqTrace);
			CreditAmountValidationResponse response = invokeCssValidation(tranLog,impsReqTrace);
			return isValidResponse(response, impsReqTrace) ? ResultCode.TXN_SUCESS : ResultCode.INVALID_MAS;
		} catch (IMPSException e) {
			log.error("{}::{} Exception while processing CSS validation error :{} ", impsReqTrace.txnId, impsReqTrace.apiName, e.getDescription());
			return ResultCode.INVALID_MAS;
		}
		catch (Exception e) {
			log.error("{}::{} exception while processing CSS Prime Enquiry", impsReqTrace.txnId, impsReqTrace.apiName,e);
			return ResultCode.INVALID_MAS;
		}
	}
	
	/** Validates whether Virtual Credit Card transactions are enabled for processing.*/
	public void validateVirtualCreditCard(TranLog tranLog, IMPSReqTrace impsReqTrace) throws IMPSException {
		String beneAccount = tranLog.getBeneaccountnumber();
		if (StringUtils.isNotBlank(beneAccount) && beneAccount.length() == 16 && beneAccount.startsWith("91")) {
			String virtualCCDisabled = getProperty("creditcard", "virtual.cc.disabled");
			if ("true".equalsIgnoreCase(virtualCCDisabled)) {
				log.warn("{}::{} Virtual Credit Card transactions are disabled.", impsReqTrace.txnId,impsReqTrace.apiName);
				throw new IMPSException(ResultCode.INVALID_MAS,"Virtual Credit Card Disabled");
			}
		}
	}

	/** Invokes the CSS Validation API and returns the decrypted validation response. */
	public CreditAmountValidationResponse invokeCssValidation(TranLog tranLog,IMPSReqTrace impsReqTrace) throws IMPSException {
		String aesKey = getProperty("imps.creditcard.css", "aes.256.key");
		String algorithm = getProperty("imps.creditcard.css", "encryption.algorithm");
		
		CreditAmountValidationRequest request = prepareCssValidationRequest(tranLog,impsReqTrace);
		String encryptedRequest = AESCryptoUtil.encryptAES(GsonUtil.getGson().toJson(request), aesKey,algorithm);
		log.info("{}::{} CSS API Validation Encryption Request: {}", impsReqTrace.txnId, impsReqTrace.apiName,encryptedRequest);
		String response = cssValidationClient.requestToHost(encryptedRequest, impsReqTrace);
		if (StringUtils.isBlank(response)) {
			log.error("{}::{} Invalid CSS Prime encrypted response received. Response: {}", impsReqTrace.txnId,	impsReqTrace.apiName, response);
			throw new IMPSException(ResultCode.INVALID_MAS, "Invalid CSS Response");
		}
		log.info("{}::{} CSS Validation API encrypted Response : {}", impsReqTrace.txnId, impsReqTrace.apiName,	response);
		CreditAmountValidationResponse cssResponse = decryptResponse(response, aesKey, algorithm,impsReqTrace);
		/*capturing the request and response details in tbl_imps_creditcard_tranlog table*/
		createCreditCardTranlogService.saveCreditCardTranLog(tranLog, cssResponse, impsReqTrace, isValidResponse(cssResponse, impsReqTrace));
		return cssResponse;
	}
	
	/** Decrypts the CSS Validation API response and converts it into a response object. */
	public CreditAmountValidationResponse decryptResponse(String response, String aesKey, String algorithm,
			IMPSReqTrace impsReqTrace) throws IMPSException {
		
		response = response.trim();
		if (response.startsWith("\"") && response.endsWith("\""))
			response = response.substring(1, response.length() - 1);
		
		String decryptedJson =AESCryptoUtil.decryptAES(response, aesKey,algorithm);
		log.info("{}::{} CSS Validation API Decrypted Response : {}", impsReqTrace.txnId, impsReqTrace.apiName,	decryptedJson);
		return GsonUtil.getGson().fromJson(decryptedJson, CreditAmountValidationResponse.class);
	}
	
	/** Checks whether the CSS validation response is successful. */
	public boolean isValidResponse(CreditAmountValidationResponse response, IMPSReqTrace impsReqTrace) {
		if (response == null || response.getResponse() == null || response.getResponse().getHeader() == null
				|| response.getResponse().getBody() == null
				|| response.getResponse().getBody().getCreditAmountValidationResponse() == null) {
			log.warn("{}::{} CSS Validation response is null or incomplete", impsReqTrace.txnId, impsReqTrace.apiName);
			return false;
		}
		CreditAmountValidationResponse.Header header = response.getResponse().getHeader();
		CreditAmountValidationResponse.CreditAmountValidation validation = response.getResponse().getBody().getCreditAmountValidationResponse();
		boolean valid = "Success".equalsIgnoreCase(header.getResult()) && "000".equalsIgnoreCase(header.getRespCode())
				&& "Yes".equalsIgnoreCase(validation.getIsAllowed());
		return valid;
	}
	
	/** Prepares the CSS Validation request from transaction details. */
	public CreditAmountValidationRequest prepareCssValidationRequest(TranLog tranlog, IMPSReqTrace impsReqTrace) throws IMPSException {
		try {
			String channelUsername = getProperty("imps.creditcard.css", "channel.username");
			String channelPassword = getProperty("imps.creditcard.css", "channel.password");
			String channelId = getProperty("imps.creditcard.css", "channel.id");
			CreditAmountValidationRequest request = new CreditAmountValidationRequest();
			CreditAmountValidationRequest.Request req = new CreditAmountValidationRequest.Request();
			CreditAmountValidationRequest.Header header = new CreditAmountValidationRequest.Header();
			CreditAmountValidationRequest.SessionInfo sessionInfo = new CreditAmountValidationRequest.SessionInfo();
			CreditAmountValidationRequest.Body body = new CreditAmountValidationRequest.Body();
			CreditAmountValidationRequest.CreditAmountValidation validation = new CreditAmountValidationRequest.CreditAmountValidation();
			String beneAccount = tranlog.getBeneaccountnumber();

			sessionInfo.setUserName(channelUsername);
			sessionInfo.setPassword(channelPassword);
			sessionInfo.setChannelId(channelId);

			header.setSessionInfo(sessionInfo);
			req.setHeader(header);
			/* CSS Prime expects a 15-digit ReferenceId. The generated IMPS RRN is 12 digits, 
			 * so the prefix "902" is added to make it a valid 15-digit ReferenceId. */
			validation.setReferenceId("902" + tranlog.getRrn());
			validation.setChannel("IMPS");
			validation.setProductCode("CC");
			validation.setAmount(BigDecimal.valueOf(tranlog.getAmount()).divide(BigDecimal.valueOf(100)).setScale(2).toPlainString());
			
			if (StringUtils.isNotBlank(beneAccount) && beneAccount.length() == 16 && beneAccount.startsWith("91")) {
				// Virtual Credit Card
				validation.setIdentifierType("Mobile");
				validation.setMobileNo(beneAccount.substring(2, 12));
				validation.setCardNo(beneAccount);
				validation.setCardLast4Digit(beneAccount.substring(12));
			} else {
				// Normal Credit Card
				validation.setIdentifierType("Card");
				validation.setMobileNo("");
				validation.setCardNo(beneAccount);
				validation.setCardLast4Digit("");
			}
			body.setCreditAmountValidation(validation);
			req.setBody(body);
			request.setRequest(req);
			log.info("{}::{} CSS API Validation plain Request: {}", impsReqTrace.txnId, impsReqTrace.apiName,GsonUtil.getGson().toJson(request));
			return request;
		} catch (Exception e) {
			log.error("{}::{} Exception while preparing CSS API Validation Request",impsReqTrace.txnId, impsReqTrace.apiName,e);
			throw new IMPSException(ResultCode.INVALID_MAS, "Exception while preparing CSS API Request");
		}
	}
	
	/** Retrieves the configured property value from the property service. */
	public String getProperty(String source, String property) {
		return propertyService.findBySourceAndPropertyName(source, property).getPropertyValue();
	}
	public boolean isCssVirtualCCEnabled() {
	    return Boolean.parseBoolean(getProperty("imps.creditcard.css.enquiry", "virtual.cc.enable"));
	}
}
