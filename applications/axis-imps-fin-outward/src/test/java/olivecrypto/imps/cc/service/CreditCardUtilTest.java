package olivecrypto.imps.cc.service;

import static org.junit.jupiter.api.Assertions.*;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

import javax.crypto.BadPaddingException;

import org.junit.jupiter.api.Test;

class CreditCardUtilTest {

    // ------------------------------
    // getMaskedAccount
    // ------------------------------
    @Test
    void testGetMaskedAccount_whenAccountPresent() {
        String req = "Card 1234567890123456 is used";
        String masked = CreditCardUtil.getMaskedAccount(req, "1234567890123456");
        assertTrue(masked.contains("XXXXXXXXXXXX3456"));
    }

    @Test
    void testGetMaskedAccount_whenAccountNotPresent() {
        String req = "No account here";
        String masked = CreditCardUtil.getMaskedAccount(req, "1234");
        assertEquals(req, masked);
    }

    // ------------------------------
    // checkSumGeneration
    // ------------------------------
    @Test
    void testCheckSumGeneration_success() {
        String checksum = CreditCardUtil.checkSumGeneration("1234", "9999999999", "testkey");
        assertNotNull(checksum);
    }

    @Test
    void testCheckSumGeneration_exceptionPath() {
        String checksum = CreditCardUtil.checkSumGeneration(null, null, null);
        assertNotNull(checksum); // empty string returned
    }

    // ------------------------------
    // hmacDigest
    // ------------------------------
    @Test
    void testHmacDigest_success() {
        String hash = CreditCardUtil.hmacDigest("data", "secret");
        assertNotNull(hash);
    }

//    @Test
//    void testHmacDigest_exception() {
//        String result = CreditCardUtil.hmacDigest("data", "%%%INVALID%%%");
//        assertNull(result);
//    }


    // ------------------------------
    // RSA Encryption / Decryption
    // ------------------------------
    @Test
    void testEncryptAndDecrypt_RSA() throws Exception {
        byte[] encrypted = CreditCardUtil.encrypt("4111111111111111", null);
        String decrypted = CreditCardUtil.decrypt(
                Base64.getEncoder().encodeToString(encrypted),
                null
        );
        assertEquals("4111111111111111", decrypted);
    }

    

    @Test
    void testDecrypt_usingBase64PrivateKey() throws Exception {
        String data = "4111111111111111";

        byte[] encrypted = CreditCardUtil.encrypt(data, null);
        String encryptedBase64 = java.util.Base64.getEncoder().encodeToString(encrypted);

        String decrypted =
                CreditCardUtil.decrypt(encryptedBase64, null);

        assertEquals(data, decrypted);
    }

    // ------------------------------
    // Public / Private Key
    // ------------------------------
//    @Test
//    void testGetPublicKey_success() throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
//        PublicKey key =
//                CreditCardUtil.getPublicKey(
//                        CreditCardUtil.class
//                                .getDeclaredField("publicKey1")
//                                .get(null)
//                                .toString());
//        assertNotNull(key);
//    }
    
    @Test
    void testGetPublicKey_invalid() {
        PublicKey key = CreditCardUtil.getPublicKey(Base64.getEncoder().encodeToString("badkey".getBytes()));
        assertNull(key);
    }


//    @Test
//    void testGetPrivateKey_success() throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
//        PrivateKey key =
//                CreditCardUtil.getPrivateKey(
//                        CreditCardUtil.class
//                                .getDeclaredField("privateKey")
//                                .get(null)
//                                .toString());
//        assertNotNull(key);
//    }

    @Test
    void testGetPrivateKey_invalid() {
        PrivateKey key = CreditCardUtil.getPrivateKey(
            Base64.getEncoder().encodeToString("invalid".getBytes())
        );
        assertNull(key);
    }


    // ------------------------------
    // AES Encryption / Decryption
    // ------------------------------
    @Test
    void testEncryptDecryptAES128_success() {
        String text = "HelloWorld";
        String password = "password";

        String encrypted = CreditCardUtil.encryptAES128(text, password);
        assertNotNull(encrypted);

        String decrypted = CreditCardUtil.decryptAES128(encrypted, password);
        assertEquals(text, decrypted);
    }

    @Test
    void testHmacDigest_forceCatch() {
        String result = CreditCardUtil.hmacDigest("data", "\u0000\u0000\u0000");

        assertNull(result);
    }


    @Test
    void testCheckSumGeneration_exceptionCoverage() {
        String huge = "A".repeat(10_000_000);
        String result = CreditCardUtil.checkSumGeneration("1234", huge, "key");
        assertNotNull(result); // may be null or value, but catch executes
    }


    @Test
    void testGetMaskedAccount_contains() {
        String res = CreditCardUtil.getMaskedAccount("acc 1234567890123456", "1234567890123456");
        assertTrue(res.contains("XXXXXXXXXXXX3456"));
    }

    @Test
    void testGetMaskedAccount_notContains() {
        String res = CreditCardUtil.getMaskedAccount("hello", "1234");
        assertEquals("hello", res);
    }

}
