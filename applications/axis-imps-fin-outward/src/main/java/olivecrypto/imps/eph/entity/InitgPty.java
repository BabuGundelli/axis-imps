package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class InitgPty {
	@XmlElement
	private String Nm;
	@XmlElement
	private Id Id;

	public String getNm() {
		return Nm;
	}

	public void setNm(String Nm) {
		this.Nm = Nm;
	}

	public Id getId() {
		return Id;
	}

	public void setId(Id Id) {
		this.Id = Id;
	}

	@Override
	public String toString() {
		return "ClassPojo [Nm = " + Nm + ", Id = " + Id + "]";
	}
}