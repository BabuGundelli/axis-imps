package olivecrypto.imps.efkon.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.reqpay.service.ProcessRequestToCbs;
import olivecrypto.imps.reqpay.service.SendResponseService;
import olivecrypto.imps.reqpay.service.ValidateMerchantDetailsService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class EfkonService {

	EfkonPaymentPosting efkonPaymentPosting;
	ProcessRequestToCbs processRequestToCbs;
	PrepareAndSendRespPayService prepareAndSendRespPayService;
	VerifyEfkonWallet efkonWallet;
	PropertyService propertyService;
	ValidateMerchantDetailsService validateMerchantDetailsService;
	SendResponseService sendResponseService;

	public EfkonService(ProcessRequestToCbs processRequestToCbs,
			PrepareAndSendRespPayService prepareAndSendRespPayService, EfkonPaymentPosting efkonPaymentPosting,
			VerifyEfkonWallet efkonWallet, PropertyService propertyService,
			ValidateMerchantDetailsService validateMerchantDetailsService, SendResponseService sendResponseService) {
		this.processRequestToCbs = processRequestToCbs;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.efkonPaymentPosting = efkonPaymentPosting;
		this.efkonWallet = efkonWallet;
		this.propertyService = propertyService;
		this.validateMerchantDetailsService = validateMerchantDetailsService;
		this.sendResponseService = sendResponseService;
	}

	public void processEfkon(ReqPayData data) {
		try {
			data.impsReqTrace.contextMap.put("PAYMENTSERVICETYPE", "EFKON");
			validateMerchantDetailsService.validateP2AMerchantDetails(data.impsReqTrace);
			String efkonResponse = efkonWallet.efkonWalletValidation(data.impsReqTrace);
			data.impsReqTrace.addNewEntry("EFKON_VERIFICATION_COMPLETED");
			if (ResultCode.TXN_SUCESS.equalsIgnoreCase(efkonResponse)) {
				String benePoolAcNum = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
				processRequestToCbs.processCreditRequestToCbs(data, benePoolAcNum);
			} else
				throw new IMPSException(efkonResponse, "EFKON VALIDATION FAILED");
		} catch (IMPSException e) {
			sendResponseService.sendResponseToNpci(data, e.getCode(), e.getDescription());
		} catch (Exception e) {
			sendResponseService.sendResponseToNpci(data, "MQ", e.getMessage());
		}
	}

}
