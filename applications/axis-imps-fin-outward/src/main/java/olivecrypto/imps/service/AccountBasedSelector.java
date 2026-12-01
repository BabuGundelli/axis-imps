package olivecrypto.imps.service;

import java.util.Set;

import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cc.service.CreditCardService;
import olivecrypto.imps.common.NameEnqSchema;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.efkon.service.EfkonService;
import olivecrypto.imps.eph.service.EphService;
import olivecrypto.imps.fitjee.service.FitJeeService;
import olivecrypto.imps.normal.services.NormalTxnService;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.util.ResultCode;
/**
 * This class is intended for routing of Transaction with different Service Identified by transaction IFSC's 
 * (only for EPH, CC, EFKON) and Fitjee Service was identified by Account Numbers.
 * further there was An Account Enquiry call with Respective Service
 * 
 * flow
 * (EPH, EFKON, FITJEE, CC)- Account verification -> Merchant Details validation -> CreditRequest To Cbs -> RespPay to NPCI -> Payment Postings to NPCI -> CHUB SMS
 * 
 * */


@Service
@Slf4j
public class AccountBasedSelector extends PublishResponseService{

	public static final String IFSCS = "ifscs";
	PropertyService propertyConfigService;
	FitJeeService fitJeeService;
	EfkonService efkonService;
	EphService ephService;
	CreditCardService ccService;

	NormalTxnService normalTxnService;

	public AccountBasedSelector( PropertyService propertyConfigService, @Nullable FitJeeService fitJeeService,@Nullable EfkonService efkonService,
			@Nullable EphService ephService, @Nullable CreditCardService ccService, @Nullable NormalTxnService normalTxnService) {
		this.propertyConfigService = propertyConfigService;
		this.fitJeeService = fitJeeService;
		this.efkonService = efkonService;
		this.ephService = ephService;
		this.ccService = ccService;
		this.normalTxnService = normalTxnService;
	}
	
//	@Async
	public void accountBasedSelector(P2AOutwardRequest req, NameEnqSchema nameEnqSchema) {
		try {
			String accNo = req.beneAccntNum;
			String fitjeeAccNos = propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee").getPropertyValue();
			Set<String> fitjeeAccSet = Set.of(fitjeeAccNos.split(","));
			if (fitjeeAccSet.contains(accNo)) {
				fitJeeService.processFitJee(req);
			} else {
				var ifsc = req.beneIfsc;
				var ephIfscs = propertyConfigService.findBySourceAndPropertyName("eph", IFSCS).getPropertyValue();
				var efkonIfscs = propertyConfigService.findBySourceAndPropertyName("efkon", IFSCS).getPropertyValue();
				var ccIfscs = propertyConfigService.findBySourceAndPropertyName("credit.card", IFSCS).getPropertyValue();

				Set<String> efkonIfscSet = Set.of(efkonIfscs.split(","));
				Set<String> ephIfscsSet = Set.of(ephIfscs.split(","));
				Set<String> ccIfscsSet = Set.of(ccIfscs.split(","));

				switch (ifsc) {
				case String s when efkonIfscSet.contains(s) -> {
					log.info("{} :: {} IFSC {} matched with EFKON, routing to EfkonService", req.reqTrace, req.reqTrace.apiName, s);
					efkonService.processEfkon(req);
				}
				case String s when ephIfscsSet.contains(s) -> {
					log.info("{} :: {} IFSC {} matched with EPH, routing to EphService", req.reqTrace.txnId, req.reqTrace.apiName, s);
					ephService.processEph(req);
				}
				case String s when ccIfscsSet.contains(s) -> {
					log.info("{} :: {} IFSC {} matched with CreditCard, routing to CardService", req.reqTrace.txnId, req.reqTrace.apiName, s);
					ccService.processCc(req);

				}
				default -> {
					log.info("{} :: {} IFSC {} not matched with any special service, routing to NormalTxnService", req.reqTrace.txnId, req.reqTrace.apiName, ifsc);
					normalTxnService.processP2ANormalTxn(req, nameEnqSchema);
				}
				}
			}
		} catch (Exception e) {
			log.error("{}::{} Unexpected error in processP2APayment details : {} ", req.reqTrace.txnId, req.reqTrace.apiName, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, "SYSTEM_MALFUNCTION", req);
		}
		
	}

}
