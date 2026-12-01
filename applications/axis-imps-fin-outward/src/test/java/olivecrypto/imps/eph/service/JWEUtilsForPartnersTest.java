
package olivecrypto.imps.eph.service;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Security;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.event.annotation.BeforeTestClass;

import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jose.Payload;

import olivecrypto.imps.util.JWEUtilsForPartners;
import olivecrypto.imps.util.JWVerifyObject;
@ExtendWith(MockitoExtension.class)
public class JWEUtilsForPartnersTest {

    private RSAPrivateKey privateKey;
    private RSAPublicKey publicKey;
    private String testPayload = "Test payload";
    
     @BeforeEach
    public void setUp() throws Exception {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048);
        KeyPair keyPair = keyGen.generateKeyPair();
        privateKey = (RSAPrivateKey) keyPair.getPrivate();
        publicKey = (RSAPublicKey) keyPair.getPublic();
    }

    @Test
    public void testJweEncryptAndDecrypt() throws Exception {
        String encrypted = JWEUtilsForPartners.jweEncrypt(
                JWEAlgorithm.RSA_OAEP_256, 
                EncryptionMethod.A128GCM, 
                publicKey, 
                testPayload
        );
        String decrypted = JWEUtilsForPartners.jweDecrypt(privateKey, encrypted);
        assertEquals(testPayload, decrypted);
    }

    @Test
    public void testJwSignAndVerify() throws Exception {
        Map<String, Object> headers = new HashMap();
        headers.put("channel", "GG");
        String signed = JWEUtilsForPartners.jwSign(privateKey, testPayload, headers);
        assertNotNull(signed);

        JWVerifyObject verifyObj = JWEUtilsForPartners.jwSignatureVerify(publicKey, signed);
        assertTrue(verifyObj.isSignatureValid());
        assertEquals(testPayload, verifyObj.getPayloadAfterVerification());
    }

    @Test
    public void testFullEncryptSignVerifyDecrypt() throws Exception {
        Map<String, Object> headers = new HashMap<>();
        headers.put("channel", "GG");

        // Encrypt and Sign
        String encryptedSigned = JWEUtilsForPartners.jweEncryptAndSign(
                publicKey, 
                privateKey, 
                testPayload, 
                headers
        );

        // Verify and Decrypt
        String decrypted = JWEUtilsForPartners.jweVerifyAndDecrypt(
                publicKey, 
                privateKey, 
                encryptedSigned
        );

        assertEquals(testPayload, decrypted);
    }
}