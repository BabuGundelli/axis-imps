package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"vmobno", "vcardno"})
@XmlRootElement(name = "CheckMobilenoReg")
public class CheckMobilenoReg {
  @XmlElement(name = "VMOBNO")
  protected String vmobno;
  
  @XmlElement(name = "VCARDNO")
  protected String vcardno;
  
  public String getVMOBNO() {
    return this.vmobno;
  }
  
  public void setVMOBNO(String value) {
    this.vmobno = value;
  }
  
  public String getVCARDNO() {
    return this.vcardno;
  }
  
  public void setVCARDNO(String value) {
    this.vcardno = value;
  }
}
