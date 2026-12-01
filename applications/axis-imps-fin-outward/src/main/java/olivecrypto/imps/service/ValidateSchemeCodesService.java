package olivecrypto.imps.service;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.dao.service.SchemeBlockedService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.data.service.SchemeCodesService;
import olivecrypto.imps.domain.IMPSSchemeCodes;
import olivecrypto.imps.domain.SchemeBlocked;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/*
 * This class is used for validating the SchemeCodes for P2A and P2P 
 */
@Service
@Slf4j
public class ValidateSchemeCodesService {

	PropertyService propertyService;
	SchemeBlockedService schemeBlockedService;
	AxisOnusGroupService axisOnusGroupService;
	SchemeCodesService schemeCodeService;
	
	public ValidateSchemeCodesService( PropertyService propertyService, SchemeBlockedService schemeBlockedService, AxisOnusGroupService axisOnusGroupService,SchemeCodesService schemeCodeService) {
		this.propertyService = propertyService;
		this.schemeBlockedService = schemeBlockedService;
		this.axisOnusGroupService = axisOnusGroupService;
		this.schemeCodeService=schemeCodeService;
	}
    //Validate P2A Allowed and Blocked scheme codes
	public void validateSchemeCode(P2AOutwardRequest req, IMPSReqTrace trace, NameEnqSchema nameEnqSchema)throws IMPSException {
		//validate P2A allowed scheme codes at table level
		validateP2AAllowSchema(trace, nameEnqSchema);
		//Validate P2A blocked scheme codes
		blockedSchemeCodeValidation(trace, nameEnqSchema);
		String onusoffus = (String) trace.contextMap.get("ONUSOFFUS");
		// If ONUS transaction then validate the NRE scheme codes for P2P transaction
		if (onusoffus.equals("ONUS")) {
			//Validate NRE scheme codes for P2P transaction
			checkOnusNre(trace, nameEnqSchema, "P2AONUS");
		}
		//process the ONUS group validation for both P2P and P2A transaction.
		String type = propertyService.findBySourceAndPropertyName("intra", "p2a.payment.type").getPropertyValue();
	    req.reqTrace.contextMap.put("PAYMENTTYPE", type);
		axisOnusGroupService.processOnusGroup(req);
	}
	
	// Validating P2A allowed scheme codes at table level
	public void validateP2AAllowSchema(IMPSReqTrace trace, NameEnqSchema nameEnqSchema) throws IMPSException {
	    try {
	        String beneSchemeType = nameEnqSchema != null && StringUtils.hasText(nameEnqSchema.beneschemeType) ?nameEnqSchema.beneschemeType: null;
	        // Validate currency code
			String currencyCode = StringUtils.hasText(beneSchemeType) ? beneSchemeType.substring(3, 6) : "INR";
	        if (!"INR".equals(currencyCode)) {
	            trace.addNewEntry("INVALID CURRENCY CODE RECEIVED");
	            throw new IMPSException(ResultCode.INVALID_TRANSACTION, "currency decline");
	        }
	        // Extract scheme code from beneSchemeType
			String schemaCode = StringUtils.hasText(beneSchemeType) ? beneSchemeType.substring(0, 3) : null;
	        log.info("{}::{} Bene schemeType:{} Extracted schemaCode:{}",trace.txnId, trace.apiName, beneSchemeType, schemaCode);
	        IMPSSchemeCodes scheme = null;
	        if (StringUtils.hasText(schemaCode)) {
	            scheme = schemeCodeService.getBySchemeCode(schemaCode, "P2A", "ALLOWED");
	        }
	        if (scheme == null || !scheme.isProcessflag()) {
	            trace.addNewEntry("INVALID ACCOUNT TYPE RECEIVED");
	            throw new IMPSException(ResultCode.INVALID_MAS, "schemedecline");
	        }

	    } catch (IMPSException e) {
	        throw e;
	    } catch (Exception e) {
	        log.error("{}::{} Exception while validating P2AAllowSchema",trace.txnId, trace.apiName, e);
	        throw new IMPSException(ResultCode.SYSTEM_MALFUNCTION);
	    }
	}

