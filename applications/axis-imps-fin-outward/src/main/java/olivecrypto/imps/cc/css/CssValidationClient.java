package olivecrypto.imps.cc.css;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ResultCode;
/**
 * @author BHARGAVKANDHUKURU
 *
 * Client responsible for invoking the CSS Prime Validation API using either
 * RestTemplate or WebClient based on configuration, handling request execution,
 * response retrieval, and communication failures.
 */
@Component
@Slf4j
public class CssValidationClient {

    private final PropertyService propertyService;
    private final RestTemplate restTemplate;
    private final WebClient webClient;

	public CssValidationClient(PropertyService propertyService, @Qualifier("CSSRestTemplate") RestTemplate restTemplate,
			@Qualifier("CSSWebClient") WebClient webClient) {
		this.propertyService = propertyService;
		this.restTemplate = restTemplate;
		this.webClient = webClient;
	}

    /** Sends the CSS validation request to the configured endpoint. 
     * @throws IMPSException */
    public String requestToHost(String requestJson,IMPSReqTrace impsReqTrace) throws IMPSException {
        try {
            String url = propertyService.findBySourceAndPropertyName("imps.creditcard.css", "url").getPropertyValue();
            long cssRespTimeout = Long.parseLong(propertyService.findBySourceAndPropertyName("imps.creditcard.css", "response.wait.time").getPropertyValue());
            boolean restTemplateEnabled = Boolean.parseBoolean(propertyService.findBySourceAndPropertyName("imps.creditcard.css", "resttemplate.enabled").getPropertyValue());
            if (restTemplateEnabled) {
                return callByRestTemplate(requestJson, url,impsReqTrace);
            }
            return callByWebClient(requestJson, url,cssRespTimeout, impsReqTrace);

		} catch (IMPSException e) {
			throw e; // Propagate IMPSException without wrapping
		}
        catch (Exception e) {
			log.error("{}::{} Exception while sending request to CSS", impsReqTrace.txnId, impsReqTrace.apiName, e);
			throw new IMPSException(ResultCode.INVALID_MAS, "Failed to invoke CSS Validation API");
		}
	}

    /** Invokes the CSS Validation API using WebClient. 
     * @throws IMPSException */
    private String callByWebClient(String requestJson, String url, long cssRespTimeout, IMPSReqTrace impsReqTrace) throws IMPSException {

        try {
            return webClient.post()
                    .uri(url)
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .bodyValue(requestJson)
                    .retrieve()
                    .bodyToMono(String.class)
                    .timeout(Duration.ofSeconds(cssRespTimeout))
                    .block();

        } catch (Exception e) {
			log.error("{}::{} Exception while calling CSS Validation API using WebClient", impsReqTrace.txnId,
					impsReqTrace.apiName, e);
			throw new IMPSException(ResultCode.INVALID_MAS, "CSS Validation API call failed using WebClient");
        }
    }

    /** Invokes the CSS Validation API using RestTemplate. 
     * @throws IMPSException */
	private String callByRestTemplate(String requestJson, String url, IMPSReqTrace impsReqTrace) throws IMPSException {
		try {
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);

			HttpEntity<String> requestEntity = new HttpEntity<>(requestJson, headers);

			ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, String.class);

			return response.getBody();

		} catch (ResourceAccessException e) {
			log.error("{}::{} CSS Prime API timeout/connection error.", impsReqTrace.txnId, impsReqTrace.apiName);
			throw new IMPSException(ResultCode.INVALID_MAS, "CSS Prime API timeout");

		} catch (Exception e) {
			log.error("{}::{} Error calling CSS Validation API", impsReqTrace.txnId, impsReqTrace.apiName, e);
			throw new IMPSException(ResultCode.INVALID_MAS, "CSS Validation API call failed");
		}
	}

}