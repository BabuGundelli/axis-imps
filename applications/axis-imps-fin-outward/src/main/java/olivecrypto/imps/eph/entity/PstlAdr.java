package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="PstlAdr")
@XmlType(name="",propOrder={"AdrLine"})
public class PstlAdr {
	@XmlElement
	private String[] AdrLine;

	public String[] getAdrLine() {
		return AdrLine;
	}

	public void setAdrLine(String[] AdrLine) {
		this.AdrLine = AdrLine;
	}

	@Override
	public String toString() {
		return "ClassPojo [AdrLine = " + AdrLine + "]";
	}
}