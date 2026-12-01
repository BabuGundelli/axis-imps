package olivecrypto.imps.fitjee.response.vo;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAnyElement;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlMixed;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"checkMobilenoRegResult"})
@XmlRootElement(name = "CheckMobilenoRegResponse")
public class CheckMobilenoRegResponse {
  @XmlElement(name = "CheckMobilenoRegResult")
  protected CheckMobilenoRegResult checkMobilenoRegResult;
  
  public CheckMobilenoRegResult getCheckMobilenoRegResult() {
    return this.checkMobilenoRegResult;
  }
  
  public void setCheckMobilenoRegResult(CheckMobilenoRegResult value) {
    this.checkMobilenoRegResult = value;
  }
  
  @XmlAccessorType(XmlAccessType.FIELD)
  @XmlType(name = "", propOrder = {"content"})
  public static class CheckMobilenoRegResult {
    @XmlMixed
    @XmlAnyElement(lax = true)
    protected List<Object> content;
    
    public List<Object> getContent() {
      if (this.content == null)
        this.content = new ArrayList(); 
      return this.content;
    }
  }
}
