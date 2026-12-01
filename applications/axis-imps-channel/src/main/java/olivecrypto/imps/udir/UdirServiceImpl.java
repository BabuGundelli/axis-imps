package olivecrypto.imps.udir;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.async.DeferredResult;

import com.google.gson.Gson;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.CommonRequest;
import olivecrypto.imps.common.FResult;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.config.MessageHandler;
import olivecrypto.imps.config.ResponseListener;
import olivecrypto.imps.connector.FinConnector;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ImpsPropertyService;
import olivecrypto.imps.external.service.ValidateService;
import olivecrypto.imps.util.AES128Encryption;
import olivecrypto.imps.util.ChannelProperties;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.GsonUtil;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ServerInfo;

@Service
@Slf4j
public class UdirServiceImpl implements UdirService {

	ImpsPropertyService propertyService;
	ValidateService validateService;
	@Value("${udiroutwarddiasable:true}")
	boolean udiroutwarddiasable;
	MessageHandler messageHandler;
	FinConnector finConnector;
	private final ChannelProperties channelProperties;
	
	//this below two properties is used to enable/disable encryption for udir checkstatus api and raisecomplaint api.	
//	for AES256 it will be false only cause we are doing at filter level response encryption
	
	@Value("${udir.checkstatus.aes128enc.enabled}")
	boolean chkStatusAes128EncEnabled;
	@Value("${raisecomplaint.aes128enc.enabled}")
	boolean raiseCompAes128EncEnabled;

	public UdirServiceImpl(ImpsPropertyService propertyService, ValidateService validateService,
			MessageHandler messageHandler, FinConnector finConnector, ChannelProperties channelProperties
			) {
		this.propertyService = propertyService;
		this.validateService = validateService;
		this.messageHandler = messageHandler;
		this.finConnector = finConnector;
		this.channelProperties = channelProperties;
	}

	@Async
	@Override
	public void processComplaintRequest(RaiseComplaint req, DeferredResult<UdirResult<String>> dr,String txnId,boolean enc) {
		req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
		UdirResult<String> re = new UdirResult<String>();
		try {
			if (udiroutwarddiasable) {
				log.info("{}::{} We have Disabled Outward /raisecomplaint for Channels enable:{} ",txnId,req.reqTrace.apiName,udiroutwarddiasable);
				return;
			}
			if (req == null || req.request_id == null) {
				log.error("{}::{} Invalid request: request or request_id is null",txnId,req.reqTrace.apiName);
				throw new IMPSException(ChannelRespCode.INVALID_REQUEST, "Invalid request");
			}
			req.txnid = txnId;
			req.ipAddress=ServerInfo.getIpAddress();
			req.port=ServerInfo.getPort();		
			ServiceProviderDto sp = validateService.verifySeriveProvider(req.mob_service_provider_id, req.reqTrace);
			req.reqTrace.addNewEntry("SERVICEPROVIDER_VERIFIED");
			String udirchecksum = propertyService.getPropertyValue("udir.checksum.enable", "outward").block();
			validateService.verifyUdirCheckSum(req, sp, udirchecksum);
			req.reqTrace.addNewEntry("CHECKSUM_VERIFIED");
			messageHandler.subscribe(req.txnid, Long.valueOf(channelProperties.udirTimeOut()),
					new ResponseListener<Object>() {
						@Override
						public void responseReceived(Object resp) {
							UdirResponse udirresp = (UdirResponse) resp;
							send(udirresp, dr,enc);
						}

						@Override
						public void expired() {
							log.info("{}::{} RaiseComplaint API expired ", req.txnid,req.reqTrace.apiName);
							complaintExpired(req.request_id,req.txnid,req.rrn, dr,enc);
							expireTraceEnd(req.reqTrace);
						}
					});
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			UdirResponse udirResponse = finConnector.getComplaintResp(req);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			req.reqTrace.log();
			log.info("{}::{} API Response :{}",req.txnid, req.reqTrace.apiName, Log.toJson(udirResponse));
		} catch (IMPSException e) {
			log.error("{}::{} Exception in processComplaintRequest details:{}",req.txnid,req.reqTrace.apiName, e.getDescription());
			complaintFailuremsg(req.txnid,req.rrn,req.reqTrace, req.request_id,dr,enc, re, e);
		} catch (Exception e) {
			log.error("{}::{} Exception in processComplaintRequest details:", req.txnid,req.reqTrace.apiName, e);
			messageHandler.unsubscribe(req.txnid);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		}

	}
	private void complaintFailuremsg(String txnid, String rrn, IMPSReqTrace reqTrace, String request_id,
			DeferredResult<UdirResult<String>> dr, boolean raiseEncEnable, UdirResult<String> re, IMPSException e) {
			re.setCode(e.getCode());
			re.setResult(e.getDescription());
			re.setRequest_id(request_id);
			re.setTxnid(txnid);
			re.setRrn(rrn);
			if (raiseEncEnable) {
				comaplaintencryptResponse(request_id, dr, re);
			} else {
				dr.setResult(re);
			}
			reqTrace.responsecode = e.getCode();
			reqTrace.failureMsg = e.getDescription();
			reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			reqTrace.log();
	}

