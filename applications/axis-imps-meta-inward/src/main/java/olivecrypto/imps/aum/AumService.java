package olivecrypto.imps.aum;

import java.net.MalformedURLException;

import olivecrypto.imps.data.ReqValAddData;

public interface AumService {
  String getByMobileNoNbinMas(String channelId, String url, ReqValAddData reqValAddData, String action) throws MalformedURLException, Exception;
}
