package olivecrypto.imps.benelookup.esb.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CommonResponse {

	public Response response;

	public Response getResponse() {
		return response;
	}

}
