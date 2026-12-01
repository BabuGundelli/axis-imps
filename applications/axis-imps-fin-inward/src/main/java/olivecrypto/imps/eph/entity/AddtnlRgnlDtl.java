package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="AddtnlRgnlDtl")
@XmlType(name="",propOrder={"Code","Dtl"})
public class AddtnlRgnlDtl {
	@XmlElement
	private String Code;
	@XmlElement
	private String Dtl;

	public String getCode() {
		return Code;
	}

	public void setCode(String Code) {
		this.Code = Code;
	}

	public String getDtl() {
		return Dtl;
	}

	public void setDtl(String Dtl) {
		this.Dtl = Dtl;
	}

	@Override
	public String toString() {
		return "ClassPojo [Code = " + Code + ", Dtl = " + Dtl + "]";
	}
}
