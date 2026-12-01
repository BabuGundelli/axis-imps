package olivecrypto.imps.benelookup.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.async.DeferredResult;

import com.google.gson.Gson;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.benenamelookup.BeneLookUpResponse;
import olivecrypto.imps.benenamelookup.CommonVo;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.MetaConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ImpsPropertyService;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.util.AES128Encryption;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ServerInfo;

@Service
@Slf4j
public class BenelookupService {

	MessageHandler messageHandler;
	ChennelResponseService channelResponseService;
	MetaConnector metaConnector;
	ValidateService validateService;
	ImpsPropertyService impsPropertyService;
	private final ChannelProperties channelProperties;
	Gson gson = new Gson();

	public BenelookupService(MessageHandler messageHandler, ChennelResponseService channelResponseService,
			MetaConnector metaConnector, ValidateService validateService, ImpsPropertyService impsPropertyService,
			ChannelProperties channelProperties) {
		this.messageHandler = messageHandler;
		this.channelResponseService = channelResponseService;
		this.metaConnector = metaConnector;
		this.validateService = validateService;
		this.impsPropertyService = impsPropertyService;
		this.channelProperties = channelProperties;
	}

	@Async
	public void processRequest(CommonVo req, DeferredResult<Result<String>> dr) {
		Result<String> result = new Result<String>();
		String txnid= req.impsReqTrace.txnId;
		log.info("Processing benelookup request for requestId : {} ", req.requestid);
		req.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
		String descKey = impsPropertyService.getPropertyValue("bene.name.lookup.publickey", "aeskey.out").block();
		try {
			String decryptRequest = AES128Encryption.decryptAES128(req.payload, descKey);
			if (!StringUtils.hasText(decryptRequest)) {
				req.impsReqTrace.addNewEntry("DECRYPTION FAILURE");
				throw new IMPSException(ChannelRespCode.ENCRYPTION_OR_DECRYPTION_FAILURE, ChannelTraceFields.FAILURE);
			}
			req.impsReqTrace.addNewEntry("DECRYPTION SUCCESS");
			BeneLookUpRequest request = gson.fromJson(decryptRequest, BeneLookUpRequest.class);
			request.txnid = req.impsReqTrace.txnId;
			validateRequestId(req, request);
			processRequest(request, dr, req.impsReqTrace, "false");
		}
		catch (IMPSException e) {
			log.error("Exception while processing benelookup for RequestId : {} details:{}",req.payload,e.getMessage());
			sendFailureResponse(req.impsReqTrace, req.requestid, dr, result,e.getCode(),e.getDescription());
		} catch (Exception e) {
			log.error("Exception in processRequest of beneNameLookup txnid:{}, requestid:{} details:{}", txnid,req.requestid, e);
			sendFailureResponse(req.impsReqTrace, req.requestid, dr, result,ChannelRespCode.SYSTEM_MALFUNCTION,ChannelTraceFields.SYSTEM_MALFUNCTION);
		}
	}
	public void processRequest(BeneLookUpRequest request, DeferredResult<Result<String>> dr, IMPSReqTrace trace, String aes256Enc) {
		Result<String> result = new Result<String>();
		try {
			request.ipAddress = ServerInfo.getIpAddress();
			request.port = ServerInfo.getPort();
			request.impsReqTrace = trace;
			request.impsReqTrace.addNewEntry("VALIDATING SERIVEPROVIDER");
			ServiceProviderDto seriveProvider = validateService.verifySeriveProvider(request.mobserviceproviderid,trace);
			request.payermcc = seriveProvider.getMcc();
			
			messageHandler.subscribe(request.txnid, Long.valueOf(channelProperties.benelookupTimeout()),new ResponseListener<BeneLookUpResponse>() {
						@Override
						public void responseReceived(BeneLookUpResponse resp) {
							channelResponseService.benelookupChannelresponse(request, resp, dr, aes256Enc, request.subprodtype);
						}

						@Override
						public void expired() {
							log.info("BeneName Lookup API expired Resp for txnid : {},  reqid:{}", request.txnid,request.requestid);
							sendFailureResponse(trace, request.requestid, dr, result,ChannelRespCode.ISSUER_INOPERATIVE,ChannelTraceFields.TIMEOUT);
						}
					});
			request.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			request.impsReqTrace.log();
			Result<BeneLookUpResponse> ack = metaConnector.benelookupResp(request);
			log.info(" Api response {} for the requestid:{}", Log.toJson(ack),request.requestid);			
		} catch (IMPSException e) {
			log.error("Exception while processing benelookup for RequestId : {} details:{}",request.requestid,e.getMessage());
			sendFailureResponse(trace, request.requestid, dr, result,e.getCode(),e.getDescription());
		} catch (Exception e) {
			log.error("Exception in processRequest of beneNameLookup txnid:{}, requestid:{} details:{}", trace.txnId,request.requestid, e);
			messageHandler.unsubscribe(trace.txnId);
			sendFailureResponse(trace,request.requestid , dr, result,ChannelRespCode.SYSTEM_MALFUNCTION,ChannelTraceFields.SYSTEM_MALFUNCTION);
		}
	}

