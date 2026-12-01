package olivecrypto.imps.testdata;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.p2A.P2AOutwardRequest;

public class TestData {

	public static P2AOutwardRequest getP2Areq() {
		P2AOutwardRequest req = new P2AOutwardRequest();
		req.remitterAccntNum="1234567890";
		req.beneAccntNum ="0987654321";
		req.beneIfsc = "SBIN0020366";
		req.remitterMmid="9211000";
		req.beneAccntType="SAVINGS";
		req.beneName = "BABUYADAV";
		req.reqTrace = new IMPSReqTrace("12345678iuhhuijbhy7tfvbjnij","P2A");
		return req;
	}
}
