package olivecrypto.imps.falcon.service;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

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
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.falcon.vo.FalconReq;
import olivecrypto.imps.falcon.vo.FalconResponse;
import olivecrypto.imps.falcon.vo.Metadata;
import olivecrypto.imps.falcon.vo.Payload;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class FalconinwardpostingService {

	private PropertyService propertyService;
	private String clientIdFromHeader = "DT_AXIS_BANK_RT";
	private String url;
	private WebClient webClient;
	private RestTemplate restTemplate;
	public FalconinwardpostingService(PropertyService propertyService,@Qualifier("falconRestTemplate") RestTemplate restTemplate, @Qualifier("falconWebClient") WebClient webClient) {
		this.propertyService = propertyService;
		this.restTemplate = restTemplate;
		this.webClient = webClient;
	}

	@PostConstruct
	public void init() {
		try {
			clientIdFromHeader = propertyService.findBySourceAndPropertyName("inwordClientIdFromHeader", "falcon.inward").getPropertyValue();
			this.url = propertyService.findBySourceAndPropertyName("url", "falcon.inward").getPropertyValue();
			
		} catch (Exception e) {
			log.error("FALCON PROPERTYLOAD ERROR::DETAILS:{}", e);
		}
	}

	public String processInwardFalconposting(IMPSReqTrace impsReqTrace) {
		TranLog tranlog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		try {
			FalconReq falconReq = prepareFalconRequest(tranlog, impsReqTrace);
			String fRequest = Log.toJson(falconReq);
			log.info("{}::{} Request To Falcon : {}", impsReqTrace.txnId, impsReqTrace.apiName, fRequest);
			
			FalconResponse response = requestToHost(fRequest, impsReqTrace);
			log.info("{}::{} Response From Falcon : {}", impsReqTrace.txnId, impsReqTrace.apiName,Log.toJson( response));
			if (response == null) {
				log.info("{} :: {} Didn't get response from Falcon Service for INWARD-TRANSACTION :: {}",impsReqTrace.txnId, impsReqTrace.apiName, url);
				 // Timeout scenario treated as success
			}
			if (response != null) {
				impsReqTrace.addNewEntry("FALCON_VERFICATION_COMPLETED");
				return FalconUtils.getRc(response, tranlog.getTxnid());
			} 
		}
		catch (Exception e) {
			log.error("{} :: {} Exception in processInwardFalconposting: {}", impsReqTrace.txnId, impsReqTrace.apiName, e);
		}
		return ResultCode.APPROVED;
	}

	private FalconReq prepareFalconRequest(TranLog tranlog, IMPSReqTrace impsReqTrace) {
		FalconReq falconReq = new FalconReq();
		falconReq.type = "Falcon:RBTRAN21";
		falconReq.metadata = new Metadata();
		Payload payload = new Payload();

		try {
			String time = FalconUtils.getHHMMSS("GMT");
			String timemillis = FalconUtils.getSSS("GMT");

			DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
			Date date = new Date();
			payload.setWorkflow(ISOUtil.strpad("DDARETAIL",16));
			payload.setDebitDate(dateFormat.format(date));
			payload.setCreditDate(dateFormat.format(date));
			payload.setRecordCreationDate(ISOUtil.strpad(FalconUtils.getYYYMMDD(), 8));
			payload.setRecordCreationTime(ISOUtil.strpad(time, 6));
			payload.setRecordCreationMilliseconds(ISOUtil.strpad(timemillis, 3));
			payload.setTransactionDate(dateFormat.format(date));
			payload.setTransactionTime(ISOUtil.strpad(FalconUtils.getHHMMSS("IST"), 6));
			payload.setTransactionTimeMilliseconds(ISOUtil.strpad(FalconUtils.getSSS("IST"), 3));
			payload.setAccessChannel("O");
			payload.setCreditName(ISOUtil.strpad("", 60));
			payload.setDepositWithdrawalFlag(ISOUtil.strpad("D", 1));
			payload.setDebitCustomerId(ISOUtil.strpad("", 20));
			payload.setDeviceId(ISOUtil.strpad("", 40));
			payload.setCreditSegmentLevel(ISOUtil.strpad("A", 1));
			payload.setAuthentication(ISOUtil.strpad("T", 1));
			payload.setSessionId(ISOUtil.strpad("", 40));
			payload.setServiceRepresentativeId(ISOUtil.strpad("IMPS", 20));
			payload.setClientIdFromHeader(ISOUtil.strpad(FalconUtils.getVal(clientIdFromHeader), 16));
			payload.setGmtOffset(ISOUtil.strpad("+05.50", 6));
			payload.setCustomerIdFromHeader(ISOUtil.strpad(FalconUtils.getVal(""), 20));
			payload.setCreditAcctBankId(ISOUtil.strpad(FalconUtils.getVal("UTIB"), 20));

			String debitacid = tranlog.getMid().substring(0, 3);
			payload.setDebitAcctBankId(ISOUtil.strpad(FalconUtils.getVal(debitacid), 20));
			payload.setDebitAcctBranchId(ISOUtil.strpad("", 20));

			if ("48".equalsIgnoreCase(tranlog.getTrantype().trim())) { // P2A
				impsReqTrace.addNewEntry("PREPARING P2A INWARD REQUEST");
				payload.setCustomerAcctNumber(ISOUtil.strpad(FalconUtils.getVal(tranlog.getBeneaccountnumber()), 40));
				payload.setCreditAcctNumber(ISOUtil.strpad(FalconUtils.getVal(tranlog.getBeneaccountnumber()), 40));
				payload.setUserIndicator02(ISOUtil.strpad("", 1));
			}

			if ("45".equalsIgnoreCase(tranlog.getTrantype().trim())) { // P2P
				impsReqTrace.addNewEntry("PREPARING P2P INWARD REQUEST");
				String custacct = tranlog.getBenemmid() + tranlog.getBeneMobileNumber();
				payload.setCustomerAcctNumber(ISOUtil.strpad(FalconUtils.getVal(custacct), 40));
				payload.setCreditAcctNumber(ISOUtil.strpad(FalconUtils.getVal(custacct), 40));
				payload.setUserIndicator02(ISOUtil.strpad("", 1));
			}

			payload.setDebitMessage(ISOUtil.strpad("", 100));
			payload.setCreditMessage(ISOUtil.strpad(FalconUtils.getVal(tranlog.getRemarks()), 100));
			payload.setDebitAcctNumber(ISOUtil.strpad(FalconUtils.getVal(tranlog.getRemittoraccountnumber()), 40));
			String logamount = "" + tranlog.getAmount();
			logamount = logamount.substring(0, logamount.length() - 2) + "."
					+ logamount.substring(logamount.length() - 2);
			payload.setDebitAmount(FalconUtils.leftPad(FalconUtils.getVal(logamount), 19, "0"));
			payload.setCreditAmount(FalconUtils.leftPad(FalconUtils.getVal(logamount), 19, "0"));
			payload.setTransactionAmount(FalconUtils.leftPad(FalconUtils.getVal(logamount), 19, "0"));
			payload.setTransactionType(ISOUtil.strpad("I", 1));
			payload.setOnUsFlag(ISOUtil.strpad("E", 1));
			payload.setDecision(ISOUtil.strpad("A", 1));

			payload.setUserIndicator01(ISOUtil.strpad("I", 1));
			payload.setTransactionReferenceNumber(ISOUtil.strpad(FalconUtils.getVal(tranlog.getRrn()), 32));
			payload.setUserData07(ISOUtil.strpad("", 10));

			if (tranlog.getRemittorMobileNumber().trim().length() == 12) {
				payload.setUserData12(ISOUtil.strpad("", 20));
			} else {
				payload.setUserData12(ISOUtil.strpad("", 20));
			}
			if(tranlog.getRemittorname()!=null) {
				payload.setDebitName(ISOUtil.strpad(FalconUtils.getVal(tranlog.getRemittorname().length()>60?tranlog.getRemittorname().substring(0, 60):tranlog.getRemittorname()), 60));
			}else {
				payload.setDebitName(ISOUtil.strpad(FalconUtils.getVal(""), 60));
			}
			payload.setExternalTransactionId(ISOUtil.strpad(FalconUtils.getVal(tranlog.getRrn()), 32));
			payload.setUserData26(ISOUtil.strpad(FalconUtils.getVal(tranlog.getBeneMobileNumber()), 20));

			falconReq.payload = payload;

		} catch (Exception e) {
			log.error("{} :: {} Exception while preparing FalconReq: {}", impsReqTrace.txnId, impsReqTrace.apiName, e);
		}

		return falconReq;
	}

	public FalconResponse requestToHostwithWebClient(String falconReq, IMPSReqTrace impsReqTrace) throws Exception {
		try {
	        Long falconRespBlocktime = Long.parseLong(propertyService.findBySourceAndPropertyName("falcon.inward","falconrespblocktime").getPropertyValue());//15000 ms
			FalconResponse response = webClient.post()
					.uri(url)
					.contentType(MediaType.APPLICATION_JSON)
					.accept(MediaType.APPLICATION_JSON)
					.bodyValue(falconReq)
					.retrieve()
					.bodyToMono(FalconResponse.class)
					.block(Duration.ofMillis(falconRespBlocktime)); 
			
			return response;
		 } catch (Exception e) {
			 log.error("{}::{} Exception while Falcon verififcation :{}", impsReqTrace.txnId, impsReqTrace.apiName, e.getMessage());
			 return null;
		}
	}
	
	
	
	public FalconResponse requestToHostWithRestTemplate(String falconReq, String url) throws Exception {

	    HttpHeaders headers = new HttpHeaders();
	    headers.setContentType(MediaType.APPLICATION_JSON);

	    HttpEntity<String> requestEntity = new HttpEntity<>(falconReq, headers);

	    ResponseEntity<FalconResponse> response = restTemplate.exchange(
	            url,
	            HttpMethod.POST,
	            requestEntity,
	            FalconResponse.class
	    );

	    return response.getBody();
	}

	public FalconResponse requestToHost(String falconReq, IMPSReqTrace impsReqTrace) throws Exception {
		String restTemplateEnabled = propertyService.findBySourceAndPropertyName("falcon.inward", "rest.template.enabled").getPropertyValue();
		if("true".equalsIgnoreCase(restTemplateEnabled)) {
			return	requestToHostWithRestTemplate(falconReq, url);
		}
		return requestToHostwithWebClient(falconReq, impsReqTrace);
	}
}
