package olivecrypto.imps.fitjee.validation;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"impsValidationServiceResult"})
@XmlRootElement(name = "IMPSValidationServiceResponse")
public class IMPSValidationServiceResponse {
  @XmlElement(name = "IMPSValidationServiceResult")
  protected ValidUserParameter impsValidationServiceResult;
  
  public ValidUserParameter getIMPSValidationServiceResult() {
    return this.impsValidationServiceResult;
  }
  
  public void setIMPSValidationServiceResult(ValidUserParameter value) {
    this.impsValidationServiceResult = value;
  }
}
