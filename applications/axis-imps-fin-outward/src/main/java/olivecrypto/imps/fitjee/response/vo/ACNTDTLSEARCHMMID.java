package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"vchancode", "vmobileno", "vmmid"})
@XmlRootElement(name = "ACNTDTLSEARCHMMID")
public class ACNTDTLSEARCHMMID {
  @XmlElement(name = "VCHANCODE")
  protected String vchancode;
  
  @XmlElement(name = "VMOBILENO")
  protected String vmobileno;
  
  @XmlElement(name = "VMMID")
  protected String vmmid;
  
  public String getVCHANCODE() {
    return this.vchancode;
  }
  
  public void setVCHANCODE(String value) {
    this.vchancode = value;
  }
  
  public String getVMOBILENO() {
    return this.vmobileno;
  }
  
  public void setVMOBILENO(String value) {
    this.vmobileno = value;
  }
  
  public String getVMMID() {
    return this.vmmid;
  }
  
  public void setVMMID(String value) {
    this.vmmid = value;
  }
}
