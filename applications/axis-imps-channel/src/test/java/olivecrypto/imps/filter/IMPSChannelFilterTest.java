package olivecrypto.imps.filter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.util.ReflectionTestUtils;

import jakarta.servlet.ServletException;
import olivecrypto.imps.dto.ServiceProviderDto;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.external.service.ImpsPropertyService;
import olivecrypto.imps.external.service.ServiceProviderService;
import reactor.core.publisher.Mono;

class IMPSChannelFilterTest {

    private ServiceProviderService spService;
    private ImpsPropertyService impsPropertyService;
    private IMPSChannelFilter filter;

    @BeforeEach
    void setUp() throws Exception {
        spService = Mockito.mock(ServiceProviderService.class);
        impsPropertyService = Mockito.mock(ImpsPropertyService.class);

        filter = new IMPSChannelFilter(spService, impsPropertyService);
    }

    @Test
    void testPlainRequestWithoutMSwitchUri_ShouldPassFilterChain() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/mSwitch/v1");
        //request.setContentType(MediaType.APPLICATION_JSON_VALUE);
        request.setContent("{\"name\":\"test\"}".getBytes());

        MockHttpServletResponse response = new MockHttpServletResponse();
        MockFilterChain filterChain = new MockFilterChain();

        filter.doFilter(request, response, filterChain);

