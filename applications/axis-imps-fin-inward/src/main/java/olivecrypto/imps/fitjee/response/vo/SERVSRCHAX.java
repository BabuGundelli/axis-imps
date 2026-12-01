package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"vsearchby", "vsearchval", "vprodcode", "vservtype"})
@XmlRootElement(name = "SERVSRCHAX")
public class SERVSRCHAX {
  @XmlElement(name = "VSEARCHBY")
  protected String vsearchby;
  
  @XmlElement(name = "VSEARCHVAL")
  protected String vsearchval;
  
  @XmlElement(name = "VPRODCODE")
  protected String vprodcode;
  
  @XmlElement(name = "VSERVTYPE")
  protected String vservtype;
  
  public String getVSEARCHBY() {
    return this.vsearchby;
  }
  
  public void setVSEARCHBY(String value) {
    this.vsearchby = value;
  }
  
  public String getVSEARCHVAL() {
    return this.vsearchval;
  }
  
  public void setVSEARCHVAL(String value) {
    this.vsearchval = value;
  }
  
  public String getVPRODCODE() {
    return this.vprodcode;
  }
  
  public void setVPRODCODE(String value) {
    this.vprodcode = value;
  }
  
  public String getVSERVTYPE() {
    return this.vservtype;
  }
  
  public void setVSERVTYPE(String value) {
    this.vservtype = value;
  }
}
