
package olivecrypto.imps.util;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Base64;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.data.service.PropertyService;

@ExtendWith(MockitoExtension.class)
class JWEMainClientTest {

	@Mock
	private PropertyService propertyService;

	@TempDir
	Path tempDir;

	private JWEMainClient jweMainClient;

	private KeyPair keyPair;

	private String privateKeyPEM;

	private String publicKeyPEM;

	private Path privateKeyPath;

	private Path publicKeyPath;

	@BeforeEach
	void setUp() throws Exception {

		jweMainClient = new JWEMainClient();

		ReflectionTestUtils.setField(jweMainClient, "propertyService", propertyService);

		KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
		generator.initialize(2048);
		keyPair = generator.generateKeyPair();

		privateKeyPEM = toPem("PRIVATE KEY", keyPair.getPrivate().getEncoded());

		publicKeyPEM = toPem("PUBLIC KEY", keyPair.getPublic().getEncoded());

		privateKeyPath = tempDir.resolve("private-key.pem");
		publicKeyPath = tempDir.resolve("public-key.pem");

		Files.writeString(privateKeyPath, privateKeyPEM);
		Files.writeString(publicKeyPath, publicKeyPEM);

		ReflectionTestUtils.setField(jweMainClient, "privateKeyPEMPath", privateKeyPath.toString());

		ReflectionTestUtils.setField(jweMainClient, "publicKeyPEMPath", publicKeyPath.toString());
	}

	private String toPem(String type, byte[] encodedKey) {

		return "-----BEGIN " + type + "-----\n" + Base64.getEncoder().encodeToString(encodedKey) + "\n-----END " + type
				+ "-----";
	}

	@Test
	void testInit() throws Exception {

		Object privateProperty = createPropertyMock(privateKeyPath.toString());
		Object publicProperty = createPropertyMock(publicKeyPath.toString());

		doReturn(privateProperty).when(propertyService).findBySourceAndPropertyName("gps.api.encryption",
				"private.key");

		doReturn(publicProperty).when(propertyService).findBySourceAndPropertyName("gps.api.encryption", "public.key");

		jweMainClient.init();

		assertEquals(privateKeyPath.toString(), ReflectionTestUtils.getField(jweMainClient, "privateKeyPEMPath"));

		assertEquals(publicKeyPath.toString(), ReflectionTestUtils.getField(jweMainClient, "publicKeyPEMPath"));

		verify(propertyService, times(1)).findBySourceAndPropertyName("gps.api.encryption", "private.key");

		verify(propertyService, times(1)).findBySourceAndPropertyName("gps.api.encryption", "public.key");
	}

	private Object createPropertyMock(String propertyValue) throws Exception {

		Method propertyMethod = PropertyService.class.getMethod("findBySourceAndPropertyName", String.class,
				String.class);

		Class<?> propertyType = propertyMethod.getReturnType();

		Object propertyMock = mock(propertyType);

		Method getter = propertyType.getMethod("getPropertyValue");

		when(getter.invoke(propertyMock)).thenReturn(propertyValue);

		return propertyMock;
	}

	@Test
	void testGetRSAPrivateKey_Success() throws Exception {

		RSAPrivateKey result = jweMainClient.getRSAPrivateKey(privateKeyPEM);

		assertNotNull(result);
		assertEquals(((RSAPrivateKey) keyPair.getPrivate()).getModulus(), result.getModulus());
	}

	@Test
	void testGetRSAPrivateKey_InvalidBase64() {

		String invalidPEM = "-----BEGIN PRIVATE KEY-----\n" + "INVALID@@@KEY\n" + "-----END PRIVATE KEY-----";

		assertThrows(IllegalArgumentException.class, () -> jweMainClient.getRSAPrivateKey(invalidPEM));
	}

	@Test
	void testGetRSAPrivateKey_InvalidKeySpec() {

		String invalidPEM = toPem("PRIVATE KEY", "invalid".getBytes(StandardCharsets.UTF_8));

		assertThrows(java.security.spec.InvalidKeySpecException.class,
				() -> jweMainClient.getRSAPrivateKey(invalidPEM));
	}

	@Test
	void testGetRSAPublicKey_Success() throws Exception {

		RSAPublicKey result = jweMainClient.getRSAPublicKey(publicKeyPEM);

		assertNotNull(result);
		assertEquals(((RSAPublicKey) keyPair.getPublic()).getModulus(), result.getModulus());
	}

