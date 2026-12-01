package olivecrypto.imps.benelookup.service;

import java.io.StringReader;
import java.util.Arrays;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;

import olivecrypto.imps.benelookup.ReqBeneDetailsService;
import olivecrypto.imps.benelookup.esb.vo.Body;
import olivecrypto.imps.benelookup.esb.vo.CommonResponse;
import olivecrypto.imps.benelookup.esb.vo.ESBEncyBody;
import olivecrypto.imps.benelookup.esb.vo.ESBPostService;
import olivecrypto.imps.benelookup.esb.vo.ESBRequestbody;
import olivecrypto.imps.benelookup.esb.vo.ESBResponseBody;
import olivecrypto.imps.benelookup.esb.vo.GetBeneficiaryNameRequest;
import olivecrypto.imps.benelookup.esb.vo.Header;
import olivecrypto.imps.benelookup.esb.vo.InwardESBRequest;
import olivecrypto.imps.benelookup.esb.vo.Request;
import olivecrypto.imps.benelookup.esb.vo.RequestBody;
import olivecrypto.imps.benelookup.esb.vo.SubHeader;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqBeneDetailsData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.meta.benelookup.RespBeneDetailsService;
import olivecrypto.imps.util.AES128Encryption;
import olivecrypto.imps.util.BeneSSLUtil;
import olivecrypto.imps.util.ResultCode;

@Service
public class ReqBeneDetailsServiceImpl implements ReqBeneDetailsService{
	
	private Logger log = LoggerFactory.getLogger("ESB");

	ESBPostService postService;
   
	PropertyService propertyService;
   
	RespBeneDetailsService respBeneDetailsService;
   
	ReqBeneDetailsServiceImpl(RespBeneDetailsService respBeneDetailsService, PropertyService propertyService, ESBPostService postService){
		this.postService = postService;
		this.propertyService = propertyService;
		this.respBeneDetailsService = respBeneDetailsService;
	}
   
	Gson gson = new Gson();

