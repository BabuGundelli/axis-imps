package olivecrypto.imps.account.enquiry;

import java.io.IOException;

import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2a.service.P2AOffUsTxnService;
import olivecrypto.imps.service.AccountBasedSelector;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.GetServiceCharge;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

/*
 * This class is used for P2A Remitter Account Enquiry and Account Type validation based on schemecode and SchemeType
 * Received from CBS
 */
@Service
@Slf4j
public class RemitterAccountEnquiryService extends PublishResponseService {

	AccountBasedSelector accountBasedSelector;
	AxisHandler axisHandler;
	PropertyService propertyService;
	GetServiceCharge getServiceCharge;
	AxisOnusGroupService axisOnusGroupService;
	P2AOffUsTxnService P2AOffUsTxnService;
	SchemeCodeValidationService schemeCodeValidationService;

	RemitterAccountEnquiryService(P2AOffUsTxnService P2AOffUsTxnService, AccountBasedSelector accountBasedSelector,
			AxisHandler axisHandler, PropertyService propertyService, GetServiceCharge getServiceCharge,
			 AxisOnusGroupService axisOnusGroupService,SchemeCodeValidationService schemeCodeValidationService) {
		this.accountBasedSelector = accountBasedSelector;
		this.axisHandler = axisHandler;
		this.propertyService = propertyService;
		this.getServiceCharge = getServiceCharge;
		this.axisOnusGroupService = axisOnusGroupService;
		this.P2AOffUsTxnService = P2AOffUsTxnService;
		this.schemeCodeValidationService=schemeCodeValidationService;
	}

	public void getByCustNameSchemaByAccountNumber(P2AOutwardRequest req, String accountNo, String rrn,
			NameEnqSchema nameEnqSchema) throws IOException, Exception {
		String[] s = new String[3];
		ISOMsg request = axisHandler.getAccEnqReq(accountNo, rrn, req.reqTrace);
		String targetMux = propertyService.findBySourceAndPropertyName("CBS_MUX", "target_mux").getPropertyValue();
		Long cbstimeout = Long
				.parseLong(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout").getPropertyValue());
		MUX mux = (MUX) QMUX.getMUX(targetMux);
		ISOResponseListener rl = new ISOResponseListener() {
			@Override
			public void responseReceived(ISOMsg res, Object arg1) {
				req.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
				if (res != null) {
					String rc = res.getString(39);
					if ("000".equals(rc)) {
						String s1 = res.getString(125);
						s[0] = s1.substring(6, 11);// scheme code
						s[1] = s1.substring(45, 65);// beneficiary name
						s[2] = s1.substring(0, 6);// scheme type
						req.reqTrace.addNewEntry("ACC_ENQ_COMPLETED");
						processRemittorAccEnquiryResponse(req, s, nameEnqSchema);
					} else {
						log.info("{}::{} Failure response from CBS For Remitter Enquiry CBSRC:{}", req.reqTrace.txnId,req.reqTrace.apiName, rc);
						publishP2AResponse("RM1", "CBS FAILURE", req);
					}
				}
			}

			@Override
			public void expired(Object arg0) {
				log.warn("{}::{}TimedOut fetch Account,CBS timeout txnid: {}", req.reqTrace.txnId,req.reqTrace.apiName);
				req.reqTrace.addNewEntry(IMPSReqTrace.REQ_EXP);
				publishP2AResponse(ResultCode.INVALID_MAS, "REME ACC ENQ FAILURE", req);
			}
		};
		mux.request(request, cbstimeout, rl, request);
	}

	// Processing the response from Account Enquiry
	public void processRemittorAccEnquiryResponse(P2AOutwardRequest req, String[] nameAndSchema,
			NameEnqSchema nameEnqSchema) {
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
				log.info("name :{} schemeCode :{} schemeType:{}", nameEnqSchema.remeName, nameAndSchema[0].trim(),nameAndSchema[2]);
				String accTypeChangesEnable = propertyService.findBySourceAndPropertyName("account.type.validations.enable", "outward.fin").getPropertyValue();
				String accType;
				if (!Boolean.parseBoolean(accTypeChangesEnable)) {
					accType = ReqTraceFields.SAVINGS;
					log.info("{}::{} Account Type Validation disabled :{}", req.reqTrace.txnId, req.reqTrace.apiName,accTypeChangesEnable);

				} else {
					accType = schemeCodeValidationService.accountTypeCheck(req.reqTrace, nameAndSchema);
					log.info("{}::{} Account Type identified as {}", req.reqTrace.txnId, req.reqTrace.apiName, accType);
				}
				tranlog.setRemitteracctype(accType != null ? accType : ReqTraceFields.SAVINGS);
			}
			getServiceCharge.getServiceCharge(req.reqTrace);
			if ("ONUS".equals(onusOffus)) {
				accountBasedSelector.accountBasedSelector(req, nameEnqSchema);
				return;
			}
			P2AOffUsTxnService.processP2AOffUsTxn(req, nameEnqSchema);
		} catch (Exception e) {
			log.error("{}::{} Exception while processing processRemittorAccEnquiryResponse details :{}",req.reqTrace.txnId, req.reqTrace.apiName, e);
		}
	}

}
