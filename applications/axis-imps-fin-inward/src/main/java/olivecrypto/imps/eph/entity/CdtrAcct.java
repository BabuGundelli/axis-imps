package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name="CdtrAcct")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name="",propOrder={"Id","Ccy"})
public class CdtrAcct {
	@XmlElement
	private String Ccy;
	@XmlElement
	private Id Id;

	public String getCcy() {
		return Ccy;
	}

	public void setCcy(String Ccy) {
		this.Ccy = Ccy;
	}

	public Id getId() {
		return Id;
	}

	public void setId(Id Id) {
		this.Id = Id;
	}

	@Override
	public String toString() {
		return "ClassPojo [Ccy = " + Ccy + ", Id = " + Id + "]";
	}
}
