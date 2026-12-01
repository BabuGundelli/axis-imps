package olivecrypto.imps.normal.services;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOResponseListener;
import org.jpos.iso.MUX;
import org.jpos.q2.iso.QMUX;
import org.jpos.util.NameRegistrar.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.account.enquiry.SchemeCodeValidationService;
import olivecrypto.imps.axis.handler.AxisHandler;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.service.AxisOnusGroupService;
import olivecrypto.imps.service.CBSRequestService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.ValidateSchemeCodesService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class NormalTxnService extends PublishResponseService {

	PropertyService propertyService;
	CBSRequestService cbsRequestService;
	TranLogService tranLogService;
	ResultCodeService resultCodeService;
	ValidateSchemeCodesService validateSchemaService;
	AxisOnusGroupService axisOnusGroupService;
	AxisHandler axisHandler;
	SchemeCodeValidationService schemeCodeValidationService;

	public NormalTxnService(PropertyService propertyService, CBSRequestService cbsRequestService,
			AxisHandler axisHandler, TranLogService tranLogService, ResultCodeService resultCodeService, SchemeCodeValidationService schemeCodeValidationService,
			AxisOnusGroupService axisOnusGroupService, ValidateSchemeCodesService validateSchemaService) {
		this.propertyService = propertyService;
		this.cbsRequestService = cbsRequestService;
		this.tranLogService = tranLogService;
		this.resultCodeService = resultCodeService;
		this.validateSchemaService = validateSchemaService;
		this.axisOnusGroupService = axisOnusGroupService;
		this.axisHandler = axisHandler;
		this.schemeCodeValidationService = schemeCodeValidationService;
	}

	public void processP2ANormalTxn(P2AOutwardRequest req, NameEnqSchema nameEnqSchema) {
		try {
			TranLog tranlog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			req.reqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, "ONUS");
			String account = tranlog.getBeneaccountnumber();
			validateBeneNameSchemaByAccountNumber(req, account, tranlog.getRrn(), nameEnqSchema);
		} catch (IMPSException e) {
			log.warn("{}::{} IMPS transaction failed with response : {}, Details : {}", req.reqTrace.apiName,req.reqTrace.txnId, e.getCode(), e.getMessage());
			publishP2AResponse(e.getCode(), e.getMessage(), req);
		} catch (Exception e) {
			log.error("{}::{} System Malfunction occurred during processing IMPS transaction: {}", req.reqTrace.apiName,req.reqTrace.txnId, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}

	public void validateBeneNameSchemaByAccountNumber(P2AOutwardRequest req, String accountNo, String rrn,
			NameEnqSchema nameEnqSchema) throws IMPSException, NotFoundException, ISOException {
		ISOMsg request = axisHandler.getAccEnqReq(accountNo, rrn, req.reqTrace);
		String targetMux = propertyService.findBySourceAndPropertyName("CBS_MUX", "target_mux").getPropertyValue();
		Long cbstimeout = Long
				.parseLong(propertyService.findBySourceAndPropertyName("CBS_MUX", "cbs_timeout").getPropertyValue());
		MUX mux = (MUX) QMUX.getMUX(targetMux);
		req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_CBS + "_BENE_AC_ENQUIRY");
		ISOResponseListener rl = new ISOResponseListener() {
			@Override
			public void responseReceived(ISOMsg res, Object arg1) {
				req.reqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
				req.reqTrace.cbsIpPort = axisHandler.getCbsDetailsDetails(res.getSource());
				try {
					processBeneAccEnquiryResponse(req, nameEnqSchema, res);
				} catch (IMPSException e) {
					log.warn("{} : {} txn failed due to scemecode validation failed:{}", req.reqTrace.apiName,req.reqTrace.txnId, e.getMessage());
					publishP2AResponse(e.getCode(), e.getDescription(), req);
				}
			}

			@Override
			public void expired(Object arg0) {
				log.warn("TimedOut fetch Account,CBS timeout txnid: {}", req.reqTrace.txnId);
				req.reqTrace.addNewEntry("CBS_RESPONSE_EXPIRED");
				req.reqTrace.responsecode = ResultCode.TIMEOUT;
				publishP2AResponse("RM1","BENE CBS ENQ EXPIRED", req);
			}
		};
		mux.request(request, cbstimeout, rl, request);

	}

	public void processBeneAccEnquiryResponse(P2AOutwardRequest req, NameEnqSchema nameEnqSchema, ISOMsg res)throws IMPSException {
		TranLog tranlog=(TranLog)req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		try {
			if (res != null && res.getString(39) != null) {
				String cbsRc = res.getString(39);
				if ("000".equals(cbsRc) && res.getString(125) != null && res.getString(125).length() > 45) {
					String s1 = res.getString(125);
					String nameAndSchema[] = new String[3];

					nameEnqSchema.beneName = s1.substring(45, Math.min(65, s1.length())).trim();
					nameAndSchema[1] = nameEnqSchema.beneName;

					nameEnqSchema.beneschemeType = s1.substring(0, 6);
					nameAndSchema[0] = s1.substring(6, 11).trim();

					nameEnqSchema.beneschemeCode = s1.substring(6, 11).trim();
					nameAndSchema[2] = nameEnqSchema.beneschemeType;

					log.info("Benename :{} schemCode :{} schemType :{} ", nameEnqSchema.beneName,
							nameEnqSchema.beneschemeCode, nameEnqSchema.beneschemeType);
					String accTypeChangesEnable = propertyService.findBySourceAndPropertyName("account.type.validations.enable", "outward.fin").getPropertyValue();
					String beneAccount = ReqTraceFields.SAVINGS;
					if(!Boolean.parseBoolean(accTypeChangesEnable))
						beneAccount = schemeCodeValidationService.accountTypeCheck(req.reqTrace, nameAndSchema);
					if (StringUtils.hasText(nameEnqSchema.beneName)) {
						tranlog.setBenename(nameEnqSchema.beneName);
						req.reqTrace.contextMap.put(ReqTraceFields.BENENAME, nameEnqSchema.beneName);
					}
					tranlog.setBeneficiaryacctype(beneAccount);
					validateSchemaService.validateSchemeCode(req, req.reqTrace, nameEnqSchema);
				} else {
					log.warn("{}::{} Bene verification failure cbsRc :{} ", req.txnid, req.reqTrace.apiName, cbsRc);
					throw new IMPSException(("114".equals(cbsRc) ? "52" : "RM1"), "BENE ACCOUNT VERIFICATON FAILED");
				}
			}else {
				throw new IMPSException("RM1", "BENE CBS RESPONSE NULL");
			}
		}catch(IMPSException e) {
			throw e;
		}
		catch (Exception e) {
			log.error("{}::{} Exception while processing BeneAccountEnquiry cbs response ",req.reqTrace.txnId,req.reqTrace.apiName);	
		    req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		    req.reqTrace.log();
		}
	}

}
