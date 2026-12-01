package olivecrypto.imps.eph.entity;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="NtnlSpcfc")
public class NtnlSpcfc {
	@XmlElement
	private AddtnlRgnlDtl[] AddtnlRgnlDtl;
	
	public AddtnlRgnlDtl[] getAddtnlRgnlDtl() {
		return AddtnlRgnlDtl;
	}

	public void setAddtnlRgnlDtl(AddtnlRgnlDtl[] AddtnlRgnlDtl) {
		this.AddtnlRgnlDtl = AddtnlRgnlDtl;
	}

	@Override
	public String toString() {
		return "ClassPojo [AddtnlRgnlDtl = " + AddtnlRgnlDtl + "]";
	}
}
