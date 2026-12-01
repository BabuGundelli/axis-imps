package olivecrypto.imps.eph.service;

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
public class EphService {

	ProcessRequestToCbs processRequestToCbs;
	PrepareAndSendRespPayService prepareAndSendRespPayService;
	RelianceEphVerificaitonService relianceEphVerificaitonService;
	PropertyService propertyService;
	ValidateMerchantDetailsService validateMerchantDetailsService;
	SendResponseService sendResponseService;
	
	public EphService(ProcessRequestToCbs processRequestToCbs, PrepareAndSendRespPayService prepareAndSendRespPayService, SendResponseService sendResponseService,
			 RelianceEphVerificaitonService relianceEphVerificaitonService, PropertyService propertyService, ValidateMerchantDetailsService validateMerchantDetailsService) {
		this.processRequestToCbs = processRequestToCbs;
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.relianceEphVerificaitonService = relianceEphVerificaitonService;
		this.propertyService = propertyService;
		this.validateMerchantDetailsService = validateMerchantDetailsService;
		this.sendResponseService = sendResponseService;
	}

	public void processEph(ReqPayData data) {
		try {
			data.impsReqTrace.contextMap.put(ReqTraceFields.PAYMENTSERVICETYPE, ReqTraceFields.EPH);
			validateMerchantDetailsService.validateP2AMerchantDetails(data.impsReqTrace);
			String ephResponse = relianceEphVerificaitonService.processRelianceEphVerification(data.impsReqTrace);
			data.impsReqTrace.addNewEntry("EPH_VERIFICATION_COMPLETED");
			if (ResultCode.TXN_SUCESS.equals(ephResponse)) {
				log.info("{} :: {} EPH response success. Preparing CBS Enquiry Request for AccNo: {}, RRN: {}",	data.impsReqTrace.txnId, data.impsReqTrace.apiName, data.getPayee().getAcnum(),data.getTxn().getCustRef());
				data.impsReqTrace.addNewEntry("EPH_VERIFICATION_RESP");
				String benePoolAcNum = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
				processRequestToCbs.processCreditRequestToCbs(data, benePoolAcNum);
			} 
			else throw new IMPSException(ResultCode.INVALID_MAS, "EPH Verification Failed");
		
		}catch(IMPSException e) {
			log.warn("{} :: {} txn failed in EPH Service while processing RRN: {}, Error: {}",data.impsReqTrace.txnId,data.impsReqTrace.apiName,data.getTxn().getCustRef(),e.getDescription());			
			sendResponseService.sendResponseToNpci(data, e.getCode(), e.getDescription());
		} catch (Exception e) {
			log.error("{} :: {} Exception occurred in EPH Service while processing RRN: {}, Error: {}",data.impsReqTrace.txnId,data.impsReqTrace.apiName,data.getTxn().getCustRef(),e);			
			sendResponseService.sendResponseToNpci(data, ResultCode.INVALID_MAS, e.getMessage());
		}
	}
}
