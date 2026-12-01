package olivecrypto.imps.falcon.vo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.Optional;
import java.util.TimeZone;

import org.jpos.iso.ISOUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Payload {
	
	@Autowired	
	Environment env;
	
	static String yyyymmdd;
	static String hhmmss;
	static String sss;
	static {
		yyyymmdd = getYYYMMDD();
		hhmmss = getHHMMSS();
		sss = getSSS();
	}
	private static final Map<String, String> CHANNEL_MAP = Map.of("AXISRINET", "C", "AXISMOBILE", "N", "SAKSHAM", "T");

	private String workflow = null;
	private String recordType = null;
	private String dataSpecificationVersion = null;
	private String clientIdFromHeader = null;
	private String recordCreationDate = null;
	private String recordCreationTime = null;
	//private String recordCreationMilliseconds = ISOUtil.strpad("689", 3);
	private String recordCreationMilliseconds = null; 
	private String gmtOffset = null;
	private String customerIdFromHeader = null;
	private String customerAcctNumber = null;
	private String externalTransactionId = null;
		
	private String depositWithdrawalFlag = null;
	private String paymentOrderFlag = null;
	private String debitCustomerId = null;
	private String debitAcctNumber = null;
	private String debitAcctBankId = null;
	private String debitAcctBranchId = null;
	private String debitAcctSortCode = null;
	private String debitAcctCountry = null;
	private String debitSegmentId = null;
	private String debitSegmentLevel = null;
	private String debitAmount = null;
	private String debitCurrencyCode = null;
	private String debitDate = null;
	private String debitName = null;
	private String debitMessage = null;
	
	private String creditCustomerId = null;
	private String creditAcctNumber = null;
	private String creditAcctBankId = null;
	private String creditAcctBranchId = null;
	private String creditAcctSortCode = null;
	private String creditAcctCountry = null;
	private String creditSegmentId = null;
	private String creditSegmentLevel = null;
	private String creditAmount = null;
	private String creditCurrencyCode = null;
	private String creditDate = null;
	private String creditName = null;
	private String creditMessage = null; 
	
	private String exchangeRate = null;
	private String transactionReferenceNumber = null;
	private String transactionDate = null;
	private String transactionTime = null;
	private String transactionTimeMilliseconds = null;
	private String transactionAmount = null;
	private String transactionCurrencyCode = null;
	private String transactionCurrencyConversionRate = null;
	private String transactionStreet = null;
	private String transactionPostalCode = null;
	private String transactionCity = null;
	private String transactionStateProvince = null;
	private String transactionCountryCode = null;
	private String transactionType = null;
	
	private String accessChannel = null;
	private String processingChannel = null;
	private String processingType = null;
	private String internationalIndicator = null;
	private String deviceId = null;
	private String authentication = null;
	private String serviceRepresentativeId = null;
	private String onUsFlag = null;
	private String decision = null;
	private String reversalIndicator = null;
	private String reversedTransactionDate = null;
	private String reversedTransactionTime = null;
	private String reversalReason = null;
	private String recurringFrequency = null;
	private String recurringExpireDate = null;
	
	private String modelControl1 = null;
	private String modelControl2 = null;
	private String modelControl3 = null;
	private String modelControl4 = null;
	private String userIndicator01 = null;
	private String userIndicator02 = null;
	private String userIndicator03 = null;
	private String userIndicator04 = null;
	private String userIndicator05 = null;
	
	private String userCode1 = null;
	private String userCode2 = null;
	private String userCode3 = null;
	private String userCode4 = null;
	private String userCode5 = null;
	private String userData01 = null;
	private String userData02 = null;
	private String userData03 = null;
	private String userData04 = null;
	private String userData05 = null;
	private String userData06 = null;
	private String userData07 = null;
	private String userData08 = null;
	private String userData09 = null;
	private String userData10 = null;
	private String userData11 = null;
	private String userData12 = null;
	private String userData13 = null;
	private String userData14 = null;
	private String userData15 = null;
	
	private String reserved01 = null;
	private String userIndicator06 = null;
	private String userIndicator07 = null;
	
	private String userCode06 = null;
	private String userCode07 = null;
	private String userData16 = null;
	private String userData17 = null;
	private String userData18 = null;
	private String userData19 = null;
	private String userData20 = null;
	private String userData21 = null;
	private String userData22 = null;
	private String userData23 = null;
	private String userData24 = null;
	private String userData25 = null;
	private String userData26 = null;
	private String userData27 = null;
	private String userData28 = null;
	private String sessionId = null;
	
	
	public Payload() {
		this.workflow = ISOUtil.strpad("modelSTUB  ", 16);
		this.recordType = ISOUtil.strpad("RBTRAN21", 8);
		this.dataSpecificationVersion = ISOUtil.strpad("2.1", 5);
		this.clientIdFromHeader = ISOUtil.strpad("DT_AXIS_BANK_DB", 16);
		this.recordCreationDate = ISOUtil.strpad(yyyymmdd, 8);
		this.recordCreationTime = ISOUtil.strpad(hhmmss, 6);
		//this.recordCreationMilliseconds = ISOUtil.strpad("689", 3);
		this.recordCreationMilliseconds = ISOUtil.strpad(sss, 3);
		this.gmtOffset = ISOUtil.strpad("+05.50", 6);
		this.customerIdFromHeader = ISOUtil.strpad("", 20);// debitAccount number
		this.customerAcctNumber = ISOUtil.strpad("", 40);// remitter account number
		this.externalTransactionId = ISOUtil.strpad("", 32);// "41612150001500 ";
			
		this.depositWithdrawalFlag = "Q";// Q = Funds are debited from the account (withdrawal)
		this.paymentOrderFlag = "P";
		this.debitCustomerId = ISOUtil.strpad("", 20); // payer customerid
		this.debitAcctNumber = ISOUtil.strpad("", 40); //payer accountno
		this.debitAcctBankId = ISOUtil.strpad("UTIB", 20);
		this.debitAcctBranchId = ISOUtil.strpad("", 20);
		this.debitAcctSortCode = ISOUtil.strpad("", 6);
		this.debitAcctCountry = ISOUtil.strpad("356", 3);
		this.debitSegmentId = ISOUtil.strpad("", 6);
		this.debitSegmentLevel = ISOUtil.strpad(" ", 1);
		this.debitAmount = ISOUtil.strpad("", 19); 
		this.debitCurrencyCode = ISOUtil.strpad("356", 3);
		this.debitDate = ISOUtil.strpad(yyyymmdd, 8);
		this.debitName = ISOUtil.strpad("", 60); 
		this.debitMessage = ISOUtil.strpad("", 100);
		
		this.creditCustomerId = ISOUtil.strpad("", 20); //payee customerid
		this.creditAcctNumber = ISOUtil.strpad("", 40); //payee accountno
		this.creditAcctBankId = ISOUtil.strpad("", 20);
		this.creditAcctBranchId = ISOUtil.strpad("", 20);
		this.creditAcctSortCode = ISOUtil.strpad("", 6);
		this.creditAcctCountry = "356";
		this.creditSegmentId = ISOUtil.strpad("", 6);
		this.creditSegmentLevel = ISOUtil.strpad("", 1);
		this.creditAmount = ISOUtil.strpad("", 19);  //credit amount
		this.creditCurrencyCode = "356";
		this.creditDate = ISOUtil.strpad(yyyymmdd, 8);
		this.creditName = ISOUtil.strpad("", 60);  // payee name
		this.creditMessage = ISOUtil.strpad("", 100); 
		
		this.exchangeRate = ISOUtil.strpad("000001.000000", 13);
		this.transactionReferenceNumber = ISOUtil.strpad("", 32);
		this.transactionDate = ISOUtil.strpad(yyyymmdd, 8);
		this.transactionTime = ISOUtil.strpad(hhmmss, 6);
		this.transactionTimeMilliseconds = ISOUtil.strpad(sss,3);
		this.transactionAmount = ISOUtil.strpad("", 19);
		this.transactionCurrencyCode = "356";
		this.transactionCurrencyConversionRate = ISOUtil.strpad("000000.000000", 13);
		this.transactionStreet = ISOUtil.strpad("", 40);
		this.transactionPostalCode = ISOUtil.strpad("", 10);
		this.transactionCity = ISOUtil.strpad("", 40);
		this.transactionStateProvince = ISOUtil.strpad("", 3);
		this.transactionCountryCode = ISOUtil.strpad("356", 3);
		this.transactionType = ISOUtil.strpad("I",1);
		
		this.accessChannel = ISOUtil.strpad("", 1);
		this.processingChannel = "P";
		this.processingType = "C";
		this.internationalIndicator = "D";
		this.deviceId = ISOUtil.strpad("", 40);
		this.authentication = "V";
		this.serviceRepresentativeId = ISOUtil.strpad("", 20);
		
		this.onUsFlag = "E";
		
		this.decision = "A";
		this.reversalIndicator = ISOUtil.strpad("", 1);
		this.reversedTransactionDate = ISOUtil.strpad("", 8);
		this.reversedTransactionTime = ISOUtil.strpad("", 6);
		this.reversalReason = ISOUtil.strpad("", 1);
		this.recurringFrequency = ISOUtil.strpad("", 3);
		this.recurringExpireDate = ISOUtil.strpad("", 8);
		
		this.modelControl1 = ISOUtil.strpad("", 1);
		this.modelControl2 = ISOUtil.strpad("", 1);
		this.modelControl3 = ISOUtil.strpad("", 1);
		this.modelControl4 = ISOUtil.strpad("", 1);
		this.userIndicator01 = ISOUtil.strpad("I", 1);
		this.userIndicator02 = ISOUtil.strpad("", 1);
		this.userIndicator03 = ISOUtil.strpad("", 1);
		this.userIndicator04 = ISOUtil.strpad("", 1);
		this.userIndicator05 = ISOUtil.strpad("", 1);
		
		this.userCode1 = ISOUtil.strpad("", 3);
		this.userCode2 = ISOUtil.strpad("", 3);
		this.userCode3 = ISOUtil.strpad("", 3);
		this.userCode4 = ISOUtil.strpad("", 3);
		this.userCode5 = ISOUtil.strpad("", 3);
		this.userData01 = ISOUtil.strpad("",6);
		this.userData02 = ISOUtil.strpad("",6);
		this.userData03 = ISOUtil.strpad("",6);
		this.userData04 = ISOUtil.strpad("",8);
		this.userData05 = ISOUtil.strpad("",8);
		this.userData06 = ISOUtil.strpad("",8);
		this.userData07 = ISOUtil.strpad("", 10);
		this.userData08 = ISOUtil.strpad("", 10);
		this.userData09 = ISOUtil.strpad("",15);
		this.userData10 = ISOUtil.strpad("", 15);
		this.userData11 = ISOUtil.strpad("", 20);
		this.userData12 = ISOUtil.strpad("", 20);
		this.userData13 = ISOUtil.strpad("", 40);
		this.userData14 = ISOUtil.strpad("", 40);
		this.userData15 = ISOUtil.strpad("", 60);
		
		this.reserved01 = ISOUtil.strpad("", 30);
		this.userIndicator06 = ISOUtil.strpad(" ",1);
		this.userIndicator07 = ISOUtil.strpad(" ",1);
		
		this.userCode06 = ISOUtil.strpad("", 3);
		this.userCode07 = ISOUtil.strpad("", 3);
		this.userData16 = ISOUtil.strpad("", 6);
		this.userData17 = ISOUtil.strpad("", 6);
		this.userData18 = ISOUtil.strpad("", 8);
		this.userData19 = ISOUtil.strpad("", 8);
		this.userData20 = ISOUtil.strpad("", 10);
		this.userData21 = ISOUtil.strpad("", 10);
		this.userData22 = ISOUtil.strpad("", 10);
		this.userData23 = ISOUtil.strpad("", 15);
		this.userData24 = ISOUtil.strpad("", 15);
		this.userData25 = ISOUtil.strpad("", 15);
		this.userData26 = ISOUtil.strpad("", 20);
		this.userData27 = ISOUtil.strpad("", 40);
		this.userData28 = ISOUtil.strpad("", 60);
		this.sessionId = ISOUtil.strpad("", 40);
		
	}
	private static String getYYYMMDD() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
		Date d = new Date();
		return sdf.format(d);
	}

	private static String getHHMMSS() {
		SimpleDateFormat sdf2 = new SimpleDateFormat("HHmmss");
		sdf2.setTimeZone(TimeZone.getTimeZone("GMT"));
		Date d = new Date();
		return sdf2.format(d);
	}

	private static String getSSS() {
		SimpleDateFormat sdf2 = new SimpleDateFormat("SSS");
		sdf2.setTimeZone(TimeZone.getTimeZone("GMT"));
		Date d = new Date();
		return sdf2.format(d);
	}
	private String formatValue(String value, int length) {
		String result = Optional.ofNullable(value).map(String::trim).map(v -> v.length() > length ? v.substring(0, length) : v).orElse("");
		return ISOUtil.strpad(result, length);
	}
		
	public void setUserData14(String userData14) {
		this.userData14 = formatValue(userData14, 40);
	}

	public void setDebitName(String debitName) {
		this.debitName = formatValue(debitName, 60);
	}

	public void setCreditMessage(String creditMessage) {
		this.creditMessage = formatValue(creditMessage, 100);
	}

	public void setUserData12(String mobileNumber) {
		mobileNumber = Optional.ofNullable(mobileNumber).map(String::trim).map(num -> num.length() == 12 ? num.substring(2) : num).orElse(null);
		this.userData12 = formatValue(mobileNumber, 20);
	}

	public void setServiceRepresentativeId(String serviceRepresentativeId) {
		this.serviceRepresentativeId = formatValue(serviceRepresentativeId, 20);
	}
	public void setCreditAcctNumber(String creditAcctNumber) {
		this.creditAcctNumber = formatValue(creditAcctNumber, 40);
	}

	public void setUserData26(String userData26) {
		this.userData26 = formatValue(userData26, 20);
	}

	public void setCustomerAcctNumber(String customerAcctNumber) {
		this.customerAcctNumber = formatValue(customerAcctNumber, 40);
	}

	public void setDebitAcctNumber(String debitAcctNumber) {
		this.debitAcctNumber = formatValue(debitAcctNumber, 40);
	}

	public void setDebitMessage(String debitMessage) {
		if (debitMessage != null) {
			debitMessage = debitMessage.replace("|", "");
		}
		this.debitMessage = formatValue(debitMessage, 100);
	}

	public void setCustomerIdFromHeader(String customerIdFromHeader) {
		this.customerIdFromHeader = formatValue(customerIdFromHeader, 20);
	}

	public void setCreditName(String creditName) {
		this.creditName = formatValue(creditName, 60);
	}

	public void setDeviceId(String deviceId) {
		this.deviceId = formatValue(deviceId, 40);
	}

	public void setCreditAccountDetails(String beneIfsc) {
		this.creditAcctBankId = formatValue(beneIfsc != null && beneIfsc.trim().length() >= 4 ? beneIfsc.trim().substring(0, 4) : null, 20);
		this.creditAcctBranchId = formatValue(beneIfsc, 20);
	}

	public void setOnUsFlag(String tranInfo) {
		this.onUsFlag = ISOUtil.strpad(("P2A".equalsIgnoreCase(tranInfo) || "P2P".equalsIgnoreCase(tranInfo)) ? "O" : "E", 1);
	}
	
	public void setAccessChannel(String mspId) {
		String value = mspId == null ? "" : mspId.trim().toUpperCase();
		String accessChannel = CHANNEL_MAP.getOrDefault(value, "O");
		this.accessChannel = accessChannel;
	}
}