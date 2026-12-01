package olivecrypto.imps.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cc.service.CreditCardPaymentPosting;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.efkon.service.EfkonPaymentPosting;
import olivecrypto.imps.eph.service.PostEPHPayment;
import olivecrypto.imps.fitjee.service.FitPaymentPostingService;
import olivecrypto.imps.p2A.P2AOutwardRequest;

@Service
@Slf4j
public class PaymentPostingService {

	EfkonPaymentPosting efkonPaymentPosting;
	PostEPHPayment postEPHPayment;
	FitPaymentPostingService fitPaymentPostingService;
	CreditCardPaymentPosting ccPaymentPosting;
	SMSSenderService senderService;

	public PaymentPostingService(EfkonPaymentPosting efkonPaymentPosting, PostEPHPayment postEPHPayment,
			FitPaymentPostingService fitPaymentPostingService, CreditCardPaymentPosting ccPaymentPosting,
			SMSSenderService senderService) {
		this.efkonPaymentPosting = efkonPaymentPosting;
		this.postEPHPayment = postEPHPayment;
		this.fitPaymentPostingService = fitPaymentPostingService;
		this.ccPaymentPosting = ccPaymentPosting;
		this.senderService = senderService;
	}

	@Async
	public void processPaymentPostings(P2AOutwardRequest req) {
		IMPSReqTrace trace = req.reqTrace;
		try {
			
			String paymentServiceType = (String) trace.contextMap.get("PAYMENTSERVICETYPE");
			switch (paymentServiceType) {
			case String s when "EFKON".equalsIgnoreCase(paymentServiceType) -> {
				log.info("PAYMENTSERVICETYPE {} matched with EFKON, routing to EfkonService", s);
				efkonPaymentPosting.efkonPaymentPosting(req);
			}
			case String s when "EPH".equalsIgnoreCase(paymentServiceType) -> {
				log.info("PAYMENTSERVICETYPE {} matched with EPH, routing to EphService", s);
				postEPHPayment.postingEph(trace);
			}
			case String s when "CREDITCARD".equalsIgnoreCase(paymentServiceType) -> {
				log.info("PAYMENTSERVICETYPE {} matched with CreditCard, routing to CardService", s);
				ccPaymentPosting.processPaymentPosting(trace);
			}
			case String s when "FITJEE".equalsIgnoreCase(paymentServiceType) -> {
				log.info("PAYMENTSERVICETYPE {} matched with FITJEE, routing to CardService", s);
				fitPaymentPostingService.processFitPaymentPosting(trace);
			}
			case String s when "CCNEWFINACLE1".equalsIgnoreCase(paymentServiceType) -> {
				log.info("PAYMENTSERVICETYPE {} matched with CCNEWFINACLE1, No Payment Posting required", s);
			}
			case String s when "CCNEWFINACLE2".equalsIgnoreCase(paymentServiceType) -> {
				log.info("PAYMENTSERVICETYPE {} matched with CCNEWFINACLE2, No Payment Posting required", s);
			}
			case String s when "ONUS".equalsIgnoreCase(paymentServiceType) -> {
				log.info("PAYMENTSERVICETYPE {} matched with CCOLDFINACLE, No Payment Posting required", s);
			}
			default -> {
				log.info("IFSC {} not matched with any special service, Considering NormalTxnService So, dont have any payment postings",
						paymentServiceType);
			}
			}
		} catch (Exception e) {
			log.error("{}::{} Exception processPaymentPostings details::{} ",trace.apiName, trace.txnId, e);
			trace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
}
