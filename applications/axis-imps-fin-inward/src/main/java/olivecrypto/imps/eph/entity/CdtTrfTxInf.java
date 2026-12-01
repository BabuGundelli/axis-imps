package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="CdtTrfTxInf")
@XmlType(name="",propOrder={"PmtId","PmtTpInf","Amt","CdtrAgt","Cdtr","CdtrAcct","UltmtCdtr","InstrForCdtrAgt","InstrForDbtrAgt"})
public class CdtTrfTxInf {
	@XmlElement
	private Amt Amt;
	@XmlElement
	private CdtrAcct CdtrAcct;
	@XmlElement
	private InstrForCdtrAgt InstrForCdtrAgt;
	@XmlElement
	private Cdtr Cdtr;
	@XmlElement
	private CdtrAgt CdtrAgt;
	@XmlElement
	private PmtId PmtId;
	@XmlElement
	private String InstrForDbtrAgt;
	@XmlElement
	private UltmtCdtr UltmtCdtr;
	@XmlElement
	private PmtTpInf PmtTpInf;

	public Amt getAmt() {
		return Amt;
	}

	public void setAmt(Amt Amt) {
		this.Amt = Amt;
	}

	public CdtrAcct getCdtrAcct() {
		return CdtrAcct;
	}

	public void setCdtrAcct(CdtrAcct CdtrAcct) {
		this.CdtrAcct = CdtrAcct;
	}

	public InstrForCdtrAgt getInstrForCdtrAgt() {
		return InstrForCdtrAgt;
	}

	public void setInstrForCdtrAgt(InstrForCdtrAgt InstrForCdtrAgt) {
		this.InstrForCdtrAgt = InstrForCdtrAgt;
	}

	public Cdtr getCdtr() {
		return Cdtr;
	}

	public void setCdtr(Cdtr Cdtr) {
		this.Cdtr = Cdtr;
	}

	public CdtrAgt getCdtrAgt() {
		return CdtrAgt;
	}

	public void setCdtrAgt(CdtrAgt CdtrAgt) {
		this.CdtrAgt = CdtrAgt;
	}

	public PmtId getPmtId() {
		return PmtId;
	}

	public void setPmtId(PmtId PmtId) {
		this.PmtId = PmtId;
	}

	public String getInstrForDbtrAgt() {
		return InstrForDbtrAgt;
	}

	public void setInstrForDbtrAgt(String InstrForDbtrAgt) {
		this.InstrForDbtrAgt = InstrForDbtrAgt;
	}

	public UltmtCdtr getUltmtCdtr() {
		return UltmtCdtr;
	}

	public void setUltmtCdtr(UltmtCdtr UltmtCdtr) {
		this.UltmtCdtr = UltmtCdtr;
	}

	public PmtTpInf getPmtTpInf() {
		return PmtTpInf;
	}

	public void setPmtTpInf(PmtTpInf PmtTpInf) {
		this.PmtTpInf = PmtTpInf;
	}

	@Override
	public String toString() {
		return "ClassPojo [Amt = " + Amt + ", CdtrAcct = " + CdtrAcct + ", InstrForCdtrAgt = " + InstrForCdtrAgt
				+ ", Cdtr = " + Cdtr + ", CdtrAgt = " + CdtrAgt + ", PmtId = " + PmtId + ", InstrForDbtrAgt = "
				+ InstrForDbtrAgt + ", UltmtCdtr = " + UltmtCdtr + ", PmtTpInf = " + PmtTpInf + "]";
	}
}
