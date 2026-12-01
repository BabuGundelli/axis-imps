package olivecrypto.imps.udir.service;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOUtil;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.util.ServiceChargeField;
@Slf4j
public class UdirUtil {

	public static String getStanForTerminalId(String string) {
		
		return null;
	}

	public static boolean isNotNullorEmpty(String name) {
		if (name != null && !name.isEmpty())
			return true;
		return false;
	}
	public static String getNAmount(BigDecimal amt)throws ISOException{
	    BigDecimal amt1 = amt.setScale(0,BigDecimal.ROUND_HALF_EVEN);
	    return amt1.toString();    
	}
	
	public static String convertPaisasToRs(String paisas){
	    String displayAmount =new BigDecimal(paisas).movePointLeft(2).toPlainString();  
	    return displayAmount;
	}
	public static String toPaisa(String amount) {
		BigDecimal bd = new BigDecimal(amount);
		return bd.movePointRight(2).toPlainString();
	}

	public static XMLGregorianCalendar getDate() {

        GregorianCalendar c = new GregorianCalendar();
        c.setTime(new Date());
        XMLGregorianCalendar date2=null;
		try {
			date2 = DatatypeFactory.newInstance().newXMLGregorianCalendar(c);
		} catch (DatatypeConfigurationException e) {
			log.error("Error in converting date to XMLGregorianCalendar: {}", e);
		}
        return date2;
    }
	
	public static String firstN(int n,String string) {
		if(n<string.length())
		   return string.substring(0,n);
		else
		   return string;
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


	public static String getDateTime(Date d, TimeZone timeZone) {
		
		return formatDate (d, "YYYYmmdd", timeZone);
	}
	
	public static String formatDate (Date d, String pattern, TimeZone timeZone) {
        SimpleDateFormat df = (SimpleDateFormat) DateFormat.getDateTimeInstance();
        df.setTimeZone(timeZone);
        df.applyPattern(pattern);
        return df.format(d);
     }
	
	public static String getSetviceChargeAmount(String amount) {
		try {
			return new ServiceChargeField("70", "INR", "C"+ISOUtil.zeropad(amount, 16),ISOUtil.zeropad("0", 8),"C"+ISOUtil.zeropad(amount, 16) ,"INR").toString();
		} catch (ISOException e) {
			log.error("Exception in getSetviceChargeAmount :{} ",e);
		}
		return amount;
	}
	
}
