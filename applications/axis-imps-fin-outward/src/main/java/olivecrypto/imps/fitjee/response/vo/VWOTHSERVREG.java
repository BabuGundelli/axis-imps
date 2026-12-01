package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"vchancode", "vsrchparamtype", "vsrchparamval"})
@XmlRootElement(name = "VWOTHSERVREG")
public class VWOTHSERVREG {
  @XmlElement(name = "VCHANCODE")
  protected String vchancode;
  
  @XmlElement(name = "VSRCHPARAMTYPE")
  protected String vsrchparamtype;
  
  @XmlElement(name = "VSRCHPARAMVAL")
  protected String vsrchparamval;
  
  public String getVCHANCODE() {
    return this.vchancode;
  }
  
  public void setVCHANCODE(String value) {
    this.vchancode = value;
  }
  
  public String getVSRCHPARAMTYPE() {
    return this.vsrchparamtype;
  }
  
  public void setVSRCHPARAMTYPE(String value) {
    this.vsrchparamtype = value;
  }
  
  public String getVSRCHPARAMVAL() {
    return this.vsrchparamval;
  }
  
  public void setVSRCHPARAMVAL(String value) {
    this.vsrchparamval = value;
  }
}