	private void complaintExpired(String requestid, String txnid, String rrn,
			DeferredResult<UdirResult<String>> dr, boolean raiseEncEnable) {
		UdirResult<String> timeout =new UdirResult<String>();
		timeout.setRequest_id(requestid);
		timeout.setCode(ChannelRespCode.TIMEOUT);
		timeout.setResult(ChannelTraceFields.TIMEOUT);
		timeout.setRrn(rrn);
		timeout.setTxnid(txnid);
		if (raiseEncEnable) {
			comaplaintencryptResponse(requestid, dr, timeout);
		} else {
			dr.setResult(timeout);
		}
		
	}

	@Async
	@Override
	public void processUdirCheckStatus(ReqChkTxnStatus reqchk, DeferredResult<Result<String>> dr,String txnid,boolean enc) {
		reqchk.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
		Result<String> re = new Result<String>();
		try {
			if (udiroutwarddiasable) {
				log.info("{}::{} We have Disabled Outward /udir/checkstatus for Channels enable:{}", txnid,reqchk.reqTrace.apiName,udiroutwarddiasable);
				return;
			}
			reqchk.txnid = txnid;
			reqchk.ipAddress = ServerInfo.getIpAddress();
			reqchk.port = ServerInfo.getPort();
			ServiceProviderDto seriveProvider = validateService.verifySeriveProvider(reqchk.mob_service_provider_id,reqchk.reqTrace);
			reqchk.reqTrace.addNewEntry("SERVICEPROVIDER_VERIFIED");
			String udirchecksum = propertyService.getPropertyValue("udir.checksum.enable", "outward").block();
			validateService.docheckSumUdirChkval(reqchk, seriveProvider, udirchecksum);
			reqchk.reqTrace.addNewEntry("CHECKSUM_VERIFIED");
			messageHandler.subscribe(reqchk.txnid, Long.valueOf(channelProperties.udirTimeOut()),
					new ResponseListener<Object>() {

						@Override
						public void responseReceived(Object resp) {
							UdirResponse udirResp = (UdirResponse) resp;
							sendcheckResp(udirResp, dr,enc);
						}

						@Override
						public void expired() {
							log.info("{}::{} Udir checkstatus API expired ", reqchk.txnid,reqchk.reqTrace.apiName);
							sendExpiredTimeOut(reqchk.request_id,reqchk.txnid,reqchk.rrn,dr,enc);
							expireTraceEnd(reqchk.reqTrace);
						}
					});
			reqchk.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_TO_SWITCH);
			UdirResponse resp = finConnector.getUdirCheckResp(reqchk, reqchk.txnid);
			reqchk.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			reqchk.reqTrace.log();
			log.info("{}::{} API Response :{}",reqchk.txnid, reqchk.reqTrace.apiName, Log.toJson(resp));
		} catch (IMPSException e) {
			log.error("{}::{} Exception in processUdirCheckStatus details:{}", reqchk.txnid,reqchk.reqTrace.apiName, e.getDescription());
			sendFailuremsg(reqchk.txnid,reqchk.rrn,reqchk.reqTrace, reqchk.request_id, dr,enc, re, e);
		} catch (Exception e) {
			log.error("{}::{} Exception in processUdirCheckStatus details:{}", reqchk.txnid,reqchk.reqTrace.apiName, e);
			messageHandler.unsubscribe(reqchk.txnid);
			sendExceptionFailure(reqchk.txnid,reqchk.rrn,reqchk.reqTrace, reqchk.request_id, dr,enc);
		}
	}

	@Async
	@Override
	public void processRespComplaint(UdirResponse resp, IMPSReqTrace impsReqTrace) {
		try {
			impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
			messageHandler.publish(impsReqTrace.txnId, resp);
			impsReqTrace.addNewEntry("RESPCOMPLAINT_PUBLISHED");
			impsReqTrace.responsecode=resp.getCode();
		} catch (Exception e) {
			log.error("{}::{} Exception while processing RespComplaint for requestId :{} ", impsReqTrace.txnId,impsReqTrace.apiName, resp.getRequest_id());
			impsReqTrace.addNewEntry("EXC_RESPCOMPLAINT");
		}
		impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		impsReqTrace.log();
	}

	@Async
	@Override
	public void processUdirRespChkTxn(UdirResponse resp, IMPSReqTrace impsReqTrace) {
		try {
			impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
			messageHandler.publish(impsReqTrace.txnId, resp);
			impsReqTrace.addNewEntry("RESPCHKTXN_PUBLISHED");
			impsReqTrace.responsecode=resp.getCode();
		} catch (Exception e) {
			log.error("{}::{} Exception while processing UdirRespChkTxn for requestId :{} ", impsReqTrace.txnId,impsReqTrace.apiName, resp.getRequest_id());
			impsReqTrace.addNewEntry("EXC_UDIRRESPCHKTXN");
		}
		impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		impsReqTrace.log();
	}

	@Override
	public void encrequest(RaiseComplaint req, DeferredResult<FResult<String>> dr, boolean b) {
		try {
			String payload = AES128Encryption.encryptAES128(new Gson().toJson(req), getPublicKey());
			FResult<String> re = new FResult<String>();
			re.setCode("000");
			re.setResult(ChannelTraceFields.SUCCESS);
			re.setData(payload);
			dr.setResult(re);
		} catch (Exception e) {
			log.error("Exception in EncryptionRequest requestid:{}", req.request_id);
		}
	}

	public void encCheckStatus(ReqChkTxnStatus req, DeferredResult<Result<String>> dr) {
		try {
			String payload = AES128Encryption.encryptAES128(new Gson().toJson(req), getPublicKey());
			Result<String> re = new Result<String>();
			re.setCode("000");
			re.setResult(ChannelTraceFields.SUCCESS);
			re.setData(payload);
			dr.setResult(re);
		} catch (Exception e) {
			log.error("Exception in encCheckStatus method for requestid:{}, details:{}", req.request_id, e);
		}
	}

	@Override
	public void processUdirCheckStatusenc(CommonRequest req, DeferredResult<Result<String>> dr,String txnId,boolean enc) {
		Result<String> re = new Result<String>();
		try {
			if (chkStatusAes128EncEnabled) {
				String decryptAES128 = AES128Encryption.decryptAES128(req.payload, getPublicKey());
				if (!StringUtils.hasText(decryptAES128)) {
					log.info("{}: Error while decryption", req.requestid);
					sendFailure(chkStatusAes128EncEnabled, "UD1", "Decryption Failure", req, dr, re);
				}
				ReqChkTxnStatus reqChkTxnStatus = GsonUtil.getGson().fromJson(decryptAES128, ReqChkTxnStatus.class);
				if (!req.requestid.equals(reqChkTxnStatus.request_id)) {
					log.info("{}: requestid not matching in encrypted ", reqChkTxnStatus.request_id);
					sendFailure(chkStatusAes128EncEnabled, "UD2", "RequestId not matching", req, dr, re);
				}
				reqChkTxnStatus.reqTrace=new IMPSReqTrace(txnId, "UDIR_CHECKSTATUS");
				processUdirCheckStatus(reqChkTxnStatus, dr,txnId,enc);
			} else {
				log.info("{}: UDIR Encryption enable :{}",req.requestid,chkStatusAes128EncEnabled);
				re.setCode("UD2");
				re.setResult(ChannelTraceFields.FAILURE);
				re.setData(null);
				log.info("API Final Response :{}", Log.toJson(re));
				dr.setResult(re);
			}
		} catch (Exception e) {
			log.error("{}:Exception in processUdirCheckStatusenc details:{}", req.requestid, e);
		}

	}

	@Async
	@Override
	public void processRaiseRequestenc(CommonRequest req, DeferredResult<UdirResult<String>> dr,String txnId,boolean enc) {
		UdirResult<String> res = new UdirResult<>();
		try {
			if (!raiseCompAes128EncEnabled) {
				log.info("UDIR Encryption disabled for requestid:{}", req.requestid);
				res.setCode("UD1");
				res.setResult("FAILURE");
				dr.setResult(res);
				return;
			}
			String publicKey = getProperty("udir.publickey", "aeskey.out");
			String decrypted = AES128Encryption.decryptAES128(req.payload, publicKey);
			if (!StringUtils.hasText(decrypted)) {
				comaplintFailure(enc, "UD1", "Decryption error", req, dr, res);
				return;
			}
			RaiseComplaint complaint = new Gson().fromJson(decrypted, RaiseComplaint.class);
			if (!req.requestid.equals(complaint.request_id)) {
				comaplintFailure(enc, "UD2", "RequestId not matching", req, dr, res);
				return;
			}
			complaint.reqTrace=new IMPSReqTrace(txnId, "RAISECOMPLAINT");
			processComplaintRequest(complaint, dr,txnId,enc);
		} catch (Exception e) {
			log.error("Exception in processRaiseRequestenc for requestid:{}", req.requestid, e);
		}
	}
	private void comaplintFailure(boolean enable, String code, String msg, CommonRequest req,
			DeferredResult<UdirResult<String>> dr, UdirResult<String> res) {
		res.setCode(code);
		res.setResult(ChannelTraceFields.FAILURE);
		res.setData(msg);
		if (enable) {
			comaplaintencryptResponse(msg, dr, res);
			return;
		} else {
			dr.setResult(res);
			return;
		}
	}

	private void sendFailure(Boolean enable, String code, String msg, CommonRequest req,DeferredResult<Result<String>> dr, Result<String> res) {
		res.setCode(code);
		res.setResult(ChannelTraceFields.FAILURE);
		res.setData(msg);
		if (enable) {
			encryptResponse(req.requestid, dr, res);
			return;
		} else {
			dr.setResult(res);
			return;
		}
	}

	public void encryptResponse(String request_id, DeferredResult<Result<String>> dr, Result<String> re) {
		try {
			String encryptedResp = AES128Encryption.encryptAES128(GsonUtil.getGson().toJson(re), getPublicKey());
			if (!StringUtils.hasText(encryptedResp)) {
				re.setCode("UE1");
				re.setResult("FAILURE");
				re.setData(null);
				log.info("API Final Response :{}", Log.toJson(re));
				dr.setResult(re);
			}
			Result<String> result = new Result<String>();
			result.setData(encryptedResp);
			result.setRequestid(request_id);
			log.info("Final Response :{}", Log.toJson(result));
			dr.setResult(result);
			return;
		} catch (Exception e) {
			log.error("Exception in encryptResponse Method for requestid:{}, details:{}", request_id, e);
		}
	}
		
	public void send(UdirResponse resp, DeferredResult<UdirResult<String>> dr,boolean encrypted) {
		UdirResult<String> re=new UdirResult<String>();
		re.setCode(resp.getCode());
		re.setResult(resp.getResult());
		re.setRespadjcode(resp.getRespadjcode());
		re.setRespadjflag(resp.getRespadjflag());
		re.setAdjremarks(resp.getAdjremarks());
		re.setRespadjamount(resp.getRespadjamount());
		re.setCrn(resp.getCrn());
		re.setRrn(resp.getRrn());
		re.setRequest_id(resp.getRequest_id());
		re.setTxndate(resp.getTxndate());
		re.setTxnid(resp.getTxnid());
		log.info("UDIR encryption value :{}",encrypted);
		log.info("Udir Complaint Response :{} ",Log.toJson(re));
        if(encrypted) {
			comaplaintencryptResponse(resp.getRequest_id(), dr, re);
        }else {
        	dr.setResult(re);
        }
	}
	private void comaplaintencryptResponse(String requestid, DeferredResult<UdirResult<String>> dr, UdirResult<String> re) {
		try {
			String encryptedResp = AES128Encryption.encryptAES128(GsonUtil.getGson().toJson(re), getPublicKey());
			if (!StringUtils.hasText(encryptedResp)) {
				re.setCode("UE1");
				re.setResult("FAILURE");
				re.setData(null);
				log.info("API Final Response :{}", Log.toJson(re));
				dr.setResult(re);
			}
			re.setRequest_id(requestid);
			re.setData(encryptedResp);
			log.info("Final Response :{}", Log.toJson(re));
			dr.setResult(re);
			return;
		} catch (Exception e) {
			log.error("Exception in encryptResponse Method for requestid:{}, details:{}", requestid, e);
		}
	}

	public void sendcheckResp(UdirResponse resp, DeferredResult<Result<String>> dr,boolean encrypted) {
		Result<String> re=new Result<String>();
		re.setCode(resp.getCode());
		re.setResult(resp.getResult());
		re.setAdjcode(resp.getRespadjcode());
		re.setAdjflag(resp.getRespadjflag());
		re.setAdjremarks(resp.getAdjremarks());
		re.setAdjamount(resp.getRespadjamount());
		re.setCrn(resp.getCrn());
		re.setRrn(resp.getRrn());
		re.setRequestid(resp.getRequest_id());
		re.setTxndate(resp.getTxndate());
		re.setTxnId(resp.getTxnid());
		log.info("UDIR encryption value :{}",encrypted);
		log.info("Udir CheckStatus Response :{} ",Log.toJson(re));
        if(encrypted) {
			encryptResponse(resp.getRequest_id(), dr, re);
        }else {
        	dr.setResult(re);
        }
		
	}

	public void sendFailuremsg(String txnId,String rrn,IMPSReqTrace trace, String requestId, DeferredResult<Result<String>> dr,Boolean enable,
			Result<String> re, IMPSException e) {
		re.setCode(e.getCode());
		re.setResult(e.getDescription());
		re.setRequestid(requestId);
		re.setTxnId(txnId);
		re.setRrn(rrn);
		if (enable) {
			encryptResponse(requestId, dr, re);
		} else {
			dr.setResult(re);
		}
		trace.responsecode = e.getCode();
		trace.failureMsg = e.getDescription();
		trace.addNewEntry(IMPSReqTrace.PROCESS_END);
		trace.log();
	}

	public void expireTraceEnd(IMPSReqTrace trace) {
		if (trace != null) {
			trace.responsecode = ChannelRespCode.ISSUER_INOPERATIVE;
			trace.failureMsg = ChannelTraceFields.TIMEOUT;
			trace.addNewEntry(IMPSReqTrace.REQ_EXP);
			trace.addNewEntry(IMPSReqTrace.PROCESS_END);
			trace.log();
		}
	}
	public void sendExpiredTimeOut(String requestId,String txnId,String rrn, DeferredResult<Result<String>> dr,boolean enable) {
		Result<String> timeout =new Result<String>();
		timeout.setRequestid(requestId);
		timeout.setCode(ChannelRespCode.TIMEOUT);
		timeout.setResult(ChannelTraceFields.TIMEOUT);
		timeout.setRrn(rrn);
		timeout.setTxnId(txnId);
		if (enable) {
			encryptResponse(requestId, dr,timeout);
		} else {
			dr.setResult(timeout);
		}
	}
	public void sendExceptionFailure(String txnId,String rrn,IMPSReqTrace trace,String requestId,DeferredResult<Result<String>> dr,boolean enable) {
		Result<String> result = new Result<String>();
		result.setCode(ChannelRespCode.TIMEOUT);
		result.setResult(ChannelTraceFields.PROCESSOR_DOWN);
		result.setRequestid(requestId);
		result.setTxnId(txnId);
		result.setRrn(rrn);
		if (enable) {
			encryptResponse(requestId, dr,result);
		} else {
			dr.setResult(result);
		}
		trace.responsecode =result.getCode();
		trace.result = result.getResult();
		trace.addNewEntry(IMPSReqTrace.PROCESS_END);
		trace.log();
	}

	String getPublicKey() {
		return propertyService.getPropertyValue("udir.publickey", "aeskey.out").block();
	}
	public String getProperty(String source, String propertyName) {
	    return propertyService.getPropertyValue(source, propertyName).block();
	}
}
