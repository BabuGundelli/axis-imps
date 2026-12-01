package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"vaction", "vcif", "vothservtype", "vothservval", "vothservdtl", "vprodtype", "vprodval", "vproddtl", "venableflg", "vothservidentifier1", "vothservidentifier2", "vothservidentifier3", "vothservidentifier4", "vothservidentifier5", "vrcreid", "vrmodid", "vremarks"})
@XmlRootElement(name = "OTHSERVREG")
public class OTHSERVREG {
  @XmlElement(name = "VACTION")
  protected String vaction;
  
  @XmlElement(name = "VCIF")
  protected String vcif;
  
  @XmlElement(name = "VOTHSERVTYPE")
  protected String vothservtype;
  
  @XmlElement(name = "VOTHSERVVAL")
  protected String vothservval;
  
  @XmlElement(name = "VOTHSERVDTL")
  protected String vothservdtl;
  
  @XmlElement(name = "VPRODTYPE")
  protected String vprodtype;
  
  @XmlElement(name = "VPRODVAL")
  protected String vprodval;
  
  @XmlElement(name = "VPRODDTL")
  protected String vproddtl;
  
  @XmlElement(name = "VENABLEFLG")
  protected String venableflg;
  
  @XmlElement(name = "VOTHSERVIDENTIFIER1")
  protected String vothservidentifier1;
  
  @XmlElement(name = "VOTHSERVIDENTIFIER2")
  protected String vothservidentifier2;
  
  @XmlElement(name = "VOTHSERVIDENTIFIER3")
  protected String vothservidentifier3;
  
  @XmlElement(name = "VOTHSERVIDENTIFIER4")
  protected String vothservidentifier4;
  
  @XmlElement(name = "VOTHSERVIDENTIFIER5")
  protected String vothservidentifier5;
  
  @XmlElement(name = "VRCREID")
  protected String vrcreid;
  
  @XmlElement(name = "VRMODID")
  protected String vrmodid;
  
  @XmlElement(name = "VREMARKS")
  protected String vremarks;
  
  public String getVACTION() {
    return this.vaction;
  }
  
  public String getVCIF() {
    return this.vcif;
  }
  
  public String getVENABLEFLG() {
    return this.venableflg;
  }
  
  public String getVOTHSERVDTL() {
    return this.vothservdtl;
  }
  
  public String getVOTHSERVIDENTIFIER1() {
    return this.vothservidentifier1;
  }
  
  public String getVOTHSERVIDENTIFIER2() {
    return this.vothservidentifier2;
  }
  
  public String getVOTHSERVIDENTIFIER3() {
    return this.vothservidentifier3;
  }
  
  public String getVOTHSERVIDENTIFIER4() {
    return this.vothservidentifier4;
  }
  
  public String getVOTHSERVIDENTIFIER5() {
    return this.vothservidentifier5;
  }
  
  public String getVOTHSERVTYPE() {
    return this.vothservtype;
  }
  
  public String getVOTHSERVVAL() {
    return this.vothservval;
  }
  
  public String getVPRODDTL() {
    return this.vproddtl;
  }
  
  public String getVPRODTYPE() {
    return this.vprodtype;
  }
  
  public String getVPRODVAL() {
    return this.vprodval;
  }
  
  public String getVRCREID() {
    return this.vrcreid;
  }
  
  public String getVREMARKS() {
    return this.vremarks;
  }
  
  public String getVRMODID() {
    return this.vrmodid;
  }
  
  public void setVACTION(String value) {
    this.vaction = value;
  }
  
  public void setVCIF(String value) {
    this.vcif = value;
  }
  
  public void setVENABLEFLG(String value) {
    this.venableflg = value;
  }
  
  public void setVOTHSERVDTL(String value) {
    this.vothservdtl = value;
  }
  
  public void setVOTHSERVIDENTIFIER1(String value) {
    this.vothservidentifier1 = value;
  }
  
  public void setVOTHSERVIDENTIFIER2(String value) {
    this.vothservidentifier2 = value;
  }
  
  public void setVOTHSERVIDENTIFIER3(String value) {
    this.vothservidentifier3 = value;
  }
  
  public void setVOTHSERVIDENTIFIER4(String value) {
    this.vothservidentifier4 = value;
  }
  
  public void setVOTHSERVIDENTIFIER5(String value) {
    this.vothservidentifier5 = value;
  }
  
  public void setVOTHSERVTYPE(String value) {
    this.vothservtype = value;
  }
  
  public void setVOTHSERVVAL(String value) {
    this.vothservval = value;
  }
  
  public void setVPRODDTL(String value) {
    this.vproddtl = value;
  }
  
  public void setVPRODTYPE(String value) {
    this.vprodtype = value;
  }
  
  public void setVPRODVAL(String value) {
    this.vprodval = value;
  }
  
  public void setVRCREID(String value) {
    this.vrcreid = value;
  }
  
  public void setVREMARKS(String value) {
    this.vremarks = value;
  }
  
  public void setVRMODID(String value) {
    this.vrmodid = value;
  }
}
