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

	public void setBrchBICCd(String BrchBICCd) {
		this.BrchBICCd = BrchBICCd;
	}

	public String getMsgVs() {
		return MsgVs;
	}

	public void setMsgVs(String MsgVs) {
		this.MsgVs = MsgVs;
	}

	public String getOpMd() {
		return OpMd;
	}

	public void setOpMd(String OpMd) {
		this.OpMd = OpMd;
	}

	public String getMsgTp() {
		return MsgTp;
	}

	public void setMsgTp(String MsgTp) {
		this.MsgTp = MsgTp;
	}

	

	public String getChnl() {
		return Chnl;
	}

	public void setChnl(String chnl) {
		Chnl = chnl;
	}

	public String getMsgRef() {
		return MsgRef;
	}

	public void setMsgRef(String msgRef) {
		MsgRef = msgRef;
	}

	public String getRepair() {
		return Repair;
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