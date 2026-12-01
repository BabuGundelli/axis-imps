package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="InstrForCdtrAgt")
@XmlType(name="",propOrder={"Cd","InstrInf"})
public class InstrForCdtrAgt {
	@XmlElement
	private String Cd;
	@XmlElement
	private String InstrInf;

	public String getCd() {
		return Cd;
	}

	public void setCd(String Cd) {
		this.Cd = Cd;
	}

	public String getInstrInf() {
		return InstrInf;
	}

	public void setInstrInf(String InstrInf) {
		this.InstrInf = InstrInf;
	}

	@Override
	public String toString() {
		return "ClassPojo [Cd = " + Cd + ", InstrInf = " + InstrInf + "]";
	}
}
