package olivecrypto.imps.integration;

import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.data.DeviceInfo;
import olivecrypto.imps.data.Head;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.IdentityConstant;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.PayerConstant;
import olivecrypto.imps.msg.ReqValAdd;
import olivecrypto.imps.msg.WhiteListedConstant;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.IMPSConstants;
import olivecrypto.imps.util.Log;

public class ValAddTest {

	
	
	RestTemplate getTemplate() {
		
		return new RestTemplate();
	}
	
	public Payer getPayerTag() {
			Payer payer = new Payer();
			payer.setAddr("axb" + "@" + "axb");
			payer.setName("hjk");
			payer.setSeqNum(IMPSConstants.PAYER_SEQNUM);
			payer.setType(PayerConstant.PERSON.name());
			payer.setCode("4129");
			payer.setIdentityId("hjk");
			payer.setIdentityType(IdentityConstant.BANK.name());
			payer.setIdentityVerifiedName("babbu");
			payer.setRatingVerifiedAddress(WhiteListedConstant.TRUE.name());
			DeviceInfo device = new DeviceInfo();
			device.setMobile("6303633231");
//			String bankName =  impsProperties.();
			String mobileNumberPart = "MOB"
					+ "916303633231".substring("6303633231".length() - 10);
			String suffixPart = "IN";
			int fixedContentLength = "AXB" .length()+ mobileNumberPart.length() + suffixPart.length(); // 18
			int spacesToAdd = 40 - fixedContentLength; // 22 spaces
			String paddingSpaces = " ".repeat(spacesToAdd);
			String result = "AXB" + paddingSpaces + mobileNumberPart + suffixPart;
			device.setLocation(result);
			device.setType("MOBILE");
			device.setCardAccTrId("AXIS"
					+ "916303633231".substring("916303633231".length() - (8 - "AXB".length())));
			device.setCardAccIdCode("AXB" + "916303633231");
			payer.setDevice(device);
			payer.acAddrType = AddressType.ACCOUNT.name();
			payer.actype = "SAVINGS";
			payer.acifsc = "SBIN0020366";
			payer.acnum = "1234567890";
			return payer;
		
	}

	public Payee getPayeeTag(String beneAccno, String beneIfsc, String remittername) {
		Payee payee = new Payee();
		payee.setSeqNum(IMPSConstants.PAYEES_SEQNUM);
		payee.setCode("0000");
		payee.setType(PayerConstant.PERSON.name());
		payee.setIdentityId("");
		payee.setIdentityType(IdentityConstant.ACCOUNT.name());
		payee.setIdentityVerifiedName(remittername);
		payee.setActype("SAVINGS");
		payee.setAcAddrType(AddressType.ACCOUNT.name());
		payee.setAcifsc(beneIfsc);
		payee.setAcnum(beneAccno);
		return payee;
	}
	ReqValAdd prepare() {
		ReqValAdd req = null;
		try {
			Head head=new Head();
			head.setMsgId("ghjk");
			head.setOrgId("NPCI");
			head.setProdType("IMPS");
			head.setTs("2025-07-23T16:40:04.906+05:30");
			head.setVer("2.0");
			Txn txn =new Txn();
			txn.setId("AXBaa6cc745db11433d823e8d1ec7eef829");
			txn.setNote("nm");
			txn.setCustRef("1234567");
			txn.setRefId("678");
			txn.setRefUrl("https://www.npci.org.in/");
			txn.setTs(DateUtil.getDate().toString());
			txn.setType(PayConstant.NAME_ENQ.name());
			txn.setInitiationMode(IMPSConstants.INITIATIONMODE);
			txn.setId("rtyui");
			txn.setAction("ghj");
			req = new ReqValAddBuilder()
					.create()
					.withHead(head)
					.withTxn(txn)
					.withPayer(getPayerTag(), "SBIN0020366")
					.withPayee(getPayeeTag("37183290432", "UTIB1234", "dsjak"))
					.build();
		} catch (MessageBuilderException e) {
			e.printStackTrace();
		}
		return req;
	}

	void postReq() {
		ReqValAdd req = new ValAddTest().prepare();
		try {
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_XML);
			headers.setAccept(List.of(MediaType.APPLICATION_XML));
			HttpEntity<ReqValAdd> request = new HttpEntity<ReqValAdd>(req, headers);
			Ack ack = new ValAddTest().getTemplate().postForObject(
					"http://localhost:9145/imps/ReqValAdd/2.0/urn:txnid:AXBa5f83379d51f4a228dcd0b2b59964e49", request,
					Ack.class);
			System.out.println(Log.toXml(req));
			System.out.println(Log.toJson(ack));
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public static void main(String[] args) {
		new ValAddTest().postReq();
	}
}