        assertEquals(200, response.getStatus());
    }

    @Test
    void testRequestWithoutChannel_ShouldPassFilterChain() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/mSwitch/v1/test");
        request.setContentType(MediaType.APPLICATION_JSON_VALUE);
        request.setContent("{\"name\":\"test\"}".getBytes());

        MockHttpServletResponse response = new MockHttpServletResponse();
        MockFilterChain filterChain = new MockFilterChain();

        filter.doFilter(request, response, filterChain);

        assertEquals(200, response.getStatus());
    }

    @Test
    void testPlainRequestForMSwitch_ShouldReturnBadRequest() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/mSwitch/v1/test");
        request.setParameter("channel", "SBI");
        request.setContentType(MediaType.APPLICATION_JSON_VALUE);
        request.setContent("{\"name\":\"test\"}".getBytes());

        MockHttpServletResponse response = new MockHttpServletResponse();

        filter.doFilter(request, response, new MockFilterChain());

        assertEquals(400, response.getStatus());
        assertEquals(
                "{\"status\":\"FAILED\",\"errorCode\":\"DEC_001\",\"message\":\"plain request wont be processed\"}",
                response.getContentAsString());
    }

    @Test
    void testEncryptionParametersMissing_ShouldReturnBadRequest() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/mSwitch/v1/test");
        request.setParameter("channel", "SBI");
        request.setParameter("requestid", "123");
        request.setContentType(MediaType.APPLICATION_JSON_VALUE);
        request.setContent("{\"payload\":\"abc\",\"requestid\":\"123\"}".getBytes());

        MockHttpServletResponse response = new MockHttpServletResponse();

        when(impsPropertyService.getPropertyValue(anyString(), anyString()))
                .thenReturn(Mono.just("AES/CBC/PKCS5Padding"))
                .thenReturn(Mono.just(null));

        ServiceProviderDto dto = new ServiceProviderDto();
        dto.setApienckey("key");

        when(spService.getServiceProviderByMspId(anyString()))
                .thenReturn(Mono.just(dto));

        filter.doFilter(request, response, new MockFilterChain());

        assertEquals(400, response.getStatus());
        assertEquals(
                "{\"status\":\"FAILED\",\"errorCode\":\"DEC_001\",\"message\":\"Encryption parameters missing\"}",
                response.getContentAsString());
    }

    @Test
    void testValidateRequestIdMismatch_ShouldReturnBadRequest() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/mSwitch/v1/test");
        request.setParameter("channel", "SBI");
        request.setParameter("requestid", "123");
        request.setContentType(MediaType.APPLICATION_JSON_VALUE);
        request.setContent("{\"payload\":\"abc\",\"requestid\":\"123\"}".getBytes());

        MockHttpServletResponse response = new MockHttpServletResponse();

        when(impsPropertyService.getPropertyValue(anyString(), anyString()))
                .thenReturn(Mono.just("AES/GCM/NoPadding"));

        ServiceProviderDto dto = new ServiceProviderDto();
        dto.setApienckey("key");

        when(spService.getServiceProviderByMspId(anyString()))
                .thenReturn(Mono.just(dto));

        try (MockedConstruction<DecryptedRequestWrapper> mocked =
                     mockConstruction(DecryptedRequestWrapper.class,
                             (mock, context) -> {

                                 when(mock.getPayload())
                                         .thenReturn("{\"requestid\":\"999\"}");
                             })) {

            filter.doFilter(request, response, new MockFilterChain());

            assertEquals(400, response.getStatus());
            assertEquals(
                    "{\"status\":\"FAILED\",\"errorCode\":\"DEC_001\",\"message\":\"requestid mismatch\"}",
                    response.getContentAsString());
        }
    }

    @Test
    void testSuccessfulEncryptedRequest_ShouldPassFilterChain() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/mSwitch/v1/test");
        request.setParameter("channel", "SBI");
        request.setParameter("requestid", "123");
        request.setContentType(MediaType.APPLICATION_JSON_VALUE);
        request.setContent("{\"payload\":\"abc\",\"requestid\":\"123\"}".getBytes());

        MockHttpServletResponse response = new MockHttpServletResponse();
        MockFilterChain filterChain = new MockFilterChain();

        when(impsPropertyService.getPropertyValue(anyString(), anyString()))
                .thenReturn(Mono.just("AES/GCM/NoPadding"));

        ServiceProviderDto dto = new ServiceProviderDto();
        dto.setApienckey("key");

        when(spService.getServiceProviderByMspId(anyString()))
                .thenReturn(Mono.just(dto));

        try (MockedConstruction<DecryptedRequestWrapper> mocked =
                     mockConstruction(DecryptedRequestWrapper.class,
                             (mock, context) -> {

                                 when(mock.getPayload())
                                         .thenReturn("{\"requestid\":\"123\"}");
                             })) {

            filter.doFilter(request, response, filterChain);

            assertEquals(200, response.getStatus());

            DecryptedRequestWrapper wrapper = mocked.constructed().get(0);

            verify(wrapper).setAttribute("enc_key", "key");
            verify(wrapper).setAttribute("requestid", "123");
            verify(wrapper).setAttribute("encAlgorithm", "AES/GCM/NoPadding");
        }
    }

    @Test
    void testSuccessfulEncryptedRequestWithHexIv_ShouldPassFilterChain() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/mSwitch/v1/test");
        request.setParameter("channel", "SBI");
        request.setParameter("requestid", "123");
        request.setContentType(MediaType.APPLICATION_JSON_VALUE);
        request.setContent("{\"payload\":\"abc\",\"requestid\":\"123\"}".getBytes());

        MockHttpServletResponse response = new MockHttpServletResponse();

        when(impsPropertyService.getPropertyValue(anyString(), anyString()))
                .thenReturn(Mono.just("AES/CBC/PKCS5Padding"))
                .thenReturn(Mono.just("ABC123"));

        ServiceProviderDto dto = new ServiceProviderDto();
        dto.setApienckey("key");

        when(spService.getServiceProviderByMspId(anyString()))
                .thenReturn(Mono.just(dto));

        try (MockedConstruction<DecryptedRequestWrapper> mocked =
                     mockConstruction(DecryptedRequestWrapper.class,
                             (mock, context) -> {

                                 when(mock.getPayload())
                                         .thenReturn("{\"requestId\":\"123\"}");
                             })) {

            filter.doFilter(request, response, new MockFilterChain());

            DecryptedRequestWrapper wrapper = mocked.constructed().get(0);

            verify(wrapper).setAttribute("hexIv", "ABC123");
        }
    }

    @Test
    void testGenericException_ShouldReturnInternalServerError() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/mSwitch/v1/test");
        request.setParameter("channel", "SBI");
        request.setContentType(MediaType.APPLICATION_JSON_VALUE);
        request.setContent("{\"payload\":\"abc\",\"requestid\":\"123\"}".getBytes());

        MockHttpServletResponse response = new MockHttpServletResponse();

        when(impsPropertyService.getPropertyValue(anyString(), anyString()))
                .thenThrow(new RuntimeException("test"));

        filter.doFilter(request, response, new MockFilterChain());
        System.out.println(response.getContentAsString());
        assertEquals(500, response.getStatus());
        assertEquals(
                "{\"status\":\"FAILED\",\"message\":\"Internal server error\"}",
                response.getContentAsString());
    }

    @Test
    void testValidateRequestIdDirectly_WithMissingRequestId() {

        IMPSException exception = assertThrows(IMPSException.class, () -> {

            ReflectionTestUtils.invokeMethod(
                    filter,
                    "validateRequestId",
                    new MockHttpServletResponse(),
                    getMockWrapper("{\"name\":\"test\"}"),
                    "123");
        });

        assertEquals("requestid mismatch", exception.getDescription());
    }

    private DecryptedRequestWrapper getMockWrapper(String payload) throws IOException {

        DecryptedRequestWrapper wrapper = Mockito.mock(DecryptedRequestWrapper.class);

        when(wrapper.getPayload()).thenReturn(payload);

        return wrapper;
    }
}