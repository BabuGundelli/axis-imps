package olivecrypto.imps.fitjee.validation;

import java.net.MalformedURLException;
import java.net.URL;

import javax.xml.namespace.QName;

import jakarta.xml.ws.Service;
import jakarta.xml.ws.WebEndpoint;
import jakarta.xml.ws.WebServiceClient;
import jakarta.xml.ws.WebServiceFeature;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@WebServiceClient(name = "IMPSValidation", targetNamespace = "https://www.Fiitjeelogin.com/IMPSValidation.asmx/", wsdlLocation = "https://www.fiitjeelogin.com/IMPSValidation.asmx?WSDL")
public class IMPSValidation extends Service {
  private static final URL IMPSVALIDATION_WSDL_LOCATION;
  
  static {
    URL url = null;
    try {
      url = new URL("https://www.fiitjeelogin.com/IMPSValidation.asmx?WSDL");
    } catch (MalformedURLException e) {
      log.error("Can not initialize the default wsdl from {}", e);
    } 
    IMPSVALIDATION_WSDL_LOCATION = url;
  }
  
  public IMPSValidation(URL wsdlLocation, QName serviceName) {
    super(wsdlLocation, serviceName);
  }
  
  public IMPSValidation() {
    super(IMPSVALIDATION_WSDL_LOCATION, new QName("https://www.Fiitjeelogin.com/IMPSValidation.asmx/", "IMPSValidation"));
  }
  
  @WebEndpoint(name = "IMPSValidationSoap")
  public IMPSValidationSoap getIMPSValidationSoap() {
    return (IMPSValidationSoap)getPort(new QName("https://www.Fiitjeelogin.com/IMPSValidation.asmx/", "IMPSValidationSoap"), IMPSValidationSoap.class);
  }
  
  @WebEndpoint(name = "IMPSValidationSoap")
  public IMPSValidationSoap getIMPSValidationSoap(WebServiceFeature features) {
    return (IMPSValidationSoap)getPort(new QName("https://www.Fiitjeelogin.com/IMPSValidation.asmx/", "IMPSValidationSoap"), IMPSValidationSoap.class, features);
  }
}
