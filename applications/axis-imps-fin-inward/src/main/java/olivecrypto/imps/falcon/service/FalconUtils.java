package olivecrypto.imps.falcon.service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import org.springframework.util.StringUtils;

import olivecrypto.imps.falcon.vo.Decisions1_10;
import olivecrypto.imps.falcon.vo.FalconResponse;

public class FalconUtils {

	private static final int PAD_LIMIT = 8192; 
	
	public static String getVal(String value) {
		 
		return value!=null? value:"" ;
	}
	
	public  static String getYYYMMDD() {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
		Date d = new Date();
		return sdf.format(d);
	}

	public  static String getHHMMSS(String format) {

		SimpleDateFormat sdf2 = new SimpleDateFormat("HHmmss");
		if("GMT".equalsIgnoreCase(format)) {
			sdf2.setTimeZone(TimeZone.getTimeZone("GMT"));	
		}else {
			sdf2.setTimeZone(TimeZone.getTimeZone("IST"));
		}
		Date d = new Date();
		return sdf2.format(d);
	}
	
	
	public  static String getSSS(String format) {
		SimpleDateFormat sdf2 = new SimpleDateFormat("SSS");
		
		if("GMT".equalsIgnoreCase(format)) {
			sdf2.setTimeZone(TimeZone.getTimeZone("GMT"));	
		}else{
			sdf2.setTimeZone(TimeZone.getTimeZone("IST"));
		}
		Date d = new Date();
		return sdf2.format(d);
	}
	
	public static String getRc(FalconResponse falconResponse, String txnid) {
//		FalconResponse falconResponse = response.getBody();
		if(falconResponse != null && falconResponse.payload != null && falconResponse.payload.decisions1_10 != null) {
			List<Decisions1_10> decLst = falconResponse.payload.decisions1_10;
			for(Decisions1_10 decition : decLst) {
				if(decition.code != null && decition.type != null) {
				if("decline".equals(decition.code.trim()) && "authAdvice".equals(decition.type.trim())) {
					return "FR";
				}
				}
			}
		}
		return "00";
		 
	}
	public static String leftPad(String str, int size, char padChar)
	  {
	    if (str == null) {
	      return null;
	    }
	    int pads = size - str.length();
	    if (pads <= 0) {
	      return str;
	    }
	    if (pads > 8192) {
	      return leftPad(str, size, String.valueOf(padChar));
	    }
	    return padding(pads, padChar).concat(str);
	  }
	
	private static String padding(int repeat, char padChar) throws IndexOutOfBoundsException {
			if (repeat < 0) {
				throw new IndexOutOfBoundsException("Cannot pad a negative amount: " + repeat);
			}
			char[] buf = new char[repeat];
			for (int i = 0; i < buf.length; i++) {
				buf[i] = padChar;
			}
			return new String(buf);
		}

	public static String leftPad(String str, int size, String padStr)
	  {
	    if (str == null) {
	      return null;
	    }
	    if (StringUtils.hasText(padStr)) {
	      padStr = " ";
	    }
	    int padLen = padStr.length();
	    int strLen = str.length();
	    int pads = size - strLen;
	    if (pads <= 0) {
	      return str;
	    }
	    if ((padLen == 1) && (pads <= PAD_LIMIT)) {
	      return leftPad(str, size, padStr.charAt(0));
	    }

	    if (pads == padLen)
	      return padStr.concat(str);
	    if (pads < padLen) {
	      return padStr.substring(0, pads).concat(str);
	    }
	    char[] padding = new char[pads];
	    char[] padChars = padStr.toCharArray();
	    for (int i = 0; i < pads; i++) {
	      padding[i] = padChars[(i % padLen)];
	    }
	    return new String(padding).concat(str);
	  }
}
