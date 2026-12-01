package olivecrypto.imps.eph.service;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.PropertyConfiguration;
import olivecrypto.imps.util.JWEMainClient;

@ExtendWith(MockitoExtension.class)
class JWEMainClientTest {

    private static final String SOURCE = "gps.api.encryption";
    private static final String PRIVATE_KEY_PROPERTY = "private.key";
    private static final String PUBLIC_KEY_PROPERTY = "public.key";

    @Mock
    private PropertyService propertyService;

    @InjectMocks
    private JWEMainClient jweMainClient;

    @TempDir
    private Path tempDir;

    private RSAPrivateKey privateKey;
    private RSAPublicKey publicKey;

    private Path privateKeyPath;
    private Path publicKeyPath;

    private String privateKeyPEM;
    private String publicKeyPEM;

    @BeforeEach
    void setUp() throws Exception {

        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(2048);

        KeyPair keyPair = keyPairGenerator.generateKeyPair();

        privateKey = (RSAPrivateKey) keyPair.getPrivate();
        publicKey = (RSAPublicKey) keyPair.getPublic();

        privateKeyPEM = convertToPEM(
                privateKey.getEncoded(), "PRIVATE");

        publicKeyPEM = convertToPEM(
                publicKey.getEncoded(), "PUBLIC");

        privateKeyPath = tempDir.resolve("private-key.pem");
        publicKeyPath = tempDir.resolve("public-key.pem");

        Files.writeString(privateKeyPath, privateKeyPEM);
        Files.writeString(publicKeyPath, publicKeyPEM);

        when(propertyService.findBySourceAndPropertyName(
                SOURCE, PRIVATE_KEY_PROPERTY))
                .thenReturn(createProperty(privateKeyPath.toString()));

        when(propertyService.findBySourceAndPropertyName(
                SOURCE, PUBLIC_KEY_PROPERTY))
                .thenReturn(createProperty(publicKeyPath.toString()));

        // Mockito does not automatically invoke @PostConstruct.
        jweMainClient.init();
    }

    @Test
    void testGetRSAPrivateKey() throws Exception {

        RSAPrivateKey result =
                jweMainClient.getRSAPrivateKey(privateKeyPEM);

        assertNotNull(result);
        assertEquals(privateKey.getModulus(), result.getModulus());
    }

    @Test
    void testGetRSAPublicKey() throws Exception {

        RSAPublicKey result =
                jweMainClient.getRSAPublicKey(publicKeyPEM);

        assertNotNull(result);
        assertEquals(publicKey.getModulus(), result.getModulus());
    }

    @Test
    void testEncryptAndDecryptRoundTrip() throws Exception {

        String plainText = "Hello, World!";

        String encrypted =
                jweMainClient.encryptSoapRequest(plainText);

        assertNotNull(encrypted);
        assertNotEquals(plainText, encrypted);

        String decrypted =
                jweMainClient.decryptSoapResp(encrypted);

        assertEquals(plainText, decrypted);
    }

    @Test
    void testGetRSAPrivateKeyInvalidKey() {

        String invalidPrivateKey = convertToPEM(
                "invalid-private-key".getBytes(
                        java.nio.charset.StandardCharsets.UTF_8),
                "PRIVATE");

        assertThrows(
                InvalidKeySpecException.class,
                () -> jweMainClient.getRSAPrivateKey(invalidPrivateKey));
    }

    @Test
    void testGetRSAPublicKeyInvalidKey() {

        String invalidPublicKey = convertToPEM(
                "invalid-public-key".getBytes(
                        java.nio.charset.StandardCharsets.UTF_8),
                "PUBLIC");

        assertThrows(
                InvalidKeySpecException.class,
                () -> jweMainClient.getRSAPublicKey(invalidPublicKey));
    }

    @Test
    void testEncryptSoapRequestPrivateKeyFileNotFound() throws Exception {

        Path missingPrivateKey = tempDir.resolve("missing-private-key.pem");

        when(propertyService.findBySourceAndPropertyName(
                SOURCE, PRIVATE_KEY_PROPERTY))
                .thenReturn(createProperty(missingPrivateKey.toString()));

        jweMainClient.init();

        assertThrows(
                IOException.class,
                () -> jweMainClient.encryptSoapRequest("Hello, World!"));
    }

    @Test
    void testEncryptSoapRequestInvalidPublicKey() throws Exception {
        Path invalidPublicKeyPath = tempDir.resolve("invalid-public-key.pem");

        Files.writeString(invalidPublicKeyPath, "invalid-public-key");

        when(propertyService.findBySourceAndPropertyName(
                SOURCE, PUBLIC_KEY_PROPERTY))
                .thenReturn(createProperty(invalidPublicKeyPath.toString()));

        jweMainClient.init();

        assertThrows(
                IllegalArgumentException.class,
                () -> jweMainClient.encryptSoapRequest("Hello, World!"));
    }

    @Test
    void testDecryptSoapResponseInvalidPrivateKeyFile() throws Exception {

        Path missingPrivateKey = tempDir.resolve("missing-private-key.pem");

        when(propertyService.findBySourceAndPropertyName(
                SOURCE, PRIVATE_KEY_PROPERTY))
                .thenReturn(createProperty(missingPrivateKey.toString()));

        jweMainClient.init();

        assertThrows(
                IOException.class,
                () -> jweMainClient.decryptSoapResp("invalid-encrypted-data"));
    }

    private PropertyConfiguration createProperty(String propertyValue) {

        PropertyConfiguration configuration = new PropertyConfiguration();
        configuration.setPropertyValue(propertyValue);

        return configuration;
    }

    private String convertToPEM(byte[] keyBytes, String keyType) {

        String header = String.format(
                "-----BEGIN %s KEY-----", keyType);

        String footer = String.format(
                "-----END %s KEY-----", keyType);

        String encoded = Base64.getEncoder().encodeToString(keyBytes);

        return header + "\n" + encoded + "\n" + footer;
    }
}
