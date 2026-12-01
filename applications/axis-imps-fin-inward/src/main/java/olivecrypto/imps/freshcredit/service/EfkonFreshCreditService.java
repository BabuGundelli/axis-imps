package olivecrypto.imps.freshcredit.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.efkon.service.EfkonPaymentPosting;
import olivecrypto.imps.efkon.service.VerifyEfkonWallet;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.service.SendResponseService;
import olivecrypto.imps.reqpay.service.ValidateMerchantDetailsService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/**
 * Handles Efkon fresh credit transactions by performing merchant validation
 * and Efkon wallet verification before initiating CBS credit processing or sending a failure response to NPCI.
 */
@Service
@Slf4j
public class EfkonFreshCreditService {
	
	EfkonPaymentPosting efkonPaymentPosting;
	VerifyEfkonWallet efkonWallet;
	PropertyService propertyService;
	ValidateMerchantDetailsService validateMerchantDetailsService;
	SendResponseService sendResponseService;
	FreshRequestToCBSService freshRequestToCBSService;
	PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

	public EfkonFreshCreditService(EfkonPaymentPosting efkonPaymentPosting, VerifyEfkonWallet efkonWallet,
			PropertyService propertyService, ValidateMerchantDetailsService validateMerchantDetailsService,
			SendResponseService sendResponseService, FreshRequestToCBSService freshRequestToCBSService,
			PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService) {
		this.efkonPaymentPosting = efkonPaymentPosting;
		this.efkonWallet = efkonWallet;
		this.propertyService = propertyService;
		this.validateMerchantDetailsService = validateMerchantDetailsService;
		this.sendResponseService = sendResponseService;
		this.freshRequestToCBSService = freshRequestToCBSService;
		this.prepareAndSendRespChkTxnService = prepareAndSendRespChkTxnService;
	}

	public void processEfkon(ReqChkTxnData data) {
		UdirVo vo = (UdirVo) data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO);
		try {
			data.impsReqTrace.contextMap.put("PAYMENTSERVICETYPE", "EFKON");
			validateMerchantDetailsService.validateP2AMerchantDetails(data.impsReqTrace);
			String efkonResponse = efkonWallet.efkonWalletValidation(data.impsReqTrace);
			data.impsReqTrace.addNewEntry("EFKON_VERIFICATION_COMPLETED");
			if (ResultCode.TXN_SUCESS.equalsIgnoreCase(efkonResponse)) {
				String benePoolAcNum = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
				freshRequestToCBSService.processCreditRequestToCbs(data,benePoolAcNum, vo);
			} else
				throw new IMPSException(efkonResponse, "EFKON VALIDATION FAILED");
		} catch (IMPSException e) {
			log.error("{}::{} IMPSException accured while processing Efkon Txn error:{} ",data.impsReqTrace.apiName,data.impsReqTrace.apiName,e.getMessage());
			sendResponseService.sendResponseToNPCI(data,e.getDescription() , e.getCode(),vo);
		} catch (Exception e) {
			log.error("{}::{} Exception accured while processing Efkon Txn error:{} ",data.impsReqTrace.apiName,data.impsReqTrace.apiName,e);
			sendResponseService.sendResponseToNPCI(data,e.getMessage(), "MQ",vo);
		}
	}


}
