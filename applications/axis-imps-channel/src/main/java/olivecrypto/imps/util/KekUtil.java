package olivecrypto.imps.util;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class KekUtil {

	private static final String KEK_FILE = "./kek.key";

	/**
	 * Load KEK from file
	 */
	public static SecretKey loadKEK() throws Exception {

		byte[] keyBytes = Files.readAllBytes(Paths.get(KEK_FILE));

		return new SecretKeySpec(keyBytes, "AES");
	}

	
	/**
	 * Wrap AES key using KEK
	 */
	public static String wrapKey(String channelKey, SecretKey kek) throws Exception {

		Cipher cipher = Cipher.getInstance("AESWrap");

		cipher.init(Cipher.WRAP_MODE, kek);

		// Remove IMPS prefix
		String base64Key = channelKey.substring(4);

		// Restore Base64 padding
		while (base64Key.length() % 4 != 0) {
			base64Key += "=";
		}

		byte[] keyBytes = Base64.getDecoder().decode(base64Key);

		SecretKey dek = new SecretKeySpec(keyBytes, "AES");

		byte[] wrappedBytes = cipher.wrap(dek);

		return Base64.getEncoder().encodeToString(wrappedBytes);
	}

	/**
	 * Unwrap AES key using KEK
	 */
	public static String unwrapChannelKey(String wrappedKey, SecretKey kek) throws Exception {

		Cipher cipher = Cipher.getInstance("AESWrap");

		cipher.init(Cipher.UNWRAP_MODE, kek);

		SecretKey dek = (SecretKey) cipher.unwrap(Base64.getDecoder().decode(wrappedKey), "AES", Cipher.SECRET_KEY);

		return "IMPS" + Base64.getEncoder().encodeToString(dek.getEncoded()).replace("=", "");
	}

	public static void main(String[] args) throws Exception {

		SecretKey kek = loadKEK();

		String originalDek = "IMPSxMJG5FBTaFuglBSNwwi2EMi/B0YIF/6yiV9Mzcsv178";
		System.out.println("Original DEK : " + originalDek);

		String wrappedKey = wrapKey(originalDek, kek);
		System.out.println("Store In DB : " + wrappedKey);

		String restoredDek = unwrapChannelKey(wrappedKey, kek);
		System.out.println("Restored DEK : " + restoredDek);
	}
}