package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class CtctDtls {
	@XmlElement
	private String EmailAdr;

	public String getEmailAdr() {
		return EmailAdr;
	}

	public void setEmailAdr(String EmailAdr) {
		this.EmailAdr = EmailAdr;
	}

	@Override
	public String toString() {
		return "ClassPojo [EmailAdr = " + EmailAdr + "]";
	}
}