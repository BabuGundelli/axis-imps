package olivecrypto.imps.reqpay.service;

import java.util.Objects;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.data.service.SchemeCodesService;
import olivecrypto.imps.domain.IMPSSchemeCodes;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
@Service
@Slf4j
public class ValidateSchemeCodesService {

	PropertyService propertyService;
	PrepareAndSendRespPayService prepareAndSendRespPayService;
	SchemeCodesService schemeCodesService;
	
	
	public ValidateSchemeCodesService(PropertyService propertyService, SchemeCodesService schemeCodesService,
			PrepareAndSendRespPayService prepareAndSendRespPayService) {
		this.propertyService = propertyService;
		this.schemeCodesService = schemeCodesService;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
	}

	public void validateSchemeCode(ReqPayData data) throws IMPSException {
			String[] s = (String[]) data.impsReqTrace.contextMap.get(ReqTraceFields.CBSRESPONSE);
			String paymentServiceType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE);
			if(ReqTraceFields.P2ANORMALTXN.equalsIgnoreCase(paymentServiceType) && s !=null) {
				validateP2AAllowedSchemeCodes(data);
				data.impsReqTrace.addNewEntry("ALLOWED_SCHEMCODES_CHECKED");
			}
			blockedSchemeCodeValidation(data);
			data.impsReqTrace.addNewEntry("BLOCKED_SCHEMCODES_CHECKED");
			validateNreSchemeCodes(data);
			data.impsReqTrace.addNewEntry("NRE_SCHEMCODES_CHECKED");

	}

	private void validateP2AAllowedSchemeCodes(ReqPayData data) throws IMPSException, NullPointerException {
		String schema = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.SCHEMA);	
		var schemaType = schema.substring(0,3);
		var currencyCode = schema.substring(3,6);
		if(!currencyCode.equals("INR")){
			log.warn("{}::{}Transaction with  invalid currency type:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, currencyCode);
			throw new IMPSException(ResultCode.INVALID_TRANSACTION,"INVALID CURRENCY CODE RECEIVED");
		}

		var p2aAllowSchema = propertyService.findBySourceAndPropertyName("imps", "p2a.allowed.schemes").getPropertyValue();	
		if(p2aAllowSchema == null || p2aAllowSchema.trim().length() == 0) {
			log.warn("{}::{} P2A allowed scheme codes are not configured:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, p2aAllowSchema);
		}
		if(p2aAllowSchema.indexOf(schemaType)<0){
			log.warn("{}:{} transaction with invalid scheme :{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, schema);
			throw new IMPSException(ResultCode.INVALID_MAS, "INVALID_SCHEME_CODE");
		}	
	}

	void blockedSchemeCodeValidation(ReqPayData data) throws IMPSException {
		String schemaCode = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.SCHEMECODE);
		IMPSSchemeCodes impsSchemeCodes= schemeCodesService.getBySchemeCode(schemaCode, "P2AANDP2P", "BLOCKED");
		boolean blockedSchemeCodes = Objects.nonNull(impsSchemeCodes) && impsSchemeCodes.isProcessflag();
		/**impsSchemeCodes.isProcessFlag(); ---> 
		true(1) for blocked schemecodes 
		*/
		if(blockedSchemeCodes){
			log.warn("{}::{} Scheme code {} is blocked for processing Blocked flag:{}", data.impsReqTrace.apiName,
					data.impsReqTrace.txnId, schemaCode.trim(), impsSchemeCodes.isProcessflag());
			data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.NRE_ACCOUNT);
			throw new IMPSException(ResultCode.NRE_ACCOUNT, "NRE_ACCOUNT");
		}
	}
	
	private void validateNreSchemeCodes(ReqPayData data) throws IMPSException {
		TranLog tranlog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		String schemaCode = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.SCHEMECODE);
		String nronreconfig = propertyService.findBySourceAndPropertyName("inward", "nro.nre.account.validation.enable")
				.getPropertyValue();
		if(nronreconfig == null || nronreconfig.trim().length() == 0) {
			log.warn("{}::{} NRO NRE account validation enable properties not configured:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, nronreconfig);
		}
		boolean enable = org.springframework.util.StringUtils.hasText(nronreconfig) && Boolean.valueOf(nronreconfig);
		if (enable) {
			if (schemaCode != null) {
				String payeeactype = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEFICIARYACCTYPE);;
				String payeracType = data.payer.getActype();
				if ("NRO".equalsIgnoreCase(payeracType) && (payeeactype != null && payeeactype.contains("NRE"))) {
					log.warn("{} :: {} Payer acType NRO and Payee acType NRE Declining with rc :: M4",
							data.impsReqTrace.apiName, data.impsReqTrace.txnId);
					data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.NRE_ACCOUNT);
					throw new IMPSException(ResultCode.NRE_ACCOUNT,"NRE_ACCOUNT");
				} else {
					log.info("{} :: {} Payer acType NRO and Payee acType NRE not Matching", data.impsReqTrace.apiName,
							data.impsReqTrace.txnId);
				}
			} else {
				log.info("{}::{} Bene account Type not received from CBS on Account Enquery", data.impsReqTrace.apiName,
						data.impsReqTrace.txnId);
			}
		}
		if (!(tranlog.getProcessingcode().startsWith("9040"))) {
			IMPSSchemeCodes impsSchemeCodes= schemeCodesService.getBySchemeCode(schemaCode, "P2AANDP2P", "NREBLOCKED");
			boolean nreBLocked = Objects.nonNull(impsSchemeCodes) && impsSchemeCodes.isProcessflag();
			/**
			impsSchemeCodes.isProcessFlag();--->will be true for blocked cases
			**/
			if(nreBLocked) {
				log.warn("{}::{} IT IS NRE ACCOUTN not PRESENT IN EXISTING SCHEMA:{}, BLOCKED:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, schemaCode, impsSchemeCodes.isProcessflag());
				throw new IMPSException(ResultCode.NRE_ACCOUNT, "NRE_ACCOUNT");
			}
		}

	}
	
	public void validateSchemeCodeForFreshCredit(ReqChkTxnData data) throws IMPSException {
		String[] s = (String[]) data.impsReqTrace.contextMap.get(ReqTraceFields.CBSRESPONSE);
		String paymentServiceType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE);
		if(ReqTraceFields.P2ANORMALTXN.equalsIgnoreCase(paymentServiceType) && s !=null) {
			validateP2AAllowedSchemeCodesForFreshCredit(data);
			data.impsReqTrace.addNewEntry("ALLOWED_SCHEMCODES_CHECKED");
		}
		blockedSchemeCodeValidationForFreshCredit(data);
		data.impsReqTrace.addNewEntry("BLOCKED_SCHEMCODES_CHECKED");
		validateNreSchemeCodesForFreshCredit(data);
		data.impsReqTrace.addNewEntry("NRE_SCHEMCODES_CHECKED");

   }

	private void validateP2AAllowedSchemeCodesForFreshCredit(ReqChkTxnData data) throws IMPSException, NullPointerException {
		String schema = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.SCHEMA);	
		var schemaType = schema.substring(0,3);
		var currencyCode = schema.substring(3,6);
		if(!currencyCode.equals("INR")){
			log.warn("{}::{}Transaction with  invalid currency type:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, currencyCode);
			throw new IMPSException(ResultCode.INVALID_TRANSACTION,"INVALID CURRENCY CODE RECEIVED");
		}

		var p2aAllowSchema = propertyService.findBySourceAndPropertyName("imps", "p2a.allowed.schemes").getPropertyValue();	
		if(p2aAllowSchema == null || p2aAllowSchema.trim().length() == 0) {
			log.warn("{}::{} P2A allowed scheme codes are not configured:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, p2aAllowSchema);
		}
		if(p2aAllowSchema.indexOf(schemaType)<0){
			log.warn("{}:{} transaction with invalid scheme :{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, schema);
			throw new IMPSException(ResultCode.INVALID_MAS, "INVALID_SCHEME_CODE");
		}	
	}

	private void blockedSchemeCodeValidationForFreshCredit(ReqChkTxnData data) throws IMPSException {
		String schemaCode = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.SCHEMECODE);
		IMPSSchemeCodes impsSchemeCodes= schemeCodesService.getBySchemeCode(schemaCode, "P2AANDP2P", "BLOCKED");
		boolean blockedSchemeCodes = Objects.nonNull(impsSchemeCodes) && impsSchemeCodes.isProcessflag();
		/*impsSchemeCodes.isProcessFlag(); -
		true(1) for blocked schemecodes 
		*/
		if(blockedSchemeCodes){
			log.warn("{}::{} Scheme code {} is blocked for processing Blocked flag:{}", data.impsReqTrace.apiName,data.impsReqTrace.txnId, schemaCode.trim(), impsSchemeCodes.isProcessflag());
			data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.NRE_ACCOUNT);
			throw new IMPSException(ResultCode.NRE_ACCOUNT, "NRE_ACCOUNT");
		}
	}
	private void validateNreSchemeCodesForFreshCredit(ReqChkTxnData data) throws IMPSException {
		TranLog tranlog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		String schemaCode = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.SCHEMECODE);
		String nronreconfig = propertyService.findBySourceAndPropertyName("inward", "nro.nre.account.validation.enable").getPropertyValue();
		if(nronreconfig == null || nronreconfig.trim().length() == 0) {
			log.warn("{}::{} NRO NRE account validation enable properties not configured:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, nronreconfig);
		}
		boolean enable = org.springframework.util.StringUtils.hasText(nronreconfig) && Boolean.valueOf(nronreconfig);
		if (enable) {
			if (schemaCode != null) {
				String payeeactype = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEFICIARYACCTYPE);;
				String payeracType = data.payer.getActype();
				if ("NRO".equalsIgnoreCase(payeracType) && (payeeactype != null && payeeactype.contains("NRE"))) {
					log.warn("{} :: {} Payer acType NRO and Payee acType NRE Declining with rc :: M4",data.impsReqTrace.apiName, data.impsReqTrace.txnId);
					data.impsReqTrace.contextMap.put(ReqTraceFields.RC, ResultCode.NRE_ACCOUNT);
					throw new IMPSException(ResultCode.NRE_ACCOUNT,"NRE_ACCOUNT");
				} else {
					log.info("{} :: {} Payer acType NRO and Payee acType NRE not Matching", data.impsReqTrace.apiName,data.impsReqTrace.txnId);
				}
			} else {
				log.info("{}::{} Bene account Type not received from CBS on Account Enquery", data.impsReqTrace.apiName,data.impsReqTrace.txnId);
			}
		}
		if (!(tranlog.getProcessingcode().startsWith("9040"))) {
			IMPSSchemeCodes impsSchemeCodes= schemeCodesService.getBySchemeCode(schemaCode, "P2AANDP2P", "NREBLOCKED");
			boolean nreBLocked = Objects.nonNull(impsSchemeCodes) && impsSchemeCodes.isProcessflag();
			//impsSchemeCodes.isProcessFlag();--->will be true for blocked cases
			if(nreBLocked) {
				log.warn("{}::{} IT IS NRE ACCOUTN not PRESENT IN EXISTING SCHEMA:{}, BLOCKED:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, schemaCode, impsSchemeCodes.isProcessflag());
				throw new IMPSException(ResultCode.NRE_ACCOUNT, "NRE_ACCOUNT");
			}
		}

	}
	
	
}