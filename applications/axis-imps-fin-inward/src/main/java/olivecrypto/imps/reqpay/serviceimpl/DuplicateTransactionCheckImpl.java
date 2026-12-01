package olivecrypto.imps.reqpay.serviceimpl;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.reqpay.DuplicateTransactionCheck;
import olivecrypto.imps.util.ResultCode;

@Slf4j
@Service
public class DuplicateTransactionCheckImpl implements DuplicateTransactionCheck {

	TranLogService tranLogService;
	
	public DuplicateTransactionCheckImpl(TranLogService tranLogService) {
		this.tranLogService = tranLogService;
	}


	public void checkDuplicateTxn(ReqPayData data) throws IMPSException {
	      String[] types = new String[]{"45", "48"};
	      TranLog tranLog = this.tranLogService.getTranLog(data.txn.custRef, data.getPayer().getDevice().cardAccIdCode, data.getPayer().getDevice().getCardAccTrId(), types);// 34
	      if (tranLog != null) {
	    	  log.warn("{}::{} Duplicate Transaction found for custRef:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, data.txn.custRef);
	         throw new IMPSException(ResultCode.DUPLICATE_TRANSACTION, "DUPLICATE_TRANSACTION");
	      }
	      data.impsReqTrace.addNewEntry("DUPLICATION_CHECK_DONE");
	   }
}

