package olivecrypto.imps.p2p.service;

import java.io.IOException;

import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.account.enquiry.SchemeCodeValidationService;
import olivecrypto.imps.aum.AumServiceImpl;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.falcon.service.FalconOutwardpostingService;
import olivecrypto.imps.falcon.service.FalconVerificationService;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.service.AccountBasedSelector;
import olivecrypto.imps.service.CBSRequestService;
import olivecrypto.imps.service.GetServiceCharge;
import olivecrypto.imps.service.P2PPaymentService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.ValidateSchemeCodesService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class P2PPaymentServiceImpl extends PublishResponseService implements P2PPaymentService{
	
	
	FalconOutwardpostingService falconOutwardpostingService;
	AccountBasedSelector accountBasedSelector;
	AxisHandler axisHandler;
	PropertyService propertyService;
	GetServiceCharge getServiceCharge;
	CBSRequestService cbsRequestService;
	TranLogService tranLogService;
	AumServiceImpl aumService;
	ValidateSchemeCodesService validateSchemeCodesService;
	ValidateSchemaParticipant2 schemaParticipant2;
	CbsResponseCodeMapService cbsResponseCodeMapService;
	FalconVerificationService falconVerificationService;
	SchemeCodeValidationService schemeCodeValidationService;
	
	P2PPaymentServiceImpl(FalconOutwardpostingService falconOutwardpostingService, AumServiceImpl aumService,
			AccountBasedSelector accountBasedSelector, AxisHandler axisHandler, TranLogService tranLogService,
			PropertyService propertyService, GetServiceCharge getServiceCharge, CBSRequestService cbsRequestService,
			ValidateSchemeCodesService validateSchemeCodesService, ValidateSchemaParticipant2 schemaParticipant2, SchemeCodeValidationService schemeCodeValidationService,
			FalconVerificationService falconVerificationService) {
		this.falconOutwardpostingService = falconOutwardpostingService;
		this.accountBasedSelector = accountBasedSelector;
		this.axisHandler = axisHandler;
		this.propertyService = propertyService;
		this.getServiceCharge = getServiceCharge;
		this.cbsRequestService = cbsRequestService;
		this.tranLogService = tranLogService;
		this.aumService = aumService;
		this.validateSchemeCodesService = validateSchemeCodesService;
		this.schemaParticipant2 = schemaParticipant2;
		this.falconVerificationService = falconVerificationService;
		this.schemeCodeValidationService = schemeCodeValidationService;
	}
	
	@Override
	public void processP2PPayment(P2POutwardRequest req) {
		try {
			TranLog tranlog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			boolean falconStatus = falconVerificationService.falconVerification(req.reqTrace); //Verification of transaction with falcon rules

			if (!falconStatus) {
				log.warn("{} :: {} P2P FALCON VERIFICATION FAILED", req.reqTrace.apiName,req.reqTrace.txnId);
			    return; // Stop transaction processing
			}
			
			req.reqTrace.addNewEntry("FALCON_VER_COMPLETED");
			String onusOffus = (String) req.reqTrace.contextMap.get("ONUSOFFUS");
			NameEnqSchema nameEnqSchema = new NameEnqSchema();
			if ("ONUS".equalsIgnoreCase(onusOffus)) {
				String account = aumCall(req);
				if (account == null) {
					log.warn("{} :: {} Fetching Account Number From AUM Service failed", req.reqTrace.apiName,req.reqTrace.txnId);
					throw new IMPSException(ResultCode.INVALID_MAS, "INVALID_MAS");
				}
				tranlog.setBeneaccountnumber(account);
				tranLogService.save(tranlog);
				processBeneAccEnqReqToCBS(req, account, tranlog.getRrn(), nameEnqSchema);

			} else {
				//Processing OFFUS Transaction, validating the scheme codes and fetching the beneficiary name based on the scheme code and account number.
				schemaParticipant2.processRemiAccEnquiry(req, nameEnqSchema);
			}
		} catch (IMPSException e) {
			log.warn("{} :: {} P2P PAYMENT Transaction Failed while processing Error: {}", req.reqTrace.txnId,req.reqTrace.apiName, e.getDescription());
			publishP2PResponse(e.getCode(), e.getDescription(), req);

		} catch (Exception e) {
			log.error("{} :: {} Exception occurred in P2P PAYMENT Service while processing Error: {}",req.reqTrace.txnId, req.reqTrace.apiName, e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}

	}

	public String aumCall(P2POutwardRequest req) {
		String channelId = propertyService.findBySourceAndPropertyName("this.channelid", "AUM").getPropertyValue();
		String action = propertyService.findBySourceAndPropertyName("this.action", "AUM").getPropertyValue();
		String url = propertyService.findBySourceAndPropertyName("this.url", "AUM").getPropertyValue();
		req.reqTrace.addNewEntry("AUMCALL_COMPLETED");
		return aumService.getByMobileNoNbinMas(channelId, url, req.reqTrace, action, req.beneMobileNumber, req.beneMmid);
	}
	
	public void processBeneAccEnqReqToCBS(P2POutwardRequest req, String accountNo, String rrn, NameEnqSchema nameEnqSchema)
			throws IOException, Exception {

		String[] s = new String[3];
		ISOMsg request = axisHandler.getAccEnqReq(accountNo, rrn, req.reqTrace);
		String targetMux = propertyService.findBySourceAndPropertyName("CBS_MUX", "target_mux").getPropertyValue();
		Long cbstimeout = Long
				.parseLong(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout").getPropertyValue());
		MUX mux = (MUX)QMUX.getMUX(targetMux);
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
							processBeneAccEnquiryResponse(req, s, nameEnqSchema);
						} catch (IMPSException e) {
							log.warn("{} : {} txn failed due to scemecode validaation failed:{}", req.reqTrace.apiName,req.reqTrace.txnId, e.getDescription());
							publishP2PResponse(e.getCode(), e.getDescription(), req);
						} catch (Exception e) {
							log.error("{} : {} txn failed due to scemecode validaation failed:{}", req.reqTrace.apiName,req.reqTrace.txnId, e);
							publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
						}
					}else {
						publishP2PResponse("RM1","BENE CBS RESPONSE NULL", req);
					}
				}
			}
			@Override
			public void expired(Object arg0) {
				log.warn("TimedOut fetch Account,CBS timeout txnid: {}", req.reqTrace.txnId);
				req.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
				publishP2PResponse(ResultCode.INVALID_MAS, "BENE ACC ENQ FAILURE", req);
			}
		};
		mux.request(request, cbstimeout, rl, request);
	}
	
	
	public void processBeneAccEnquiryResponse(P2POutwardRequest req, String[] nameAndSchema, NameEnqSchema nameEnqSchema) throws IOException, Exception{
		String onusOffus = (String)req.reqTrace.contextMap.get("ONUSOFFUS");
		TranLog tranlog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);

		if (nameAndSchema != null) {
			if (nameAndSchema[1] != null) {
				nameEnqSchema.beneName = nameAndSchema[1].trim();
				if (nameEnqSchema.beneName.length() > 20)
					nameEnqSchema.beneName = nameEnqSchema.beneName.substring(0, 20);
			}
			if (nameAndSchema[0] != null) {
				nameEnqSchema.beneschemeCode = nameAndSchema[0].trim();
			}
			if (nameAndSchema[2] != null) {
				nameEnqSchema.beneschemeType = nameAndSchema[2];
			}
			String accTypeChangesEnable = propertyService.findBySourceAndPropertyName("account.type.validations.enable", "outward.fin").getPropertyValue();
			String beneAccount = ReqTraceFields.SAVINGS;
			if(!Boolean.parseBoolean(accTypeChangesEnable))
				beneAccount = schemeCodeValidationService.accountTypeCheck(req.reqTrace, nameAndSchema);
			tranlog.setBeneficiaryacctype(beneAccount);
			if (StringUtils.hasText(nameEnqSchema.beneName)) {
				tranlog.setBenename(nameEnqSchema.beneName);
				req.reqTrace.contextMap.put(ReqTraceFields.BENENAME, nameEnqSchema.beneName);
			}
			log.info("benename :{} beneSchemCode :{} schemType:{} ",nameEnqSchema.beneName,nameEnqSchema.beneschemeCode,nameEnqSchema.beneschemeType);
			if ("ONUS".equals(onusOffus)) {
				validateSchemeCodesService.blockedSchemeCodeValidation(req.reqTrace, nameEnqSchema);
				schemaParticipant2.getByCustNameSchemaByAccountNumber(req, req.remitterAccntNum, tranlog.getRrn(), nameEnqSchema); 
			}
		}
	}
}
