package olivecrypto.imps.util;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.exception.IMPSException;
/**
 * @author BHARGAVKANDHUKURU
 * 
 * Performs AES-256-GCM encryption and decryption 
 * Handles cryptographic validation and exceptions using IMPSException.
 */
@Slf4j
public class AESCryptoUtil {
	
	public static String encryptAES(final String data, final String encKey, final String algorithm) throws IMPSException {
		try {
			// Generate fresh 12-byte random IV for every encryption call
			byte[] iv = new byte[12];
			new java.security.SecureRandom().nextBytes(iv);
			SecretKeySpec keySpec = new SecretKeySpec(encKey.substring(0, 32).getBytes(StandardCharsets.UTF_8), "AES");
			GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);
			Cipher cipher = Cipher.getInstance(algorithm);
			cipher.init(Cipher.ENCRYPT_MODE, keySpec, gcmSpec);
			byte[] ciphertext = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
			// Prepend IV to ciphertext: [iv(12 bytes)] + [ciphertext+authTag]
			byte[] combined = new byte[12 + ciphertext.length];
			System.arraycopy(iv, 0, combined, 0, 12);
			System.arraycopy(ciphertext, 0, combined, 12, ciphertext.length);
			return Base64.getEncoder().encodeToString(combined);
		} catch (Exception e) {
			log.error("encryption failed", e);
			throw new IMPSException("400", "encryption failed");
		}
	}

	public static String decryptAES(final String data, final String decKey, final String algorithm)  throws IMPSException{

		try {
			byte[] combined = Base64.getDecoder().decode(data.replaceAll("\\s", ""));
			// Extract IV from first 12 bytes
			byte[] iv = java.util.Arrays.copyOfRange(combined, 0, 12);
			byte[] ciphertext = java.util.Arrays.copyOfRange(combined, 12, combined.length);
			SecretKeySpec keySpec = new SecretKeySpec(decKey.substring(0, 32).getBytes(StandardCharsets.UTF_8), "AES");
			GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);
			Cipher cipher = Cipher.getInstance(algorithm);
			cipher.init(Cipher.DECRYPT_MODE, keySpec, gcmSpec);
			return new String(cipher.doFinal(ciphertext), StandardCharsets.UTF_8);
		} catch (Exception e) {
			log.error(" decryption failed", e);
		    throw new IMPSException("400", " decryption failed");
		}
	}
}