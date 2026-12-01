package olivecrypto.imps.chubservice;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.domain.TranLog;

public interface ChubsmsService {

	default void paymentChubCnfCredit(TranLog tranLog, IMPSReqTrace impsReqTrace) {

	}

	default void paymentChubCnfDebit(TranLog tranLog, Integer impsamount, IMPSReqTrace impsReqTrace) {

	}
}
