package olivecrypto.imps.benelookup.esb.vo;

import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AES128Encryption {
	private static Logger log = LoggerFactory.getLogger(AES128Encryption.class);

	public static String encryptAES128(final String word, final String password) {
		try {
			SecureRandom random = new SecureRandom();
			byte[] bytes = new byte[20];
			random.nextBytes(bytes);
			log.debug("before encryption data:{}", word);
			SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2withHmacSHA1");
			PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), bytes, 50, 128);
			SecretKey secretKey = factory.generateSecret(spec);
			SecretKeySpec secret = new SecretKeySpec(secretKey.getEncoded(), "AES");
			Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			cipher.init(1, secret);
			AlgorithmParameters params = cipher.getParameters();
			byte[] ivBytes = ((IvParameterSpec) params.getParameterSpec(IvParameterSpec.class)).getIV();
			byte[] encryptedTextBytes = cipher.doFinal(word.getBytes("UTF-8"));
			byte[] buffer = new byte[bytes.length + ivBytes.length + encryptedTextBytes.length];
			System.arraycopy(bytes, 0, buffer, 0, bytes.length);
			System.arraycopy(ivBytes, 0, buffer, bytes.length, ivBytes.length);
			System.arraycopy(encryptedTextBytes, 0, buffer, bytes.length + ivBytes.length, encryptedTextBytes.length);
			return (new Base64()).encodeToString(buffer);
		} catch (Exception var14) {
			log.error("Exception in decryption :{}", var14);
			return null;
		}
	}

	public static String decryptAES128(final String encryptedText, final String password) {
		try {
			Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			ByteBuffer buffer = ByteBuffer.wrap((new Base64()).decode(encryptedText));
			byte[] saltBytes = new byte[20];
			buffer.get(saltBytes, 0, saltBytes.length);
			byte[] ivBytes1 = new byte[cipher.getBlockSize()];
			buffer.get(ivBytes1, 0, ivBytes1.length);
			byte[] encryptedTextBytes = new byte[buffer.capacity() - saltBytes.length - ivBytes1.length];
			buffer.get(encryptedTextBytes);
			SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
			PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), saltBytes, 50, 128);
			SecretKey secretKey = factory.generateSecret(spec);
			SecretKeySpec secret = new SecretKeySpec(secretKey.getEncoded(), "AES");
			cipher.init(2, secret, new IvParameterSpec(ivBytes1));
			byte[] decryptedTextBytes = null;

			try {
				decryptedTextBytes = cipher.doFinal(encryptedTextBytes);
			} catch (Exception var13) {
				var13.printStackTrace();
			}

			String decString = new String(decryptedTextBytes);
			log.debug("after decrypting data:{}", decString);
			return decString;
		} catch (Exception var14) {
			log.error("Exception in decryption :{}", var14);
			return null;
		}
	}
	public static void main(String[] args) {
		//String enc="RGMYFyNCFdpxOgcGtGXgFKmMpOV+qxY\\/Sj4ol0+P6BvptToUs0M1h+NgtZeMBU6vqcar\\/qbsX7p1Id3HN82EOaooJSPUrm4SOu8voD+zhAiBp+jDE40cU2Q+Wp8ecIgHvOw+Ws\\/SMHGVrBkvhMe+S8r+rtprWt8pG4Sz8b5W39YgUPvwu3cJvz3cqm0Ld6wZHZ71dYELrCXFt5Mxd2hoVziLsKM=";
		//String enc="iFcpGbbgDIhOcVUatAr6urOk4qPbeL4+MoFtzod5yS\\/1odhIeH4TIwiRfydnXb9rHOLEpTdNXepbq2Nbt+rgiYj7TaJWgljmwPHU39x\\/mSgnC6wrBvSohYZ3vjv0ZGXkmEV+mzU10phSErCv1oaEQFAlBOidW+zo5Qz+RARj3w54TgX+n01HZEMeZ3kqiyM7NX\\/THyRq\\/4iP7ttTHtbuylydh8fYHcY+WACxRjIfiQSzRDCM";
			
		String enc="LPuH2owfpJuJmmGDtUjGwCdA4n9e18IR7YlcqtQ\\/5PNlC0h61ore6ha24GGz27+pxbYl9\\/cdgcvAGa1Kq5kvVkM+ZZKf90U91\\/bArXL7xTcl3fB3U91wRcs9j2JCcbbydC0ehl4Wn2dspRMLnjybqNVKIrRTHjSR1okaDF6Iob7M2ismksAshJmMn7UB\\/MV3gqVJIPBOixAtsSpcXAtukdndWlipztEWdWc0Zmld5DqkOZ3x";
		String decryptAES128 = decryptAES128(enc, "IMPS079d1ea7a0e53b011f00b7fd00a09bf8f000");
			System.out.println(decryptAES128);
	}
}