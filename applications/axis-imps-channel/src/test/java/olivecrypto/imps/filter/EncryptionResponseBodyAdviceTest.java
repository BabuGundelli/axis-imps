package olivecrypto.imps.filter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mockStatic;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.http.server.ServletServerHttpResponse;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import olivecrypto.imps.util.CryptoUtil;

class EncryptionResponseBodyAdviceTest {

    private final EncryptionResponseBodyAdvice advice =
            new EncryptionResponseBodyAdvice();

//    @Test
//    void testSupports_ShouldReturnTrue() {
//
//        boolean result = advice.supports(
//                null,
//                HttpMessageConverter.class);
//
//        assertTrue(result);
//    }

    @Test
    void testBeforeBodyWrite_WhenChannelMissing_ShouldReturnOriginalBody() {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setRequestURI("/mSwitch/v1/test");

        ServletServerHttpRequest request =
                new ServletServerHttpRequest(servletRequest);

        ServletServerHttpResponse response =
                new ServletServerHttpResponse(new MockHttpServletResponse());

        String body = "plain";

        Object result = advice.beforeBodyWrite(
                body,
                null,
                MediaType.APPLICATION_JSON,
                null,
                request,
                response);

        assertEquals(body, result);
    }

    @Test
    void testBeforeBodyWrite_WhenUriNotMatching_ShouldReturnOriginalBody() {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setRequestURI("/normal/test");
        servletRequest.setQueryString("channel=SBI");
        servletRequest.setAttribute("enc_key", "KEY");

        ServletServerHttpRequest request =
                new ServletServerHttpRequest(servletRequest);

        ServletServerHttpResponse response =
                new ServletServerHttpResponse(new MockHttpServletResponse());

        String body = "plain";

        Object result = advice.beforeBodyWrite(
                body,
                null,
                MediaType.APPLICATION_JSON,
                null,
                request,
                response);

        assertEquals(body, result);
    }

    @Test
    void testBeforeBodyWrite_WhenEncKeyMissing_ShouldReturnOriginalBody() {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setRequestURI("/mSwitch/v1/test");
        servletRequest.setQueryString("channel=SBI");

        ServletServerHttpRequest request =
                new ServletServerHttpRequest(servletRequest);

        ServletServerHttpResponse response =
                new ServletServerHttpResponse(new MockHttpServletResponse());

        String body = "plain";

        Object result = advice.beforeBodyWrite(
                body,
                null,
                MediaType.APPLICATION_JSON,
                null,
                request,
                response);

        assertEquals(body, result);
    }

    @Test
    void testBeforeBodyWrite_WhenBodyNull_ShouldReturnNull() {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setRequestURI("/mSwitch/v1/test");
        servletRequest.setQueryString("channel=SBI");
        servletRequest.setAttribute("enc_key", "KEY");

        ServletServerHttpRequest request =
                new ServletServerHttpRequest(servletRequest);

        ServletServerHttpResponse response =
                new ServletServerHttpResponse(new MockHttpServletResponse());

        Object result = advice.beforeBodyWrite(
                null,
                null,
                MediaType.APPLICATION_JSON,
                null,
                request,
                response);

        assertNull(result);
    }

    @Test
    void testBeforeBodyWrite_WithStringBody_GCMEncryption() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setRequestURI("/mSwitch/v1/test");
        servletRequest.setQueryString("channel=SBI&requestid=123");
        servletRequest.setAttribute("enc_key", "KEY");
        servletRequest.setAttribute("requestid", "123");
        servletRequest.setAttribute("encAlgorithm", "AES/GCM/NoPadding");

        ServletServerHttpRequest request =
                new ServletServerHttpRequest(servletRequest);

        MockHttpServletResponse mockResponse =
                new MockHttpServletResponse();

        ServletServerHttpResponse response =
                new ServletServerHttpResponse(mockResponse);

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.encrypt(
                            "plain-response",
                            "KEY",
                            "AES/GCM/NoPadding"))
                    .thenReturn("encrypted-text");

            Object result = advice.beforeBodyWrite(
                    "plain-response",
                    null,
                    MediaType.APPLICATION_JSON,
                    null,
                    request,
                    response);

            assertTrue(result.toString().contains("encrypted-text"));
            assertTrue(result.toString().contains("123"));

            assertEquals(
                    MediaType.APPLICATION_JSON,
                    mockResponse.getContentType() != null
                            ? MediaType.valueOf(mockResponse.getContentType())
                            : response.getHeaders().getContentType());
        }
    }

    @Test
    void testBeforeBodyWrite_WithObjectBody_NonGCMEncryption() throws Exception {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setRequestURI("/mSwitch/v1/test");
        servletRequest.setQueryString("channel=SBI&requestid=999");
        servletRequest.setAttribute("enc_key", "KEY");
        servletRequest.setAttribute("requestid", "999");
        servletRequest.setAttribute("encAlgorithm", "AES/CBC/PKCS5Padding");
        servletRequest.setAttribute("hexIv", "HEX123");

        ServletServerHttpRequest request =
                new ServletServerHttpRequest(servletRequest);

        ServletServerHttpResponse response =
                new ServletServerHttpResponse(new MockHttpServletResponse());

        TestResponse body = new TestResponse();
        body.setName("olive");

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.encrypt(
                            "{\"name\":\"olive\"}",
                            "KEY",
                            "AES/GCM/NoPadding"))
                    .thenReturn("encrypted-object");

            Object result = advice.beforeBodyWrite(
                    body,
                    null,
                    MediaType.APPLICATION_JSON,
                    null,
                    request,
                    response);

            assertInstanceOf(Map.class, result);

            Map<?, ?> map = (Map<?, ?>) result;

            assertEquals("999", map.get("requestid"));
            assertEquals("encrypted-object", map.get("payload"));
        }
    }

    @Test
    void testBeforeBodyWrite_WhenEncryptionFails_ShouldThrowIllegalStateException() {

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setRequestURI("/mSwitch/v1/test");
        servletRequest.setQueryString("channel=SBI");
        servletRequest.setAttribute("enc_key", "KEY");
        servletRequest.setAttribute("requestid", "123");
        servletRequest.setAttribute("encAlgorithm", "AES/GCM/NoPadding");

        ServletServerHttpRequest request =
                new ServletServerHttpRequest(servletRequest);

        ServletServerHttpResponse response =
                new ServletServerHttpResponse(new MockHttpServletResponse());

        try (MockedStatic<CryptoUtil> cryptoMock = mockStatic(CryptoUtil.class)) {

            cryptoMock.when(() ->
                    CryptoUtil.encrypt(anyString(), anyString(), anyString()))
                    .thenThrow(new RuntimeException("Encryption failed"));

            IllegalStateException exception = assertThrows(
                    IllegalStateException.class,
                    () -> advice.beforeBodyWrite(
                            "plain",
                            null,
                            MediaType.APPLICATION_JSON,
                            null,
                            request,
                            response));

            assertEquals(
                    "Response encryption failed",
                    exception.getMessage());
        }
    }

    static class TestResponse {

        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}