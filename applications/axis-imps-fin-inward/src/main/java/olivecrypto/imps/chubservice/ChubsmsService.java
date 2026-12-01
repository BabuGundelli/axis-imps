package olivecrypto.imps.chubservice;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.domain.TranLog;

public interface ChubsmsService {

	public void paymentChubCnfCredit(TranLog tranLog,IMPSReqTrace impsReqTrace);
	
}
