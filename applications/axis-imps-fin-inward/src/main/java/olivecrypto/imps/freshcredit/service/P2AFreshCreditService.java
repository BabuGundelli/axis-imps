package olivecrypto.imps.freshcredit.service;

import java.util.Set;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.util.ReqTraceFields;
/*
 * This class identifies the type of transaction based on the account number and IFSC code.
 * It categorizes transactions into types such as Normal, Efkon, Eph, Fitjee, and Credit Card.
 */
@Service
@Slf4j
public class P2AFreshCreditService {
	
	public static final String IFSCS = "ifscs";

	PropertyService propertyConfigService;
	FitJeeFreshCreditService fitJeeFreshCreditService;
	EfkonFreshCreditService efkonFreshCreditService;
	CreditCardFreshCreditService ccService;
	NormalFreshCreditTxnService normalFreshCreditTxnService;
	EphFreshCreditService ephFreshCreditService;
	
	public P2AFreshCreditService(PropertyService propertyConfigService,
			FitJeeFreshCreditService fitJeeFreshCreditService, EfkonFreshCreditService efkonFreshCreditService,
			CreditCardFreshCreditService ccService, NormalFreshCreditTxnService normalFreshCreditTxnService,
			EphFreshCreditService ephFreshCreditService) {
		this.propertyConfigService = propertyConfigService;
		this.fitJeeFreshCreditService = fitJeeFreshCreditService;
		this.efkonFreshCreditService = efkonFreshCreditService;
		this.ccService = ccService;
		this.normalFreshCreditTxnService = normalFreshCreditTxnService;
		this.ephFreshCreditService = ephFreshCreditService;
	}
	
	public void processP2A(ReqChkTxnData data) {
		try {
			String accNo = data.getPayee().getAcnum();
			String fitjeeAccNos = propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee").getPropertyValue();
			Set<String> fitjeeAccSet = Set.of(fitjeeAccNos.split(","));
			if (fitjeeAccSet.contains(accNo)) {
				data.impsReqTrace.apiName = data.impsReqTrace.apiName + "_" + ReqTraceFields.FITJEE;
				fitJeeFreshCreditService.processFitJee(data);
			} else {
				var ifsc = data.getPayee().getAcifsc();

				var ephIfscs = propertyConfigService.findBySourceAndPropertyName("eph", IFSCS).getPropertyValue();
				var efkonIfscs = propertyConfigService.findBySourceAndPropertyName("efkon", IFSCS).getPropertyValue();
				var ccIfscs = propertyConfigService.findBySourceAndPropertyName("credit.card", IFSCS).getPropertyValue();
				if (ephIfscs == null || efkonIfscs == null || ccIfscs == null) {
					log.warn("{}::{} IFSC sets for EPH, EFKON or CC services are not configured properly.ephifsc:{}, efkonIfsc:{}, ccifsc:{}",data.impsReqTrace.txnId, data.impsReqTrace.apiName, ephIfscs, efkonIfscs, ccIfscs);
				}
				Set<String> efkonIfscSet = Set.of(efkonIfscs.split(","));
				Set<String> ephIfscsSet = Set.of(ephIfscs.split(","));
				Set<String> ccIfscsSet = Set.of(ccIfscs.split(","));

				switch (ifsc) {
				case String s when efkonIfscSet.contains(s) -> {
					data.impsReqTrace.apiName = data.impsReqTrace.apiName + "_" + ReqTraceFields.EFKON;
					efkonFreshCreditService.processEfkon(data);
				}
				case String s when ephIfscsSet.contains(s) -> {
					data.impsReqTrace.apiName = data.impsReqTrace.apiName + "_" + ReqTraceFields.EPH;
					ephFreshCreditService.processEph(data);
				}
				case String s when ccIfscsSet.contains(s) -> {
					data.impsReqTrace.apiName = data.impsReqTrace.apiName + "_" + ReqTraceFields.CREDITCARD;
					ccService.processCc(data);

				}
				default -> {
					normalFreshCreditTxnService.processP2ANormalTxnForfreshCredit(data);
				 }
				}
			}
		} catch (Exception e) {
			log.error("{}::{} Unexpected error in process Fresh P2APayment details : {} ", data.impsReqTrace.txnId,data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}

	}

}
