package olivecrypto.imps.benelookup.service;
 
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
 
@Service
public class BeneLookUpServiceImpl extends PublishResponseService implements BeneLookUpService {
	private Logger log = LoggerFactory.getLogger("ESB");
	
	ReqBeneLookUpService reqBeneLookUpService;
	PropertyService propertyservice;
	LogReqServerIpAndport reqServerIpAndport;
	
	public BeneLookUpServiceImpl(ReqBeneLookUpService reqBeneLookUpService,PropertyService propertyservice,
			LogReqServerIpAndport reqServerIpAndport) {
		this.reqBeneLookUpService=reqBeneLookUpService;
		this.propertyservice=propertyservice;
		this.reqServerIpAndport = reqServerIpAndport;
	}
	
	@Override
	public void processRequest(BeneLookUpRequest req) {
		try {
			req.impsReqTrace.contextMap.put(ReqTraceFields.TXNDATE, new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(), req.impsReqTrace);
			log.info("{} :: {} Validating BeneLookUpRequest parameters",req.impsReqTrace.txnId,req.impsReqTrace.apiName);
			req.impsReqTrace.addNewEntry("VALIDATING  PARAMETERS");
			validateParameters(req);
			req.impsReqTrace.addNewEntry("VALIDATION SUCCESS");
			reqBeneLookUpService.sendrequestToNPCI(req);
		}catch (IMPSException e) {
			log.warn("Exception while Processing BeneLookUpRequest :{}",e.getDescription());
			sendFailureMsg(req, e);
		} catch (Exception e) {
			log.error("{} :: {} Exception Details while Sending to NPCI :{}", req.impsReqTrace.getTxnId(),req.impsReqTrace.getApiName(), e);
			req.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
 
	public void validateParameters(BeneLookUpRequest request) throws IMPSException {
	
		if (!StringUtils.hasText(request.requestid) || request.requestid.length() > 20|| !request.requestid.matches("^[a-zA-Z0-9]+$")) {
			String msg = !StringUtils.hasText(request.requestid) ? "requestid not found"
					                 : request.requestid.length() > 20 ? "requestid length exceded"
					                 : "requestid not valid formate";
			throw new IMPSException(ResultCode.REQUEST_ID_VALIDATION_FAILURE, msg);
		}
		if (!StringUtils.hasText(request.accountnumber) || request.accountnumber.length() > 35 || !request.accountnumber.matches("^[a-zA-Z0-9]+$")) {
		    String msg = !StringUtils.hasText(request.accountnumber) ? "Account Number not Found"
		                 : request.accountnumber.length() > 35 ? "Account Number length Exceded"
		                 : "Account Number not valid format";
		    throw new IMPSException(ResultCode.ACCOUNT_NUMBER_VALIDATION_FAILURE, msg);
		}
		if (!StringUtils.hasText(request.ifsc) || request.ifsc.length() > 11 || !request.ifsc.matches("^[a-zA-Z0-9]+$")) {
		    String msg = !StringUtils.hasText(request.ifsc) ? "ifsc not Found"
		                 : request.ifsc.length() > 11 ? "ifsc length exceded"
		                 : "ifsc not valid format";
		    throw new IMPSException(ResultCode.IFSC_CODE_VALIDATION_FAILURE, msg);
		}
		if (!StringUtils.hasText(request.sourcechannelidentifier) || request.sourcechannelidentifier.length() > 20 || !request.sourcechannelidentifier.matches("^[a-zA-Z]+$")) {
		    String msg = !StringUtils.hasText(request.sourcechannelidentifier) ? "sourcechannelidentifier not Found"
		                 : request.sourcechannelidentifier.length() > 20 ? "sourcechannelidentifier length exceded"
		                 : "sourcechannelidentifier not valid format";
		    throw new IMPSException(ResultCode.SOURCE_CHANNEL_ID_VALIDATION_FAILURE, msg);
		}
		if (!StringUtils.hasText(request.mobserviceproviderid) || request.mobserviceproviderid.length() > 20 || !request.mobserviceproviderid.matches("^[a-zA-Z0-9 _]+$")) {
		    String msg = !StringUtils.hasText(request.mobserviceproviderid) ? "mobserviceproviderid not Found"
		                 : request.mobserviceproviderid.length() > 20 ? "mobserviceproviderid length exceded"
		                 : "mobserviceproviderid not valid format";
		    throw new IMPSException(ResultCode.MOB_SERVICE_PROVIDER_ID_FAILURE, msg);
		}
 
		if (!StringUtils.hasText(request.subprodtype) || request.subprodtype.length() > 20 || !request.subprodtype.matches("^[a-zA-Z|]+$")) {
		    String msg = !StringUtils.hasText(request.subprodtype) ? "subprodtype not Found"
		                 : request.subprodtype.length() > 20 ? "subprodtype length exceded"
		                 : "subprodtype not valid format";
		    throw new IMPSException(ResultCode.SUB_PROD_TYPE_VALIDATION_FAILURE, msg);
		}
		if (!StringUtils.hasText(request.remittername) || request.remittername.length() > 99) {
		    String msg = !StringUtils.hasText(request.remittername) ? "remittername not Found"
		                 : "remittername length exceeded";
		    throw new IMPSException(ResultCode.REMITTER_NAME_VALIDATION_FAILURE, msg);
		}
 
		if (!StringUtils.hasText(request.remittertype) || request.remittertype.length() > 6 || !request.remittertype.matches("^[a-zA-Z]+$") || !isPersonOrEntity(request.remittertype)) {
		    String msg = !StringUtils.hasText(request.remittertype) ? "remittertype not Found"
		                 : request.remittertype.length() > 6 ? "remittertype length exceded"
		                 : !request.remittertype.matches("^[a-zA-Z]+$") ? "remittername not valid format"
		                 : "remittername not valid Type PERSON/ENTITY";
		    throw new IMPSException(ResultCode.REMITTER_TYPE_VALIDATION_FAILURE, msg);
		}
		
	}
	public void sendFailureMsg(BeneLookUpRequest req, IMPSException e) {
		publishBeneLookUpResponse(e.getCode(), e.getDescription(),"N", req);
		req.impsReqTrace.setResponsecode(e.getCode());
		req.impsReqTrace.setFailureMsg(e.getDescription());
		req.impsReqTrace.addNewEntry("VALIDATION FAILURE");
		req.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		req.impsReqTrace.log();
	}
	public static boolean isPersonOrEntity(String str) {
		return "PERSON".equalsIgnoreCase(str) || "ENTITY".equalsIgnoreCase(str);
	}
 
}
 