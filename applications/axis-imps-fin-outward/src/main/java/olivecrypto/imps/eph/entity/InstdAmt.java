package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlValue;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="InstdAmt")
public class InstdAmt {
	
	

	  @XmlAttribute(name="Ccy")
	private String Ccy;
	  @XmlValue
	  protected String value;
	  
	  

	public String getCcy() {
		return Ccy;
	}

	public String getValue() {
		return value;
	}

	public void setCcy(String ccy) {
		Ccy = ccy;
	}

	public void setValue(String value) {
		this.value = value;
	}
	

}
