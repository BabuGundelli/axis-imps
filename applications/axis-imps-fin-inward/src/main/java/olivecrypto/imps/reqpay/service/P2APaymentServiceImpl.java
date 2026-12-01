package olivecrypto.imps.reqpay.service;

import java.util.Set;

import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cc.service.CreditCardService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.efkon.service.EfkonService;
import olivecrypto.imps.eph.service.EphService;
import olivecrypto.imps.fitjee.service.FitJeeService;
import olivecrypto.imps.reqpay.P2APaymentService;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;

/**
 * <p>
 * This class is responsible for routing transactions to different services
 * based on identification rules:
 *
 * - Services EPH, CC, and EFKON are identified using transaction IFSC codes.
 * - FITJEE service is identified using account numbers.
 * <br>
 * An Account Enquiry call is performed with the respective service
 * before proceeding further.
 *
 * <b>Transaction Flow:</b>
 * 1. Account Verification (EPH, EFKON, FITJEE, CC)
 * 2. Merchant Details Validation
 * 3. Credit Request to CBS
 * 4. Response Pay to NPCI
 * 5. Payment Posting to NPCI
 * 6. CHUB SMS Notification
 * </p>
 */

@Service
@Slf4j
public class P2APaymentServiceImpl implements P2APaymentService {

	public static final String IFSCS = "ifscs";
	
	PrepareAndSendRespPayService prepareAndSendRespPayService;
	PropertyService propertyConfigService;
	FitJeeService fitJeeService;
	EfkonService efkonService;
	EphService ephService;
	CreditCardService ccService;
	NormalTxnService normalTxnService;

	public P2APaymentServiceImpl(PrepareAndSendRespPayService prepareRespPayDataService, PropertyService propertyConfigService, @Nullable FitJeeService fitJeeService,@Nullable EfkonService efkonService,
			@Nullable EphService ephService, @Nullable CreditCardService ccService, @Nullable NormalTxnService normalTxnService) {
		this.prepareAndSendRespPayService = prepareRespPayDataService;
		this.propertyConfigService = propertyConfigService;
		this.fitJeeService = fitJeeService;
		this.efkonService = efkonService;
		this.ephService = ephService;
		this.ccService = ccService;
		this.normalTxnService = normalTxnService;
	}

	@Override
	public void processP2APayment(ReqPayData data) {
		try {
			String accNo = data.getPayee().getAcnum();
			String fitjeeAccNos = propertyConfigService.findBySourceAndPropertyName("accounts", "fitjee").getPropertyValue();
			Set<String> fitjeeAccSet = Set.of(fitjeeAccNos.split(","));
			if (fitjeeAccSet.contains(accNo)) {
				data.impsReqTrace.apiName = data.impsReqTrace.apiName+"_"+ReqTraceFields.FITJEE;
				fitJeeService.processFitJee(data);
			} else {
				var ifsc = data.getPayee().getAcifsc();

				var ephIfscs = propertyConfigService.findBySourceAndPropertyName("eph", IFSCS).getPropertyValue();
				var efkonIfscs = propertyConfigService.findBySourceAndPropertyName("efkon", IFSCS).getPropertyValue();
				var ccIfscs = propertyConfigService.findBySourceAndPropertyName("credit.card", IFSCS)
						.getPropertyValue();
				if(ephIfscs == null || efkonIfscs == null || ccIfscs == null) {
					log.warn("{}::{} IFSC sets for EPH, EFKON or CC services are not configured properly.ephifsc:{}, efkonIfsc:{}, ccifsc:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, ephIfscs, efkonIfscs, ccIfscs);
				}
				Set<String> efkonIfscSet = Set.of(efkonIfscs.split(","));
				Set<String> ephIfscsSet = Set.of(ephIfscs.split(","));
				Set<String> ccIfscsSet = Set.of(ccIfscs.split(","));

				switch (ifsc) {
				case String s when efkonIfscSet.contains(s) -> {
					data.impsReqTrace.apiName = data.impsReqTrace.apiName+"_"+ReqTraceFields.EFKON;
					efkonService.processEfkon(data);
				}
				case String s when ephIfscsSet.contains(s) -> {
					data.impsReqTrace.apiName = data.impsReqTrace.apiName+"_"+ReqTraceFields.EPH;
					ephService.processEph(data);
				}
				case String s when ccIfscsSet.contains(s) -> {
					data.impsReqTrace.apiName = data.impsReqTrace.apiName+"_"+ReqTraceFields.CREDITCARD;
					ccService.processCc(data);

				}
				default -> {
					normalTxnService.processP2ANormalTxn(data);
				}
				}
			}
		} catch (Exception e) {
			log.error("{}::{} Unexpected error in processP2APayment details : {} ", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}

}
