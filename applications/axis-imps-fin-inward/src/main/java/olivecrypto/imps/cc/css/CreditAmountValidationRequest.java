package olivecrypto.imps.cc.css;

import lombok.Data;

@Data
public class CreditAmountValidationRequest {

	private Request Request;

	@Data
	public static class Request {

		private Header Header;
		private Body Body;
	}

	@Data
	public static class Header {

		private SessionInfo SessionInfo;
	}

	@Data
	public static class SessionInfo {

		private String UserName;
		private String Password;
		private String ChannelId;
	}

	@Data
	public static class Body {

		private CreditAmountValidation CreditAmountValidation;
	}

	@Data
	public static class CreditAmountValidation {

		private String ReferenceId;
		private String IdentifierType;
		private String MobileNo;
		private String CardNo;
		private String CardLast4Digit;
		private String Amount;
		private String Channel;
		private String ProductCode;
	}
}