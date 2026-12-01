package olivecrypto.imps.falcon.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.jpos.iso.ISOUtil;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ImpsFalconService;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ImpsFalcon;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.falcon.vo.Decisions1_10;
import olivecrypto.imps.falcon.vo.FalconReq;
import olivecrypto.imps.falcon.vo.FalconResponse;
import olivecrypto.imps.falcon.vo.Metadata;
import olivecrypto.imps.falcon.vo.Payload;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

/*
 * Service class for Falcon Outward posting. 
 * This class will prepare request for falcon and send to falcon and process the response from falcon and update the falcon table accordingly.
 */
@Service
@Slf4j
public class FalconOutwardpostingService {

	private PropertyService propertyService;
	private String clientIdFromHeader = "DT_AXIS_BANK_RT";
	public String debitAcctBranchId = null;
	private String firfalconrestrictedmsps = null;
	private String url;
	private WebClient webClient;
	private RestTemplate restTemplate;

	ImpsFalconService impsFalconService;
	ServiceProviderService serviceProviderService;
	//Constructor based dependency injection
	public FalconOutwardpostingService(PropertyService propertyService, ImpsFalconService impsFalconService,
			ServiceProviderService serviceProviderService,@Qualifier("falconRestTemplate")RestTemplate restTemplate, @Qualifier("falconWebClient")WebClient webClient) {
		this.propertyService = propertyService;
		this.impsFalconService = impsFalconService;
		this.serviceProviderService = serviceProviderService;
		this.restTemplate=restTemplate;
		this.webClient=webClient;
	}

