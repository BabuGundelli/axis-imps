package olivecrypto.imps.integration;

import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ReqValAdd;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.util.Log;

public class ValAddTest {

	
	
	RestTemplate getTemplate() {
		
		return new RestTemplate();
	}
	
	

	
	P2ANamingInquiryRequest prepare() {
		P2ANamingInquiryRequest request = new P2ANamingInquiryRequest();

		request.requesttype = "N";
		request.mspid = "AXIS";
		request.requestid = "test11";
		request.remittermobilenumber = "919876543210";
		request.remittermmid = "MMID123";
		request.remitteraccno = "1234567890";
		request.beneaccno = "0987654321";
		request.beneifsc = "UBIN020366";
		request.amount = "1000";
		request.remittername = "JohnDoe";
		request.remarks = "TestTransfer";
		request.tranchannel = "MobileApp";
		request.checksum = "xyz123";
		request.txnid = "extTxn123"; // maps EXTERNAL_TRANSACTION_ID
		request.rptcode = "dev123"; // maps DEVICE_ID
// Optional fields
		return request;
	}

	void postReq() {
		P2ANamingInquiryRequest req = new ValAddTest().prepare();
		try {
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(List.of(MediaType.APPLICATION_JSON));
			HttpEntity<P2ANamingInquiryRequest> request = new HttpEntity<P2ANamingInquiryRequest>(req, headers);
			P2AResponse ack = new ValAddTest().getTemplate().postForObject(
					"http://localhost:9145/imps/P2AReqValAdd/txnId:AXBa5f83379d51f4a228dcd0b2b59964e49", request,
					P2AResponse.class);
//			System.out.println(Log.toXml(req));
			System.out.println(Log.toJson(ack));
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public static void main(String[] args) {
		new ValAddTest().postReq();
	}
}
