package olivecrypto.imps.util;

import java.util.Base64;

import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOPackager;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.bank.packager.AxisPackager;

@Slf4j
public class PayUtil {
	
	private static final ISOPackager PACKAGER = new AxisPackager();
	
	PayUtil(){
		
	}
	public static String getProcessingCode(String  payerAcType,String  payeeAcType, String initMode) {
		String payeraccCode = "00"; 
		String payeeacccode = "00";
		try {
			if("12".equals(initMode)) {
				return "904300";
			}
        	payeeacccode = AccType.valueOf(payeeAcType != null ? payeeAcType : "SAVINGS").getCode();
        	payeraccCode = AccType.valueOf(payerAcType != null ? payerAcType : "SAVINGS").getCode();
        }catch(Exception e) {
            log.error("Error while getting Payer Account Type {}",e);
        }
         return "90" +payeraccCode + payeeacccode;
	}
	
	
	// Convert Packed String → ISOMsg (for reuse)
		public static ISOMsg fromPackedString(String data) throws Exception {
			//Decoding the String to Byte[] format
			byte[] decode = Base64.getDecoder().decode(data);
			ISOMsg msg = new ISOMsg();
			//Adding packager here.
			msg.setPackager(PACKAGER);
			//Unpacking the ISOMsg request.
			msg.unpack(decode);
			return msg;
		}
}
