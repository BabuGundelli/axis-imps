package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"vchancode", "vsearchby", "vsearchval", "vprodcode", "vservtype"})
@XmlRootElement(name = "AXMOBONBOARD")
public class AXMOBONBOARD {
  @XmlElement(name = "VCHANCODE")
  protected String vchancode;
  
  @XmlElement(name = "VSEARCHBY")
  protected String vsearchby;
  
  @XmlElement(name = "VSEARCHVAL")
  protected String vsearchval;
  
  @XmlElement(name = "VPRODCODE")
  protected String vprodcode;
  
  @XmlElement(name = "VSERVTYPE")
  protected String vservtype;
  
  public String getVCHANCODE() {
    return this.vchancode;
  }
  
  public void setVCHANCODE(String value) {
    this.vchancode = value;
  }
  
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