	public void validateRequestId(CommonVo req,  BeneLookUpRequest request) throws IMPSException {
		req.impsReqTrace.addNewEntry("VALIDATING REQUESTID");
		if (!req.requestid.equalsIgnoreCase(request.requestid)) {
			throw new IMPSException(ChannelRespCode.REQUESTID_NOT_MATCH,ChannelTraceFields.FAILURE);
		}
	}
	

	public void processRequestenc(BeneLookUpRequest req, DeferredResult<Result<String>> dr, IMPSReqTrace reqTrace) {
		try {
			reqTrace.addNewEntry("ENCRYPTING BENELOOKUP REQUEST");
			log.info("{} : Encrypting the benelookup request for reqestId ", req.getRequestid());
			String publicKey = impsPropertyService.getPropertyValue("bene.name.lookup.publickey", "aeskey.out").block();
			String encString = AES128Encryption.encryptAES128(new Gson().toJson(req), publicKey);
			log.info("Encryption Data :{}", encString, req);
			Result<String> re = new Result<String>();
			re.setCode(ChannelRespCode.APPROVED);
			re.setResult(ChannelTraceFields.SUCCESS);
			re.setData(encString);
			dr.setResult(re);
			reqTrace.addNewEntry("ENCRYPTED SUCCESSFULLY");
			reqTrace.log();
		} catch (Exception e) {
			log.error("Exception While Encryption Benelookup request :{} for txnid:{}", e, req.getTxnid());
			reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	@Async
	public void processRespBeneNameLookUp(BeneLookUpResponse beneNameLookupResp) {
		try {
			log.info("Response before Publishing :{}", Log.toJson(beneNameLookupResp));
			messageHandler.publish(beneNameLookupResp.getTxnid(), beneNameLookupResp);
		} catch (Exception e) {
			log.error("Exception While publishing response :{} for txnid:{}", e, beneNameLookupResp.getTxnid());
			beneNameLookupResp.impsReqTrace.addNewEntry("EXCEPTION WHILE PUBLISHING THE BENELOOKUP RESPONSE");
			beneNameLookupResp.impsReqTrace.log();
		}
	}

	public void sendFailureResponse(IMPSReqTrace impsReqTrace, String requestid, DeferredResult<Result<String>> dr, Result<String> result,String code,String description) {
		result.setCode(ChannelRespCode.ISSUER_INOPERATIVE);
		result.setDescription(ChannelTraceFields.TIMEOUT);
		result.setData(requestid);
		dr.setResult(result);
		impsReqTrace.responsecode = code;
		impsReqTrace.failureMsg = description;
		impsReqTrace.addNewEntry(IMPSReqTrace.REQ_EXP);
		impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		impsReqTrace.log();
	}
}
