package olivecrypto.imps.aum;

import java.net.MalformedURLException;

import olivecrypto.imps.common.IMPSReqTrace;

public interface AumService {
	String getByMobileNoNbinMas(String channelId, String url1, String mobileNumber, String mmid, String action,IMPSReqTrace impsReqTrace)
			throws MalformedURLException;
}
