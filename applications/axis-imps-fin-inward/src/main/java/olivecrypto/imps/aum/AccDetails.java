package olivecrypto.imps.aum;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "Acc_Details", namespace = "urn:axis-imps-services")
public class AccDetails {
  @XmlElement(name = "Status", required = true)
  protected String status;
  
  @XmlElement(name = "Response_Code", required = true)
  protected String responseCode;
  
  @XmlElement(name = "Account_Number", required = true)
  protected String accountNumber;
  
  @XmlElement(name = "MobileNumber", required = true)
  protected String mobileNumber;
  
  public String getStatus() {
    return this.status;
  }
  
  public void setStatus(String value) {
    this.status = value;
  }
  
  public String getResponseCode() {
    return this.responseCode;
  }
  
  public void setResponseCode(String value) {
    this.responseCode = value;
  }
  
  public String getAccountNumber() {
    return this.accountNumber;
  }
  
  public void setAccountNumber(String value) {
    this.accountNumber = value;
  }
  
  public String getMobileNumber() {
    return this.mobileNumber;
  }
  
  public void setMobileNumber(String value) {
    this.mobileNumber = value;
  }
}