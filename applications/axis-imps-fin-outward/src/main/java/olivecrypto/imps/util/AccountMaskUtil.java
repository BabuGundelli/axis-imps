package olivecrypto.imps.util;

public class AccountMaskUtil {

    private AccountMaskUtil() {    
    }
    // Account number Masking
    public static String maskAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.length() <= 5) {
            return accountNumber;
        }
        return "xxxx" + accountNumber.substring(accountNumber.length() - 5);
    }
}