	@Override
   public void process(ReqBeneDetailsData reqBeneDetailsData) {
		try {
			log.info("{} :: {} Processing ReqBeneDetails",reqBeneDetailsData.impsReqTrace.txnId,reqBeneDetailsData.impsReqTrace.apiName);
			String benename=null;
			String benelookup = propertyService.findBySourceAndPropertyName("bene.name.lookup.enable", "inward").getPropertyValue();
			reqBeneDetailsData.impsReqTrace.addNewEntry("BENE LOOKUP IS ENABLED");
			 boolean enable = StringUtils.hasText(benelookup) && Boolean.parseBoolean(benelookup);
			 if(!enable) {
				log.info("{} :: {} Bene name lookup inward is Dissabled :{}",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName,enable);
				respBeneDetailsService.sendResponse(reqBeneDetailsData,benename,ResultCode.BENEFICIARY_RESPONSE_TIMEOUT);
				return;
				}	
				log.info("{} :: {} Bene name lookup inward is enabled",reqBeneDetailsData.impsReqTrace.txnId,reqBeneDetailsData.impsReqTrace.apiName);
			String errorcode=null;
			try {
				InwardESBRequest esbreqest=new InwardESBRequest();
				Request request = new Request();
				Header header = new Header();
				SubHeader subHeader = new SubHeader();
				String channelId = propertyService.findBySourceAndPropertyName("bene.name.lookup.channelid", "inward").getPropertyValue();
				subHeader.channelId=StringUtils.hasText(channelId)?channelId:"IMPS";
				subHeader.requestUUID=reqBeneDetailsData.getTxn().getId();
				String version = propertyService.findBySourceAndPropertyName("bene.name.lookup.servicerequestversion", "inward").getPropertyValue();
				subHeader.serviceRequestVersion=StringUtils.hasText(version)?version:"1.0";
				String servicerequestid = propertyService.findBySourceAndPropertyName("bene.name.lookup.servicerequestid", "inward").getPropertyValue();
				subHeader.serviceRequestId=StringUtils.hasText(servicerequestid)?servicerequestid:"AE.IMPS.COMP.GBN.SSTP.001";
				header.subHeader=subHeader;
				request.header=header;
				ESBRequestbody esb=new ESBRequestbody();
				Body body=new Body();  
				if(reqBeneDetailsData.getBeneAccontNum()!=null){
				RequestBody requestBody=new RequestBody();
				requestBody.requestId=reqBeneDetailsData.getTxn().getId();
				requestBody.remitterName=reqBeneDetailsData.getRemitterName();
				requestBody.ifscCode=reqBeneDetailsData.getBeneIFSC();
				requestBody.accountNumber=reqBeneDetailsData.getBeneAccontNum();
				esb.requestBody=requestBody;
				String publicKey = propertyService.findBySourceAndPropertyName("bene.name.lookup.publickey", "aeskey.in").getPropertyValue();
				String encRequest = AES128Encryption.encryptAES128(gson.toJson(esb), publicKey);
				if(!StringUtils.hasText(encRequest)) {
               	log.info("{} :: {} Encryption issue ",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName);
					respBeneDetailsService.sendResponse(reqBeneDetailsData,benename,errorcode);
					return;
				}
				log.info("{} :: {} After Encrypting RequestBody:{} ",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace,encRequest);
				GetBeneficiaryNameRequest getnameRequest=new GetBeneficiaryNameRequest();
				getnameRequest.encryptedRequest=encRequest;
				body.getBeneficiaryNameRequest=getnameRequest;
				request.body=body;
				esbreqest.request=request;
				String esbUrl = propertyService.findBySourceAndPropertyName("bene.name.lookup.esburl", "inward").getPropertyValue();
				log.info("{} :: {} Inward ESB requestUrl:{} requestbody :{}",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName,esbUrl,gson.toJson(esbreqest));
				try {
					BeneSSLUtil.disableSslVerification();
					reqBeneDetailsData.impsReqTrace.addNewEntry("SENDING REQUEST TO ESB SERVICE");
					String resp = postService.jsonPost1(gson.toJson(esbreqest), esbUrl);
					reqBeneDetailsData.impsReqTrace.addNewEntry("RECEIVED RESPONSE FROM ESB SERVICE");
					log.info("ESB Response for ReqBeneDetails :{} ", resp);
					JsonReader j = new JsonReader(new StringReader(resp));
					CommonResponse response = gson.fromJson(j, CommonResponse.class);
		             if (response.getResponse() != null) {
		            	log.info("{} :: {} Response body:{} ",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName,benename,gson.toJson(response.getResponse()));
		                if (response.getResponse().getBody()!=null) {
		                    ESBEncyBody encryptedResponse = response.getResponse().getBody() ;
		                    if (encryptedResponse != null) {
		                        String decryptedResponse = AES128Encryption.decryptAES128(encryptedResponse.getBeneficiaryNameResponse.encryptedResponse, publicKey);
		    					reqBeneDetailsData.impsReqTrace.addNewEntry("DECRYPTED ESB RESPONSE");
		                        if(!StringUtils.hasText(decryptedResponse)) {
		                        	log.info("{} :: {} Decryption issue ",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName);
		                        	respBeneDetailsService.sendResponse(reqBeneDetailsData,benename,ResultCode.UNKNOWN_BENEFICIARY);
		                        	return;
		                        }  
		                        JsonReader j1 = new JsonReader(new StringReader(decryptedResponse));
		                        ESBResponseBody esbResponseBody = gson.fromJson(j1, ESBResponseBody.class);
		                        if(StringUtils.hasText(esbResponseBody.getResponseBody().getBeneficiaryName())) {
		                        benename=esbResponseBody.getResponseBody().getBeneficiaryName().length()>199?esbResponseBody.getResponseBody().getBeneficiaryName().substring(0, 199):esbResponseBody.getResponseBody().getBeneficiaryName();
		                        }
		                        errorcode=esbResponseBody.getResponseBody().getResponseCode();
		                        respBeneDetailsService.sendResponse(reqBeneDetailsData,benename,errorcode);		                        
		                    }
		                } else if(response.getResponse().getError()!=null){
		                	log.info("{} :: {} ESB Error Response Details:{} ",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName,gson.toJson(response.getResponse().getError()));
		                	errorcode=response.getResponse().getError().errorCode;
		                	if("806".equalsIgnoreCase(errorcode)) errorcode=ResultCode.UNKNOWN_BENEFICIARY;
		                	String validResponseCodes = propertyService.findBySourceAndPropertyName("bene.name.lookup.errorcode", "inward").getPropertyValue();
		                	if(StringUtils.hasText(validResponseCodes)) {
		                		String[] codes = validResponseCodes.split(",");
		                	if(!Arrays.asList(codes).contains(errorcode)) errorcode=ResultCode.UNKNOWN_BENEFICIARY;
		                	}else {
		                		log.info("{} :: {} valid response codes not configured ",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName);
		                		return;
		                	}
		                	respBeneDetailsService.sendResponse(reqBeneDetailsData,benename,errorcode);
		                }
		            } else if (response.getResponse() == null) {
		                log.info("{} :: {} Response not Received Declining with responsecode:{}",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName,errorcode);
		                respBeneDetailsService.sendResponse(reqBeneDetailsData,benename,ResultCode.UNKNOWN_BENEFICIARY);

		            }
				} catch (Exception e) {
			            log.error("{} :: {} Exception while sending request to ESB:{} errorcode : {} ",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName,e,errorcode);
						reqBeneDetailsData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
				}
				
			}else {
				log.debug("{} :: {} BeneAccountNumber is Not Present Declining with responsecode:{} ",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace,errorcode);
				respBeneDetailsService.sendResponse(reqBeneDetailsData,benename,ResultCode.TECHNICAL_ACCOUNT_BLOCKED);
			  }
				
			} catch (Exception e) {
				log.error("{} :: {} Exception while preparing ESB Request:{}",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName,e);
				respBeneDetailsService.sendResponse(reqBeneDetailsData,benename,ResultCode.UNKNOWN_BENEFICIARY);
			}
		} catch (Exception e) {
			log.error("{} :: {} Exception while Processing the ReqBeneDetails:{}",reqBeneDetailsData.getTxn().getId(),reqBeneDetailsData.impsReqTrace.apiName,e);		
			reqBeneDetailsData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		
		
	}   
	}
