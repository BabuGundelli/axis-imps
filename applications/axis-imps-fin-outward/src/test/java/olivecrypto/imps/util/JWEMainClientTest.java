package olivecrypto.imps.util;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.io.File;
import java.io.FileWriter;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Base64;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.data.service.PropertyService;

@ExtendWith(MockitoExtension.class)
class JWEMainClientTest {

    JWEMainClient client;

    @Mock
    PropertyService propertyService;

    File privateKeyFile;
    File publicKeyFile;

    String privateKeyPem;
    String publicKeyPem;

    @BeforeEach
    void setUp() throws Exception {
        client = new JWEMainClient();
        ReflectionTestUtils.setField(client, "propertyService", propertyService);

        // Generate RSA keys
        KeyPairGenerator gen = KeyPairGenerator.getInstance("RSA");
        gen.initialize(1024);
        KeyPair pair = gen.generateKeyPair();

        privateKeyPem = "-----BEGIN PRIVATE KEY-----\n" +
                Base64.getEncoder().encodeToString(pair.getPrivate().getEncoded()) +
                "\n-----END PRIVATE KEY-----";

        publicKeyPem = "-----BEGIN PUBLIC KEY-----\n" +
                Base64.getEncoder().encodeToString(pair.getPublic().getEncoded()) +
                "\n-----END PUBLIC KEY-----";

        privateKeyFile = File.createTempFile("priv", ".pem");
        publicKeyFile = File.createTempFile("pub", ".pem");

        try (FileWriter fw = new FileWriter(privateKeyFile)) {
            fw.write(privateKeyPem);
        }
        try (FileWriter fw = new FileWriter(publicKeyFile)) {
            fw.write(publicKeyPem);
        }

        var privateProp = mock(olivecrypto.imps.domain.PropertyConfiguration.class);
        var publicProp = mock(olivecrypto.imps.domain.PropertyConfiguration.class);

        when(privateProp.getPropertyValue()).thenReturn(privateKeyFile.getAbsolutePath());
        when(publicProp.getPropertyValue()).thenReturn(publicKeyFile.getAbsolutePath());

        when(propertyService.findBySourceAndPropertyName(eq("gps.api.encryption"), eq("private.key")))
                .thenReturn(privateProp);
        when(propertyService.findBySourceAndPropertyName(eq("gps.api.encryption"), eq("public.key")))
                .thenReturn(publicProp);

        client.init();
    }

    // ---------------- init + read ----------------

    @Test
    void testInit_setsPaths() {
        assertNotNull(ReflectionTestUtils.getField(client, "privateKeyPEMPath"));
        assertNotNull(ReflectionTestUtils.getField(client, "publicKeyPEMPath"));
    }

    @Test
    void testReadKeyFromFile() throws Exception {
        String key = ReflectionTestUtils.invokeMethod(client, "readKeyFromFile",
                privateKeyFile.getAbsolutePath());
        assertTrue(key.contains("PRIVATE KEY"));
    }

    // ---------------- key parsing ----------------

    @Test
    void testGetRSAPrivateKey_success() throws Exception {
        RSAPrivateKey key = client.getRSAPrivateKey(privateKeyPem);
        assertNotNull(key);
    }

    @Test
    void testGetRSAPublicKey_success() throws Exception {
        RSAPublicKey key = client.getRSAPublicKey(publicKeyPem);
        assertNotNull(key);
    }

    // ---------------- encrypt ----------------

    @Test
    void testEncryptSoapRequest() throws Exception {

        try (MockedStatic<JWEUtilsForPartners> mocked =
                     mockStatic(JWEUtilsForPartners.class)) {

            mocked.when(() ->
                    JWEUtilsForPartners.jweEncryptAndSign(
                            any(RSAPublicKey.class),
                            any(RSAPrivateKey.class),
                            anyString(),
                            anyMap()))
                    .thenReturn("ENCRYPTED_PAYLOAD");

            String result = client.encryptSoapRequest("<soap>data</soap>");
            assertEquals("ENCRYPTED_PAYLOAD", result);
        }
    }

    // ---------------- decrypt ----------------

    @Test
    void testDecryptSoapResp() throws Exception {

        try (MockedStatic<JWEUtilsForPartners> mocked =
                     mockStatic(JWEUtilsForPartners.class)) {

            mocked.when(() ->
                    JWEUtilsForPartners.jweVerifyAndDecrypt(
                            any(RSAPublicKey.class),
                            any(RSAPrivateKey.class),
                            anyString()))
                    .thenReturn("<soap>response</soap>");

            String result = client.decryptSoapResp("ENCRYPTED_DATA");
            assertEquals("<soap>response</soap>", result);
        }
    }
}
