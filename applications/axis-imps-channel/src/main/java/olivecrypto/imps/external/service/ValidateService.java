package olivecrypto.imps.external.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.async.DeferredResult;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.ReqChkTxnStatus;
import olivecrypto.imps.util.ChannelRespCode;
import olivecrypto.imps.util.ChannelTraceFields;
import olivecrypto.imps.util.CommonResp;

@Component
@Slf4j
public class ValidateService extends CommonResp{
	
	@Autowired
	ServiceProviderService serviceProviderService;
	
	@Value("${p2a.checkstatus.verifychecksum:false}")
	boolean p2aCheckSatusVerifyCheckSum;
	@Value("${p2p.checkstatus.verifychecksum:false}")
	boolean p2pCheckSatusVerifyCheckSum;
	@Value("${p2p.nameenquiry.verifychecksum:false}")
	boolean p2aNameEnqVerifychecksum;
	@Value("${p2p.nameenquiry.verifychecksum:false}")
	boolean p2pNameEnqVerifychecksum;
	@Value("${p2a.enquiry.verifychecksum:false}")
	boolean p2aEnqVerifychecksum;
	@Value("${p2p.enquiry.verifychecksum:false}")
	boolean p2pEnqVerifychecksum;
	@Value("${p2afir.enquiry.verifychecksum:false}")
	boolean p2afirNameEnqVerifychecksum;
	
	
	public ServiceProviderDto verifySeriveProvider(String mspid,IMPSReqTrace req) throws IMPSException {
		ServiceProviderDto sp = serviceProviderService.getServiceProviderByMspId(mspid).block();
		if(sp==null) {
			throw new IMPSException(ChannelRespCode.CHECKSUM_VALIDATION_FAILURE,ChannelTraceFields.CHECK_SUM_ERROR);
		}
		req.contextMap.put(ChannelTraceFields.SERVICEPROVIDER, sp);
		return sp;
	}
	
	
	public boolean doCheckSumValidaitonP2A(P2ANamingInquiryRequest req, ServiceProviderDto sp, DeferredResult<Object> dr, String isEncReq) {
		if (p2aNameEnqVerifychecksum) {
			String key = sp.getCheckSumKey().trim();
			String data = req.requestid + req.requesttype + req.remittermobilenumber + req.remittermmid + key;
			return validateCheckSum(req.requestid, sp, dr, data, req.checksum, isEncReq);
			
		}
		return true; // if verify checksum is false/not enabled
	}
	
	public boolean doCheckSumValidaiton(P2PNamingEnquiryRequest req, ServiceProviderDto sp, DeferredResult<Object> dr, String isEncReq) {
		if (p2pNameEnqVerifychecksum) {
			String key = sp.getCheckSumKey().trim();
			String data = req.requestid + req.requesttype + req.remittermobilenumber + req.remittermmid + key;
			return validateCheckSum(req.requestid, sp, dr, data, req.checksum, isEncReq);
		}
		return true;
	}

	public boolean doCheckSumValidaitonP2A(P2AEnquiryRequest req, ServiceProviderDto sp, DeferredResult<Object> dr,
			String isEncReq)  {
		if (p2aEnqVerifychecksum) {
			String key = sp.getCheckSumKey().trim();
			String data = req.requestid + req.requesttype + req.remittermobilenumber + req.remittermmid + key;
			return validateCheckSum(req.requestid, sp, dr, data, req.checksum, isEncReq);
		}
		return true;
	}


	public boolean doCheckSumValidationP2P(P2PEnquiryRequest req, ServiceProviderDto sp, DeferredResult<Object> dr,
			String isEncReq) {
		if (p2pEnqVerifychecksum) {
			String key = sp.getCheckSumKey().trim();
			String data = req.requestid + req.requesttype + req.remittermobilenumber + req.remittermmid + key;
			return validateCheckSum(req.requestid, sp, dr, data, req.checksum, isEncReq);
		}
		return true;
	}