	@Test
	void testGetRSAPublicKey_InvalidBase64() {

		String invalidPEM = "-----BEGIN PUBLIC KEY-----\n" + "INVALID@@@KEY\n" + "-----END PUBLIC KEY-----";

		assertThrows(IllegalArgumentException.class, () -> jweMainClient.getRSAPublicKey(invalidPEM));
	}

	@Test
	void testGetRSAPublicKey_InvalidKeySpec() {

		String invalidPEM = toPem("PUBLIC KEY", "invalid".getBytes(StandardCharsets.UTF_8));

		assertThrows(java.security.spec.InvalidKeySpecException.class, () -> jweMainClient.getRSAPublicKey(invalidPEM));
	}

	@Test
	void testEncryptSoapRequest_Success() throws Exception {

		String plainRequest = "<Request>Test</Request>";
		String encryptedResponse = "encrypted-payload";

		try (MockedStatic<JWEUtilsForPartners> mockedJWE = mockStatic(JWEUtilsForPartners.class)) {

			mockedJWE.when(() -> JWEUtilsForPartners.jweEncryptAndSign(any(RSAPublicKey.class),
					any(RSAPrivateKey.class), eq(plainRequest), anyMap())).thenReturn(encryptedResponse);

			String result = jweMainClient.encryptSoapRequest(plainRequest);

			assertEquals(encryptedResponse, result);

			mockedJWE.verify(
					() -> JWEUtilsForPartners.jweEncryptAndSign(any(RSAPublicKey.class), any(RSAPrivateKey.class),
							eq(plainRequest), argThat((Map<String, Object> map) -> "GG".equals(map.get("channel")))));
		}
	}

	@Test
	void testDecryptSoapResp_Success() throws Exception {

		String encryptedRequest = "encrypted-payload";
		String decryptedResponse = "<Response>Success</Response>";

		try (MockedStatic<JWEUtilsForPartners> mockedJWE = mockStatic(JWEUtilsForPartners.class)) {

			mockedJWE.when(() -> JWEUtilsForPartners.jweVerifyAndDecrypt(any(RSAPublicKey.class),
					any(RSAPrivateKey.class), eq(encryptedRequest))).thenReturn(decryptedResponse);

			String result = jweMainClient.decryptSoapResp(encryptedRequest);

			assertEquals(decryptedResponse, result);

			mockedJWE.verify(() -> JWEUtilsForPartners.jweVerifyAndDecrypt(any(RSAPublicKey.class),
					any(RSAPrivateKey.class), eq(encryptedRequest)));
		}
	}

	@Test
	void testEncryptSoapRequest_PrivateKeyFileNotFound() {

		ReflectionTestUtils.setField(jweMainClient, "privateKeyPEMPath",
				tempDir.resolve("missing-private.pem").toString());

		assertThrows(IOException.class, () -> jweMainClient.encryptSoapRequest("<Request/>"));
	}

	@Test
	void testEncryptSoapRequest_PublicKeyFileNotFound() {

		ReflectionTestUtils.setField(jweMainClient, "publicKeyPEMPath",
				tempDir.resolve("missing-public.pem").toString());

		assertThrows(IOException.class, () -> jweMainClient.encryptSoapRequest("<Request/>"));
	}

	@Test
	void testDecryptSoapResp_PrivateKeyFileNotFound() {

		ReflectionTestUtils.setField(jweMainClient, "privateKeyPEMPath",
				tempDir.resolve("missing-private.pem").toString());

		assertThrows(IOException.class, () -> jweMainClient.decryptSoapResp("encrypted-payload"));
	}

	@Test
	void testDecryptSoapResp_PublicKeyFileNotFound() {

		ReflectionTestUtils.setField(jweMainClient, "publicKeyPEMPath",
				tempDir.resolve("missing-public.pem").toString());

		assertThrows(IOException.class, () -> jweMainClient.decryptSoapResp("encrypted-payload"));
	}

	@Test
	void testEncryptSoapRequest_InvalidPrivateKey() throws Exception {

		Files.writeString(privateKeyPath, "INVALID PRIVATE KEY");

		assertThrows(Exception.class, () -> jweMainClient.encryptSoapRequest("<Request/>"));
	}

	@Test
	void testDecryptSoapResp_InvalidPublicKey() throws Exception {

		Files.writeString(publicKeyPath, "INVALID PUBLIC KEY");

		assertThrows(Exception.class, () -> jweMainClient.decryptSoapResp("encrypted-payload"));
	}
}
