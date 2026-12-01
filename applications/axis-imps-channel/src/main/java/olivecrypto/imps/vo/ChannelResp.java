package olivecrypto.imps.vo;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ChannelResp {

	public String responsecode;

    public String description;

    public String remittername; 

    public String beneficiaryname;

    public String benficiaryacctype;

    public String remitteracctype;

    public String rrn;
    
    public String requestid; 

    public String txndate;

    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    public long checksum; 

    public String txnid;
}
