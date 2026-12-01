package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class LclInstrm {
	@XmlElement
	private String Cd;

	public String getCd() {
		return Cd;
	}

	public void setCd(String cd) {
		Cd = cd;
	}

}
