package olivecrypto.imps.aum;
 
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
 
public interface AumService {
	String getByMobileNoNbinMas(String channelId, String url1, P2PNamingEnquiryRequest p2pReq, String action)
			throws Exception;
}