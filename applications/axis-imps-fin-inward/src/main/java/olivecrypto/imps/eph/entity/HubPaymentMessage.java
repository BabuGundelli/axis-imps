package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "HubPaymentMessage")
public class HubPaymentMessage {
	@XmlElement(name = "CstmrPmtStsRpt")
	private CstmrPmtStsRpt CstmrPmtStsRpt;
	@XmlElement(name = "HubPaymentMsgHdr")
	private HubPaymentMsgHdr HubPaymentMsgHdr;
	@XmlElement
	private HubPaymentMsgData HubPaymentMsgData;

	public CstmrPmtStsRpt getCstmrPmtStsRpt() {
		return CstmrPmtStsRpt;
	}

	public void setCstmrPmtStsRpt(CstmrPmtStsRpt CstmrPmtStsRpt) {
		this.CstmrPmtStsRpt = CstmrPmtStsRpt;
	}

	public HubPaymentMsgHdr getHubPaymentMsgHdr() {
		return HubPaymentMsgHdr;
	}

	public void setHubPaymentMsgHdr(HubPaymentMsgHdr HubPaymentMsgHdr) {
		this.HubPaymentMsgHdr = HubPaymentMsgHdr;
	}

	public HubPaymentMsgData getHubPaymentMsgData() {
		return HubPaymentMsgData;
	}

	public void setHubPaymentMsgData(HubPaymentMsgData hubPaymentMsgData) {
		HubPaymentMsgData = hubPaymentMsgData;
	}

	@Override
	public String toString() {
		return "HubPaymentMessage [CstmrPmtStsRpt=" + CstmrPmtStsRpt + ", HubPaymentMsgHdr=" + HubPaymentMsgHdr
				+ ", HubPaymentMsgData=" + HubPaymentMsgData + "]";
	}

	
}