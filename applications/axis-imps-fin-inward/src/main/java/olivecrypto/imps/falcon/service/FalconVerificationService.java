package olivecrypto.imps.falcon.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class FalconVerificationService {
	
	PropertyService propertyService;
	FalconinwardpostingService falconInwardPosting;
	PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;

	public FalconVerificationService(PropertyService propertyService,FalconinwardpostingService falconInwardPosting,PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService) {
		this.propertyService = propertyService;
		this.falconInwardPosting=falconInwardPosting;
		this.prepareAndSendRespChkTxnService=prepareAndSendRespChkTxnService;
	}
	/*
	 * Check the DB configuration to determine whether Falcon verification is
	 * disabled for inward transactions. If the value is true, Falcon verification is
	 * skipped; if false, Falcon verification is performed.
	 */
	public void falconVerification(ReqChkTxnData data, UdirVo vo) throws IMPSException {
		String falconenable = propertyService.findBySourceAndPropertyName("imps.inward.falcon", "falcon.disable").getPropertyValue();
		if ("true".equalsIgnoreCase(falconenable)) {
			log.info("{}::{} Falcon is disabled. Skipping falcon verification for this txn.", data.impsReqTrace.apiName,data.impsReqTrace.txnId);
			return;
		}
		String falconResponse = falconInwardPosting.processInwardFalconposting(data.impsReqTrace);
		log.info("{}::{} Falcon response:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, falconResponse);
		if (!ResultCode.APPROVED.equalsIgnoreCase(falconResponse)) {
			/*
			 * If Falcon validation fails with response code FR, IMPS Switch stores the response
			 * as ZI and sends a Business Decline response to NPCI with message "FALCON_FAILURE".
			 */
			throw new IMPSException("ZI", "FALCON_FAILURE");
		}
	}

}
