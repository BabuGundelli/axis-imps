package olivecrypto.imps.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class ReconCycleUtil {
	
	
	public static Date getCurrentHourOfDate(Date date) {
		   Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("IST"));
		   cal.setTime(date);
		   cal.set(Calendar.HOUR_OF_DAY, 0);
		   cal.set(Calendar.MINUTE,0);
		   cal.set(Calendar.SECOND,0);
		   cal.set(Calendar.MILLISECOND,0);
		   
		   return cal.getTime();
		}

	
	public static Date getCurrentHourOfDate1(Date date) {
		   Calendar cal = Calendar.getInstance(TimeZone.getTimeZone("IST"));
		   cal.setTime(date);
		   //cal.set(Calendar.HOUR, 0);
		   //cal.set(Calendar.MINUTE,0);
		   //cal.set(Calendar.SECOND,0);
		   
		   return cal.getTime();
		}
	
	
	public static  Date getFinalReconDate(Date reconDate,String fromtime, int fromDate) throws ParseException {
		
		//Date finalDate = DateUtils.addDays(reconDate, fromDate);
		
		
		Date endDate = new Date(System.currentTimeMillis()+1000*60*60*24*fromDate);

		 SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		 String formatDate = sdf.format(endDate);
		 String formatTime = formatDate+" "+fromtime;
		 
		 System.out.println("format time::"+formatTime);
		 
		 SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy hh.mm.ss.SSSSSSSSS a");
		 
		 Date compDate = sdf1.parse(formatTime);
		 
		return compDate;
	}
	
	
	public static void main(String[] args) {
		
	//	DateUtils.round(new Date(), -1);
		
		Date endDate = new Date(System.currentTimeMillis()+1000*60*60*24*1);
		
		System.out.println(endDate);

	}
	

}
