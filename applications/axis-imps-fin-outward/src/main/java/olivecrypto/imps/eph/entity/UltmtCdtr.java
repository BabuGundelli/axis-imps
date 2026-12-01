package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class UltmtCdtr {
	@XmlElement
	private Id Id;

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