package olivecrypto.imps.util;

/*
 * This class is used for preparing the service chanrge amount format.
 */
public class ServiceChargeField {

	private String  feeTypeCode;
	private String currencyCode;
	private String  serviceCharge;
	private String  conversionRate;
	private String amountForRecon;
	private String currencyForRecon;
	
	public ServiceChargeField(String  feeTypeCode,String currencyCode,String  serviceCharge,
			String conversionRate,String amountForRecon,String currencyForRecon){
		this.feeTypeCode =feeTypeCode;
		this.currencyCode=currencyCode;
		this.serviceCharge=serviceCharge;
		this.conversionRate= conversionRate;
		this.amountForRecon=amountForRecon;
		this.currencyForRecon =currencyForRecon;
	}
	
	public String toString(){
		StringBuilder sb = new StringBuilder();
		sb.append(this.feeTypeCode);
		sb.append(this.currencyCode);
		sb.append(this.serviceCharge);
		sb.append(this.conversionRate);
		sb.append(this.amountForRecon);
		sb.append(this.currencyForRecon);
		return sb.toString();
	}
	
}
