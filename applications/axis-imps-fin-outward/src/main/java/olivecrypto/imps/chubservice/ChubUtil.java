package olivecrypto.imps.chubservice;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
public class ChubUtil {
	public static String getOrderID() {
		String stan = getStan();
		stan = zeroPad(stan, 6);
		Date d = new Date();
		String time = getDateTime(d, TimeZone.getTimeZone("IST"));
		String jd = getJulianDate(d);
		return jd + time.substring(4, 6) + zeroPad(stan + "", 6);
	}
	public static String getStan() {
		return String.valueOf(System.currentTimeMillis() % 1000000);
	}
	public static String getJulianDate(Date d) {
		String day = formatDate(d, "DDD", TimeZone.getDefault());
		String year = formatDate(d, "yy", TimeZone.getDefault());
		year = year.substring(1);
		return year + day;
	}
	public static String getDateTime(Date d, TimeZone timeZone) {
		return formatDate(d, "MMddHHmmss", timeZone);
	}
	public static String formatDate(Date d, String pattern, TimeZone timeZone) {
		SimpleDateFormat df = (SimpleDateFormat) DateFormat.getDateTimeInstance();
		df.setTimeZone(timeZone);
		df.applyPattern(pattern);
		return df.format(d);
	}
	public static String zeroPad(String s, int len) {
		StringBuilder builder = new StringBuilder(s);
		while (builder.length() < len) {
			builder.insert(0, '0');
		}
		return builder.toString();
	}
}