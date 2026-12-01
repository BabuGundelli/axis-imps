package olivecrypto.imps.util;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Base64;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.exception.IMPSException;

public class AESCryptoUtilTest {

	private static final String ALGORITHM = "AES/GCM/NoPadding";
	private static final String KEY = "12345678901234567890123456789012";

	@Test
	void testEncryptAndDecryptSuccessfully() throws IMPSException {
		String input = "Bhargav IMPS CSS API encryption";

		String encrypted = AESCryptoUtil.encryptAES(input, KEY, ALGORITHM);
		String decrypted = AESCryptoUtil.decryptAES(encrypted, KEY, ALGORITHM);

		assertNotNull(encrypted);
		assertFalse(encrypted.isEmpty());
		assertEquals(input, decrypted);
	}

	@Test
	void testEncryptGeneratesDifferentCiphertextForSameInput() throws IMPSException {
		String input = "Test encryption";

		String encrypted1 = AESCryptoUtil.encryptAES(input, KEY, ALGORITHM);
		String encrypted2 = AESCryptoUtil.encryptAES(input, KEY, ALGORITHM);

		assertNotEquals(encrypted1, encrypted2);
	}

	@Test
	void testEncryptEmptyString() throws IMPSException {
		String encrypted = AESCryptoUtil.encryptAES("", KEY, ALGORITHM);

		assertNotNull(encrypted);
		assertEquals("", AESCryptoUtil.decryptAES(encrypted, KEY, ALGORITHM));
	}

	@Test
	void testEncryptNullInput() {
		assertThrows(IMPSException.class, () -> AESCryptoUtil.encryptAES(null, KEY, ALGORITHM));
	}

	@Test
	void testEncryptWithShortKey() {
		assertThrows(IMPSException.class, () -> AESCryptoUtil.encryptAES("Test", "shortKey", ALGORITHM));
	}

	@Test
	void testDecryptWithShortKey() throws IMPSException {
		String encrypted = AESCryptoUtil.encryptAES("Test", KEY, ALGORITHM);

		assertThrows(IMPSException.class, () -> AESCryptoUtil.decryptAES(encrypted, "shortKey", ALGORITHM));
	}

	@Test
	void testDecryptWithInvalidBase64() {
		assertThrows(IMPSException.class, () -> AESCryptoUtil.decryptAES("%%%invalid%%%", KEY, ALGORITHM));
	}

	@Test
	void testDecryptWithTamperedCiphertext() throws IMPSException {
		String encrypted = AESCryptoUtil.encryptAES("Sensitive data", KEY, ALGORITHM);

		byte[] decoded = Base64.getDecoder().decode(encrypted);
		decoded[decoded.length - 1] ^= 1;
		String tampered = Base64.getEncoder().encodeToString(decoded);

		assertThrows(IMPSException.class, () -> AESCryptoUtil.decryptAES(tampered, KEY, ALGORITHM));
	}

	@Test
	void testDecryptWithWrongKey() throws IMPSException {
		String encrypted = AESCryptoUtil.encryptAES("Test data", KEY, ALGORITHM);
		String wrongKey = "abcdefghijklmnopqrstuvwx12345678";

		assertThrows(IMPSException.class, () -> AESCryptoUtil.decryptAES(encrypted, wrongKey, ALGORITHM));
	}

	@Test
	void testEncryptWithInvalidAlgorithm() {
		assertThrows(IMPSException.class, () -> AESCryptoUtil.encryptAES("Test", KEY, "INVALID/ALGORITHM"));
	}

	@Test
	void testDecryptWithInvalidAlgorithm() throws IMPSException {
		String encrypted = AESCryptoUtil.encryptAES("Test", KEY, ALGORITHM);

		assertThrows(IMPSException.class, () -> AESCryptoUtil.decryptAES(encrypted, KEY, "INVALID/ALGORITHM"));
	}

	@Test
	void testDecryptWithShortEncryptedData() {
		String shortData = Base64.getEncoder().encodeToString(new byte[] { 1, 2, 3, 4 });

		assertThrows(IMPSException.class, () -> AESCryptoUtil.decryptAES(shortData, KEY, ALGORITHM));
	}

	@Test
	void testEncryptAndDecryptUnicodeText() throws IMPSException {
		String input = "IMPS 1000 – Encryption";

		String encrypted = AESCryptoUtil.encryptAES(input, KEY, ALGORITHM);
		String decrypted = AESCryptoUtil.decryptAES(encrypted, KEY, ALGORITHM);

		assertEquals(input, decrypted);
	}
}
