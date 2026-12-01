package olivecrypto.imps.fitjee.response.vo;

import java.net.MalformedURLException;
import java.net.URL;

import javax.xml.namespace.QName;

import jakarta.xml.ws.Service;
import jakarta.xml.ws.WebEndpoint;
import jakarta.xml.ws.WebServiceClient;
import jakarta.xml.ws.WebServiceFeature;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@WebServiceClient(name = "IRIS", targetNamespace = "Response", wsdlLocation = "http://10.0.43.85/IRISUAT/IRIS.asmx?wsdl")
public class IRIS extends Service {
  private static final URL IRIS_WSDL_LOCATION;
  
  static {
    URL url = null;
    try {
      url = new URL("http://10.0.43.85/IRISUAT/IRIS.asmx?wsdl");
    } catch (MalformedURLException e) {
    	log.error("Exception :{} ",e);
    } 
    IRIS_WSDL_LOCATION = url;
  }
  
  public IRIS() {
    super(IRIS_WSDL_LOCATION, new QName("Response", "IRIS"));
  }
  
  public IRIS(URL wsdlLocation, QName serviceName) {
    super(wsdlLocation, serviceName);
  }
  
  @WebEndpoint(name = "IRISSoap")
  public IRISSoap getIRISSoap() {
    return (IRISSoap)getPort(new QName("Response", "IRISSoap"), IRISSoap.class);
  }
  
  @WebEndpoint(name = "IRISSoap")
  public IRISSoap getIRISSoap(WebServiceFeature... features) {
    return (IRISSoap)getPort(new QName("Response", "IRISSoap"), IRISSoap.class, features);
  }
}
