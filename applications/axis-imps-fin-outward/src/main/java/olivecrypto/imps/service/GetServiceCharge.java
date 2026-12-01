package olivecrypto.imps.service;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ServiceChargeDetailsService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.data.service.SchemeCodesService;
import olivecrypto.imps.domain.IMPSSchemeCodes;
import olivecrypto.imps.domain.ServiceChargeDetails;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ServiceChargeField;

/*
 * Validate Scheme and throw NRE exception
 */
@Slf4j
@Service
public class GetServiceCharge {

	PropertyService propertyService;	
	ServiceChargeDetailsService serviceChargeDetailsService;
	SchemeCodesService schemeCodeService;

	GetServiceCharge(PropertyService propertyService, ServiceChargeDetailsService serviceChargeDetailsService,SchemeCodesService schemeCodeService) {
		this.propertyService = propertyService;
		this.serviceChargeDetailsService = serviceChargeDetailsService;
		this.schemeCodeService=schemeCodeService;
	}


	public void getServiceCharge(IMPSReqTrace impsReqTrace) {
		try {
			TranLog tranLog = (TranLog) impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String branchCommision = getServiceOfTransaction(tranLog);
			if (branchCommision == null) {
				log.info("{}::{} Branch commission not found in table", impsReqTrace.txnId, impsReqTrace.apiName);
				return;
			}
			log.info("{}:branch comission :{}", impsReqTrace.txnId, branchCommision);
			String servicecharger = propertyService.findBySourceAndPropertyName("outward", "service.tax").getPropertyValue();
			double ba = Double.parseDouble(servicecharger) * (Double.valueOf(branchCommision));
			ba = ba / 100;
			log.info("value:{}", ba);
			ba = ba + Double.valueOf(branchCommision);
			double rem = ba % 1;
			if (rem > 0.49)
				ba = ba - (ba % 1) + 1;
			else
				ba = ba - (ba % 1) + 0;
			ServiceChargeField bankServiceCharge = null;
			String s1 = String.valueOf(ba);
			s1 = s1.substring(0, s1.indexOf("."));
			bankServiceCharge = new ServiceChargeField("70", "INR", "D" + ISOUtil.zeropad(s1, 16),
					ISOUtil.zeropad("0", 8), "D" + ISOUtil.zeropad(s1, 16), "INR");
			String serviceCharge = bankServiceCharge.toString();
			IMPSSchemeCodes scheme = null;
			String schemaCode = (String) impsReqTrace.contextMap.get(ReqTraceFields.SCHEMECODE);
			if (!StringUtils.hasText(schemaCode)) {
			    schemaCode = "MSPID"; 
			}
			log.info("{}::{} context :{}", impsReqTrace.txnId,impsReqTrace.apiName, schemaCode);
			scheme = schemeCodeService.getBySchemeCode(schemaCode, "charge.wave.off", "schemecodes");
			if (scheme != null && scheme.isProcessflag()) {
				// If scheme is allowed, clear service charge
			    log.info("{}::{} fee way Off ,Scheme: {}",impsReqTrace.txnId, impsReqTrace.apiName,scheme);
				serviceCharge = null;
			}

			if (serviceCharge != null) {
			    impsReqTrace.contextMap.put(ReqTraceFields.SERVICECHARGE, serviceCharge);
			}
			//tranLog.setServicechargeamount(serviceCharge);
			impsReqTrace.addNewEntry("SERVICECHARGE_CALCULATED");
		} catch (NumberFormatException | ISOException e) {
			log.error("{}::{} Error in getting service charge : {}", impsReqTrace.apiName, impsReqTrace.txnId, e);
			
		} 
	}

	public String getServiceOfTransaction(TranLog tranlog) {
		log.info("{}: txn amount :{}  mspid :{}" ,tranlog.getTxnid(),tranlog.getAmount(), tranlog.getMspId());
		ServiceChargeDetails details = serviceChargeDetailsService.getServiceChargeTxnType(String.valueOf(tranlog.getAmount()),
				tranlog.getMspId(), tranlog.getTrantype());
		if (details != null) {
			return details.getServicecharge();
		}else {
			return null;
		}

	}

	public String getServiceOfTransaction1(TranLog tranlog) {
		log.info("{}:txn amount :{}  mspid :{}" ,tranlog.getTxnid(),tranlog.getAmount(), tranlog.getMspId());
		String serviceCharge = null;
		if (tranlog.getMspId().equals("AXISRINET") || tranlog.getMspId().equals("AXISMOBILE")) {
			if (tranlog.getAmount() <= 10000000)
				serviceCharge = "500";
			else if (tranlog.getAmount() > 10000000 && tranlog.getAmount() <= 20000000)
				serviceCharge = "1500";
			else if (tranlog.getAmount() > 20000000 && tranlog.getAmount() <= 50000000)
				serviceCharge = "2500";
		} else if (tranlog.getMspId().equals("AXISSUVIDHA")) {
			serviceCharge = "500";
		}

		return serviceCharge;

	}

}