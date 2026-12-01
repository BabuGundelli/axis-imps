package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAnyElement;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"sendmessageResult"})
@XmlRootElement(name = "SENDMESSAGEResponse")
public class SENDMESSAGEResponse {
  @XmlElement(name = "SENDMESSAGEResult")
  protected SENDMESSAGEResult sendmessageResult;
  
  public SENDMESSAGEResult getSENDMESSAGEResult() {
    return this.sendmessageResult;
  }
  
  public void setSENDMESSAGEResult(SENDMESSAGEResult value) {
    this.sendmessageResult = value;
  }
  
  @XmlAccessorType(XmlAccessType.FIELD)
  @XmlType(name = "", propOrder = {"any"})
  public static class SENDMESSAGEResult {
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
