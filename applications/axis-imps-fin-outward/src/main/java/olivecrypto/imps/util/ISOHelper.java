package olivecrypto.imps.util;

import java.util.Base64;

import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOPackager;

import olivecrypto.bank.packager.AxisPackager;

/**
 * @author MarlapatiSivaSatyanarayana
 * 
 *         This class is used for Converting ISOMsg fromat to String by using
 *         Base64 Encrtion. And Storing the CBS ISOMsg request in
 *         tbl_imps_cbs_tranlog table. And also used for Decode the encode
 *         String later converting to ISOMsg for reversal scenario.
 */
public class ISOHelper {

	private static final ISOPackager PACKAGER = new AxisPackager();

	// Convert ISOMsg → Packed String (for DB + reversal)
	public static String toPackedString(ISOMsg msg) throws Exception {
		//Verifying the packager Name.
		if (msg.getPackager() == null) {
			//If packager is null adding the packager here.
			msg.setPackager(PACKAGER);
		}
		//Endoing the ISOMsg request to String.
		String encodeToString = Base64.getEncoder().encodeToString(msg.pack());
		return encodeToString;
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
