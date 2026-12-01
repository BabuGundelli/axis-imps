package olivecrypto.imps.cc.service;

	
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.regex.Pattern;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CreditCardUtil {

	private static Logger log=LoggerFactory.getLogger(CreditCardUtil.class);
	private static String publicKey1 = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCgFGVfrY4jQSoZQWWygZ83roKXWD4YeT2x2p41dGkPixe73rT2IW04glagN2vgoZoHuOPqa5and6kAmK2ujmCHu6D1auJhE2tXP+yLkpSiYMQucDKmCsWMnW9XlC5K7OSL77TXXcfvTvyZcjObEz6LIBRzs6+FqpFbUO9SJEfh6wIDAQAB";
	private static String privateKey = "MIICdQIBADANBgkqhkiG9w0BAQEFAASCAl8wggJbAgEAAoGBAKAUZV+tjiNBKhlBZbKBnzeugpdYPhh5PbHanjV0aQ+LF7vetPYhbTiCVqA3a+Chmge44+prlqd3qQCYra6OYIe7oPVq4mETa1c/7IuSlKJgxC5wMqYKxYydb1eULkrs5IvvtNddx+9O/JlyM5sTPosgFHOzr4WqkVtQ71IkR+HrAgMBAAECgYAkQLo8kteP0GAyXAcmCAkA2Tql/8wASuTX9ITD4lsws/VqDKO64hMUKyBnJGX/91kkypCDNF5oCsdxZSJgV8owViYWZPnbvEcNqLtqgs7nj1UHuX9S5yYIPGN/mHL6OJJ7sosOd6rqdpg6JRRkAKUV+tmN/7Gh0+GFXM+ug6mgwQJBAO9/+CWpCAVoGxCA+YsTMb82fTOmGYMkZOAfQsvIV2v6DC8eJrSa+c0yCOTa3tirlCkhBfB08f8U2iEPS+Gu3bECQQCrG7O0gYmFL2RX1O+37ovyyHTbst4s4xbLW4jLzbSoimL235lCdIC+fllEEP96wPAiqo6dzmdH8KsGmVozsVRbAkB0ME8AZjp/9Pt8TDXD5LHzo8mlruUdnCBcIo5TMoRG2+3hRe1dHPonNCjgbdZCoyqjsWOiPfnQ2Brigvs7J4xhAkBGRiZUKC92x7QKbqXVgN9xYuq7oIanIM0nz/wq190uq0dh5Qtow7hshC/dSK3kmIEHe8z++tpoLWvQVgM538apAkBoSNfaTkDZhFavuiVl6L8cWCoDcJBItip8wKQhXwHp0O3HLg10OEd14M58ooNfpgt+8D8/8/2OOFaR0HzA+2Dm";
	
	private static final Pattern PEM_HEADER_FOOTER = Pattern.compile(
	        "(?<!-)-++BEGIN PUBLIC KEY-++\\r?\\n|(?<!-)-++END PUBLIC KEY-++\\r?\\n?");
	
	public static String checkSumGeneration(String lastfour, String mobileno, String cheksumkey) {
		
		String checksum = "";
		try {
			String append = lastfour+mobileno;
			
			log.debug("loanchecksumkey value from application.properties is :: {} ",cheksumkey);
			checksum = hmacDigest(append, cheksumkey);
			log.debug("CheckSum value after Hmac encryption :: {} ",checksum);
			
		}catch(Exception e)
		{
			log.debug("Error while generating checksum CCReqAuth ::::: ");
		}
		return checksum;
	}

	@SuppressWarnings("java:S5542")
	public static String decrypt(byte[] data, PrivateKey privateKey) throws NoSuchPaddingException,
			NoSuchAlgorithmException, InvalidKeyException, BadPaddingException, IllegalBlockSizeException {
		Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
		cipher.init(2, privateKey);
		return new String(cipher.doFinal(data));
	}

	@SuppressWarnings("java:S5542")
	public static String decrypt(String data, String base64PrivateKey) throws IllegalBlockSizeException,
			InvalidKeyException, BadPaddingException, NoSuchAlgorithmException, NoSuchPaddingException {
		return decrypt(java.util.Base64.getDecoder().decode(data.getBytes()),
				getPrivateKey(base64PrivateKey != null ? base64PrivateKey : privateKey));
	}
	

	@SuppressWarnings("java:S5542")
	public static String decryptAES128(final String encryptedText, final String password){

    	try{

	        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
	        //strip off the salt and iv
	        ByteBuffer buffer = ByteBuffer.wrap(new Base64().decode(encryptedText));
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
	        cipher.init(Cipher.DECRYPT_MODE, secret, new IvParameterSpec(ivBytes1));
	        byte[] decryptedTextBytes = null;
	        try {
	            decryptedTextBytes = cipher.doFinal(encryptedTextBytes);
	        } catch (Exception e) {
	        	log.error("Exception {}: ",e);
	        }
	        return new String(decryptedTextBytes);
    	}catch(NoSuchAlgorithmException | InvalidKeySpecException | NoSuchPaddingException |
    			InvalidKeyException | InvalidAlgorithmParameterException ex2){
			final Exception ex = null;
			final Exception e = ex;
			return "ER001" + e.toString();
		}
    }

	@SuppressWarnings("java:S5542") 
	public static byte[] encrypt(String cardNumber, String publicKey) throws BadPaddingException, IllegalBlockSizeException,
			InvalidKeyException, NoSuchPaddingException, NoSuchAlgorithmException {
		Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
		cipher.init(1, getPublicKey(publicKey != null ? publicKey : publicKey1));
		return cipher.doFinal(cardNumber.getBytes());
	}

	@SuppressWarnings("java:S5542")
	public static String encryptAES128(final String word, final String password){

		try{
			byte[] ivBytes;

	        SecureRandom random = new SecureRandom();
	        byte bytes[] = new byte[20];
	        random.nextBytes(bytes);
	        byte[] saltBytes = bytes;
	        log.debug("before encryption data:{}",word);
	        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2withHmacSHA1");
	        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), saltBytes, 50, 128);
	        SecretKey secretKey = factory.generateSecret(spec);
	        SecretKeySpec secret = new SecretKeySpec(secretKey.getEncoded(), "AES");
	        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
	        cipher.init(Cipher.ENCRYPT_MODE, secret);
	        AlgorithmParameters params = cipher.getParameters();
	        ivBytes = params.getParameterSpec(IvParameterSpec.class).getIV();
	        byte[] encryptedTextBytes = cipher.doFinal(word.getBytes("UTF-8"));
	        //prepend salt and vi
	        byte[] buffer = new byte[saltBytes.length + ivBytes.length + encryptedTextBytes.length];
	        System.arraycopy(saltBytes, 0, buffer, 0, saltBytes.length);
	        System.arraycopy(ivBytes, 0, buffer, saltBytes.length, ivBytes.length);
	        System.arraycopy(encryptedTextBytes, 0, buffer, saltBytes.length + ivBytes.length, encryptedTextBytes.length);
	        
	        new Base64();
			return new Base64().encodeToString(buffer);
	        //return Base64.encodeBase64String(buffer);
		}catch(BadPaddingException | InvalidParameterSpecException | NoSuchAlgorithmException |
				InvalidKeySpecException | NoSuchPaddingException | InvalidKeyException |
				IllegalBlockSizeException | UnsupportedEncodingException ex2){
			final Exception ex = null;
			final Exception e = ex;
			return "ER001" + e.toString();
		}
    }
	public static String getMaskedAccount(String req,String accountNumber) {
	if(req.contains(accountNumber)) {
		String substring = "XXXXXXXXXXXX"+accountNumber.substring(accountNumber.length()-4);
		return req.replace(accountNumber, substring);
	}
	return req;
	}

	public static PrivateKey getPrivateKey(String base64PrivateKey) {
		PrivateKey privateKey = null;
		try {
			PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(
					java.util.Base64.getDecoder().decode(base64PrivateKey.getBytes()));
			KeyFactory keyFactory = null;
			keyFactory = KeyFactory.getInstance("RSA");
			privateKey = keyFactory.generatePrivate(keySpec);
		} catch (InvalidKeySpecException | NoSuchAlgorithmException var5) {
			log.error("error while getting private key:", var5);
		}

		return privateKey;
	}
	
	public static PublicKey getPublicKey(String base64PublicKey) {
		PublicKey publicKey = null;

		try {
			X509EncodedKeySpec keySpec = new X509EncodedKeySpec(java.util.Base64.getDecoder().decode(base64PublicKey.getBytes()));
			KeyFactory keyFactory = KeyFactory.getInstance("RSA");
			publicKey = keyFactory.generatePublic(keySpec);
			return publicKey;
		} catch (InvalidKeySpecException | NoSuchAlgorithmException var5) {
			log.error("error while getting public key:", var5);
		}

		return publicKey;
	}

 
    public static String hmacDigest(String append, String cheksumkey) {
    	cheksumkey = PEM_HEADER_FOOTER.matcher(cheksumkey.trim()).replaceAll("");
    	cheksumkey = cheksumkey.replace(" ", "");
		cheksumkey = cheksumkey.replace("\n", "");
		try {
			Mac mac = Mac.getInstance("HmacSHA256");
			SecretKeySpec key = new SecretKeySpec(cheksumkey.getBytes(), "HmacSHA256");
			mac.init(key);
			String hash = org.apache.commons.codec.binary.Base64.encodeBase64String(mac.doFinal(append.getBytes()));
			hash = hash.replaceAll("\r", "").replaceAll("\n", "").replaceAll(" ", "").replaceAll("\\\\u003d", "=")
					.replaceAll("\u003d", "=");
			log.debug("Base64 encoded Checksum :: " + hash);
			return hash;
		} catch (Exception e) {
			log.error("CHECKSUM ERROR {}: ", e);
		}
		return null;
	}

}
