package olivecrypto.imps.util;

import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Hex;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.exception.IMPSException;
/**
 *  @author BabuGundelli
*	@implSpec
	ENCRYPTION_ALGORITHM_KEY = eVIloWh9y5BdNWq0FBXiCrtJq5QteSJ4
 */
@Slf4j
public class CryptoUtil {
	
	private static final String ENCRYPTION_ALGORITHM  =  "AES/GCM/NoPadding";

	public static String encrypt(String data, String encKey) throws IMPSException {
		try {
			// Generate fresh 12-byte random IV for every encryption call
			byte[] iv = new byte[12];
			new java.security.SecureRandom().nextBytes(iv);
			SecretKeySpec keySpec = new SecretKeySpec(encKey.substring(0, 32).getBytes(StandardCharsets.UTF_8), "AES");
			GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);
			Cipher cipher = Cipher.getInstance(ENCRYPTION_ALGORITHM);
			cipher.init(Cipher.ENCRYPT_MODE, keySpec, gcmSpec);
			byte[] ciphertext = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
			// Prepend IV to ciphertext: [iv(12 bytes)] + [ciphertext+authTag]
			byte[] combined = new byte[12 + ciphertext.length];
			System.arraycopy(iv, 0, combined, 0, 12);
			System.arraycopy(ciphertext, 0, combined, 12, ciphertext.length);
			return Base64.getEncoder().encodeToString(combined);
		} catch (Exception ex) {
			// please don't change the exception blocks
	        log.error("error : {}", ex.getMessage());
	        throw new IMPSException("400");
	    }
	}

	public static String decrypt(String data, String decKey) throws IMPSException {
		try {
			byte[] combined = Base64.getDecoder().decode(data.replaceAll("\\s", ""));
			// Extract IV from first 12 bytes
			byte[] iv = java.util.Arrays.copyOfRange(combined, 0, 12);
			byte[] ciphertext = java.util.Arrays.copyOfRange(combined, 12, combined.length);
			SecretKeySpec keySpec = new SecretKeySpec(decKey.substring(0, 32).getBytes(StandardCharsets.UTF_8), "AES");
			GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);
			Cipher cipher = Cipher.getInstance(ENCRYPTION_ALGORITHM);
			cipher.init(Cipher.DECRYPT_MODE, keySpec, gcmSpec);
			return new String(cipher.doFinal(ciphertext), StandardCharsets.UTF_8);
		} catch (Exception ex) {
			// please don't change the exception blocks
	        log.error("error :{}", ex.getMessage());
	        throw new IMPSException("400");
	    }
	}

	/***
	 * below method is used for AES 256key generation for encryption/decryption
	 *
	 */
	public static String getChannelKey() {
		try {
			return "IMPS" + Base64.getEncoder().encodeToString(generateKey().getEncoded()).replaceAll("=", ""); // Remove
																												// padding//
																												// characters
		} catch (Exception e) {
			log.error("Error while generating key:{}", e.getMessage());
		}
		return null;
	}
	public static void main(String[] args) {
		System.out.println(getChannelKey());
	}

	public static SecretKey generateKey() throws Exception {
		KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
		keyGenerator.init(256); // AES-256
		return keyGenerator.generateKey();
	}

	public static String generateHexKey() throws NoSuchAlgorithmException {
		KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
		keyGenerator.init(256); // AES-256
		SecretKey secretKey = keyGenerator.generateKey();
		return Hex.encodeHexString(secretKey.getEncoded());
	}

}