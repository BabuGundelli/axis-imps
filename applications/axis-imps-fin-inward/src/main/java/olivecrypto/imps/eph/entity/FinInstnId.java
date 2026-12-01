package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="FinInstnId")
@XmlType(name="",propOrder={"BIC","ClrSysMmbId","Nm","pstlAdr"})
public class FinInstnId {
	@XmlElement
	private String BIC;
	@XmlElement
	private ClrSysMmbId ClrSysMmbId;
	@XmlElement
	private String Nm;
	@XmlElement(name="PstlAdr")
	private PstlAdr pstlAdr;

	public ClrSysMmbId getClrSysMmbId() {
		return ClrSysMmbId;
	}

	public void setClrSysMmbId(ClrSysMmbId ClrSysMmbId) {
		this.ClrSysMmbId = ClrSysMmbId;
	}

	public String getBIC() {
		return BIC;
	}

	public void setBIC(String bIC) {
		BIC = bIC;
	}
	

	public String getNm() {
		return Nm;
	}

	public void setNm(String nm) {
		Nm = nm;
	}

	public PstlAdr getPstlAdr() {
		return pstlAdr;
	}

	public void setPstlAdr(PstlAdr pstlAdr) {
		this.pstlAdr = pstlAdr;
	}

	@Override
	public String toString() {
		return "FinInstnId [BIC=" + BIC + ", ClrSysMmbId=" + ClrSysMmbId + ", Nm=" + Nm + ", pstlAdr=" + pstlAdr + "]";
	}

	
	
}