//package olivecrypto.imps.efkon.service;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//import java.security.cert.X509Certificate;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//class MyTrustManagerTest {
//
//    private MyTrustManager trustManager;
//
//    @BeforeEach
//    void setUp() {
//        trustManager = new MyTrustManager();
//    }
//
//    @Test
//    void checkClientTrusted_shouldNotThrowException() {
//        assertDoesNotThrow(() ->
//                trustManager.checkClientTrusted(
//                        new X509Certificate[0], "RSA"
//                )
//        );
//    }
//
//    @Test
//    void checkServerTrusted_shouldNotThrowException() {
//        assertDoesNotThrow(() ->
//                trustManager.checkServerTrusted(
//                        new X509Certificate[0], "RSA"
//                )
//        );
//    }
//
//    @Test
//    void getAcceptedIssuers_shouldReturnNull() {
//        X509Certificate[] issuers = trustManager.getAcceptedIssuers();
//        assertNull(issuers);
//    }
//}
