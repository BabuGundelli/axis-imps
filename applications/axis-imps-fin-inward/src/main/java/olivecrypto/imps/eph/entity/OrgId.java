package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class OrgId {
	@XmlElement
	private String BICOrBEI;
	@XmlElement(name="Othr")
	private Othr othr;

	public String getBICOrBEI() {
		return BICOrBEI;
	}

	public void setBICOrBEI(String bICOrBEI) {
		BICOrBEI = bICOrBEI;
	}

	public Othr getOthr() {
		return othr;
	}

	public void setOthr(Othr othr) {
		this.othr = othr;
	}

}
