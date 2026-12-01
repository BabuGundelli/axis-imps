package olivecrypto.imps.p2p.service;

import java.io.IOException;

import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.account.enquiry.SchemeCodeValidationService;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.CBSRequestService;
import olivecrypto.imps.service.CBSService;
import olivecrypto.imps.service.GetServiceCharge;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.ValidateSchemeCodesService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/*
 * This class is used fr P2P Remitter Account Enquiry and Account Type validation based on schemecode and SchemeType
 * Received from CBS
 */
@Component
@Slf4j
@Scope("prototype")
public class ValidateSchemaParticipant2 extends PublishResponseService {

	AxisHandler axisHandler;
	PropertyService propertyService;
	ValidateSchemeCodesService validateSchemeCodesService;
	GetServiceCharge getServiceCharge;
	AxisOnusGroupService axisOnusGroupService;
	CBSRequestService cbsRequestService;
	CBSService cbsService;
	SchemeCodeValidationService schemeCodeValidationService;
	String targetMux;
	Long cbstimeout;
	
	public ValidateSchemaParticipant2(AxisHandler axisHandler, PropertyService propertyService,
			ValidateSchemeCodesService validateSchemeCodesService, GetServiceCharge getServiceCharge,
			AxisOnusGroupService axisOnusGroupService, CBSRequestService cbsRequestService,CBSService cbsService,SchemeCodeValidationService schemeCodeValidationService) {
		this.axisHandler = axisHandler;
		this.propertyService = propertyService;
		this.validateSchemeCodesService = validateSchemeCodesService;
		this.getServiceCharge = getServiceCharge;
		this.axisOnusGroupService = axisOnusGroupService;
		this.cbsRequestService = cbsRequestService;
		this.schemeCodeValidationService=schemeCodeValidationService;
		this.cbsService = cbsService;
	}
	// This method is used to process the remitter account enquiry for P2P transaction based on OnUs/OffUs.and also doing the scheme code validation based on that and processing the transaction further based on that.
	public void processRemiAccEnquiry(P2POutwardRequest req, NameEnqSchema nameEnqSchema) throws IOException, Exception {
	    String onusOffus = (String) req.reqTrace.contextMap.get("ONUSOFFUS");
		TranLog tranlog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		String account = tranlog.getRemittoraccountnumber();
		String mspId = null;
		if (tranlog.getMspId() != null) {
			mspId = tranlog.getMspId();
		} else {
			mspId = "AXIS";
		}
		String mspIds ="";
		if (mspIds.indexOf(mspId) < 0 && account != null) {
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			String offAcc = null;
			if (sp != null)
				offAcc = sp.getOfficeAccount();
			if (offAcc.indexOf(tranlog.getRemittoraccountnumber()) < 0) {
				getByCustNameSchemaByAccountNumber(req, account, tranlog.getRrn(), nameEnqSchema);
				return;
			}
		}
		//GetServiceCharge for P2P transaction and putting in context for further use.
		getServiceCharge.getServiceCharge(req.reqTrace);
		// Determines whether transaction is Onus or Offus
		handleP2POnusOffus(req, nameEnqSchema, onusOffus);
	}

