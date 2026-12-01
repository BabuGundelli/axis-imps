package olivecrypto.imps.freshcredit.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.ParameterCheckService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
/*
 * This class identifies the transaction type (P2A/P2P), performs basic validations,
 * and delegates the request to the corresponding Fresh Credit service.
 */
@Service
@Slf4j
public class FreshCreditHandlerService {

	PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;
	ParameterCheckService parameterCheckService;
	P2AFreshCreditService p2aFreshCreditService;
	P2PFreshCreditService p2pFreshCreditService;

	public FreshCreditHandlerService(PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService,ParameterCheckService parameterCheckService,P2AFreshCreditService p2aFreshCreditService,P2PFreshCreditService p2pFreshCreditService) {
		this.prepareAndSendRespChkTxnService=prepareAndSendRespChkTxnService;
		this.parameterCheckService=parameterCheckService;
		this.p2aFreshCreditService=p2aFreshCreditService;
		this.p2pFreshCreditService=p2pFreshCreditService;
		
	}

	public void processfreshCredit(ReqChkTxnData data, UdirVo vo) {
		try {
			data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, vo);
			// amount check
			parameterCheckService.amountCheck(data.getAmountInPaisa(), data.impsReqTrace);
			if (AddressType.ACCOUNT.name().equalsIgnoreCase(data.getPayee().getAcAddrType())) {
				data.impsReqTrace.apiName = "P2A-" + data.getPayer().getDevice().getType();
				parameterCheckService.ifscCheck(data.payee.acifsc);
				p2aFreshCreditService.processP2A(data);
			} else if (AddressType.MOBILE.name().equalsIgnoreCase(data.getPayee().getAcAddrType())) {
				data.impsReqTrace.apiName = "P2P-" + data.getPayer().getDevice().getType();
				parameterCheckService.mmidCheck(data.payee.mmid);
				p2pFreshCreditService.processP2P(data);
			} else {
				log.info("{}::{} this is not a P2A or P2P Transaction ", data.impsReqTrace.txnId,data.impsReqTrace.apiName);
			}
		} catch (IMPSException e) {
			log.warn("{}::{} Transaction failed with error details::{}", data.impsReqTrace.txnId,data.impsReqTrace.apiName,e.getMessage());
			data.impsReqTrace.contextMap.put(ReqTraceFields.RC, e.getCode());
			data.impsReqTrace.failureMsg = e.getDescription();
			vo.getFailureCodes("RET", "120", "UR",ReqTraceFields.FAILURE, "");
			data.impsReqTrace.contextMap.put(ReqTraceFields.UDIR_VO, vo);
			prepareAndSendRespChkTxnService.prepareUdirRespChkTxn(data);
		} catch (Exception e) {
			log.error("{}::{} Exception in ProcessReqPayServiceImpl details:{}", data.impsReqTrace.txnId,data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
}
