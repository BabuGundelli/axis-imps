package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="DbtrAcct")
@XmlType(name="",propOrder={"Id","Ccy"})
public class DbtrAcct {
	@XmlElement
	private Id Id;

	
	@XmlElement
	private String Ccy;
	
	
	public String getCcy() {
		return Ccy;
	}

	public void setCcy(String ccy) {
		Ccy = ccy;
	}

	public Id getId() {
		return Id;
	}

	public void setId(Id Id) {
		this.Id = Id;
	}

	@Override
	public String toString() {
		return "ClassPojo [Id = " + Id + "]";
	}
}
