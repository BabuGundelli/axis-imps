package olivecrypto.imps.p2a.service;

import org.jpos.iso.ISOMsg;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.CBSRequestService;
import olivecrypto.imps.service.CBSService;
import olivecrypto.imps.service.GetServiceCharge;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.ValidateSchemeCodesService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class P2AOffUsTxnService extends PublishResponseService {
	public static Long cbsTimeout=30000L;

	PropertyService propertyService;
	CBSRequestService cbsRequestService;
	//TranLogService tranLogService;
	ResultCodeService resultCodeService;
	ValidateSchemeCodesService validateSchemaService;
	GetServiceCharge getServiceCharge;
	AxisHandler axisHandler;
	CBSService cbsService;

	public P2AOffUsTxnService(PropertyService propertyService, CBSRequestService cbsRequestService,AxisHandler axisHandler,
			TranLogService tranLogService, ResultCodeService resultCodeService, GetServiceCharge getServiceCharge,
			ValidateSchemeCodesService validateSchemaService,CBSService cbsService) {
		this.propertyService = propertyService;
		this.cbsRequestService = cbsRequestService;
		//this.tranLogService = tranLogService;
		this.resultCodeService = resultCodeService;
		this.validateSchemaService = validateSchemaService;
		this.getServiceCharge = getServiceCharge;
		this.axisHandler=axisHandler;
		this.cbsService=cbsService;
	}

	public void processP2AOffUsTxn(P2AOutwardRequest req, NameEnqSchema nameEnqSchema) {
		try {
			//validate the scheme codes for P2A OffUs transaction
			validateSchemaService.checkOffUsNreSchema(req.reqTrace, nameEnqSchema,"P2AOFFUS");
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			String muxName = sp.getTargetMux();
			if(StringUtils.hasText(req.rptCode))req.reqTrace.contextMap.put("RPTCODE",req.rptCode);
			//Prepare CBS request for P2A OffUs transaction
			ISOMsg cbsReq = axisHandler.getP2AOffusReq(req.reqTrace, req.remitterAccntNum, req.beneAccntNum);
			//Storing CBS Request in CBSTranlog table for Reversal scenario.
			cbsService.storeCBSRequest(cbsReq, req.reqTrace);
			//Processing P2A Fund transfer request to CBS
			cbsRequestService.processP2AReqToCBS(cbsReq, muxName, cbsTimeout, req);
		}catch (IMPSException e) {
			log.warn("{}::{} P2A transaction failed Details : {}",req.reqTrace.txnId, req.reqTrace.apiName,e.getMessage());
			publishP2AResponse(e.getCode(), e.getDescription(), req);
		}
		catch (Exception e) {
			log.error("{}::{} Exception occurred while processing p2a Offus: {}", req.reqTrace.apiName, req.reqTrace.txnId, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}

}
