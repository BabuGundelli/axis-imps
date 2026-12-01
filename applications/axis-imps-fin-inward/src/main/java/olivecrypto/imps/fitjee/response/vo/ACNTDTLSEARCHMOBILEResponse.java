package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAnyElement;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"acntdtlsearchmobileResult"})
@XmlRootElement(name = "ACNTDTLSEARCHMOBILEResponse")
public class ACNTDTLSEARCHMOBILEResponse {
  @XmlElement(name = "ACNTDTLSEARCHMOBILEResult")
  protected ACNTDTLSEARCHMOBILEResult acntdtlsearchmobileResult;
  
  public ACNTDTLSEARCHMOBILEResult getACNTDTLSEARCHMOBILEResult() {
    return this.acntdtlsearchmobileResult;
  }
  
  public void setACNTDTLSEARCHMOBILEResult(ACNTDTLSEARCHMOBILEResult value) {
    this.acntdtlsearchmobileResult = value;
  }
  
  @XmlAccessorType(XmlAccessType.FIELD)
  @XmlType(name = "", propOrder = {"any"})
  public static class ACNTDTLSEARCHMOBILEResult {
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
