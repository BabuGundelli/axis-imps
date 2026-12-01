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
@XmlType(name = "", propOrder = {"ibankmobemailResult"})
@XmlRootElement(name = "IBANKMOBEMAILResponse")
public class IBANKMOBEMAILResponse {
  @XmlElement(name = "IBANKMOBEMAILResult")
  protected IBANKMOBEMAILResult ibankmobemailResult;
  
  public IBANKMOBEMAILResult getIBANKMOBEMAILResult() {
    return this.ibankmobemailResult;
  }
  
  public void setIBANKMOBEMAILResult(IBANKMOBEMAILResult value) {
    this.ibankmobemailResult = value;
  }
  
  @XmlAccessorType(XmlAccessType.FIELD)
  @XmlType(name = "", propOrder = {"content"})
  public static class IBANKMOBEMAILResult {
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
