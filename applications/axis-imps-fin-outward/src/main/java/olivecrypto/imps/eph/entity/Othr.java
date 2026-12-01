package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class Othr {
	@XmlElement
	private String Id;
	@XmlElement
	private SchmeNm schmeNm;

	public String getId() {
		return Id;
	}

	public void setId(String Id) {
		this.Id = Id;
	}

	public SchmeNm getSchmeNm() {
		return schmeNm;
	}

	public void setSchmeNm(SchmeNm schmeNm) {
		this.schmeNm = schmeNm;
	}

}