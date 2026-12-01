package olivecrypto.imps.serviceImpl;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.jpos.iso.ISODate;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PrepareISOReq {
	
	private Logger log = LoggerFactory.getLogger(this.getClass());
	
	public ISOMsg getNameEnq(String remittorAccountNo, String rrn) {
		log.info("{}::{} Preparing Naming CBS Request for rrn:{} and Account:{}", rrn, remittorAccountNo);
		ISOMsg msg = null;
		try {
			msg = new ISOMsg("1200");
			msg.setMTI("1200");
			msg.set(3, "970000");
			msg.set(11, rrn);
			msg.set(4, "0");
			Date date = new Date();
			SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
			String var10000 = sf.format(date);
			String f12 = var10000 + ISODate.getTime(date);
			msg.set(12, f12);
			msg.set(17, sf.format(date));
			msg.set(24, "200");
			msg.set(32, "211");
			msg.set(34, "9870888888");
			msg.set(41, "MSWICTH");
			msg.set(42, "IMPSP2MOUT");
			msg.set(43, "MCHEK");
			msg.set(49, "INR");
			msg.set(123, "MBK");
			msg.set(102, remittorAccountNo);
			msg.set(125, "01");
			return msg;
		} catch (ISOException e) {
			log.error("{}::{} Exception preparing naming for rrn:{} error:{}", rrn, e);
			return msg;
		}
	}
}
