package olivecrypto.imps.service;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoggingServiceImplTest {

    private LoggingServiceImpl loggingService;

    @BeforeEach
    public void setup() {
        loggingService = new LoggingServiceImpl();
    }

    @Test
    public void testDisplayReq_withAllFields() {
        HttpServletRequest request = mock(HttpServletRequest.class);

        when(request.getMethod()).thenReturn("POST");
        when(request.getRequestURI()).thenReturn("/api/test");
        when(request.getHeaderNames()).thenReturn(Collections.enumeration(List.of("Content-Type", "Authorization")));
        when(request.getHeader("Content-Type")).thenReturn("application/json");
        when(request.getHeader("Authorization")).thenReturn("Bearer token");
        when(request.getParameterNames()).thenReturn(Collections.enumeration(List.of("param1", "param2")));
        when(request.getParameter("param1")).thenReturn("value1");
        when(request.getParameter("param2")).thenReturn("value2");

        Map<String, String> body = new HashMap<>();
        body.put("key", "value");

        loggingService.displayReq(request, body);
    }

    @Test
    public void testDisplayReq_withoutBodyOrParams() {
        HttpServletRequest request = mock(HttpServletRequest.class);

        when(request.getMethod()).thenReturn("GET");
        when(request.getRequestURI()).thenReturn("/api/no-body");
        when(request.getHeaderNames()).thenReturn(Collections.enumeration(Collections.emptyList()));
        when(request.getParameterNames()).thenReturn(Collections.enumeration(Collections.emptyList()));

        loggingService.displayReq(request, null);
    }

    @Test
    public void testDisplayResp_withHeadersAndBody() {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);

        when(request.getMethod()).thenReturn("GET");
        when(request.getRequestURI()).thenReturn("/api/response");
        when(response.getHeaderNames()).thenReturn(List.of("Content-Type", "Custom-Header"));
        when(response.getHeader("Content-Type")).thenReturn("application/json");
        when(response.getHeader("Custom-Header")).thenReturn("custom-value");

        Map<String, Object> body = Map.of("status", "OK");

        loggingService.displayResp(request, response, body);
    }

    @Test
    public void testDisplayResp_withoutHeadersOrBody() {
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);

        when(request.getMethod()).thenReturn("GET");
        when(request.getRequestURI()).thenReturn("/api/no-response");
        when(response.getHeaderNames()).thenReturn(Collections.emptyList());

        loggingService.displayResp(request, response, null);
    }
}
