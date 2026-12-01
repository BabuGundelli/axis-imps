package olivecrypto.imps.aum;

import java.net.MalformedURLException;

import olivecrypto.imps.common.IMPSReqTrace;

public interface AumService {
  String getByMobileNoNbinMas(String channelId, String url1, IMPSReqTrace impsReqTrace, String action, String mobileNum, String mmid) throws MalformedURLException;
}
