package olivecrypto.imps.util;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "imps")
public record ChannelProperties(String benelookupTimeout, String bankname, String P2ANamingTimeOut,String P2AReqPayTimeOut,String P2PReqPayTimeOut,String P2AFirReqPayTimeOut,
		String P2PNamingTimeOut, String enquiryTimeOut, String webclientAddrMeta, int webclientCodecMaxInMemorySize,String checkStatusTimout,String udirTimeOut) {

}
