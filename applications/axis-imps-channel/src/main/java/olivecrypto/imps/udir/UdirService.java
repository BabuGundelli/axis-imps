package olivecrypto.imps.udir;

import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.common.CommonRequest;
import olivecrypto.imps.common.FResult;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;

public interface UdirService {

	// handling RaiseComplaint request
	void processComplaintRequest(RaiseComplaint req, DeferredResult<UdirResult<String>> dr,String txnId,boolean enc);

	// handling ReqChkTxnStatus Request
	void processUdirCheckStatus(ReqChkTxnStatus reqchk, DeferredResult<Result<String>> dr,String txnid,boolean enc);

	// handling RespComplaint
	void processRespComplaint(UdirResponse resp, IMPSReqTrace impsReqTrace);

	// handling RespChkTxn
	void processUdirRespChkTxn(UdirResponse resp, IMPSReqTrace impsReqTrace);

	// Encrypting RaiseComplaint json request
	void encrequest(RaiseComplaint req, DeferredResult<FResult<String>> dr, boolean b);

	// Encrypting ReqChkTxnStatus json request
	void encCheckStatus(ReqChkTxnStatus reqchk, DeferredResult<Result<String>> dr);

	void processRaiseRequestenc(CommonRequest vo, DeferredResult<UdirResult<String>> dr,String txnid,boolean enc);
	
	void processUdirCheckStatusenc(CommonRequest req, DeferredResult<Result<String>> dr,String txnid,boolean enc);


}