	public void handleP2POnusOffus(P2POutwardRequest req, NameEnqSchema nameEnqSchema, String onusOffus)
			throws IMPSException, Exception {
		targetMux = propertyService.findBySourceAndPropertyName("CBS_MUX", "target_mux").getPropertyValue();
		cbstimeout = Long.parseLong(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout").getPropertyValue());
		//ONUS and OFFUS validation for P2P transaction and processing the transaction further based on that.
		if ("ONUS".equals(onusOffus)) {
			//validating OnUs NRE scheme code for P2P transaction
			validateSchemeCodesService.checkOnusNre(req.reqTrace,nameEnqSchema,"P2PONUS");
			//process OnUs P2P transaction through AxisOnusGroupService
			axisOnusGroupService.processP2POnusGroup(req);
			return;
		} else {
			//validating OffUs NRE scheme code for P2P transaction
			validateSchemeCodesService.checkOffUsNreSchema(req.reqTrace, nameEnqSchema,  "P2POFFUS");
			//Preparing CBS request for OffUs P2P transaction
			ISOMsg isomsg = axisHandler.getP2POffusReq(req.reqTrace, req.remitterAccntNum);
			//TODO :: OFFUS Transaction Should be logs in CBSTranlog table for Auto reversal and UDIR Reversal.
			cbsService.storeCBSRequest(isomsg, req.reqTrace);
			//Processing P2P transaction through CBSRequestService for Debit for OffUs P2P transaction.
			cbsRequestService.processP2POffusDebitToCBS(isomsg, targetMux, cbstimeout, req);
		}
	}
	
	// This method is used to fetch the customer name and scheme details from CBS based on account number for remitter account enquiry for P2P transaction. 
	//We are fetching the scheme details along with customer name as we are doing account type validation based on scheme code and scheme type for remitter account in P2P transaction.
	public void getByCustNameSchemaByAccountNumber(P2POutwardRequest req, String accountNo, String rrn, NameEnqSchema nameEnqSchema)
			throws IOException, Exception {
		String[] s = new String[3];
		ISOMsg request = axisHandler.getAccEnqReq(accountNo, rrn, req.reqTrace);
		String targetMux = propertyService.findBySourceAndPropertyName("CBS_MUX", "target_mux").getPropertyValue();
		Long cbstimeout = Long.parseLong(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout").getPropertyValue());
		MUX mux = (MUX) QMUX.getMUX(targetMux);
		req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS);
		ISOResponseListener rl = new ISOResponseListener() {
			@Override
			public void responseReceived(ISOMsg res, Object arg1) {
				req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
				req.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
				if (res != null) {
					String rc = res.getString(39);
					if ("000".equals(rc)) {
						String s1 = res.getString(125);
						s[0] = s1.substring(6, 11);// scheme code
						s[1] = s1.substring(45, 65);// beneficiary name
						s[2] = s1.substring(0, 6);// scheme type
						try {
						//Processing the fund transfer transaction further after successful validation.
						processRemittorAccEnquiryResponse(req, s, nameEnqSchema);
						req.reqTrace.addNewEntry("ACC_ENQ_COMPLETED");
						} catch (IMPSException e) {
							log.warn("{} : {} txn failed due to scemecode validaation failed:{}", req.reqTrace.apiName,
									req.reqTrace.txnId, e.getDescription());
							publishP2PResponse(e.getCode(), e.getDescription(), req);
						}
					}
					else {
						log.info("{}::{} Failure response from CBS For Remitter Enquiry CBSRC:{}", req.reqTrace.txnId,req.reqTrace.apiName,rc);
					    publishP2PResponse("RM1","CBS FAILURE", req);
					}
				}
			}

			@Override
			public void expired(Object arg0) {
				log.warn("TimedOut fetch Account,CBS timeout txnid: {}", req.reqTrace.txnId);
				req.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
				publishP2PResponse(ResultCode.INVALID_MAS,"REME ACC ENQ FAILURE", req);				

			}
		};
		mux.request(request, cbstimeout, rl, request);
	}

	public void processRemittorAccEnquiryResponse(P2POutwardRequest req, String[] nameAndSchema, NameEnqSchema nameEnqSchema) throws IMPSException {
		try {
			String onusOffus = (String) req.reqTrace.contextMap.get("ONUSOFFUS");
			TranLog tranlog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			if (nameAndSchema != null) {
				if (nameAndSchema[1] != null) {
					nameEnqSchema.remeName = nameAndSchema[1].trim();
					if (nameEnqSchema.remeName.length() > 20)
						nameEnqSchema.remeName = nameEnqSchema.remeName.substring(0, 20);
				}
				if (nameAndSchema[0] != null) {
					nameEnqSchema.remeschemeCode = nameAndSchema[0].trim();
					req.reqTrace.contextMap.put(ReqTraceFields.SCHEMECODE, nameEnqSchema.remeschemeCode);

				}
				if (nameAndSchema[2] != null) {
					nameEnqSchema.remeschemeType = nameAndSchema[2];
				}
				String accTypeChangesEnable = propertyService.findBySourceAndPropertyName("account.type.validations.enable", "outward.fin").getPropertyValue();
				String accType;
				if (!Boolean.parseBoolean(accTypeChangesEnable)) {
					accType = ReqTraceFields.SAVINGS;
					log.info("{}::{} Account Type Validation disabled :{}", req.reqTrace.txnId, req.reqTrace.apiName,accTypeChangesEnable);

				} else {
					accType = schemeCodeValidationService.accountTypeCheck(req.reqTrace, nameAndSchema);
					log.info("{}::{} Account Type identified as {}", req.reqTrace.txnId, req.reqTrace.apiName, accType);
				}
				tranlog.setRemitteracctype(accType);	
				//Getting service charge for P2P transaction and putting in context for further use.
				getServiceCharge.getServiceCharge(req.reqTrace);
				//Validating the scheme codes for P2P transaction based on OnUs/OffUs and processing the transaction further based on that.
				handleP2POnusOffus(req, nameEnqSchema, onusOffus);

			}
		} catch (IMPSException e) {
			log.warn("{} :: {} P2P Payment Transaction was failed due to Reason : {}", req.reqTrace.apiName, req.reqTrace.txnId, e.getDescription());
			throw new IMPSException(e.getCode(), e.getDescription());
		} catch (Exception e) {
			log.error("{} :: {} P2P Payment Transaction was failed due to Exception : {}", req.reqTrace.apiName, req.reqTrace.txnId, e);
			throw new IMPSException(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION);
		}
	}
}
