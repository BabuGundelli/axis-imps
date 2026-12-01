
package olivecrypto.imps.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JWEAlgorithm;

class JWEUtilsForPartnersTest {

    private static RSAPublicKey publicKey;
    private static RSAPrivateKey privateKey;

    private static RSAPublicKey anotherPublicKey;
    private static RSAPrivateKey anotherPrivateKey;

    private static final String PAYLOAD = "Test JWE payload";

    @BeforeAll
    static void setUp() throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);

        KeyPair keyPair = keyPairGenerator.generateKeyPair();
        publicKey = (RSAPublicKey) keyPair.getPublic();
        privateKey = (RSAPrivateKey) keyPair.getPrivate();

        KeyPair anotherKeyPair = keyPairGenerator.generateKeyPair();
        anotherPublicKey = (RSAPublicKey) anotherKeyPair.getPublic();
        anotherPrivateKey = (RSAPrivateKey) anotherKeyPair.getPrivate();
    }

    @Test
    void jweEncrypt_NullAlgorithmAndEncryptionMethod_ShouldUseDefaults()
            throws Exception {

        String encryptedPayload = JWEUtilsForPartners.jweEncrypt(
                null, null, publicKey, PAYLOAD);

        assertNotNull(encryptedPayload);
        assertFalse(encryptedPayload.isEmpty());

        String decryptedPayload = JWEUtilsForPartners.jweDecrypt(
                privateKey, encryptedPayload);

        assertEquals(PAYLOAD, decryptedPayload);
    }

    @Test
    void jweEncrypt_ValidAlgorithmAndEncryptionMethod_ShouldEncryptPayload()
            throws Exception {

        String encryptedPayload = JWEUtilsForPartners.jweEncrypt(
                JWEAlgorithm.RSA_OAEP_256,
                EncryptionMethod.A256GCM,
                publicKey,
                PAYLOAD);

        assertNotNull(encryptedPayload);

        String decryptedPayload = JWEUtilsForPartners.jweDecrypt(
                privateKey, encryptedPayload);

        assertEquals(PAYLOAD, decryptedPayload);
    }

    @Test
    void jweDecrypt_ValidEncryptedPayload_ShouldReturnOriginalPayload()
            throws Exception {

        String encryptedPayload = JWEUtilsForPartners.jweEncrypt(
                JWEAlgorithm.RSA_OAEP_256,
                EncryptionMethod.A256GCM,
                publicKey,
                PAYLOAD);

        assertEquals(
                PAYLOAD,
                JWEUtilsForPartners.jweDecrypt(privateKey, encryptedPayload));
    }

    @Test
    void jwSign_ValidPayload_ShouldGenerateSignedPayload()
            throws Exception {

        String signedPayload = JWEUtilsForPartners.jwSign(
                privateKey,
                PAYLOAD,
                Collections.emptyMap());

        assertNotNull(signedPayload);
        assertFalse(signedPayload.isEmpty());

        JWVerifyObject result = JWEUtilsForPartners.jwSignatureVerify(
                publicKey, signedPayload);

        assertNotNull(result);
        assertTrue(result.isSignatureValid());
        assertEquals(PAYLOAD, result.getPayloadAfterVerification());
    }

    @Test
    void jwSign_EmptyPayload_ShouldGenerateSignedPayload()
            throws Exception {

        Map<String, Object> customParams = new HashMap<>();
        customParams.put("custom-field", "test-value");

        String signedPayload = JWEUtilsForPartners.jwSign(
                privateKey,
                "",
                customParams);

        assertNotNull(signedPayload);

        JWVerifyObject result = JWEUtilsForPartners.jwSignatureVerify(
                publicKey, signedPayload);

        assertNotNull(result);
        assertTrue(result.isSignatureValid());
        assertEquals("", result.getPayloadAfterVerification());
    }

    @Test
    void jwSignatureVerify_InvalidPublicKey_ShouldReturnFalse()
            throws Exception {

        String signedPayload = JWEUtilsForPartners.jwSign(
                privateKey,
                PAYLOAD,
                Collections.emptyMap());

        JWVerifyObject result = JWEUtilsForPartners.jwSignatureVerify(
                anotherPublicKey, signedPayload);

        assertNotNull(result);
        assertFalse(result.isSignatureValid());
        assertNull(result.getPayloadAfterVerification());
    }

    @Test
    void jweEncryptAndSign_ValidKeys_ShouldReturnSignedEncryptedPayload()
            throws Exception {

        String result = JWEUtilsForPartners.jweEncryptAndSign(
                publicKey,
                privateKey,
                PAYLOAD,
                Collections.emptyMap());

        assertNotNull(result);
        assertFalse(result.isEmpty());

        JWVerifyObject verificationResult =
                JWEUtilsForPartners.jwSignatureVerify(publicKey, result);

        assertNotNull(verificationResult);
        assertTrue(verificationResult.isSignatureValid());
    }

    @Test
    void jweVerifyAndDecrypt_ValidPayload_ShouldReturnOriginalPayload()
            throws Exception {

        String encryptedAndSignedPayload =
                JWEUtilsForPartners.jweEncryptAndSign(
                        publicKey,
                        privateKey,
                        PAYLOAD,
                        Collections.emptyMap());

        String result = JWEUtilsForPartners.jweVerifyAndDecrypt(
                publicKey,
                privateKey,
                encryptedAndSignedPayload);

        assertEquals(PAYLOAD, result);
    }

    @Test
    void jweVerifyAndDecrypt_InvalidSignature_ShouldReturnNull()
            throws Exception {

        String encryptedAndSignedPayload =
                JWEUtilsForPartners.jweEncryptAndSign(
                        publicKey,
                        privateKey,
                        PAYLOAD,
                        Collections.emptyMap());

        String result = JWEUtilsForPartners.jweVerifyAndDecrypt(
                anotherPublicKey,
                privateKey,
                encryptedAndSignedPayload);

        assertNull(result);
    }

    @Test
    void jweVerifyAndDecrypt_InvalidSigningKey_ShouldNotDecrypt()
            throws Exception {

        String encryptedAndSignedPayload =
                JWEUtilsForPartners.jweEncryptAndSign(
                        publicKey,
                        privateKey,
                        PAYLOAD,
                        Collections.emptyMap());

        String result = JWEUtilsForPartners.jweVerifyAndDecrypt(
                anotherPublicKey,
                privateKey,
                encryptedAndSignedPayload);

        assertNull(result);
    }

    @Test
    void jweDecrypt_InvalidEncryptedPayload_ShouldThrowException() {
        org.junit.jupiter.api.Assertions.assertThrows(
                java.text.ParseException.class,
                () -> JWEUtilsForPartners.jweDecrypt(
                        privateKey, "invalid-payload"));
    }

    @Test
    void jwSignatureVerify_InvalidSignedPayload_ShouldThrowException() {
        org.junit.jupiter.api.Assertions.assertThrows(
                java.text.ParseException.class,
                () -> JWEUtilsForPartners.jwSignatureVerify(
                        publicKey, "invalid-payload"));
    }
}
