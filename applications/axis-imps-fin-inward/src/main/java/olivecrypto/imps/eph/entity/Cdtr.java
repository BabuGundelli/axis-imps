package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class Cdtr {
	@XmlElement
	private String Nm;

	public String getNm() {
		return Nm;
	}

	public void setNm(String Nm) {
		this.Nm = Nm;
	}

	@Override
	public String toString() {
		return "ClassPojo [Nm = " + Nm + "]";
	}
}