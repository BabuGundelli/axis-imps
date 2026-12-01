package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name="Dbtr")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name="",propOrder={"Nm","PstlAdr","Id","CtctDtls"})
public class Dbtr {
	@XmlElement
	private String Nm;
	@XmlElement
	private CtctDtls CtctDtls;
	@XmlElement
	private Id Id;
	@XmlElement
	private PstlAdr PstlAdr;

	public String getNm() {
		return Nm;
	}

	public void setNm(String Nm) {
		this.Nm = Nm;
	}

	public CtctDtls getCtctDtls() {
		return CtctDtls;
	}

	public void setCtctDtls(CtctDtls CtctDtls) {
		this.CtctDtls = CtctDtls;
	}

	public Id getId() {
		return Id;
	}

	public void setId(Id Id) {
		this.Id = Id;
	}

	public PstlAdr getPstlAdr() {
		return PstlAdr;
	}

	public void setPstlAdr(PstlAdr PstlAdr) {
		this.PstlAdr = PstlAdr;
	}

	@Override
	public String toString() {
		return "ClassPojo [Nm = " + Nm + ", CtctDtls = " + CtctDtls + ", Id = " + Id + ", PstlAdr = " + PstlAdr + "]";
	}
}
