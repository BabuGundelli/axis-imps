package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement
public class Document {
	@XmlElement
	private CstmrCdtTrfInitn CstmrCdtTrfInitn;

	public CstmrCdtTrfInitn getCstmrCdtTrfInitn() {
		return CstmrCdtTrfInitn;
	}

	public void setCstmrCdtTrfInitn(CstmrCdtTrfInitn CstmrCdtTrfInitn) {
		this.CstmrCdtTrfInitn = CstmrCdtTrfInitn;
	}

	@Override
	public String toString() {
		return "ClassPojo [CstmrCdtTrfInitn = " + CstmrCdtTrfInitn + "]";
	}
}