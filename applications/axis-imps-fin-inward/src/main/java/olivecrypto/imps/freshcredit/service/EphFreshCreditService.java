package olivecrypto.imps.freshcredit.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.eph.service.RelianceEphVerificaitonService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.service.SendResponseService;
import olivecrypto.imps.reqpay.service.ValidateMerchantDetailsService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/**
 * Handles EPH fresh credit transactions by validating merchant details and
 * performing EPH verification before initiating credit processing to CBS.
 */
@Service
@Slf4j
public class EphFreshCreditService {
	
	RelianceEphVerificaitonService relianceEphVerificaitonService;
	PropertyService propertyService;
	ValidateMerchantDetailsService validateMerchantDetailsService;
	FreshRequestToCBSService freshRequestToCBSService;
	PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;
	SendResponseService sendResponseService;
	
	public EphFreshCreditService(RelianceEphVerificaitonService relianceEphVerificaitonService,
			PropertyService propertyService, ValidateMerchantDetailsService validateMerchantDetailsService,
			FreshRequestToCBSService freshRequestToCBSService,
			PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService, SendResponseService sendResponseService) {
		this.relianceEphVerificaitonService = relianceEphVerificaitonService;
		this.propertyService = propertyService;
		this.validateMerchantDetailsService = validateMerchantDetailsService;
		this.freshRequestToCBSService = freshRequestToCBSService;
		this.prepareAndSendRespChkTxnService = prepareAndSendRespChkTxnService;
		this.sendResponseService = sendResponseService;
	}

	public void processEph(ReqChkTxnData data) {
		UdirVo vo = (UdirVo) data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO);

		try {
			data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.EPH);
			validateMerchantDetailsService.validateP2AMerchantDetails(data.impsReqTrace);
			String ephResponse = relianceEphVerificaitonService.processRelianceEphVerification(data.impsReqTrace);
			data.impsReqTrace.addNewEntry("EPH_VERIFICATION_COMPLETED");
			if (ResultCode.TXN_SUCESS.equals(ephResponse)) {
				log.info("{} :: {} EPH response success. Preparing CBS Enquiry Request for AccNo: {}, RRN: {}",	data.impsReqTrace.txnId, data.impsReqTrace.apiName, data.getPayee().getAcnum(),data.getTxn().getCustRef());
				data.impsReqTrace.addNewEntry("EPH_VERIFICATION_RESP");
				String benePoolAcNum = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
				freshRequestToCBSService.processCreditRequestToCbs(data,benePoolAcNum, vo);

			} 
			else throw new IMPSException(ResultCode.INVALID_MAS, "EPH Verification Failed");
		
		}catch(IMPSException e) {
			log.warn("{} :: {} IMPSException accured EPH Txn while processing , Error: {}",data.impsReqTrace.txnId,data.impsReqTrace.apiName,e.getDescription());			
			sendResponseService.sendResponseToNPCI(data, e.getDescription(), e.getCode(),vo);
		} catch (Exception e) {
			log.error("{} :: {} Exception occurred in EPH Service while processing, Error: {}",data.impsReqTrace.txnId,data.impsReqTrace.apiName,e);			
			sendResponseService.sendResponseToNPCI(data,e.getMessage(), ResultCode.INVALID_MAS,vo);
		}
	}

}
