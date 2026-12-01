package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="PmtId")
@XmlType(name="",propOrder={"InstrId","EndToEndId"})
public class PmtId {
	@XmlElement
	private String InstrId;
	@XmlElement
	private String EndToEndId;

	public String getInstrId() {
		return InstrId;
	}

	public void setInstrId(String InstrId) {
		this.InstrId = InstrId;
	}

	public String getEndToEndId() {
		return EndToEndId;
	}

	public void setEndToEndId(String EndToEndId) {
		this.EndToEndId = EndToEndId;
	}

	@Override
	public String toString() {
		return "ClassPojo [InstrId = " + InstrId + ", EndToEndId = " + EndToEndId + "]";
	}
}
