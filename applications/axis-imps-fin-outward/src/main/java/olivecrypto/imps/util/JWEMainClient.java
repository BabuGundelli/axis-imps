package olivecrypto.imps.util;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.CertificateException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.PropertyService;
@Component
@Slf4j
public class JWEMainClient {
	String privateKeyPEMPath = null;
	String publicKeyPEMPath = null;
	@Autowired
	PropertyService propertyService;
	@PostConstruct
	public void init() {
		privateKeyPEMPath = propertyService.findBySourceAndPropertyName("gps.api.encryption","private.key").getPropertyValue();
		publicKeyPEMPath = propertyService.findBySourceAndPropertyName("gps.api.encryption","public.key").getPropertyValue();
	}

	public String encryptSoapRequest(String plainSOAPRequest) throws Exception {
		String privateKeyPEM = readKeyFromFile(privateKeyPEMPath);
		String publicKeyPEM = readKeyFromFile(publicKeyPEMPath);
		RSAPrivateKey clientPrivKey = getRSAPrivateKey(privateKeyPEM);
		RSAPublicKey axisCertPub = getRSAPublicKey(publicKeyPEM);
		Security.addProvider(new BouncyCastleProvider());
		Map<String, Object> customJWSHeaderParams = new HashMap<String, Object>();
		customJWSHeaderParams.put("channel", "GG");
		String encrptedString = JWEUtilsForPartners.jweEncryptAndSign(axisCertPub, clientPrivKey, plainSOAPRequest, customJWSHeaderParams);
		log.info("Base64 payload ::: " + encrptedString);
		return encrptedString;
	}
    private String readKeyFromFile(String path) throws IOException {
        Security.addProvider(new BouncyCastleProvider());
    	FileInputStream fis = new FileInputStream(path);
    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
    	byte[] buffer = new byte[1024];
    	int length;
    	while ((length = fis.read(buffer)) != -1) {
    	    baos.write(buffer, 0, length);
    	}
    	fis.close();
    	return new String(baos.toByteArray(), StandardCharsets.UTF_8);
	}

	public String decryptSoapResp(String encryptedSoapResponse) throws Exception {
		String privateKeyPEM = readKeyFromFile(privateKeyPEMPath);
		String publicKeyPEM = readKeyFromFile(publicKeyPEMPath);
		RSAPrivateKey clientPrivKey = getRSAPrivateKey(privateKeyPEM);
		RSAPublicKey axisCertPub = getRSAPublicKey(publicKeyPEM);
		String decryptedSOAP = JWEUtilsForPartners.jweVerifyAndDecrypt(axisCertPub, clientPrivKey,
				encryptedSoapResponse);
		log.info("Decrypted Response : " + decryptedSOAP);
		return decryptedSOAP;
	}


	public RSAPrivateKey getRSAPrivateKey(String privateKeyPEM)
			throws IOException, NoSuchAlgorithmException, InvalidKeySpecException {
		String privateKeyPEMFormatted = privateKeyPEM
                .replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s+", "");
        byte[] keyBytes = Base64.getDecoder().decode(privateKeyPEMFormatted);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);
        return (RSAPrivateKey) keyFactory.generatePrivate(keySpec);
    }
	

	public RSAPublicKey getRSAPublicKey(String publicKeyPEM) throws CertificateException, IOException,
			NoSuchAlgorithmException, InvalidKeySpecException, FileNotFoundException {
		 String publicKeyPEMFormatted = publicKeyPEM
	                .replace("-----BEGIN PUBLIC KEY-----", "")
	                .replace("-----END PUBLIC KEY-----", "")
	                .replaceAll("\\s+", "");
		 byte[] keyBytes = Base64.getDecoder().decode(publicKeyPEMFormatted);
		 KeyFactory keyFactory = KeyFactory.getInstance("RSA");
		 X509EncodedKeySpec keySpec = new X509EncodedKeySpec(keyBytes);
		 return (RSAPublicKey) keyFactory.generatePublic(keySpec);
	}
}
