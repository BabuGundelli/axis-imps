package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAnyElement;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"servsrchaxResult"})
@XmlRootElement(name = "SERVSRCHAXResponse")
public class SERVSRCHAXResponse {
  @XmlElement(name = "SERVSRCHAXResult")
  protected SERVSRCHAXResult servsrchaxResult;
  
  public SERVSRCHAXResult getSERVSRCHAXResult() {
    return this.servsrchaxResult;
  }
  
  public void setSERVSRCHAXResult(SERVSRCHAXResult value) {
    this.servsrchaxResult = value;
  }
  
  @XmlAccessorType(XmlAccessType.FIELD)
  @XmlType(name = "", propOrder = {"any"})
  public static class SERVSRCHAXResult {
    @XmlAnyElement(lax = true)
    protected Object any;
    
    public Object getAny() {
      return this.any;
    }
    
    public void setAny(Object value) {
      this.any = value;
    }
  }
}
