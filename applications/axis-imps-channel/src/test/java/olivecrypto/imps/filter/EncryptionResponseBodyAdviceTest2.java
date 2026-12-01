package olivecrypto.imps.filter;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.net.URI;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.http.server.ServletServerHttpResponse;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.mock.http.server.reactive.MockServerHttpResponse;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.util.ReflectionTestUtils;

import olivecrypto.imps.benenamelookup.CommonVo;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.util.CryptoUtil;
import olivecrypto.imps.vo.ChannelResp;

@ExtendWith(MockitoExtension.class)
class EncryptionResponseBodyAdviceTest2 {

    private EncryptionResponseBodyAdvice advice;

    @Mock
    private ServerHttpResponse response;

    @BeforeEach
    void setup() {

        advice = new EncryptionResponseBodyAdvice();

        ReflectionTestUtils.setField(
                advice,
                "beneLookupAes256Enabled",
                true);

        when(response.getHeaders())
                .thenReturn(new MockServerHttpResponse().getHeaders());
    }

    private ServletServerHttpRequest buildRequest(String uri) {

        MockHttpServletRequest servletRequest =
                new MockHttpServletRequest();

        servletRequest.setRequestURI(uri);

        servletRequest.setAttribute("enc_key", "KEY123");
        servletRequest.setAttribute("encAlgorithm", "AES256");
        servletRequest.setAttribute("requestid", "REQ123");

        return new ServletServerHttpRequest(servletRequest) {

            @Override
            public URI getURI() {
                return URI.create(uri + "?channel=MOB");
            }
        };
    }

    @Test
    void supports_shouldReturnTrue() {

        assertTrue(
                advice.supports(
                        null,
                        null));
    }

    @Test
    void beforeBodyWrite_shouldReturnBody_WhenNoChannel() {

        MockHttpServletRequest servletRequest =
                new MockHttpServletRequest();

        servletRequest.setRequestURI("/mSwitch/v1/test");

        servletRequest.setAttribute("enc_key", "KEY");

        ServletServerHttpRequest request =
                new ServletServerHttpRequest(servletRequest);

        String body = "hello";

        Object result =
                advice.beforeBodyWrite(
                        body,
                        null,
                        MediaType.APPLICATION_JSON,
                        null,
                        request,
                        response);

        assertSame(body, result);
    }

    @Test
    void beforeBodyWrite_shouldReturnBody_WhenNotV1() {

        ServletServerHttpRequest request =
                buildRequest("/mSwitch/test");

        String body = "hello";

        Object result =
                advice.beforeBodyWrite(
                        body,
                        null,
                        MediaType.APPLICATION_JSON,
                        null,
                        request,
                        response);

        assertSame(body, result);
    }

    @Test
    void beforeBodyWrite_shouldReturnBody_WhenNoEncryptionKey() {

        MockHttpServletRequest servletRequest =
                new MockHttpServletRequest();

        servletRequest.setRequestURI("/mSwitch/v1/test");

        ServletServerHttpRequest request =
                new ServletServerHttpRequest(servletRequest) {

                    @Override
                    public URI getURI() {
                        return URI.create("/mSwitch/v1/test?channel=MOB");
                    }
                };

        String body = "hello";

        Object result =
                advice.beforeBodyWrite(
                        body,
                        null,
                        MediaType.APPLICATION_JSON,
                        null,
                        request,
                        response);

        assertSame(body, result);
    }

    @Test
    void beforeBodyWrite_shouldReturnNull_WhenBodyNull() {

        ServletServerHttpRequest request =
                buildRequest("/mSwitch/v1/test");

        Object result =
                advice.beforeBodyWrite(
                        null,
                        null,
                        MediaType.APPLICATION_JSON,
                        null,
                        request,
                        response);

        assertNull(result);
    }

