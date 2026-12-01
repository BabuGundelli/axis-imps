package olivecrypto.imps.p2a.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.account.enquiry.RemitterAccountEnquiryService;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.falcon.service.FalconOutwardpostingService;
import olivecrypto.imps.falcon.service.FalconVerificationService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AccountBasedSelector;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.GetServiceCharge;
import olivecrypto.imps.service.P2APaymentService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class P2APaymentServiceImpl extends PublishResponseService implements P2APaymentService {

	FalconOutwardpostingService falconOutwardpostingService;
	RemitterAccountEnquiryService remitterAccEnquiryService;
	AccountBasedSelector accountBasedSelector;
	AxisHandler axisHandler;
	PropertyService propertyService;
	GetServiceCharge getServiceCharge;
	TranLogService tranLogService;
	AxisOnusGroupService axisOnusGroupService;
	P2AOffUsTxnService P2AOffUsTxnService;
	FalconVerificationService falconVerificationService;

	P2APaymentServiceImpl(FalconOutwardpostingService falconOutwardpostingService,RemitterAccountEnquiryService remitterAccEnquiryService,
			P2AOffUsTxnService P2AOffUsTxnService, AccountBasedSelector accountBasedSelector, AxisHandler axisHandler,
			TranLogService tranLogService, PropertyService propertyService, GetServiceCharge getServiceCharge,
			AxisOnusGroupService axisOnusGroupService,FalconVerificationService falconVerificationService) {
		this.falconOutwardpostingService = falconOutwardpostingService;
		this.remitterAccEnquiryService=remitterAccEnquiryService;
		this.accountBasedSelector = accountBasedSelector;
		this.axisHandler = axisHandler;
		this.propertyService = propertyService;
		this.getServiceCharge = getServiceCharge;
		this.axisOnusGroupService = axisOnusGroupService;
		this.tranLogService = tranLogService;
		this.P2AOffUsTxnService = P2AOffUsTxnService;
		this.falconVerificationService = falconVerificationService;
	}

	@Override
	public void processP2APayment(P2AOutwardRequest req) {
		try {
			TranLog tranlog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		    String onusOffus = (String) req.reqTrace.contextMap.get("ONUSOFFUS");
		    boolean falconStatus =falconVerificationService.falconVerification(req.reqTrace); //Verification of transaction with falcon rules

		    if (!falconStatus) {
		    	log.warn("{} :: {} P2A PAYMENT Transaction Failed due to Falcon Verification failure", req.reqTrace.txnId, req.reqTrace.apiName);
		        return; // Stop transaction processing
		    }

		    req.reqTrace.addNewEntry("FALCON_VER_COMPLETED");
			String account = tranlog.getRemittoraccountnumber();
			NameEnqSchema nameEnqSchema = new NameEnqSchema();
			String mspId = null;
			if (tranlog.getMspId() != null)
				mspId = tranlog.getMspId();
			else
				mspId = "AXIS";
			
			String mspIds = getNamingEnquiryMspids(onusOffus);
			if (mspIds.indexOf(mspId) < 0) {
				log.info("{}::{} MSPID {} is not in block list for name enquiry", req.reqTrace.apiName, req.reqTrace.txnId, mspId);
				if (account != null) {
					ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
					String offcce=sp.getOfficeAccount();
					if (sp != null) {
						if (offcce.indexOf(account)<0) {
							remitterAccEnquiryService.getByCustNameSchemaByAccountNumber(req, account, tranlog.getRrn(), nameEnqSchema);
				            return;
						}
					}
				}
				
			}
			//Get service charge for P2A transaction and set in context for further processing
			getServiceCharge.getServiceCharge(req.reqTrace);
			if ("ONUS".equals(onusOffus)) {
				//Process P2A ONUS transaction through AccountBasedSelector
				accountBasedSelector.accountBasedSelector(req, nameEnqSchema);
			}else {
				//Process P2A OffUs transaction through P2AOffUsTxnService
			    P2AOffUsTxnService.processP2AOffUsTxn(req, nameEnqSchema);	
			}
		} catch (IMPSException e) {
			log.warn("{} :: {} P2A PAYMENT Transaction Failed while processing Error: {}", req.reqTrace.txnId,req.reqTrace.apiName,e.getDescription());
			publishP2AResponse(e.getCode(), e.getDescription(), req);

		} catch (Exception e) {
			log.error("{} :: {} Exception occurred in P2A PAYMENT Service while processing Error: {}",req.reqTrace.txnId, req.reqTrace.apiName, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}

	}

	public String getNamingEnquiryMspids(String onusOffus) {
		String mspIds="";
		if("ONUS".equals(onusOffus)) {
			//MILMA,GPENNY,FREECHARGE,GOOGLE
		    mspIds = propertyService.findBySourceAndPropertyName("outward.onus", "block.nameenquiry.msp.ids").getPropertyValue();
		}else {
			//GPENNY,FREECHARGE,GOOGLE
			mspIds = propertyService.findBySourceAndPropertyName("outward.offus", "block.nameenquiry.msp.ids").getPropertyValue();
		}
		return mspIds;
	}
}
