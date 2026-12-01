
package olivecrypto.imps.cc.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

@ExtendWith(MockitoExtension.class)
class ESBPostUtilTest {

	@Mock
	private RestTemplate restTemplate;

	private ESBPostUtil esbPostUtil;

	private static final String REQUEST_JSON = "{\"test\":\"data\"}";
	private static final String URL = "http://test-url";
	private static final String EXPECTED_RESPONSE = "{\"status\":\"SUCCESS\"}";

	@BeforeEach
	void setUp() {
		esbPostUtil = new ESBPostUtil(restTemplate);
	}

	@Test
	void jsonPost_successResponse() {

		ResponseEntity<String> responseEntity = ResponseEntity.ok(EXPECTED_RESPONSE);

		when(restTemplate.exchange(eq(URL), eq(HttpMethod.POST),
				org.mockito.ArgumentMatchers
						.<HttpEntity<?>>argThat(entity -> entity != null && REQUEST_JSON.equals(entity.getBody())
								&& MediaType.APPLICATION_JSON.equals(entity.getHeaders().getContentType())),
				eq(String.class))).thenReturn(responseEntity);

		String response = esbPostUtil.jsonPost(REQUEST_JSON, URL);

		assertEquals(EXPECTED_RESPONSE, response);

		verify(restTemplate).exchange(eq(URL), eq(HttpMethod.POST),
				org.mockito.ArgumentMatchers
						.<HttpEntity<?>>argThat(entity -> entity != null && REQUEST_JSON.equals(entity.getBody())
								&& MediaType.APPLICATION_JSON.equals(entity.getHeaders().getContentType())),
				eq(String.class));

		verifyNoMoreInteractions(restTemplate);
	}

	@Test
	void jsonPost_nullResponse() {

		when(restTemplate.exchange(eq(URL), eq(HttpMethod.POST), org.mockito.ArgumentMatchers.<HttpEntity<?>>any(),
				eq(String.class))).thenReturn(null);

		String response = esbPostUtil.jsonPost(REQUEST_JSON, URL);

		assertNull(response);

		verify(restTemplate).exchange(eq(URL), eq(HttpMethod.POST), org.mockito.ArgumentMatchers.<HttpEntity<?>>any(),
				eq(String.class));

		verifyNoMoreInteractions(restTemplate);
	}

	@Test
	void jsonPost_nullResponseBody() {

		ResponseEntity<String> responseEntity = ResponseEntity.ok().build();

		when(restTemplate.exchange(eq(URL), eq(HttpMethod.POST), org.mockito.ArgumentMatchers.<HttpEntity<?>>any(),
				eq(String.class))).thenReturn(responseEntity);

		String response = esbPostUtil.jsonPost(REQUEST_JSON, URL);

		assertNull(response);

		verify(restTemplate).exchange(eq(URL), eq(HttpMethod.POST), org.mockito.ArgumentMatchers.<HttpEntity<?>>any(),
				eq(String.class));

		verifyNoMoreInteractions(restTemplate);
	}

	@Test
	void jsonPost_exceptionShouldReturnNull() {

		when(restTemplate.exchange(eq(URL), eq(HttpMethod.POST), org.mockito.ArgumentMatchers.<HttpEntity<?>>any(),
				eq(String.class))).thenThrow(new RuntimeException("Timeout"));

		String response = esbPostUtil.jsonPost(REQUEST_JSON, URL);

		assertNull(response);

		verify(restTemplate).exchange(eq(URL), eq(HttpMethod.POST), org.mockito.ArgumentMatchers.<HttpEntity<?>>any(),
				eq(String.class));

		verifyNoMoreInteractions(restTemplate);
	}
}
