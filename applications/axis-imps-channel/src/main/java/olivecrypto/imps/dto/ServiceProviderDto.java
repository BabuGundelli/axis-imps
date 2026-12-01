package olivecrypto.imps.dto;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ServiceProviderDto {
	
	private Long id;
	private String ipAddres;
	private String checkSumKey;
	private String mspId;
	private String mobileNo;
	private String mmid;
	private String url;
	private String validateCheckSum;
	private String validateAccNo;
	private String channel;
	private String channelLimit;
	private String isOfficeAcc;
	private String officeAccount;
	private String responseEnabled;
	private String cbsResponseOverride;
	private String targetMux = "";
	private String mcc = "";
	private boolean isFalconServiceDisabled = false;
	private String falconworkflowval = "DDARETAIL                ";
	private String accountNumber;
	private String apienckey;
}
