package olivecrypto.imps.benelookup.service;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.async.DeferredResult;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.benenamelookup.BeneLookUpResponse;
import olivecrypto.imps.benenamelookup.CommonVo;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.external.service.ImpsPropertyService;
import olivecrypto.imps.util.AES128Encryption;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.Log;

@Service
@Slf4j
public class ChennelResponseService {

	ImpsPropertyService propertyService;
	
	public ChennelResponseService(ImpsPropertyService propertyService) {
		this.propertyService=propertyService;
	}
		
	public void benelookupChannelresponse(BeneLookUpRequest req, BeneLookUpResponse beneResp,DeferredResult<Result<String>> dr, String aes256Enabled, String subProdType) {
		try {
			if (beneResp.impsReqTrace == null) beneResp.impsReqTrace = new IMPSReqTrace(beneResp.getTxnid(), "RESPBENEDETAILS");
			beneResp.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
			beneResp.subprodtype = subProdType;
			Result<String> result = new Result<String>();
			CommonVo response = new CommonVo();
			response.requestid = req.requestid;
			String encryptResp = "";
			if (!"true".equals(aes256Enabled)) {
				String publicKey = propertyService.getPropertyValue("bene.name.lookup.publickey", "aeskey.out").block();
				encryptResp = AES128Encryption.encryptAES128(Log.toJson(beneResp), publicKey);
			}
			if (!"true".equals(aes256Enabled) && !StringUtils.hasText(encryptResp)) {
				beneResp.impsReqTrace.addNewEntry("ENCRYPTION ISSUE");
				log.info("beneLookup response encryption issue requestid:{}", req.requestid);
				response.setRequestid(req.requestid);
				result.setCode(ChannelRespCode.ENCRYPTION_OR_DECRYPTION_FAILURE);
				result.setResult(ChannelTraceFields.FAILURE);
			} else {
				response.setRequestid(req.requestid);
				//AES128 encryption response handled here.
				if (!"true".equals(aes256Enabled)) {
					response.payload = encryptResp;
				} else {
					//AES256 encryption logic will be handled in filter level, sending plain response from here.
					IMPSReqTrace trace1= beneResp.impsReqTrace;
					beneResp.impsReqTrace=null;
					beneResp.ackflg=null;
					response.payload = Log.toJson(beneResp);
					beneResp.impsReqTrace =trace1;
				}
				result.setCode(beneResp.respcode);
				result.setResult(beneResp.respmessage);
			}
			apiFinalResponse(req, beneResp, dr, result, response, aes256Enabled);
		} catch (Exception e) {
			log.error("Exception in benelookupChannel response for txnid:{} details:{}",beneResp.getTxnid(),e);
			beneResp.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	public void apiFinalResponse(BeneLookUpRequest req, BeneLookUpResponse beneResp, DeferredResult<Result<String>> dr,
			Result<String> result, CommonVo response, String aes256Enc) {
		if (!"true".equals(aes256Enc)) {
			result.setData(Log.toJson(response));
		} else {
			result.setData(response);
		}
		log.info("API final response :{} for requestid:{}",Log.toJson(result),req.requestid);
		dr.setResult(result);
		beneResp.impsReqTrace.addNewEntry("API FINAL RESPONSE IS SENDED");
		beneResp.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		beneResp.impsReqTrace.responsecode=beneResp.respcode;
		beneResp.impsReqTrace.result=beneResp.respmessage;
		beneResp.impsReqTrace.log();
	}

}
