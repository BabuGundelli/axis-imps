package olivecrypto.imps.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.springframework.util.StringUtils;

import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.JWEObject;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.Payload;
import com.nimbusds.jose.crypto.RSADecrypter;
import com.nimbusds.jose.crypto.RSAEncrypter;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.crypto.RSASSAVerifier;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class JWEUtilsForPartners {

	/**
	 *
	 * @param alg
	 * @param contentKeyEncMethod
	 * @param publicKey
	 * @param payload
	 * @return
	 * @throws JOSEException
	 * @throws ParseException
	 */
	public static String jweDecrypt(RSAPrivateKey privateKey, String jweEncryptedPayload)
			throws ParseException, JOSEException {

		JWEObject jwe = JWEObject.parse(jweEncryptedPayload);
		jwe.decrypt(new RSADecrypter(privateKey));
		String decryptedValue = jwe.getPayload().toString();
		return decryptedValue;
	}

	/**
	 *
	 * @param alg
	 * @param contentKeyEncMethod
	 * @param publicKey
	 * @param payload
	 * @return
	 * @throws JOSEException
	 */
	public static String jweEncrypt(JWEAlgorithm alg, EncryptionMethod contentKeyEncMethod, RSAPublicKey publicKey,
			String payload) throws JOSEException, NoSuchAlgorithmException {

		if (Objects.isNull(alg)) {
			alg = JWEAlgorithm.RSA_OAEP_256;
		}
		if (Objects.isNull(contentKeyEncMethod)) {
			contentKeyEncMethod = EncryptionMethod.A256GCM;
		}
		KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
		keyGenerator.init(contentKeyEncMethod.cekBitLength());
		SecretKey cek = keyGenerator.generateKey();

		JWEHeader jewHeader = new JWEHeader(alg, contentKeyEncMethod);
		JWEObject jwe = new JWEObject(jewHeader, new Payload(payload));
		jwe.encrypt(new RSAEncrypter(publicKey, cek));
		String jweString = jwe.serialize();
		log.info("Encryption String : {}", jweString);
		return jweString;
	}

	public static String jweEncryptAndSign(RSAPublicKey publicKeyToEncrypt, RSAPrivateKey privateKeyToSign,
			String payloadToEncryptAndSign, Map<String, Object> customJWSHeaderParams)
			throws NoSuchAlgorithmException, CertificateException, FileNotFoundException, KeyStoreException,
			IOException, UnrecoverableKeyException, JOSEException {

		JWEAlgorithm alg = JWEAlgorithm.RSA_OAEP_256;
		EncryptionMethod enc = EncryptionMethod.A256GCM;
		String encryptedResult = jweEncrypt(alg, enc, publicKeyToEncrypt, payloadToEncryptAndSign);
		String signedResult = jwSign(privateKeyToSign, encryptedResult, customJWSHeaderParams);
		return signedResult;
	}

	public static String jweVerifyAndDecrypt(RSAPublicKey publicKeyToVerify, RSAPrivateKey privateKeyToDecrypt,
			String payloadToVerifyAndDecrypt) throws JOSEException, ParseException, NoSuchAlgorithmException,
			CertificateException, FileNotFoundException, KeyStoreException, IOException, UnrecoverableKeyException {

		JWVerifyObject jwVerifyObject = jwSignatureVerify(publicKeyToVerify, payloadToVerifyAndDecrypt);

		if (!jwVerifyObject.isSignatureValid()) {
			return null;

		} else {
			return jweDecrypt(privateKeyToDecrypt, jwVerifyObject.getPayloadAfterVerification());
		}

	}

	public static String jwSign(RSAPrivateKey privateKey, String payloadToSign,
			Map<String, Object> customJWSHeaderParams) throws JOSEException {
		JWSSigner signer = new RSASSASigner(privateKey);
		if (StringUtils.hasText(payloadToSign)) {
			customJWSHeaderParams = new HashMap<>();
		}
		JWSHeader ss = new JWSHeader.Builder(JWSAlgorithm.PS256).customParams(customJWSHeaderParams).build();
		JWSObject jwsObject = new JWSObject(ss, new Payload(payloadToSign));
		jwsObject.sign(signer);
		log.info("Signer : {}", signer);
		return (jwsObject.serialize());
	}

	public static JWVerifyObject jwSignatureVerify(RSAPublicKey publicKey, String signedPayloadToVerify)
			throws JOSEException, ParseException {
		JWSObject jwsObject = JWSObject.parse(signedPayloadToVerify);
		JWSVerifier verifier = new RSASSAVerifier(publicKey);
		boolean isSignatureValid = jwsObject.verify(verifier);
		JWVerifyObject jwverifyObject = new JWVerifyObject();
		jwverifyObject.setSignatureValid(isSignatureValid);

		if (isSignatureValid) {
			jwverifyObject.setPayloadAfterVerification(jwsObject.getPayload().toString());
		}
		return jwverifyObject;
	}
}
