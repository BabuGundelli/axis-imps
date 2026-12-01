package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="DbtrAgt")
public class DbtrAgt {
	@XmlElement
	private FinInstnId FinInstnId;

	public FinInstnId getFinInstnId() {
		return FinInstnId;
	}

	public void setFinInstnId(FinInstnId FinInstnId) {
		this.FinInstnId = FinInstnId;
	}

	@Override
	public String toString() {
		return "ClassPojo [FinInstnId = " + FinInstnId + "]";
	}
}
