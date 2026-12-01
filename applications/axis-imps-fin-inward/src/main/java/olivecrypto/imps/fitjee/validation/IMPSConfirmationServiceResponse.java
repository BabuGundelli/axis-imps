package olivecrypto.imps.fitjee.validation;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"impsConfirmationServiceResult"})
@XmlRootElement(name = "IMPSConfirmationServiceResponse")
public class IMPSConfirmationServiceResponse {
  @XmlElement(name = "IMPSConfirmationServiceResult")
  protected UserConfirmationParameter impsConfirmationServiceResult;
  
  public UserConfirmationParameter getIMPSConfirmationServiceResult() {
    return this.impsConfirmationServiceResult;
  }
  
  public void setIMPSConfirmationServiceResult(UserConfirmationParameter value) {
    this.impsConfirmationServiceResult = value;
  }
}
