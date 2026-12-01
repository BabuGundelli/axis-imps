package olivecrypto.imps.util;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import jakarta.xml.bind.JAXBException;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.Util;

public class ValAddTest {

	
	
	RestTemplate getTemplate() {
		
		return new RestTemplate();
	}

	public void hitUrlTenTimes() {
	    String baseUrl = "http://localhost:9091/mSwitch/impsp2a";

	    for (int i = 1; i <= 100; i++) {

	        String requestId = "AX" + UUID.randomUUID().toString().replace("-", "").substring(0, 10);

	        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(baseUrl)
	                .queryParam("MOB_SERVICE_PROVIDER_ID", "AXIS")
	                .queryParam("REQUEST_ID", requestId)
	                .queryParam("REQUEST_TYPE", "N")
	                .queryParam("REMITTOR_MOBILE_NUMBER", "918939619056")
	                .queryParam("REMITTOR_MMID", "9211001")
	                .queryParam("REMITTOR_ACCNT_NUM", "37252586082")
	                .queryParam("BENE_ACCNT_NUM", "37252586082")
	                .queryParam("BENE_IFSC", "SBIN0020366");

	        String finalUrl = builder.toUriString();

	        System.out.println("Hitting URL: " + finalUrl);

	        try {
	            String response = getTemplate().getForObject(finalUrl, String.class);
	            System.out.println("Response " + i + ": " + response);
	        } catch (Exception e) {
	            System.err.println("Error on request " + i + ": " + e.getMessage());
	        }
	    }
	}
	public static void main(String[] args) {
		new ValAddTest(). hitUrlTenTimes();
	}
}
