package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"custid"})
@XmlRootElement(name = "IBANKMOBEMAIL")
public class IBANKMOBEMAIL {
  @XmlElement(name = "CUST_ID")
  protected String custid;
  
  public String getCUSTID() {
    return this.custid;
  }
  
  public void setCUSTID(String value) {
    this.custid = value;
  }
}
