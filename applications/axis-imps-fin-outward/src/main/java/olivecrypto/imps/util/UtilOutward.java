package olivecrypto.imps.util;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class UtilOutward {
	
	//Reversal Service Charge amount formation.
	public static String getSetviceChargeAmount(String amount) {
		try {
			return new ServiceChargeField("70", "INR", "C"+ISOUtil.zeropad(amount, 16),ISOUtil.zeropad("0", 8),"C"+ISOUtil.zeropad(amount, 16) ,"INR").toString();
		} catch (ISOException e) {
			log.error("Exception in getSetviceChargeAmount :{} ",e);
		}
		return amount;
	}

	
	public static String padright(String s, int len, char c) throws ISOException {
		s = s.trim();
		if (s.length() > len)
			throw new ISOException("invalid len " + s.length() + "/" + len);
		StringBuffer d = new StringBuffer(len);
		d.append(s);
		int fill = len - s.length();
		while (fill-- > 0)
			d.append(c);
		return d.toString();
	}
}
