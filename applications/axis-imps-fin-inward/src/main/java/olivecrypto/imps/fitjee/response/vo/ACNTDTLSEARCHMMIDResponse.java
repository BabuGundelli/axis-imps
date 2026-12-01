package olivecrypto.imps.fitjee.response.vo;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAnyElement;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"acntdtlsearchmmidResult"})
@XmlRootElement(name = "ACNTDTLSEARCHMMIDResponse")
public class ACNTDTLSEARCHMMIDResponse {
  @XmlElement(name = "ACNTDTLSEARCHMMIDResult")
  protected ACNTDTLSEARCHMMIDResult acntdtlsearchmmidResult;
  
  public ACNTDTLSEARCHMMIDResult getACNTDTLSEARCHMMIDResult() {
    return this.acntdtlsearchmmidResult;
  }
  
  public void setACNTDTLSEARCHMMIDResult(ACNTDTLSEARCHMMIDResult value) {
    this.acntdtlsearchmmidResult = value;
  }
  
  @XmlAccessorType(XmlAccessType.FIELD)
  @XmlType(name = "", propOrder = {"any"})
  public static class ACNTDTLSEARCHMMIDResult {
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
