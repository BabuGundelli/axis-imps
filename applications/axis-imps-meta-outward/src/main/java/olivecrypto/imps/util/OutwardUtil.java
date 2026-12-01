package olivecrypto.imps.util;

import java.util.Date;
import java.util.zip.Adler32;
import java.util.zip.Checksum;

import org.jpos.iso.ISODate;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.data.service.StanService;
import olivecrypto.imps.msg.PayerConstant;

@Service
public class OutwardUtil {
	
	private Logger log = LoggerFactory.getLogger(this.getClass());
	
	StanService stanService;	
	PropertyService propertyService;
	
	public OutwardUtil(StanService stanService,PropertyService propertyService) {
		this.stanService=stanService;
		this.propertyService=propertyService;
	}
	public String[] getRRN() {
		try {
			Date d = new Date();
			String s[] = new String[2];
			String enable = propertyService.findBySourceAndPropertyName("8.digit.stan", "enable").getPropertyValue();
			boolean digitenable = StringUtils.hasText(enable) && Boolean.parseBoolean(enable);
			long stan1;
			String rrn;
			if (digitenable) {
				stan1 = stanService.getNewNPCINextStan();
				log.info(">>>>>>>>>>stan request >>>>>>>>>>>>>>>>." + stan1);
				String stan = stan1 + "";
				stan = ISOUtil.zeropad(stan, 8);
				String jd = ISODate.getJulianDate(d);
				rrn = jd + stan;
				s[0] = rrn;
				s[1] = stan;
			} else {
				stan1 = stanService.getNPCINextStan();// TODO: Calling SELECT STAN_SEQ.nextval FROM DUAL
				log.info(">>>>>>>>>>stan request >>>>>>>>>>>>>>>>." + stan1);
				String stan = "" + stan1;
				stan = ISOUtil.zeropad(stan, 6);
				String jd = ISODate.getJulianDate(d);
				String time = ISODate.getTime(d);
				rrn = jd + time.substring(0, 2) + stan;
				s[0] = rrn;
				s[1] = stan;
			}
			log.debug("RRN:{} ,Stan:{}", s[0], s[1]);
			return s;
		}catch (ISOException  e) {
			log.error("Exception while Generating RRN::{}", e);
		}
		catch (Exception  e) {
			log.error("Exception while Generating RRN::{}", e);
		}
		return null;
	}
	
	public static String translateResponseCode(String code) {
		if (code.equals("000"))
			return "00"; // 000 00
		else if (code.equals("114"))
			return "52"; // 114 M5
		else if (code.equals("115"))
			return "12"; // 115 12
		else if (code.equals("116"))
			return "51"; // 116 51
		else if (code.equals("119"))
			return "M3"; // 119 57 / M3
		else if (code.equals("121"))
			return "M2"; // 121 61 / M2
		else if (code.equals("180"))
			return "M2"; // 180 61 / M2
		else if (code.equals("184"))
			return "M5";
		else if (code.equals("185"))
			return "13"; // 185 13
		else if (code.equals("800"))
			return "21"; // 800 21
		else if (code.equals("902"))
			return "12"; // 902 12
		else if (code.equals("904"))
			return "30"; // 904 30
		else if (code.equals("906"))
			return "91"; // 906 96
		else if (code.equals("907"))
			return "91"; // 907 91
		else if (code.equals("909"))
			return "91"; // 909 96
		else if (code.equals("911"))
			return "91"; // 911 91
		else if (code.equals("913"))
			return "00"; // 913 00
		else if (code.equals("333"))
			return "M1";
		else if (code.equals("331"))
			return "91";
		if (code.equals("332"))
			return "54";
		else if (code.equals("334"))
			return "41";
		else if (code.equals("335"))
			return "14";

		return "91";
	}
	
	public static long checkSum(String data) {
		byte bytes[] = data.getBytes();
		Checksum checksum = new Adler32();
		checksum.update(bytes, 0, bytes.length);
		return checksum.getValue();
	}

	public static PayerConstant getEntityType(String mcc) {
		switch (mcc) {
	    case "4814":
	        return PayerConstant.PERSON;
	    case "4513":
	    case "4512":
	    case "6010":
	        return PayerConstant.ENTITY;
	    case "4829":
	    case "6011":
	    case "6012":
	        return PayerConstant.PERSON;
	    default:
	        return PayerConstant.PERSON;
		}
	}
}
