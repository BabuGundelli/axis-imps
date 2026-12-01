package olivecrypto.imps.filter;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mockStatic;

import java.io.BufferedReader;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.mock.web.MockHttpServletRequest;

import jakarta.servlet.ServletInputStream;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.CryptoUtil;

class DecryptedRequestWrapperTest {

    @Test
    void testConstructor_WithPayloadField_Success() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setContentType("application/json");
        servletRequest.setContent("{\"payload\":\"encryptedText\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(
                            "encryptedText",
                            "key",
                            "AES/GCM/NoPadding"))
                    .thenReturn("{\"name\":\"olive\"}");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            assertEquals("{\"name\":\"olive\"}", decryptedWrapper.getPayload());
        }
    }

    @Test
    void testConstructor_WithoutPayloadField_Success() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setContentType("application/json");
        servletRequest.setContent("encryptedBody".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(
                            "encryptedBody",
                            "key",
                            "AES/CBC/PKCS5Padding"))
                    .thenReturn("{\"status\":\"success\"}");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/CBC/PKCS5Padding");

            assertEquals("{\"status\":\"success\"}", decryptedWrapper.getPayload());
        }
    }

    @Test
    void testConstructor_WhenRequestNotWrapped_ShouldThrowException() {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();

        IMPSException exception = assertThrows(
                IMPSException.class,
                () -> new DecryptedRequestWrapper(
                        servletRequest,
                        "key",
                        "AES/GCM/NoPadding"));

        assertEquals("Request is not wrapped properly", exception.getMessage());
    }

    @Test
    void testConstructor_WhenDecryptThrowsIMPSException_ShouldRethrow() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setContent("{\"payload\":\"encryptedText\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(anyString(), anyString(), anyString()))
                    .thenThrow(new IMPSException("400", "decrypt failed"));

            assertThrows(
                    IMPSException.class,
                    () -> new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding"));
        }
    }

    @Test
    void testConstructor_WhenDecryptThrowsGenericException_ShouldHandleGracefully() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setContent("{\"payload\":\"encryptedText\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(anyString(), anyString(), anyString()))
                    .thenThrow(new RuntimeException("error"));

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding"
                          );

            assertEquals(null, decryptedWrapper.getPayload());
        }
    }

    @Test
    void testGetParameter_Channel_ShouldReturnOriginalValue() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setParameter("channel", "SBI");
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(anyString(), anyString(), anyString()))
                    .thenReturn("{}");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding"
                            );

            assertEquals("SBI", decryptedWrapper.getParameter("channel"));
        }
    }

    @Test
    void testGetParameter_RequestId_ShouldReturnOriginalValue() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setParameter("requestid", "123");
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(anyString(), anyString(), anyString()))
                    .thenReturn("{}");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding"
                            );

            assertEquals("123", decryptedWrapper.getParameter("requestid"));
        }
    }

    @Test
    void testGetParameter_DecryptedSuccessfully() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setParameter("name", "encrypted");
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt("abc", "key", "AES/GCM/NoPadding"))
                    .thenReturn("{}");

            cryptoMock.when(() ->
                    CryptoUtil.decrypt("encrypted", "key", "AES/GCM/NoPadding"))
                    .thenReturn("olive");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            assertEquals("olive", decryptedWrapper.getParameter("name"));
        }
    }

    @Test
    void testGetParameter_DecryptionFailure_ShouldThrowIllegalArgumentException() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setParameter("name", "encrypted");
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt("abc", "key", "AES/GCM/NoPadding"))
                    .thenReturn("{}");

            cryptoMock.when(() ->
                    CryptoUtil.decrypt("encrypted", "key", "AES/GCM/NoPadding"))
                    .thenThrow(new RuntimeException("decrypt failed"));

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            assertThrows(
                    IllegalArgumentException.class,
                    () -> decryptedWrapper.getParameter("name"));
        }
    }

    @Test
    void testGetParameterValues_Success() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.addParameter("param", "enc1", "enc2");
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt("abc", "key", "AES/GCM/NoPadding"))
                    .thenReturn("{}");

            cryptoMock.when(() ->
                    CryptoUtil.decrypt("enc1", "key", "AES/GCM/NoPadding"))
                    .thenReturn("dec1");

            cryptoMock.when(() ->
                    CryptoUtil.decrypt("enc2", "key", "AES/GCM/NoPadding"))
                    .thenReturn("dec2");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            assertArrayEquals(
                    new String[]{"dec1", "dec2"},
                    decryptedWrapper.getParameterValues("param"));
        }
    }

    @Test
    void testGetParameterValues_Channel_ShouldReturnOriginalValues() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.addParameter("channel", "SBI");
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(anyString(), anyString(), anyString()))
                    .thenReturn("{}");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            assertArrayEquals(
                    new String[]{"SBI"},
                    decryptedWrapper.getParameterValues("channel"));
        }
    }

    @Test
    void testGetParameterValues_NullValues_ShouldReturnNull() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(anyString(), anyString(), anyString()))
                    .thenReturn("{}");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding" );

            assertEquals(null, decryptedWrapper.getParameterValues("test"));
        }
    }

    @Test
    void testGetParameterValues_DecryptionFailure_ShouldThrowIllegalArgumentException() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.addParameter("param", "enc1");
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt("abc", "key", "AES/GCM/NoPadding"))
                    .thenReturn("{}");

            cryptoMock.when(() ->
                    CryptoUtil.decrypt("enc1", "key", "AES/GCM/NoPadding"))
                    .thenThrow(new RuntimeException("decrypt failed"));

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            assertThrows(
                    IllegalArgumentException.class,
                    () -> decryptedWrapper.getParameterValues("param"));
        }
    }

    @Test
    void testGetInputStream() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(anyString(), anyString(), anyString()))
                    .thenReturn("{\"name\":\"olive\"}");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            ServletInputStream inputStream = decryptedWrapper.getInputStream();

            assertNotNull(inputStream);
            assertTrue(inputStream.isReady());
            assertFalse(inputStream.isFinished());

            byte[] data = inputStream.readAllBytes();

            assertEquals("{\"name\":\"olive\"}", new String(data));

            assertTrue(inputStream.isFinished());

            inputStream.setReadListener(null);
        }
    }

    @Test
    void testGetReader() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(anyString(), anyString(), anyString()))
                    .thenReturn("{\"reader\":\"success\"}");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            BufferedReader reader = decryptedWrapper.getReader();

            assertEquals("{\"reader\":\"success\"}", reader.readLine());
        }
    }
    
    @Test
    void testGetParameter_WhenValueIsNull_ShouldReturnNull() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(anyString(), anyString(), anyString()))
                    .thenReturn("{}");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            assertEquals(null, decryptedWrapper.getParameter("missing"));
        }
    }

    @Test
    void testGetParameterValues_RequestId_ShouldReturnOriginalValues() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.addParameter("requestid", "123");
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(anyString(), anyString(), anyString()))
                    .thenReturn("{}");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            assertArrayEquals(
                    new String[]{"123"},
                    decryptedWrapper.getParameterValues("requestid"));
        }
    }

    @Test
    void testGetInputStream_ReadSingleByte() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setContent("{\"payload\":\"abc\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(anyString(), anyString(), anyString()))
                    .thenReturn("A");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            ServletInputStream inputStream = decryptedWrapper.getInputStream();

            int value = inputStream.read();

            assertEquals('A', value);
            assertTrue(inputStream.isFinished());
        }
    }
    
    @Test
    void testGetInputStreamAndReader_FullCoverage() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setContent("{\"payload\":\"encrypted\"}".getBytes());

        RequestWrapper wrapper = new RequestWrapper(servletRequest);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.decrypt(
                            "encrypted",
                            "key",
                            "AES/GCM/NoPadding"))
                    .thenReturn("HELLO");

            DecryptedRequestWrapper decryptedWrapper =
                    new DecryptedRequestWrapper(
                            wrapper,
                            "key",
                            "AES/GCM/NoPadding");

            // ===== getInputStream coverage =====

            ServletInputStream inputStream = decryptedWrapper.getInputStream();

            // isReady()
            assertTrue(inputStream.isReady());

            // before reading
            assertFalse(inputStream.isFinished());

            // read()
            assertEquals('H', inputStream.read());
            assertEquals('E', inputStream.read());
            assertEquals('L', inputStream.read());
            assertEquals('L', inputStream.read());
            assertEquals('O', inputStream.read());

            // stream completed
            assertTrue(inputStream.isFinished());

            // setReadListener()
            inputStream.setReadListener(null);

            // ===== getReader coverage =====

            BufferedReader reader = decryptedWrapper.getReader();

            assertEquals("HELLO", reader.readLine());
        }
    }
}