package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;
public class CreditCardSubHeader {
 public String RequestUUID;
 public String ServiceRequestId;
 public String ServiceRequestVersion;
 public String ChannelId;
 public String Checksum;


 // Getter Methods 

 public String getRequestUUID() {
  return RequestUUID;
 }

 public String getServiceRequestId() {
  return ServiceRequestId;
 }

 public String getServiceRequestVersion() {
  return ServiceRequestVersion;
 }

 public String getChannelId() {
  return ChannelId;
 }

 // Setter Methods 

 public void setRequestUUID(String RequestUUID) {
  this.RequestUUID = RequestUUID;
 }

 public void setServiceRequestId(String ServiceRequestId) {
  this.ServiceRequestId = ServiceRequestId;
 }

 public void setServiceRequestVersion(String ServiceRequestVersion) {
  this.ServiceRequestVersion = ServiceRequestVersion;
 }

 public void setChannelId(String ChannelId) {
  this.ChannelId = ChannelId;
 }
}