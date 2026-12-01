
package olivecrypto.imps.util;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

import org.junit.jupiter.api.Test;

class SSLUtilTest {

    @Test
    void getNoSSL_ShouldReturnInitializedSSLContext() throws Exception {
        SSLContext sslContext = SSLUtil.getNoSSL();

        assertNotNull(sslContext);
        assertNotNull(sslContext.getSocketFactory());
        assertNotNull(sslContext.getProtocol());
    }

    @Test
    void disableSslVerification_ShouldConfigureDefaultSSLSettings() {
        SSLSocketFactory originalSocketFactory =
                HttpsURLConnection.getDefaultSSLSocketFactory();
        HostnameVerifier originalHostnameVerifier =
                HttpsURLConnection.getDefaultHostnameVerifier();

        try {
            assertDoesNotThrow(SSLUtil::disableSslVerification);

            assertNotNull(HttpsURLConnection.getDefaultSSLSocketFactory());
            assertNotNull(HttpsURLConnection.getDefaultHostnameVerifier());

            HostnameVerifier verifier =
                    HttpsURLConnection.getDefaultHostnameVerifier();

            assertTrue(verifier.verify("example.com", null));
        } finally {
            HttpsURLConnection.setDefaultSSLSocketFactory(originalSocketFactory);
            HttpsURLConnection.setDefaultHostnameVerifier(originalHostnameVerifier);
        }
    }
}
