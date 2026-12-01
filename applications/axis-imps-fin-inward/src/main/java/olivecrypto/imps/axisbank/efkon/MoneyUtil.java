package olivecrypto.imps.axisbank.efkon;

import java.math.BigDecimal;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOUtil;

public class MoneyUtil {
  public static String getISOAmount(BigDecimal amt) throws ISOException {
    if (amt.compareTo(BigDecimal.ZERO) < 0) {
      BigDecimal bigDecimal = amt.negate().setScale(0, 6);
      return "D" + ISOUtil.zeropad(bigDecimal.toString(), 12);
    } 
    BigDecimal amt1 = amt.setScale(0, 6);
    return "C" + ISOUtil.zeropad(amt1.toString(), 12);
  }
  
  public static String convertPaisasToRs(String paisas) {
    String displayAmount = (new BigDecimal(paisas)).movePointLeft(2).toPlainString();
    return displayAmount;
  }
  
  public static String toPaisa(String amount) {
    BigDecimal bd = new BigDecimal(amount);
    return bd.movePointRight(2).toPlainString();
  }
  
  public static String formatAmount(String in) {
    return convertPaisasToRs(toPaisa(in));
  }
  /*
  public static void main(String[] args) throws ISOException {
    System.out.println("[" + formatAmount("100.02") + "]");
    System.out.println("[" + formatAmount("100") + "]");
    System.out.println("[" + formatAmount("100.0") + "]");
    System.out.println("[" + formatAmount("10.90") + "]");
    System.out.println(toPaisa("1.00"));
    System.out.println("" + convertPaisasToRs("500"));
    Integer integer = new Integer(0);
    System.out.println(formatAmount((integer.intValue() / 100.0D) + ""));
  }*/
}
