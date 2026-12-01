package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class OrgnlTxRef {
	@XmlElement
	private Amt Amt;
	@XmlElement
	private String ReqdExctnDt;
	@XmlElement
	private DbtrAcct DbtrAcct;
	@XmlElement
	private DbtrAgt DbtrAgt;
	@XmlElement
	private PmtTpInf PmtTpInf;

	public Amt getAmt() {
		return Amt;
	}

	public void setAmt(Amt Amt) {
		this.Amt = Amt;
	}

	public String getReqdExctnDt() {
		return ReqdExctnDt;
	}

	public void setReqdExctnDt(String ReqdExctnDt) {
		this.ReqdExctnDt = ReqdExctnDt;
	}

	public DbtrAcct getDbtrAcct() {
		return DbtrAcct;
	}

	public void setDbtrAcct(DbtrAcct DbtrAcct) {
		this.DbtrAcct = DbtrAcct;
	}

	public DbtrAgt getDbtrAgt() {
		return DbtrAgt;
	}

	public void setDbtrAgt(DbtrAgt DbtrAgt) {
		this.DbtrAgt = DbtrAgt;
	}

	public PmtTpInf getPmtTpInf() {
		return PmtTpInf;
	}

	public void setPmtTpInf(PmtTpInf PmtTpInf) {
		this.PmtTpInf = PmtTpInf;
	}

	@Override
	public String toString() {
		return "ClassPojo [Amt = " + Amt + ", ReqdExctnDt = " + ReqdExctnDt + ", DbtrAcct = " + DbtrAcct
				+ ", DbtrAgt = " + DbtrAgt + ", PmtTpInf = " + PmtTpInf + "]";
	}
}