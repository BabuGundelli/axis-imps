package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class Id {
	@XmlElement
	private Othr Othr;
	@XmlElement(name="OrgId")
	private OrgId orgId;

	public OrgId getOrgId() {
		return orgId;
	}

	public Othr getOthr() {
		return Othr;
	}

	public void setOrgId(OrgId orgId) {
		this.orgId = orgId;
	}

	public void setOthr(Othr Othr) {
		this.Othr = Othr;
	}

	
}
