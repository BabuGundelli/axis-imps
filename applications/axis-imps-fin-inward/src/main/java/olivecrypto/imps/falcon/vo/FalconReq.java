package olivecrypto.imps.falcon.vo;


public class FalconReq {

	public String type;
	public Metadata metadata;
	public Payload payload;

	/*public static void main(String[] args) {
		FalconReq f = new FalconReq();
		
		//For DBTRAN
		//f.type = "Falcon:DBTRAN25";
		//This is for RBTransaction
		f.type = "Falcon:RBTRAN21";
		f.metadata = new Metadata();
		f.payload = new Payload();
		f.payload.accessChannel = "UPI";

		StringBuffer sb = new StringBuffer();

		sb.append(f.payload.workflow);
		sb.append(f.payload.recordType);
		sb.append(f.payload.dataSpecificationVersion);
		sb.append(f.payload.clientIdFromHeader);
		sb.append(f.payload.recordCreationDate);
		sb.append(f.payload.recordCreationTime);
		sb.append(f.payload.recordCreationMilliseconds);
		sb.append(f.payload.gmtOffset);
		sb.append(f.payload.customerIdFromHeader);// debitAccount number
		sb.append(f.payload.customerAcctNumber);// remitter account number
		sb.append(f.payload.externalTransactionId);// "41612150001500 ";
		sb.append(f.payload.depositWithdrawalFlag);// Q = Funds are debited from the account (withdrawal)
		sb.append(f.payload.paymentOrderFlag);
		sb.append(f.payload.debitCustomerId);
		sb.append(f.payload.debitAcctNumber);
		sb.append(f.payload.debitAcctBankId);
		sb.append(f.payload.debitAcctBranchId);
		sb.append(f.payload.debitAcctSortCode);
		sb.append(f.payload.debitAcctCountry);
		sb.append(f.payload.debitSegmentId);
		sb.append(f.payload.debitSegmentLevel);
		sb.append(f.payload.debitAmount);
		sb.append(f.payload.debitCurrencyCode);
		sb.append(f.payload.debitDate);
		sb.append(f.payload.debitName);
		sb.append(f.payload.debitMessage);
		sb.append(f.payload.creditCustomerId);
		sb.append(f.payload.creditAcctNumber);
		sb.append(f.payload.creditAcctBankId);
		sb.append(f.payload.creditAcctBranchId);
		sb.append(f.payload.creditAcctSortCode);
		sb.append(f.payload.creditAcctCountry);
		sb.append(f.payload.creditSegmentId);
		sb.append(f.payload.creditSegmentLevel);
		sb.append(f.payload.creditAmount);
		sb.append(f.payload.creditCurrencyCode);
		sb.append(f.payload.creditDate);
		sb.append(f.payload.creditName);
		sb.append(f.payload.creditMessage);
		sb.append(f.payload.exchangeRate);
		sb.append(f.payload.transactionReferenceNumber);
		sb.append(f.payload.transactionDate);
		sb.append(f.payload.transactionTime);
		sb.append(f.payload.transactionTimeMilliseconds);
		sb.append(f.payload.transactionAmount);
		sb.append(f.payload.transactionCurrencyCode);
		sb.append(f.payload.transactionCurrencyConversionRate);
		sb.append(f.payload.transactionStreet);
		sb.append(f.payload.transactionPostalCode);
		sb.append(f.payload.transactionCity);
		sb.append(f.payload.transactionStateProvince);
		sb.append(f.payload.transactionCountryCode);
		sb.append(f.payload.transactionType);
		sb.append(f.payload.accessChannel);
		sb.append(f.payload.processingChannel);
		sb.append(f.payload.processingType);
		sb.append(f.payload.internationalIndicator);
		sb.append(f.payload.deviceId);
		sb.append(f.payload.authentication);
		sb.append(f.payload.serviceRepresentativeId);
		sb.append(f.payload.onUsFlag);
		sb.append(f.payload.decision);
		sb.append(f.payload.reversalIndicator);
		sb.append(f.payload.reversedTransactionDate);
		sb.append(f.payload.reversedTransactionTime);
		sb.append(f.payload.reversalReason);
		sb.append(f.payload.recurringFrequency);
		sb.append(f.payload.recurringExpireDate);
		sb.append(f.payload.modelControl1);
		sb.append(f.payload.modelControl2);
		sb.append(f.payload.modelControl3);
		sb.append(f.payload.modelControl4);
		sb.append(f.payload.userIndicator01);
		sb.append(f.payload.userIndicator02);
		sb.append(f.payload.userIndicator03);
		sb.append(f.payload.userIndicator04);
		sb.append(f.payload.userIndicator05);
		sb.append(f.payload.userCode1);
		sb.append(f.payload.userCode2);
		sb.append(f.payload.userCode3);
		sb.append(f.payload.userCode4);
		sb.append(f.payload.userCode5);
		sb.append(f.payload.userData01);
		sb.append(f.payload.userData02);
		sb.append(f.payload.userData03);
		sb.append(f.payload.userData04);
		sb.append(f.payload.userData05);
		sb.append(f.payload.userData06);
		sb.append(f.payload.userData07);
		sb.append(f.payload.userData08);
		sb.append(f.payload.userData09);
		sb.append(f.payload.userData10);
		sb.append(f.payload.userData11);
		sb.append(f.payload.userData12);
		sb.append(f.payload.userData13);
		sb.append(f.payload.userData14);
		sb.append(f.payload.userData15);
		sb.append(f.payload.reserved01);
		sb.append(f.payload.userIndicator06);
		sb.append(f.payload.userIndicator07);
		sb.append(f.payload.userCode06);
		sb.append(f.payload.userCode07);
		sb.append(f.payload.userData16);
		sb.append(f.payload.userData17);
		sb.append(f.payload.userData18);
		sb.append(f.payload.userData19);
		sb.append(f.payload.userData20);
		sb.append(f.payload.userData21);
		sb.append(f.payload.userData22);
		sb.append(f.payload.userData23);
		sb.append(f.payload.userData24);
		sb.append(f.payload.userData25);
		sb.append(f.payload.userData26);
		sb.append(f.payload.userData27);
		sb.append(f.payload.userData28);
		sb.append(f.payload.sessionId);
		sb.append("END");
		System.out.println(sb.toString());

		try {
			Gson g = new Gson();
			System.out.println(g.toJson(f));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}*/
}