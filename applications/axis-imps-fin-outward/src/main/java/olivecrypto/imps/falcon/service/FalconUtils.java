package olivecrypto.imps.falcon.service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

import olivecrypto.imps.falcon.vo.Decisions1_10;
import olivecrypto.imps.falcon.vo.FalconResponse;
import olivecrypto.imps.util.ResultCode;

/*
 * Utility class for Falcon related operations
 */
public class FalconUtils {

	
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
	
	/*
	 * Method to extract the result code from Falcon response based on the decisions made by Falcon rules. 
	 * It checks for specific conditions in the decisions and returns the appropriate result code (approved or failure) accordingly.
	 */
	public static String getRc(FalconResponse falconResponse, String txnid) {
		if(falconResponse != null && falconResponse.payload != null && falconResponse.payload.decisions1_10 != null) {
			List<Decisions1_10> decLst = falconResponse.payload.decisions1_10;
			for(Decisions1_10 decition : decLst) {
				if(decition.code != null && decition.type != null) {
					//If the decision code is "decline" and the type is "authAdvice", it indicates a failure in Falcon verification, and the method returns a failure result code.
				if("decline".equals(decition.code.trim()) && "authAdvice".equals(decition.type.trim())) {
					return ResultCode.FALCON_FAILURE;
				}
				}
			}
		}
		return ResultCode.APPROVED;
		 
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
	
	
	public static String getVal(String value) {
		 
		return value!=null? value:"" ;
	}
	
	public  static String getYYYMMDD() {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
		Date d = new Date();
		return sdf.format(d);
	}
	
	
}
