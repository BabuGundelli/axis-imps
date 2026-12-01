package olivecrypto.imps.vo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.util.ImpsUtil;

@Valid
public class OutwardRequest {

    public IMPSReqTrace reqTrace;
    public String txnid;

    @NotNull(message = "mobserviceproviderid is Mandatory in the Request")
    public String mspid;

    @NotNull(message = "requestid is Mandatory in the Request")
    public String requestid;

    @NotNull(message = "requesttype is Mandatory in the Request")
    public String requesttype;

    @NotNull(message = "remittermobilenumber is Mandatory in the Request")
    public String remittermobilenumber;

    @NotNull(message = "remittermmid is Mandatory in the Request")
    public String remittermmid;

    public String remitteraccntnum;
    public String amount;

    public String remittername;

    public String beneaccntnum;
    public String beneifsc;
    public String benemobilenumber;
    public String benemmid;
    public String benename;
    public String beneaccnttype;

    public String remarks;
    public String traninitchannelname;
    public String checksum;
    public String chequedetails;
    public String chequedate;
    public String customerid;
    public String externaltransactionid;
    public String debitcustomerid;
    public String creditpayername;
    public String creditmessage;
    public String deviceid;
    public String userdata;
    public String sessionid;
    public String crnnumber;

    public String partyid;
    public String benepartyid;
    public String isforeignremittance;
    public String correspondentbankifsc;
    public String respondentaccountno;
    public String respondentname;
    public String originatorname;
    public String originatorid;
    public String originatoraddress;
    public String beneficiarycustomername;
    public String purposecode;
    public String charges;
    public String mcccode;
    public String instrumenttype;
    public String instrumentno;

    public String ipAddress;
    public String port;

    public String rptcode;

    public long entryTime = System.currentTimeMillis();

    public String getLatency() {
        return ImpsUtil.getLatencyOf(entryTime);
    }
}