    @Test
    void beforeBodyWrite_shouldEncryptStringResponse() {

        ServletServerHttpRequest request =
                buildRequest("/mSwitch/v1/test");

        try (MockedStatic<CryptoUtil> crypto =
                     mockStatic(CryptoUtil.class)) {

            crypto.when(() ->
                    CryptoUtil.encrypt(
                            anyString(),
                            anyString(),
                            anyString()))
                    .thenReturn("ENCRYPTED");

            Object result =
                    advice.beforeBodyWrite(
                            "HELLO",
                            null,
                            MediaType.APPLICATION_JSON,
                            null,
                            request,
                            response);

            assertTrue(result instanceof Map);

            Map<?, ?> map = (Map<?, ?>) result;

            assertEquals(
                    "REQ123",
                    map.get("requestid"));

            assertEquals(
                    "ENCRYPTED",
                    map.get("payload"));
        }
    }

    @Test
    void beforeBodyWrite_shouldEncryptResultObject() {

        ServletServerHttpRequest request =
                buildRequest("/mSwitch/v1/test");

        Result<String> resultBody =
                new Result<>();

        resultBody.setCode("00");
        resultBody.setResult("SUCCESS");
        resultBody.setData("SUCCESS");

        try (MockedStatic<CryptoUtil> crypto =
                     mockStatic(CryptoUtil.class)) {

            crypto.when(() ->
                    CryptoUtil.encrypt(
                            anyString(),
                            anyString(),
                            anyString()))
                    .thenReturn("XYZ123");

            Object result =
                    advice.beforeBodyWrite(
                            resultBody,
                            null,
                            MediaType.APPLICATION_JSON,
                            null,
                            request,
                            response);

            assertTrue(result instanceof Map);

            Map<?, ?> map =
                    (Map<?, ?>) result;

            assertEquals("00", map.get("code"));
            assertEquals("SUCCESS", map.get("result"));
            assertEquals("XYZ123", map.get("data"));
            assertEquals("REQ123", map.get("requestid"));
        }
    }
    
    @Test
    void testBeforeBodyWrite_BeneLookupEncryption() {

        ReflectionTestUtils.setField(
                advice,
                "beneLookupAes256Enabled",
                true);

        MockHttpServletRequest servletRequest = new MockHttpServletRequest();
        servletRequest.setRequestURI("/mSwitch/v1/payeelookup");
        servletRequest.setAttribute("enc_key", "PUBLICKEY");
        servletRequest.setAttribute("encAlgorithm", "AES256");
        servletRequest.setAttribute("requestid", "REQ123");

        ServletServerHttpRequest request =
                new ServletServerHttpRequest(servletRequest) {

                    @Override
                    public URI getURI() {
                        return URI.create("/mSwitch/v1/payeelookup?channel=MOB");
                    }
                };

        MockServerHttpResponse response = new MockServerHttpResponse();

        CommonVo commonVo = new CommonVo();
        commonVo.setPayload("plainPayload");

        Result<CommonVo> result = new Result<>();
        result.setCode("00");
        result.setResult("SUCCESS");
        result.setData(commonVo);

        try (MockedStatic<CryptoUtil> crypto =
                     Mockito
                     .mockStatic(CryptoUtil.class)) {

            crypto.when(() ->
                    CryptoUtil.encrypt(
                            eq("plainPayload"),
                            eq("PUBLICKEY"),
                            eq("AES256")))
                    .thenReturn("EncryptedPayload");


            MockHttpServletResponse servletResponse =
                    new MockHttpServletResponse();

            ServletServerHttpResponse response2 =
                    new ServletServerHttpResponse(servletResponse);
            Object body = advice.beforeBodyWrite(
                    result,
                    null,
                    MediaType.APPLICATION_JSON,
                    null,
                    request,
                    response2);

            assertTrue(body instanceof Map);

            Map<String, Object> map =
                    (Map<String, Object>) body;

            assertEquals("REQ123", map.get("requestid"));
            assertEquals("00", map.get("code"));
            assertEquals("SUCCESS", map.get("result"));

            String json = (String) map.get("data");

            assertTrue(json.contains("EncryptedPayload"));
            assertTrue(json.contains("REQ123"));
        }
    }
}