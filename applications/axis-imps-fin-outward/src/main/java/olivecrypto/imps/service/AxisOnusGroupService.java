package olivecrypto.imps.service;

import org.jpos.iso.ISOMsg;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class AxisOnusGroupService extends PublishResponseService {

	public static String cbsGooglePoolMux;
	public static String cbsPoolMux;
	public static Long cbsTimeout;
	public static Long ccCbsTimeout;
	
	PropertyService propertyService;
	AxisHandler axisHandler;
	CBSRequestService cbsRequestService;
	CbsResponseCodeMapService cbsResponseCodeMapService;
	AxisResponseService axisResponseService;
	
	
	public AxisOnusGroupService(PropertyService propertyService, AxisHandler axisHandler,
			CBSRequestService cbsRequestService, CbsResponseCodeMapService cbsResponseCodeMapService,
			AxisResponseService axisResponseService) {
		this.propertyService = propertyService;
		this.axisHandler = axisHandler;
		this.cbsRequestService = cbsRequestService;
		this.cbsResponseCodeMapService = cbsResponseCodeMapService;
		this.axisResponseService = axisResponseService;
	}

	@PostConstruct
	public void init() {
		cbsGooglePoolMux = propertyService.findBySourceAndPropertyName("axis.cbs", "cbsgooglepoolmux").getPropertyValue();
		cbsPoolMux = propertyService.findBySourceAndPropertyName("axis.cbs", "cbspoolmux").getPropertyValue();
		ccCbsTimeout = Long.parseLong(propertyService.findBySourceAndPropertyName("cc.cbs", "cbs_timeout").getPropertyValue());
		cbsTimeout = Long.parseLong(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout").getPropertyValue());
	}
	
	public void processOnusGroup(P2AOutwardRequest req) {
		try {
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			TranLog tranLog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String muxName = sp.getTargetMux();
			String finacleType = (String) req.reqTrace.contextMap.get("FINACLETYPE");
			String paymentServiceType = (String) req.reqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE);
			//google transactions where mux name is cbs-google-pool-mux
			log.info("{}::{} service provider mux name for transaction is:{}", req.reqTrace.apiName, req.reqTrace.txnId, muxName);
			if(muxName.equalsIgnoreCase(cbsGooglePoolMux) && !(ReqTraceFields.CREDITCARD.equalsIgnoreCase(paymentServiceType))) {
				//credit pool account
				String poolAcTypeCredit = propertyService.findBySourceAndPropertyName("onus.credit", "poolactype").getPropertyValue();
				ISOMsg isoMsgDebit = axisHandler.getP2AOnusReq("P2A", req.reqTrace, tranLog.getDebitaccountnumber(), tranLog.getCreditaccountnumber(), poolAcTypeCredit, "");
				tranLog.setCbsMuxName(cbsGooglePoolMux);
				//process debit request to CBS for ONUS transaction through CBSRequestService
				req.reqTrace.contextMap.put("DEBIT_ISOMSG", isoMsgDebit);
				req.reqTrace.contextMap.put("NEW_FINACLE_MUX_NAME", cbsGooglePoolMux);
				cbsRequestService.processDebitReqToCBS(isoMsgDebit, cbsGooglePoolMux, cbsTimeout, req, "CBSGOOGLE");
				return;
			}// credit card new finacle transactions where mux name is cbs-google-pool-mux
			else if(muxName.equalsIgnoreCase(cbsGooglePoolMux) && ReqTraceFields.CREDITCARD.equalsIgnoreCase(paymentServiceType) && StringUtils.hasText(finacleType) && "NEWFINACLE".equalsIgnoreCase(finacleType)) {
				//intradebitpool
				String intraDebitPool = propertyService.findBySourceAndPropertyName("onus.debit", "intrapool").getPropertyValue();
				ISOMsg isoMsgDebit = axisHandler.getP2AOnusReq("P2A", req.reqTrace, tranLog.getDebitaccountnumber(), tranLog.getCreditaccountnumber(), "", intraDebitPool);
				tranLog.setCbsMuxName(cbsGooglePoolMux);
				req.reqTrace.contextMap.put("NEW_FINACLE_MUX_NAME", cbsGooglePoolMux);
				//process debit request to CBS for ONUS transaction through CBSRequestService
				req.reqTrace.contextMap.put("DEBIT_ISOMSG", isoMsgDebit);
				cbsRequestService.processDebitReqToCBS(isoMsgDebit, cbsGooglePoolMux, ccCbsTimeout, req, "CBSFINACALE");
				return;
			}
			//non google or old finacle txns where as mux name is cbs-pool-mux
			String lob =(String) req.reqTrace.contextMap.get("LOB");
			//prepare OldFinical CBS request for P2A Onus transaction
			ISOMsg cbsReq = axisHandler.prepareP2aOnUsReq(req.reqTrace, tranLog.getDebitaccountnumber(), tranLog.getCreditaccountnumber(), "p2a",lob);
			tranLog.setCbsMuxName(muxName);
			cbsRequestService.processReqToCBS(cbsReq, muxName, cbsTimeout, req);
		} catch (Exception e) {
			log.error("{} : {} Error in processing Onus Group Transaction: {}", req.reqTrace.apiName, req.reqTrace.txnId, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}
	
	public void processP2POnusGroup(P2POutwardRequest req) {
		try {
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			TranLog tranLog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String muxName = sp.getTargetMux();
			//prepare CBS request for P2P Onus transaction
			ISOMsg cbsReq = axisHandler.getP2POnusReq("p2p", req.reqTrace, req.remitterAccntNum);
			tranLog.setCbsMuxName(muxName);
			//process CBS request through CBSRequestService
			cbsRequestService.processP2PReqToCBS(cbsReq, muxName, cbsTimeout, req);
		} catch (Exception e) {
			log.error("{} : {} Error in processing Onus Group Transaction: {}", req.reqTrace.apiName, req.reqTrace.txnId, e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}
	
}
