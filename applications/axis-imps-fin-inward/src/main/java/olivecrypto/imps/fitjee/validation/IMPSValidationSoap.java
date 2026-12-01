package olivecrypto.imps.fitjee.validation;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.ws.RequestWrapper;
import jakarta.xml.ws.ResponseWrapper;

@WebService(name = "IMPSValidationSoap", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/")
@XmlSeeAlso({ObjectFactory.class})
public interface IMPSValidationSoap {
  @WebMethod(operationName = "IMPSValidationService", action = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/IMPSValidationService")
  @WebResult(name = "IMPSValidationServiceResult", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/")
  @RequestWrapper(localName = "IMPSValidationService", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/", className = "https.www_fiitjeelogin_com.impsvalidation.IMPSValidationService")
  @ResponseWrapper(localName = "IMPSValidationServiceResponse", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/", className = "https.www_fiitjeelogin_com.impsvalidation.IMPSValidationServiceResponse")
  ValidUserParameter impsValidationService(@WebParam(name = "TxnID", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString1, @WebParam(name = "AccountNo", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString2, @WebParam(name = "Amount", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString3, @WebParam(name = "Remarks", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString4, @WebParam(name = "ReqDateTime", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString5);
  
  @WebMethod(operationName = "IMPSConfirmationService", action = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/IMPSConfirmationService")
  @WebResult(name = "IMPSConfirmationServiceResult", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/")
  @RequestWrapper(localName = "IMPSConfirmationService", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/", className = "https.www_fiitjeelogin_com.impsvalidation.IMPSConfirmationService")
  @ResponseWrapper(localName = "IMPSConfirmationServiceResponse", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/", className = "https.www_fiitjeelogin_com.impsvalidation.IMPSConfirmationServiceResponse")
  UserConfirmationParameter impsConfirmationService(@WebParam(name = "TxnID", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString1, @WebParam(name = "TxnNo", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString2, @WebParam(name = "AccountNo", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString3, @WebParam(name = "Amount", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString4, @WebParam(name = "Remarks", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString5, @WebParam(name = "ReqDateTime", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString6, @WebParam(name = "Response", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/") String paramString7);
}
