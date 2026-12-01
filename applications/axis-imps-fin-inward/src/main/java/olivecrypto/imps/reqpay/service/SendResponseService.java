package olivecrypto.imps.reqpay.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.reqchktxn.PrepareAndSendRespChkTxnService;
import olivecrypto.imps.reqpay.PrepareAndSendRespPayService;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class SendResponseService {
	
	PrepareAndSendRespPayService prepareAndSendRespPayService;
	PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;
	
	SendResponseService(PrepareAndSendRespPayService prepareAndSendRespPayService,PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService) {
		this.prepareAndSendRespPayService = prepareAndSendRespPayService;
		this.prepareAndSendRespChkTxnService=prepareAndSendRespChkTxnService;
	}
	
	// Sending response to NPCI.
	public void sendResponseToNpci(ReqPayData data, String code, String description) {
		log.warn("{}::{} Sending failure response to NPCI with code:{} and description:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, code, description);
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, code);
		data.impsReqTrace.contextMap.put("FAILUREMSG", description);
		data.impsReqTrace.failureMsg=description;
		prepareAndSendRespPayService.prepareRespPay(data);
	}
	
	//sending fresh credit response to NPCI
	public void sendResponseToNPCI(ReqChkTxnData data, String msg, String code,UdirVo vo) {
		data.impsReqTrace.contextMap.put("FAILUREMSG", msg);
		data.impsReqTrace.contextMap.put(ReqTraceFields.RC, code);
		vo.getFailureCodes("RET", "120", "UR",ReqTraceFields.FAILURE, "");
		prepareAndSendRespChkTxnService.prepareUdirRespChkTxn(data);
	}
	
}
