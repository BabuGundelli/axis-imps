
package olivecrypto.imps.cc.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

import org.junit.jupiter.api.Test;

class CreditCardUtilTest {

	// ================================================
	// getMaskedAccount()
	// ================================================

	@Test
	void getMaskedAccount_accountPresent() {
		String result = CreditCardUtil.getMaskedAccount("Account number: 1234567890123456", "1234567890123456");

		assertEquals("Account number: XXXXXXXXXXXX3456", result);
	}

	@Test
	void getMaskedAccount_accountNotPresent() {
		String result = CreditCardUtil.getMaskedAccount("Account number: 1234567890", "9876543210");

		assertEquals("Account number: 1234567890", result);
	}

	@Test
	void getMaskedAccount_multipleOccurrences() {
		String accountNumber = "1234567890123456";

		String result = CreditCardUtil.getMaskedAccount(accountNumber + " " + accountNumber, accountNumber);

		assertEquals("XXXXXXXXXXXX3456 XXXXXXXXXXXX3456", result);
	}

	@Test
	void getMaskedAccount_emptyRequest() {
		String result = CreditCardUtil.getMaskedAccount("", "1234567890");

		assertEquals("", result);
	}

	@Test
	void getMaskedAccount_emptyAccountNumber() {
		assertThrows(StringIndexOutOfBoundsException.class, () -> CreditCardUtil.getMaskedAccount("TEST", ""));
	}

	@Test
	void getMaskedAccount_shortAccountNumber() {
		assertThrows(StringIndexOutOfBoundsException.class, () -> CreditCardUtil.getMaskedAccount("123", "123"));
	}

	@Test
	void getMaskedAccount_nullRequest() {
		assertThrows(NullPointerException.class, () -> CreditCardUtil.getMaskedAccount(null, "1234567890"));
	}

	@Test
	void getMaskedAccount_nullAccountNumber() {
		assertThrows(NullPointerException.class, () -> CreditCardUtil.getMaskedAccount("1234567890", null));
	}

	// ================================================
	// checkSumGeneration()
	// ================================================

	@Test
	void checkSumGeneration_validInput() {
		String result = CreditCardUtil.checkSumGeneration("3456", "9876543210", "test-secret-key");

		assertNotNull(result);
		assertFalse(result.isEmpty());
	}

	@Test
	void checkSumGeneration_sameInputSameChecksum() {
		String first = CreditCardUtil.checkSumGeneration("3456", "9876543210", "test-secret-key");

		String second = CreditCardUtil.checkSumGeneration("3456", "9876543210", "test-secret-key");

		assertEquals(first, second);
	}

	@Test
	void checkSumGeneration_differentInput() {
		String first = CreditCardUtil.checkSumGeneration("3456", "9876543210", "test-secret-key");

		String second = CreditCardUtil.checkSumGeneration("7890", "9876543210", "test-secret-key");

		assertNotEquals(first, second);
	}

	@Test
	void checkSumGeneration_nullChecksumKey() {
		String result = CreditCardUtil.checkSumGeneration("3456", "9876543210", null);

		assertEquals("", result);
	}

	// ================================================
	// hmacDigest()
	// ================================================

	@Test
	void hmacDigest_validInput() {
		String result = CreditCardUtil.hmacDigest("34569876543210", "test-secret-key");

		assertNotNull(result);
		assertFalse(result.isEmpty());
	}

	@Test
	void hmacDigest_sameInputSameResult() {
		String first = CreditCardUtil.hmacDigest("TESTDATA", "SECRET");

		String second = CreditCardUtil.hmacDigest("TESTDATA", "SECRET");

		assertEquals(first, second);
	}

	@Test
	void hmacDigest_differentKey() {
		String first = CreditCardUtil.hmacDigest("TESTDATA", "SECRET1");

		String second = CreditCardUtil.hmacDigest("TESTDATA", "SECRET2");

		assertNotEquals(first, second);
	}

	@Test
	void hmacDigest_nullAppend() {
		String result = CreditCardUtil.hmacDigest(null, "SECRET");

		assertNull(result);
	}

	@Test
	void hmacDigest_nullKey() {
		assertThrows(NullPointerException.class, () -> CreditCardUtil.hmacDigest("TESTDATA", null));
	}

