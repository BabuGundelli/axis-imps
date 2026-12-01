package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "PmtInf")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "PmtInfId", "PmtMtd", "NbOfTxs", "CtrlSum", "PmtTpInf", "ReqdExctnDt", "Dbtr",
		"DbtrAcct", "DbtrAgt", "NtnlSpcfc","CdtTrfTxInf"})
public class PmtInf {
	@XmlElement
	private String PmtInfId;
	@XmlElement
	private String PmtMtd;
	@XmlElement
	private String NbOfTxs;
	@XmlElement
	private String CtrlSum;
	@XmlElement
	private String ReqdExctnDt;
	@XmlElement
	private PmtTpInf PmtTpInf;

	@XmlElement
	private Dbtr Dbtr;

	@XmlElement
	private DbtrAcct DbtrAcct;

	@XmlElement
	private DbtrAgt DbtrAgt;

	@XmlElement
	private NtnlSpcfc NtnlSpcfc;
	@XmlElement
	private CdtTrfTxInf CdtTrfTxInf;

	public String getReqdExctnDt() {
		return ReqdExctnDt;
	}

	public void setReqdExctnDt(String ReqdExctnDt) {
		this.ReqdExctnDt = ReqdExctnDt;
	}

	public CdtTrfTxInf getCdtTrfTxInf() {
		return CdtTrfTxInf;
	}

	public void setCdtTrfTxInf(CdtTrfTxInf CdtTrfTxInf) {
		this.CdtTrfTxInf = CdtTrfTxInf;
	}

	public String getCtrlSum() {
		return CtrlSum;
	}

	public void setCtrlSum(String CtrlSum) {
		this.CtrlSum = CtrlSum;
	}

	public Dbtr getDbtr() {
		return Dbtr;
	}

	public void setDbtr(Dbtr Dbtr) {
		this.Dbtr = Dbtr;
	}

	public String getPmtMtd() {
		return PmtMtd;
	}

	public void setPmtMtd(String PmtMtd) {
		this.PmtMtd = PmtMtd;
	}

	public DbtrAcct getDbtrAcct() {
		return DbtrAcct;
	}

	public void setDbtrAcct(DbtrAcct DbtrAcct) {
		this.DbtrAcct = DbtrAcct;
	}

	public String getNbOfTxs() {
		return NbOfTxs;
	}

	public void setNbOfTxs(String NbOfTxs) {
		this.NbOfTxs = NbOfTxs;
	}

	public DbtrAgt getDbtrAgt() {
		return DbtrAgt;
	}

	public void setDbtrAgt(DbtrAgt DbtrAgt) {
		this.DbtrAgt = DbtrAgt;
	}

	public String getPmtInfId() {
		return PmtInfId;
	}

	public void setPmtInfId(String PmtInfId) {
		this.PmtInfId = PmtInfId;
	}

	public PmtTpInf getPmtTpInf() {
		return PmtTpInf;
	}

	public void setPmtTpInf(PmtTpInf PmtTpInf) {
		this.PmtTpInf = PmtTpInf;
	}

	public NtnlSpcfc getNtnlSpcfc() {
		return NtnlSpcfc;
	}

	public void setNtnlSpcfc(NtnlSpcfc NtnlSpcfc) {
		this.NtnlSpcfc = NtnlSpcfc;
	}

	@Override
	public String toString() {
		return "ClassPojo [ReqdExctnDt = " + ReqdExctnDt + ", CdtTrfTxInf = " + CdtTrfTxInf + ", CtrlSum = " + CtrlSum
				+ ", Dbtr = " + Dbtr + ", PmtMtd = " + PmtMtd + ", DbtrAcct = " + DbtrAcct + ", NbOfTxs = " + NbOfTxs
				+ ", DbtrAgt = " + DbtrAgt + ", PmtInfId = " + PmtInfId + ", PmtTpInf = " + PmtTpInf + ", NtnlSpcfc = "
				+ NtnlSpcfc + "]";
	}
}
