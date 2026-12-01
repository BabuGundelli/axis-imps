package olivecrypto.imps.reqpay.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cc.service.CreditCardPaymentPosting;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.efkon.service.EfkonPaymentPosting;
import olivecrypto.imps.eph.service.PostEPHPayment;
import olivecrypto.imps.fitjee.service.FitPaymentPostingService;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class PaymentPostingService {

	EfkonPaymentPosting efkonPaymentPosting;
	PostEPHPayment postEPHPayment;
	FitPaymentPostingService fitPaymentPostingService;
	CreditCardPaymentPosting ccPaymentPosting;
	PrepareAndSendRespPayService respPayService;
	PropertyService propertyService;
	InwardUtil inwardUtil;
	SMSSenderService senderService;

	/**
	 * this class intended for payment postings 
	 * for eph, fitjee, efkon and credit card 
	 * service type payments*/
	
	
	public PaymentPostingService(EfkonPaymentPosting efkonPaymentPosting, PostEPHPayment postEPHPayment,
			FitPaymentPostingService fitPaymentPostingService, CreditCardPaymentPosting ccPaymentPosting, InwardUtil inwardUtil,
			SMSSenderService senderService, PrepareAndSendRespPayService respPayService, PropertyService propertyService) {
		this.efkonPaymentPosting = efkonPaymentPosting;
		this.postEPHPayment = postEPHPayment;
		this.fitPaymentPostingService = fitPaymentPostingService;
		this.ccPaymentPosting = ccPaymentPosting;
		this.senderService = senderService;
		this.respPayService = respPayService;
		this.propertyService = propertyService;
		this.inwardUtil = inwardUtil;
	}

	@Async
	public void processPaymentPostings(String AccountNumber,IMPSReqTrace impsReqTrace) {

		try {
			String paymentServiceType = (String)impsReqTrace.contextMap.get(ReqTraceFields.PAYMENTSERVICETYPE);
			switch (paymentServiceType) {
			case String s when (ReqTraceFields.EFKON).equalsIgnoreCase(paymentServiceType) -> {
				efkonPaymentPosting.efkonPaymentPosting(AccountNumber,impsReqTrace);
			}
			case String s when (ReqTraceFields.EPH).equalsIgnoreCase(paymentServiceType) -> {
				postEPHPayment.postingEph(impsReqTrace);
			}
			case String s when (ReqTraceFields.CREDITCARD).equalsIgnoreCase(paymentServiceType) -> {
				ccPaymentPosting.processPaymentPosting(impsReqTrace);
			}
			case String s when (ReqTraceFields.FITJEE).equalsIgnoreCase(paymentServiceType) -> {
				fitPaymentPostingService.processFitPaymentPosting(impsReqTrace);

			}
			default -> {
				log.info("IFSC {} not matched with any special service, Considering NormalTxnService So, dont have any payment postings",paymentServiceType);
			}
			}
		} catch (Exception e) {
			log.error("{}::{} Exception processPaymentPostings details::{} ", impsReqTrace.apiName, impsReqTrace.txnId, e);
			impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
		finally {
			inwardUtil.markAsyncCompleted(impsReqTrace);
		}
	}
}
