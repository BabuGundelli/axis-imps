package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAnyElement;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"vwothservregResult"})
@XmlRootElement(name = "VWOTHSERVREGResponse")
public class VWOTHSERVREGResponse {
  @XmlAccessorType(XmlAccessType.FIELD)
  @XmlType(name = "", propOrder = {"any"})
  public static class VWOTHSERVREGResult {
    @XmlAnyElement(lax = true)
    protected Object any;
    
    public Object getAny() {
      return this.any;
    }
    
    public void setAny(Object value) {
      this.any = value;
    }
  }
  
  @XmlElement(name = "VWOTHSERVREGResult")
  protected VWOTHSERVREGResult vwothservregResult;
  
  public VWOTHSERVREGResult getVWOTHSERVREGResult() {
    return this.vwothservregResult;
  }
  
  public void setVWOTHSERVREGResult(VWOTHSERVREGResult value) {
    this.vwothservregResult = value;
  }
}
