package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "HubPaymentMsgHdr")
@XmlType(name="",propOrder={"MsgTp","MsgVs","MsgRef","BrchBICCd","Repair","OpMd","Chnl"})
public class HubPaymentMsgHdr {
	@XmlElement
	private String BrchBICCd;
	@XmlElement
	private String MsgVs;
	@XmlElement
	private String OpMd;
	@XmlElement
	private String MsgTp;
	@XmlElement
	private String Chnl;
	@XmlElement
	private String Repair;
	
	@XmlElement
	private String MsgRef;

	public String getBrchBICCd() {
		return BrchBICCd;
	}

	public String getChnl() {
		return Chnl;
	}

	public String getMsgRef() {
		return MsgRef;
	}

	public String getMsgTp() {
		return MsgTp;
	}

	public String getMsgVs() {
		return MsgVs;
	}

	public String getOpMd() {
		return OpMd;
	}

	public String getRepair() {
		return Repair;
	}

	public void setBrchBICCd(String BrchBICCd) {
		this.BrchBICCd = BrchBICCd;
	}

	

	public void setChnl(String chnl) {
		Chnl = chnl;
	}

	public void setMsgRef(String msgRef) {
		MsgRef = msgRef;
	}

	public void setMsgTp(String MsgTp) {
		this.MsgTp = MsgTp;
	}

	public void setMsgVs(String MsgVs) {
		this.MsgVs = MsgVs;
	}

	public void setOpMd(String OpMd) {
		this.OpMd = OpMd;
	}

	public void setRepair(String Repair) {
		this.Repair = Repair;
	}

	@Override
	public String toString() {
		return "ClassPojo [BrchBICCd = " + BrchBICCd + ", MsgVs = " + MsgVs + ", OpMd = " + OpMd + ", MsgTp = " + MsgTp
				+ ", TrgtChnl = " + Chnl + ", Repair = " + Repair + "]";
	}
}