	// ================================================
	// getPublicKey()
	// ================================================

	@Test
	void getPublicKey_validKey() throws Exception {
		Field field = CreditCardUtil.class.getDeclaredField("publicKey1");
		field.setAccessible(true);

		String base64PublicKey = (String) field.get(null);

		PublicKey result = CreditCardUtil.getPublicKey(base64PublicKey);

		assertNotNull(result);
		assertEquals("RSA", result.getAlgorithm());
	}

	@Test
	void getPublicKey_invalidKeySpec() {
		String invalidKey = Base64.getEncoder().encodeToString(new byte[] { 1, 2, 3, 4 });

		PublicKey result = CreditCardUtil.getPublicKey(invalidKey);

		assertNull(result);
	}

	// ================================================
	// getPrivateKey()
	// ================================================
	@Test
	void getPrivateKey_validKey() throws Exception {
		Field field = CreditCardUtil.class.getDeclaredField("privateKey");
		field.setAccessible(true);

		String base64PrivateKey = (String) field.get(null);

		PrivateKey result = CreditCardUtil.getPrivateKey(base64PrivateKey);

		assertNotNull(result);
		assertEquals("RSA", result.getAlgorithm());
	}

	@Test
	void getPrivateKey_invalidKeySpec() {
		String invalidKey = Base64.getEncoder().encodeToString(new byte[] { 1, 2, 3, 4 });

		PrivateKey result = CreditCardUtil.getPrivateKey(invalidKey);

		assertNull(result);
	}

	// ================================================
	// RSA encrypt() and decrypt()
	// ================================================

	@Test
	void encrypt_decrypt_validInput() throws Exception {
		String cardNumber = "1234567890123456";

		byte[] encrypted = CreditCardUtil.encrypt(cardNumber, null);

		assertNotNull(encrypted);
		assertNotEquals(0, encrypted.length);

		String encryptedBase64 = Base64.getEncoder().encodeToString(encrypted);

		String decrypted = CreditCardUtil.decrypt(encryptedBase64, null);

		assertEquals(cardNumber, decrypted);
	}

	@Test
	void encrypt_decrypt_withExplicitKeys() throws Exception {
		Field publicField = CreditCardUtil.class.getDeclaredField("publicKey1");
		publicField.setAccessible(true);
		String base64PublicKey = (String) publicField.get(null);

		Field privateField = CreditCardUtil.class.getDeclaredField("privateKey");
		privateField.setAccessible(true);
		String base64PrivateKey = (String) privateField.get(null);

		PublicKey publicKey = CreditCardUtil.getPublicKey(base64PublicKey);
		PrivateKey privateKey = CreditCardUtil.getPrivateKey(base64PrivateKey);

		assertNotNull(publicKey);
		assertNotNull(privateKey);

		String cardNumber = "9876543210123456";

		byte[] encrypted = CreditCardUtil.encrypt(cardNumber, base64PublicKey);
		String decrypted = CreditCardUtil.decrypt(encrypted, privateKey);

		assertEquals(cardNumber, decrypted);
	}

	@Test
	void encrypt_nullPublicKeyUsesDefaultKey() throws Exception {
		byte[] result = CreditCardUtil.encrypt("1234567890", null);

		assertNotNull(result);
		assertTrue(result.length > 0);
	}

	@Test
	void decrypt_invalidEncryptedData() throws Exception {
		Field field = CreditCardUtil.class.getDeclaredField("privateKey");
		field.setAccessible(true);

		String base64PrivateKey = (String) field.get(null);
		PrivateKey privateKey = CreditCardUtil.getPrivateKey(base64PrivateKey);

		assertNotNull(privateKey);

		assertThrows(GeneralSecurityException.class, () -> CreditCardUtil.decrypt(new byte[] { 1, 2, 3 }, privateKey));
	}

	@Test
	void decrypt_stringWithDefaultPrivateKey() throws Exception {
		String original = "1234567890123456";

		byte[] encrypted = CreditCardUtil.encrypt(original, null);

		String encoded = Base64.getEncoder().encodeToString(encrypted);

		String decrypted = CreditCardUtil.decrypt(encoded, null);

		assertEquals(original, decrypted);
	}

