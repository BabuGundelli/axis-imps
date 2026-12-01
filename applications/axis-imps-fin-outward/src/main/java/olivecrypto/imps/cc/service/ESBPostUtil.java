package olivecrypto.imps.cc.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ESBPostUtil {

	private RestTemplate restTemplate;
	
	ESBPostUtil(@Qualifier("creditcardRestTemplate") RestTemplate restTemplate){
		this.restTemplate = restTemplate;
	}
	
	public String jsonPost(String json, String desturl) {
		log.info("ESB Request body: {}", json);
		try {
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);

			HttpEntity<String> entity = new HttpEntity<>(json, headers);

			ResponseEntity<String> response = restTemplate.exchange(desturl, HttpMethod.POST, entity, String.class);
			
			if(response == null)
				return null;
			
			return response.getBody();

		} catch (Exception e) {
			log.error("Error in ESB service", e.getMessage());
			return null;
		}
	}
}