	//Loading falcon related properties from database
	@PostConstruct
	public void init() {
		try {
			clientIdFromHeader = propertyService.findBySourceAndPropertyName("falcon.outward", "outwardClientIdFromHeader").getPropertyValue();
			debitAcctBranchId = propertyService.findBySourceAndPropertyName("falcon.outward", "debitAcctBranchId")	.getPropertyValue();
			firfalconrestrictedmsps = propertyService.findBySourceAndPropertyName("falcon.outward", "firfalconrestrictedmsps").getPropertyValue();
			url = propertyService.findBySourceAndPropertyName("falcon.outward", "url").getPropertyValue();
		} catch (Exception e) {
			log.error("falcon properties loading error details:{}", e);
		}
	}
	//Main method to process falcon posting for outward transaction
	public String processOutwardFalconposting(IMPSReqTrace impsReqTrace) {
		TranLog tranlog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		try {
			if (tranlog == null) {
				log.error("{}::{}TranLog is missing in contextMap",impsReqTrace.txnId,impsReqTrace.apiName);
				return ResultCode.ISSUER_INOPERATIVE;
			}			
			ServiceProvider sp=(ServiceProvider)impsReqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			if (sp != null && sp.isFalconServiceDisabled()) {
				log.info("{}::{} Falcon Service stopped for remittor account:{}",impsReqTrace.txnId,impsReqTrace.apiName,tranlog.getRemittoraccountnumber(), tranlog.getRequestid());
				return ResultCode.APPROVED;
			}
			if(isFalconRestrictTxn(firfalconrestrictedmsps,tranlog.getMspId() )) {
				log.info("{}::{} This fir Transaction. So, no need to send for Falcon Service",impsReqTrace.txnId,impsReqTrace.apiName);
				return ResultCode.APPROVED;
			}
			//Preparing falcon request
			FalconReq falconReq = prepareFalconRequest(tranlog, impsReqTrace,sp);
			log.info("{} :: {} Final outward Falcon Request: {}", impsReqTrace.txnId, impsReqTrace.apiName, Log.toJson(falconReq));
			SSLUtil.disableSslVerification();
			
	        // Insert Falcon entry
			ImpsFalcon impsFalcon = null;
			impsFalcon = getImpsFalcon(tranlog.getRrn(), tranlog.getRequestid());
			if (impsFalcon != null) {
				// Update existing record with new request
				impsFalconService.save(impsFalcon);
			}
			
			String fRequest = Log.toJson(falconReq);
			
			//Sending request to falcon and getting response
			FalconResponse response = requestToHost(fRequest, impsReqTrace);			
			if (response == null) {
				log.info("{} :: {} Didn't get response from Falcon Service for OUTWARD-TRANSACTION url:: {} rc:{}",impsReqTrace.txnId, impsReqTrace.apiName, url,ResultCode.APPROVED);
				return ResultCode.APPROVED;
			}
			//fetching falcon response code from response body
			String falconRespCode=getResponseCode(response);
			 // Update Falcon table
			if (impsFalcon != null) {
				// Update existing record with response
				impsFalcon.setIsFalconDeclined("FR".equals(falconRespCode) ? "Y" : "N");
				impsFalcon.setRemarks("FR".equals(falconRespCode) ? "Declined" : "Approved");
				impsFalcon.setModifiedDate(new Date());
				impsFalconService.save(impsFalcon);
			}
			// If falcon response code is approved then continue the transaction processing and return approved response code
			if (ResultCode.APPROVED.equals(falconRespCode)) {
				log.info("{}::{} falcon approved this transaction rc :: {}",impsReqTrace.apiName,impsReqTrace.txnId,falconRespCode);
				return ResultCode.APPROVED;
			}
			// If falcon response code is decline then stop the transaction processing and return falcon failure response code
			if (ResultCode.FALCON_FAILURE.equals(falconRespCode)) {
				log.info("{}::{} falcon declined this transaction rc :: {}",impsReqTrace.apiName,impsReqTrace.txnId,falconRespCode);
				return ResultCode.FALCON_FAILURE;
			}
		}
		catch (Exception e) {
			log.error("{} :: {} Exception in processOutwardFalconposting: {}", impsReqTrace.txnId, impsReqTrace.apiName,e.getMessage());
		    impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		return ResultCode.APPROVED;
	}
    //fetching falcon responsecode from response body
	public String getResponseCode(FalconResponse response) {
		if(response != null && response.payload != null && response.payload.decisions1_10 != null) {
			List<Decisions1_10> decLst = response.payload.decisions1_10;
			for(Decisions1_10 decition : decLst) {
				if(decition.code != null && decition.type != null) {
				if("decline".equals(decition.code.trim()) && "authAdvice".equals(decition.type.trim())) {
					return ResultCode.FALCON_FAILURE;
				}
			   }
			}
		}
		return ResultCode.APPROVED;
	}
	
	//Sending request to falcon using this method if rest template is enabled through property, otherwise using webclient.
	public FalconResponse requestToHost(String falconReq, IMPSReqTrace impsReqTrace) throws Exception {
		return Boolean.parseBoolean(propertyService.findBySourceAndPropertyName("falcon.outward", "rest.template.enabled").getPropertyValue())
					   ? requestToHostWithRestTemplate(falconReq, url,impsReqTrace)
					   : requestToHostwithWebClient(falconReq, impsReqTrace);
	}
	
	//Request to falcon using rest template
	public boolean isFalconRestrictTxn(String firfalconrestrictedmsps, String reqmspid) {
		boolean keyword = false;
		String msps[] = firfalconrestrictedmsps.split(",");
		for (String string : msps) {
			if (string.trim().matches(reqmspid.trim())) {
				keyword = true;
				log.info("FIR falcon Restricted MSP ::{} ", keyword);
				break;
			}

		}
		return keyword;
	}
	
	//Request to falcon using webclient
	private FalconReq prepareFalconRequest(TranLog tranlog, IMPSReqTrace impsReqTrace,ServiceProvider sp) {
		FalconReq falconReq = new FalconReq();
		falconReq.type = "Falcon:RBTRAN21";
		falconReq.metadata = new Metadata();
		Payload payload = new Payload();
		try {
			String time = FalconUtils.getHHMMSS("GMT");
			String timemillis = FalconUtils.getSSS("GMT");

			DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
			Date date = new Date();
			payload.setDebitDate(dateFormat.format(date));
			payload.setCreditDate(dateFormat.format(date));
			payload.setRecordCreationDate(ISOUtil.strpad(FalconUtils.getYYYMMDD(), 8));
			payload.setRecordCreationTime(ISOUtil.strpad(time, 6));
			payload.setRecordCreationMilliseconds(ISOUtil.strpad(timemillis, 3));
			payload.setTransactionDate(dateFormat.format(date));
			payload.setTransactionTime(ISOUtil.strpad(FalconUtils.getHHMMSS("IST"), 6));
			payload.setTransactionTimeMilliseconds(ISOUtil.strpad(FalconUtils.getSSS("IST"), 3));
			payload.setDebitAcctBankId(ISOUtil.strpad(FalconUtils.getVal("UTIB"), 20));
			payload.setDebitSegmentLevel(ISOUtil.strpad("A", 1));
			payload.setUserData14(tranlog.getBenename());
			
			if("P2AO".equalsIgnoreCase(tranlog.getTraninfo()) || "P2A".equalsIgnoreCase(tranlog.getTraninfo())) {
				payload.setCreditAcctNumber(tranlog.getBeneaccountnumber());
				payload.setCreditAccountDetails(tranlog.getBeneifsc());
				payload.setUserIndicator02(ISOUtil.strpad("B", 1));
			}

			if("P2PO".equalsIgnoreCase(tranlog.getTraninfo()) || "P2P".equalsIgnoreCase(tranlog.getTraninfo())) {
				String custacct = tranlog.getBenemmid() + tranlog.getBeneMobileNumber();
				payload.setCustomerAcctNumber(ISOUtil.strpad(FalconUtils.getVal(custacct), 40));
				payload.setCreditAcctNumber(ISOUtil.strpad(FalconUtils.getVal(custacct), 40));
				payload.setUserIndicator02(ISOUtil.strpad("M", 1));
				payload.setUserData26(tranlog.getBeneMobileNumber());
			}
			String logamount = null;		
			if(tranlog.getAmount()!=null) {
				logamount = ""+tranlog.getAmount();
				logamount = logamount.substring(0, logamount.length()-2)+"."+logamount.substring(logamount.length()-2);
			}
			//Amount left padding to 19 digits with leading zeros and 2 decimal places
			payload.setDebitAmount(StringUtils.leftPad(FalconUtils.getVal(logamount), 19, "0"));
			payload.setCreditAmount(StringUtils.leftPad(FalconUtils.getVal(logamount), 19, "0"));
			payload.setTransactionAmount(StringUtils.leftPad(FalconUtils.getVal(logamount), 19, "0"));
			payload.setTransactionType(ISOUtil.strpad("I", 1));
			
			if("48".equals(tranlog.getTrantype())) {
				P2AOutwardRequest req=(P2AOutwardRequest)impsReqTrace.contextMap.get("P2AREQPAY");
				payload.setCreditMessage(req.creditMessage);
				String amounts = getAmount(req.userData);			
				payload.setUserData11(ISOUtil.strpad(FalconUtils.getVal(amounts), 20));
			}else {
				P2POutwardRequest req=(P2POutwardRequest)impsReqTrace.contextMap.get("P2PREQPAY");
				payload.setCreditMessage(req.creditMessage);
				String amounts = getAmount(req.userData);			
				payload.setUserData11(ISOUtil.strpad(FalconUtils.getVal(amounts), 20));
			}
			//workflow
			payload.setWorkflow(ISOUtil.strpad(sp.getFalconworkflowval(),16));
			//channels
			payload.setAccessChannel(tranlog.getMspId());
			payload.setClientIdFromHeader(ISOUtil.strpad(FalconUtils.getVal(clientIdFromHeader), 16));
			payload.setGmtOffset(ISOUtil.strpad("+05.50", 6));
			payload.setCustomerAcctNumber(tranlog.getRemittoraccountnumber());
			payload.setDebitAcctNumber(tranlog.getRemittoraccountnumber());
			payload.setTransactionType(ISOUtil.strpad("I", 1));

			//mspid list check
			String mspidList=propertyService.findBySourceAndPropertyName("falcon.outward", "list.mspids").getPropertyValue();
			List<String> allowedIds = Arrays.asList(mspidList.split(","));
			if(tranlog.getMspId() != null && allowedIds.contains(tranlog.getMspId().trim())) {
				if("48".equals(tranlog.getTrantype())) {
					P2AOutwardRequest req=(P2AOutwardRequest)impsReqTrace.contextMap.get("P2AREQPAY");
					if (req != null) {// This is because we are not getting API request from context when Extra params are not passed in request
						payload.setExternalTransactionId(ISOUtil.strpad(FalconUtils.getVal(req.externalTransactionId), 32));
						setCommonfeilds(payload, req.customerId, req.deviceId, req.creditPayerName);
						payload.setDebitCustomerId(ISOUtil.strpad(FalconUtils.getVal(req.debitCustomerId), 20));
						payload.setSessionId(ISOUtil.strpad(FalconUtils.getVal(req.sessionId), 40));
					} else {
						payload.setExternalTransactionId(ISOUtil.strpad(FalconUtils.getVal(""), 32));
						setAdditionalParams(payload);
					}
					} else {
						P2POutwardRequest req = (P2POutwardRequest) impsReqTrace.contextMap.get("P2PREQPAY");
						if (req != null) {// This is because we are not getting API request from context when Extra params are not passed in request
							payload.setExternalTransactionId(ISOUtil.strpad(FalconUtils.getVal(req.externalTransactionId), 32));
							setCommonfeilds(payload, req.customerId, req.deviceId, req.creditPayerName);
							payload.setDebitCustomerId(ISOUtil.strpad(FalconUtils.getVal(req.debitCustomerId), 20));
							payload.setSessionId(ISOUtil.strpad(FalconUtils.getVal(req.sessionId), 40));
						} else {
							payload.setExternalTransactionId(ISOUtil.strpad(FalconUtils.getVal(""), 32));
							setAdditionalParams(payload);
						}
					}
			}else {
				payload.setExternalTransactionId(ISOUtil.strpad(FalconUtils.getVal(tranlog.getRequestid()), 32));
				payload.setCreditName(ISOUtil.strpad("", 60));
				setAdditionalParams(payload);
			}		
			payload.setTransactionReferenceNumber(ISOUtil.strpad(FalconUtils.getVal(tranlog.getRrn()), 32));
			payload.setOnUsFlag(tranlog.getTraninfo());
			payload.setDecision(ISOUtil.strpad("A", 1));
			payload.setUserIndicator01(ISOUtil.strpad("I", 1));
			payload.setTransactionReferenceNumber(ISOUtil.strpad(FalconUtils.getVal(tranlog.getRrn()), 32));
			payload.setUserData07(ISOUtil.strpad("", 10));
			//remittermobile no
			payload.setUserData12(tranlog.getRemittorMobileNumber());	
			//mspid
			payload.setServiceRepresentativeId(tranlog.getMspId());
			//debitname
			payload.setDebitName(tranlog.getRemittorname());
			//debitmessae
			payload.setDebitMessage(tranlog.getRemarks());
			falconReq.payload = payload;
		} catch (Exception e) {
			log.error("{} :: {} Exception while preparing FalconReq: {}", impsReqTrace.txnId, impsReqTrace.apiName,	e.getMessage(), e);
			impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		return falconReq;
	}

	public void setCommonfeilds(Payload payload, String customerId, String deviceId, String creditPayerName) {
		// Set customerId (trimmed to 20 chars if present) and pad to fixed length default to empty padded value when null
		payload.setCustomerIdFromHeader(customerId);
		// creditpayername length handled to 60 Characters.
		payload.setCreditName(creditPayerName);
		// Trim deviceId to 40 characters, format and pad to fixed length; default to blank padded value if null
		payload.setDeviceId(deviceId);
	}

	public String getAmount(String userData) {
		String amounts = null;
		if(userData!=null) {
			amounts = userData;
			if(!org.springframework.util.StringUtils.hasText(amounts)) {
				amounts = "00000000000000000.00";
			}else {
				amounts = amounts.replace(",", "");
				if(amounts.contains(".")) {
					//Convert amount to BigDecimal and truncate to 2 decimal places without rounding, returning plain string format
					BigDecimal bd = new BigDecimal(amounts);
				    bd = bd.setScale(2, RoundingMode.DOWN);
				    amounts = bd.toPlainString();
					amounts = amounts.substring(0, amounts.indexOf("."))+amounts.substring(amounts.indexOf("."),amounts.length());
					amounts = StringUtils.leftPad(FalconUtils.getVal(amounts), 20, "0");
				}else {
					amounts = StringUtils.leftPad(FalconUtils.getVal(amounts), 17, "0");
					amounts = amounts+"."+"00";
				}
			}
		}
		return amounts;
	}
	
	//Request to falcon using webclient
	public FalconResponse requestToHostwithWebClient(String falconReq, IMPSReqTrace impsReqTrace) throws Exception {
		try {
	        log.info("{}::{} Request To Falcon : {}", impsReqTrace.txnId, impsReqTrace.apiName,Log.toJson(falconReq));
	        Long falconRespBlocktime = Long.parseLong(propertyService.findBySourceAndPropertyName("falcon.outward","falconrespblocktime").getPropertyValue());//15000 ms
			FalconResponse response = webClient.post()
					.uri(url)
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.bodyValue(falconReq)
					.retrieve()
					.bodyToMono(FalconResponse.class)
					.block(Duration.ofMillis(falconRespBlocktime));
			
	        log.info("{}::{} Response From Falcon : {}", impsReqTrace.txnId, impsReqTrace.apiName,Log.toJson( response));
			return response;
		 } catch (Exception e) {
		     log.error("{}::{} Exception while Falcon verififcation", impsReqTrace.txnId, impsReqTrace.apiName, e);
			impsReqTrace.logTrace(e.getMessage(),IMPSReqTrace.PROCESS_END);
			return null;
		}
	}
	
	//Request to falcon using rest template
	public FalconResponse requestToHostWithRestTemplate(String req, String url, IMPSReqTrace impsReqTrace) {
		try {
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			HttpEntity<String> requestEntity = new HttpEntity<>(req, headers);
			ResponseEntity<FalconResponse> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity,FalconResponse.class);
			log.info("{}::{} Response From Falcon : {}", impsReqTrace.txnId, impsReqTrace.apiName,Log.toJson(response));
			return response.getBody();
		} catch (Exception e) {
			log.error("{}::{} Exception while Falcon verififcation using restTemplate", impsReqTrace.txnId, impsReqTrace.apiName,e.getMessage());
			impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
			return null;
		}
	}
	
	//This method is to set additional params in falcon request when those params are not coming from API request and mspid is in allowed list through property.
	private void setAdditionalParams(Payload payload) {
		payload.setDebitCustomerId(ISOUtil.strpad("", 20));
		payload.setCreditMessage(ISOUtil.strpad("", 100));
		payload.setDeviceId(ISOUtil.strpad(FalconUtils.getVal(""), 40));
		payload.setSessionId(ISOUtil.strpad(FalconUtils.getVal(""), 40));
	}

	//This method is to create entry in falcon table when request is sent to falcon for a transaction.
	private ImpsFalcon getImpsFalcon(String rrn, String requestid) {
		ImpsFalcon impsFalcon = new ImpsFalcon();
		impsFalcon.setRrn(rrn);
		impsFalcon.setCreatedDate(new Date());
		impsFalcon.setRequestid(requestid);
		impsFalcon.setIsRequestSentToFalcon("Y");
		return impsFalcon;
	}	
}
