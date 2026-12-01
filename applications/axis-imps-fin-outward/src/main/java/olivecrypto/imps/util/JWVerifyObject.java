package olivecrypto.imps.util;
/*this vo class is created for gps-api encryption*/

public class JWVerifyObject {

	boolean SignatureValid;
	String PayloadAfterVerification;
	public boolean isSignatureValid() {
		return SignatureValid;
	}
	public void setSignatureValid(boolean signatureValid) {
		SignatureValid = signatureValid;
	}
	public String getPayloadAfterVerification() {
		return PayloadAfterVerification;
	}
	public void setPayloadAfterVerification(String payloadAfterVerification) {
		PayloadAfterVerification = payloadAfterVerification;
	}
}
