package olivecrypto.imps.cc.service;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@ExtendWith(MockitoExtension.class)
class ESBPostUtilTest {

    @InjectMocks
    private ESBPostUtil esbPostUtil;

    @Mock
    private WebClient webClient;

    @Mock
    private WebClient.RequestBodyUriSpec requestBodyUriSpec;
    @Mock
    RestTemplate restTemplate;

    @Mock
    @SuppressWarnings("rawtypes")
    private WebClient.RequestHeadersSpec requestHeadersSpec;

    @Mock
    private WebClient.ResponseSpec responseSpec;

	 @Test
	    public void testEsbPostUtil() {
	    	HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
	
			HttpEntity<String> entity = new HttpEntity<>("{"+"json"+":"+"response"+"}", headers);
			ResponseEntity<String> responseEntity = ResponseEntity.ok("{"+"json"+":"+"response"+"}");
	    	when(restTemplate.exchange("{"+"json"+":"+"response"+"}", HttpMethod.POST, entity, String.class)).thenReturn(responseEntity);
	    	esbPostUtil.jsonPost("{"+"json"+":"+"response"+"}","{"+"json"+":"+"response"+"}");
	    }
}