	public boolean doCheckSumValidaitonP2AFir(P2AFirEnquiryRequest req, ServiceProviderDto sp, DeferredResult<Object> dr, String isEncReq)  {
		if (p2afirNameEnqVerifychecksum) {
			String key = sp.getCheckSumKey().trim();
			String data = req.requestid + req.requesttype + req.remittermobilenumber + req.remittermmid + key;
			return validateCheckSum(req.requestid, sp, dr, data, req.checksum, isEncReq);
		}
		return true;// by passing the checksum validation
	}
	
	
	public void verifyUdirCheckSum(RaiseComplaint req,ServiceProviderDto sp, String udirchecksum) throws IMPSException {
		boolean udirchecksumenable = StringUtils.hasText(udirchecksum) && Boolean.parseBoolean(udirchecksum);
		log.info("CheckSumValidation :{} for txnid:{}",udirchecksum,req.txnid);
		if(udirchecksumenable) {
		boolean verifychecksum = true;
		if (verifychecksum) {
			String key = sp.getCheckSumKey().trim();
			String data = req.mob_service_provider_id + req.request_id + req.request_type
					+ req.remittor_mobile_number + req.remittor_mmid + req.remittor_accnt_num + req.remittor_name
					+ req.amount + req.remarks + req.tran_init_channel_name + req.rrn + req.txndate + req.type
					+ req.subType + req.initiationMode + req.reqadjflag + req.reqadjcode + key;
			long lngChecksum = checkSum(data);
			log.info("Checksum claculate data :{} and Switch CheckSum:{} and Request CheckSum:{}",data,lngChecksum,req.checksum!=null?req.checksum:"");
			if (Long.parseLong(req.checksum) != lngChecksum) {
				if (sp.getResponseEnabled().equals("1")) {
					throw new IMPSException(ChannelRespCode.CHECKSUM_VALIDATION_FAILURE,ChannelTraceFields.CHECK_SUM_ERROR);
					
				}
			}
		 }
		}
	}

	public boolean doCheckSumP2AValidaiton(P2AOutwardRequest req, ServiceProviderDto sp, DeferredResult<Object> dr, String isEnc)  {
		String key = sp.getCheckSumKey().trim();
		req.remarks= req.remarks==null?"":req.remarks;
		req.remitterName = req.remitterName == null ? "" : req.remitterName;
		String data = req.requestId + req.requestType + req.remitterMobileNumber + req.remitterMmid
				+ req.remitterAccntNum + req.remitterName + req.beneIfsc + req.beneAccntNum + req.amount + req.remarks
				+ req.tranInitChannelName + key;
		return validateCheckSum(req.requestId, sp, dr, data, req.checksum, isEnc);
	}

	private boolean validateCheckSum(String requestId, ServiceProviderDto sp, DeferredResult<String> dr,
			String data, String checksum) {
		long lngChecksum = checkSum(data);
		log.info("Checksum calculated data :{} and Switch CheckSum:{}", data, lngChecksum);
		if (Long.parseLong(checksum) == lngChecksum) {
			return true;
		}
	 if (sp.getResponseEnabled().equals("1")) {
			dr.setResult(sendErrorMSP(ChannelRespCode.CHECKSUM_VALIDATION_FAILURE, ChannelTraceFields.CHECK_SUM_ERROR,
					requestId));
		} else {
			dr.setResult(sendError(ChannelRespCode.CHECKSUM_VALIDATION_FAILURE, ChannelTraceFields.CHECK_SUM_ERROR));
		}
		return false;
	}

	private boolean validateCheckSum(String requestId, ServiceProviderDto sp, DeferredResult<Object> dr,
			String data, String checksum, String isEncReq) {
		long lngChecksum = checkSum(data);
		log.info("Checksum claculate data :{} and Switch CheckSum:{}", data, lngChecksum);
		if (Long.parseLong(checksum) == lngChecksum) {
			return true;
		}
		if ("true".equals(isEncReq)) {
			dr.setResult( getDefaultResponse(ChannelRespCode.CHECKSUM_VALIDATION_FAILURE, ChannelTraceFields.CHECK_SUM_ERROR, requestId));
		} else if (sp.getResponseEnabled().equals("1")) {
			dr.setResult(sendErrorMSP(ChannelRespCode.CHECKSUM_VALIDATION_FAILURE, ChannelTraceFields.CHECK_SUM_ERROR,
					requestId));
		} else {
			dr.setResult(sendError(ChannelRespCode.CHECKSUM_VALIDATION_FAILURE, ChannelTraceFields.CHECK_SUM_ERROR));
		}
		return false;
	}

