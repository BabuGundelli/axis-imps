package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"custid", "channelid", "flag", "mtext", "etext"})
@XmlRootElement(name = "SENDMESSAGE")
public class SENDMESSAGE {
  @XmlElement(name = "CUST_ID")
  protected String custid;
  
  @XmlElement(name = "CHANNEL_ID")
  protected String channelid;
  
  @XmlElement(name = "FLAG")
  protected String flag;
  
  @XmlElement(name = "M_TEXT")
  protected String mtext;
  
  @XmlElement(name = "E_TEXT")
  protected String etext;
  
  public String getCUSTID() {
    return this.custid;
  }
  
  public void setCUSTID(String value) {
    this.custid = value;
  }
  
  public String getCHANNELID() {
    return this.channelid;
  }
  
  public void setCHANNELID(String value) {
    this.channelid = value;
  }
  
  public String getFLAG() {
    return this.flag;
  }
  
  public void setFLAG(String value) {
    this.flag = value;
  }
  
  public String getMTEXT() {
    return this.mtext;
  }
  
  public void setMTEXT(String value) {
    this.mtext = value;
  }
  
  public String getETEXT() {
    return this.etext;
  }
  
  public void setETEXT(String value) {
    this.etext = value;
  }
}
