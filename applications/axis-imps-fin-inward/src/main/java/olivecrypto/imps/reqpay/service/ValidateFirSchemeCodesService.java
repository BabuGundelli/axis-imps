package olivecrypto.imps.reqpay.service;

import java.util.Objects;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.SchemeCodesService;
import olivecrypto.imps.domain.IMPSSchemeCodes;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class ValidateFirSchemeCodesService {

	SchemeCodesService schemeCodesService;
	
	public ValidateFirSchemeCodesService(SchemeCodesService schemeCodesService) {
		this.schemeCodesService = schemeCodesService;
	}
	
	public void validateFIRBlockSchema(ReqPayData data) throws IMPSException {
		try {
			var schemaCode = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.SCHEMECODE);
			String paymentServiceType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE);
			IMPSSchemeCodes impsSchemeCodes = schemeCodesService.getBySchemeCode(schemaCode, paymentServiceType, "FIRBLOCKED");
			boolean firBlockSchema = Objects.nonNull(impsSchemeCodes) && impsSchemeCodes.isProcessflag(); 
			/**
			impsSchemeCodes.isProcessFlag() -->true for block cases*/
			if (firBlockSchema) {
				log.warn("{} {} fir blocked scheme so, declining the transaction {}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, schemaCode);
				throw new IMPSException(ResultCode.FIR_NOT_ALLOWED, "FIR_NOT_ALLOWED");
			}
		} catch (IMPSException e) {
			throw e;
		}
		catch (Exception e) {
			log.error(" {}::{} Exception while validating FIR Blocked Schema, details::{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, e);
			throw new IMPSException(ResultCode.SYSTEM_MALFUNCTION, "SYSTEM_MALFUNCTION");
		}
	}

	public void validateFIRAllowSchema(ReqPayData data) throws IMPSException {
		try {

			String schemaCode = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.SCHEMECODE);
			String acschema = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.SCHEMA);
			String currencyCode = acschema.substring(3, 6);

			if (!currencyCode.equals("INR")) {
				log.warn("{}::{} transaction with invalid currency type:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, currencyCode);
				throw new IMPSException("01","CURRENCY_NOT_ALLOWED");
			}

			String paymentServiceType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE);
			IMPSSchemeCodes impsSchemeCodes = schemeCodesService.getBySchemeCode(schemaCode, paymentServiceType, "FIRALLOWED");
			boolean firAllowSchema = Objects.nonNull(impsSchemeCodes) && impsSchemeCodes.isProcessflag();  
			/**impsSchemeCodes.isProcessFlag() -->true for allowed cases*/
			
			if (!firAllowSchema) {
				log.warn("{} {} fir not allowed scheme so, declining the transaction ", data.impsReqTrace.apiName, data.impsReqTrace.txnId);
				throw new IMPSException(ResultCode.FIR_NOT_ALLOWED, "FIR_NOT_ALLOWED");
			}
		}catch(IMPSException e)  {
			throw e;
		}
		catch (Exception e) {
			log.error("{}::{} Exception in validateFIRAllowSchema details::{}", data.impsReqTrace.apiName,
					data.impsReqTrace.txnId, e);
			throw new IMPSException(ResultCode.SYSTEM_MALFUNCTION);
		}
	}
}
