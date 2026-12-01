package olivecrypto.imps.fitjee.validation;

import javax.xml.namespace.QName;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;

@XmlRegistry
public class ObjectFactory {
  private static final QName _UserConfirmationParameter_QNAME = new QName("https://www.Fiitjeelogin.com/IMPSValidation.asmx/", "UserConfirmationParameter");
  
  private static final QName _ValidUserParameter_QNAME = new QName("https://www.Fiitjeelogin.com/IMPSValidation.asmx/", "ValidUserParameter");
  
  public IMPSValidationServiceResponse createIMPSValidationServiceResponse() {
    return new IMPSValidationServiceResponse();
  }
  
  public IMPSConfirmationService createIMPSConfirmationService() {
    return new IMPSConfirmationService();
  }
  
  public UserConfirmationParameter createUserConfirmationParameter() {
    return new UserConfirmationParameter();
  }
  
  public IMPSValidationService createIMPSValidationService() {
    return new IMPSValidationService();
  }
  
  public IMPSConfirmationServiceResponse createIMPSConfirmationServiceResponse() {
    return new IMPSConfirmationServiceResponse();
  }
  
  public ValidUserParameter createValidUserParameter() {
    return new ValidUserParameter();
  }
  
  @SuppressWarnings({ "unchecked", "rawtypes" })
@XmlElementDecl(namespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/", name = "UserConfirmationParameter")
  public JAXBElement<UserConfirmationParameter> createUserConfirmationParameter(UserConfirmationParameter value) {
    return new JAXBElement(_UserConfirmationParameter_QNAME, UserConfirmationParameter.class, null, value);
  }
  
  @SuppressWarnings({ "unchecked", "rawtypes" })
@XmlElementDecl(namespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/", name = "ValidUserParameter")
  public JAXBElement<ValidUserParameter> createValidUserParameter(ValidUserParameter value) {
    return new JAXBElement(_ValidUserParameter_QNAME, ValidUserParameter.class, null, value);
  }
}