	@Test
	void decrypt_stringInvalidBase64() {
		assertThrows(IllegalArgumentException.class, () -> CreditCardUtil.decrypt("INVALID_BASE64", null));
	}

	// ================================================
	// encryptAES128()
	// ================================================

	@Test
	void encryptAES128_validInput() {
		String result = CreditCardUtil.encryptAES128("1234567890123456", "test-password");

		assertNotNull(result);
		assertFalse(result.isEmpty());
		assertFalse(result.startsWith("ER001"));
	}

	@Test
	void encryptAES128_emptyInput() {
		String result = CreditCardUtil.encryptAES128("", "test-password");

		assertNotNull(result);
		assertFalse(result.startsWith("ER001"));
	}

	@Test
	void encryptAES128_sameInputDifferentCipherText() {
		String first = CreditCardUtil.encryptAES128("1234567890123456", "test-password");

		String second = CreditCardUtil.encryptAES128("1234567890123456", "test-password");

		assertNotEquals(first, second);
	}

	@Test
	void encryptAES128_nullPassword() {
		assertThrows(NullPointerException.class, () -> CreditCardUtil.encryptAES128("1234567890123456", null));
	}

	// ================================================
	// decryptAES128()
	// ================================================

	@Test
	void decryptAES128_validInput() {
		String original = "1234567890123456";

		String encrypted = CreditCardUtil.encryptAES128(original, "test-password");

		String decrypted = CreditCardUtil.decryptAES128(encrypted, "test-password");

		assertEquals(original, decrypted);
	}

	@Test
	void decryptAES128_emptyInput() {
		String encrypted = CreditCardUtil.encryptAES128("", "test-password");

		String decrypted = CreditCardUtil.decryptAES128(encrypted, "test-password");

		assertEquals("", decrypted);
	}

	@Test
	void decryptAES128_wrongPassword() {
		String encrypted = CreditCardUtil.encryptAES128("1234567890123456", "correct-password");

		assertThrows(NullPointerException.class, () -> CreditCardUtil.decryptAES128(encrypted, "wrong-password"));
	}

	@Test
	void decryptAES128_invalidEncryptedData() {
		assertThrows(RuntimeException.class, () -> CreditCardUtil.decryptAES128("INVALID", "test-password"));
	}

	@Test
	void decryptAES128_nullPassword() {
		String encrypted = CreditCardUtil.encryptAES128("1234567890123456", "test-password");

		assertThrows(NullPointerException.class, () -> CreditCardUtil.decryptAES128(encrypted, null));
	}

	@Test
	void decryptAES128_nullEncryptedText() {
		assertThrows(NullPointerException.class, () -> CreditCardUtil.decryptAES128(null, "test-password"));
	}

	@Test
	void hmacDigest_withSpaces() {

		String actual = CreditCardUtil.hmacDigest("TESTDATA", "test secret key");

		String expected = CreditCardUtil.hmacDigest("TESTDATA", "testsecretkey");

		assertEquals(expected, actual);
	}

	@Test
	void hmacDigest_withPublicKeyHeaders() {

		String actual = CreditCardUtil.hmacDigest("TESTDATA",
				"-----BEGIN PUBLIC KEY-----\\ntest-secret-key\\n-----END PUBLIC KEY-----");

		String expected = CreditCardUtil.hmacDigest("TESTDATA",
				"-----BEGIN PUBLIC KEY-----\\ntest-secret-key\\n-----END PUBLIC KEY-----");

		assertEquals(expected, actual);
	}

	@Test
	void hmacDigest_withNewLines() {

		String actual = CreditCardUtil.hmacDigest("TESTDATA",
				"-----BEGIN PUBLIC KEY-----\\ntest-secret-key\\n-----END PUBLIC KEY-----");

		assertNotNull(actual);
	}

	@Test
	void hmacDigest_withCarriageReturn() {

		String actual = CreditCardUtil.hmacDigest("TESTDATA",
				"-----BEGIN PUBLIC KEY-----\\r\\ntest-secret-key\\r\\n-----END PUBLIC KEY-----");

		assertNotNull(actual);
	}
}