	public void docheckSumUdirChkval(ReqChkTxnStatus reqchk, ServiceProviderDto sp, String udirchecksum)
			throws IMPSException {

		boolean udirchecksumenable = StringUtils.hasText(udirchecksum) && Boolean.parseBoolean(udirchecksum);
		if (udirchecksumenable) {
			boolean verifychecksum = false;
			if (verifychecksum) {
				String key = sp.getCheckSumKey().trim();
				String data = reqchk.mob_service_provider_id + reqchk.request_id + reqchk.request_type
						+ reqchk.remittor_mobile_number + reqchk.remittor_mmid + reqchk.remittor_accnt_num
						+ reqchk.subtype + reqchk.remittor_name + reqchk.amount + reqchk.remarks
						+ reqchk.tran_init_channel_name + reqchk.rrn + reqchk.txndate + reqchk.type + reqchk.udir + key;
				long lngChecksum = checkSum(data);
				log.info("Checksum claculate data :{} and Switch CheckSum:{} and Request CheckSum:{}",data,lngChecksum,reqchk.checksum!=null?reqchk.checksum:"");
				if (Long.parseLong(reqchk.checksum) != lngChecksum) {
					if (sp.getResponseEnabled().equals("1")) {
						throw new IMPSException(ChannelRespCode.CHECKSUM_VALIDATION_FAILURE,ChannelTraceFields.CHECK_SUM_ERROR);
					}
				}
			}
		}

	}
	
	public boolean doCheckSumP2PValidaiton(P2POutwardRequest req, ServiceProviderDto sp, DeferredResult<Object> dr, String isEncReq)
			throws IMPSException {
		String key = sp.getCheckSumKey().trim();
		req.remarks = req.remarks == null ? "" : req.remarks;
		req.remitterName = req.remitterName == null ? "" : req.remitterName;
		String data = req.requestId + req.requestType + req.remitterMobileNumber + req.remitterMmid
				+ req.remitterAccntNum + req.remitterName + req.beneMmid + req.beneMobileNumber + req.amount
				+ req.remarks + req.tranInitChannelName + key;
		return validateCheckSum(req.requestId, sp, dr, data, req.checksum, isEncReq);

	}

	public boolean docheckSumValidationFirPay(P2AOutwardRequest req, ServiceProviderDto sp, DeferredResult<Object> dr, String isEncReq)  {  
			String key = sp.getCheckSumKey().trim();
			 req.remarks= req.remarks==null?"":req.remarks;
			 req.remitterName = req.remitterName == null ? "" : req.remitterName;
			String data = req.requestId + req.requestType + req.remitterMobileNumber + req.remitterMmid+ req.remitterAccntNum
					+ req.remitterName + req.beneIfsc + req.beneAccntNum + req.amount + req.remarks + req.tranInitChannelName + key;
			return validateCheckSum(req.requestId, sp, dr, data, req.checksum, isEncReq);
	}

	public boolean docheckSumValidationP2ACheckStatus(P2ACheckStatus req, ServiceProviderDto sp,
			DeferredResult<Object> dr, String isEncReq) {
		if (p2aCheckSatusVerifyCheckSum) {
			String key = sp.getCheckSumKey().trim();
			String data = req.requestid + req.requesttype + req.remittermobilenumber + req.remittermmid + key;
			return validateCheckSum(req.requestid, sp, dr, data, req.checksum, isEncReq);
		}
		return true;
	}
	
	public boolean docheckSumValidationP2PCheckStatus(P2PCheckStatus req, ServiceProviderDto sp, DeferredResult<Object> dr, String isEncReq) {
		if (p2pCheckSatusVerifyCheckSum) {
			String key = sp.getCheckSumKey().trim();
			String data = req.requestid + req.requesttype + req.remittermobilenumber + req.remittermmid + key;
			return validateCheckSum(req.requestid, sp, dr, data, req.checksum, isEncReq);
		}
		return true;
	}

	public ServiceProviderDto verifyfirSeriveProvider(String mobServiceProviderId, IMPSReqTrace reqTrace) throws IMPSException {
		log.debug("Processing {} for txnid:{}",reqTrace.apiName,reqTrace.txnId);
		ServiceProviderDto sp = serviceProviderService.getServiceProviderByMspId(mobServiceProviderId).block();
		if(sp==null) {
			throw new IMPSException(ChannelRespCode.CHECKSUM_VALIDATION_FAILURE,ChannelTraceFields.CHECK_SUM_ERROR);
		}
		reqTrace.contextMap.put("SERVICE_PROVIDER", sp);
		return sp;
	}
}
