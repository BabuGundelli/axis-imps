package olivecrypto.imps.benelookup.esb.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Body {

	public GetBeneficiaryNameRequest getBeneficiaryNameRequest;

	public GetBeneficiaryNameResponse getBeneficiaryNameResponse;
}