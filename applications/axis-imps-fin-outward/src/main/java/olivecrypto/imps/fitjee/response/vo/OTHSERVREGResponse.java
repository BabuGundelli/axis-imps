package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAnyElement;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"othservregResult"})
@XmlRootElement(name = "OTHSERVREGResponse")
public class OTHSERVREGResponse {
  @XmlElement(name = "OTHSERVREGResult")
  protected OTHSERVREGResult othservregResult;
  
  public OTHSERVREGResult getOTHSERVREGResult() {
    return this.othservregResult;
  }
  
  public void setOTHSERVREGResult(OTHSERVREGResult value) {
    this.othservregResult = value;
  }
  
  @XmlAccessorType(XmlAccessType.FIELD)
  @XmlType(name = "", propOrder = {"any"})
  public static class OTHSERVREGResult {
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