	//Validate P2A Blocked schemecodes
	public void blockedSchemeCodeValidation(IMPSReqTrace trace, NameEnqSchema nameEnqSchema) throws IMPSException {
			try {
				SchemeBlocked blocked = schemeBlockedService.getBySchemeCode(nameEnqSchema.beneschemeCode);
				if (blocked != null) {
					trace.contextMap.put(ReqTraceFields.RC, ResultCode.NRE_ACCOUNT);
					throw new IMPSException(ResultCode.NRE_ACCOUNT);
				}
			} catch (IMPSException e) {
				throw e;
			}
			catch(Exception e) {
				log.error("{}::{} Exception while validating blockedSchemeCode ",trace.txnId,trace.apiName);
				throw new IMPSException(ResultCode.SYSTEM_MALFUNCTION);
			}
	}
	// Validating P2P NRE scheme codes at table level
	public void checkOnusNre(IMPSReqTrace reqTrace, NameEnqSchema nameEnqSchema, String p2aOrP2p) throws IMPSException {
	    try {
	        IMPSSchemeCodes remScheme = null;
	        IMPSSchemeCodes benScheme = null;
	        String remSchemaCode = (nameEnqSchema != null) ? nameEnqSchema.remeschemeCode : null;
	        String benSchemaCode = (nameEnqSchema != null) ? nameEnqSchema.beneschemeCode : null;

	        if (StringUtils.hasText(remSchemaCode)) {
	        	// Validate Remitter scheme code for P2P transaction
				remScheme = getOnusScheme(p2aOrP2p, remSchemaCode);
	        }
	        if (StringUtils.hasText(benSchemaCode)) {
	        	benScheme = getOnusScheme(p2aOrP2p, benSchemaCode);
	        }
	        log.info("{}::{} beneSchemeCode:{} remSchemeCode:{}",reqTrace.txnId, reqTrace.apiName, benSchemaCode, remSchemaCode);
	        if (remScheme == null || !remScheme.isProcessflag()) {
	            if (benScheme != null && benScheme.isProcessflag()) {
	                log.info("{}::{} Remitter scheme invalid, Beneficiary is NRE -> Blocked",reqTrace.txnId, reqTrace.apiName);
	                throw new IMPSException(ResultCode.NRE_ACCOUNT, "NRE ACCOUNT");
	            }
	        }
	        else {
	            if (benScheme != null && benScheme.isProcessflag()) {
	                log.info("{}::{} Non-NRE to NRE not allowed", reqTrace.txnId, reqTrace.apiName);
	                throw new IMPSException(ResultCode.NRE_ACCOUNT, "NRE ACCOUNT");
	            }
	        }
	    } catch (IMPSException e) {
	        throw e;
	    } catch (Exception e) {
	        log.error("{}::{} Exception while validating OnusNre scheme codes",reqTrace.txnId, reqTrace.apiName, e);
	        throw new IMPSException(ResultCode.SYSTEM_MALFUNCTION);
	    }
	}
	private IMPSSchemeCodes getOnusScheme(String p2aOrP2p, String schemeCode) {
		IMPSSchemeCodes scheme;
		if ("P2PONUS".equals(p2aOrP2p)) {
			scheme = schemeCodeService.getBySchemeCode(schemeCode, "p2ponus.nre", "ALLOWED");
		} else {
			scheme = schemeCodeService.getBySchemeCode(schemeCode, "p2aonus.nre", "ALLOWED");
		}
		return scheme;
	}

	// Validating OffUs NRE scheme codes at table level
	public void checkOffUsNreSchema(IMPSReqTrace reqTrace, NameEnqSchema enqSchema, String p2pOrP2a) {
	    boolean isNreScheme = false;
	    log.info("{}::{} validating OffUs NRE schemeCode", reqTrace.txnId, reqTrace.apiName);
	    String schemaCode = (enqSchema != null && StringUtils.hasText(enqSchema.remeschemeCode))? enqSchema.remeschemeCode.trim(): "MSPID";
	    try {
	        IMPSSchemeCodes scheme = getOffusScheme(schemaCode, p2pOrP2a);
	        if (scheme != null && scheme.isProcessflag()) {
	            isNreScheme = true;
	            log.info("{}::{} IT IS NRE ACCOUNT -> Send PCODE 904000", reqTrace.txnId, reqTrace.apiName);
	            reqTrace.contextMap.put("PCODE", "904000");
	        }
	        reqTrace.addNewEntry("NRESCHEME_COMPLETED");
	        reqTrace.contextMap.put(ReqTraceFields.SCHEMEISNRE, isNreScheme);
	    } catch (Exception e) {
	        log.error("{}::{} Exception while validating OffUs NRE scheme codes", reqTrace.txnId, reqTrace.apiName, e);
	    }
	}
	private IMPSSchemeCodes getOffusScheme(String schemaCode, String p2pOrP2a) {
		IMPSSchemeCodes scheme;
		if("P2POFFUS".equals(p2pOrP2a)) {
			scheme = schemeCodeService.getBySchemeCode(schemaCode, "p2poffus.nre", "ALLOWED");
		}else {
			scheme = schemeCodeService.getBySchemeCode(schemaCode, "p2aoffus.nre", "ALLOWED");
		}
		return scheme;
	}

}