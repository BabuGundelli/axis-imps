
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ServiceRequestResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ServiceRequestResponse" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "serviceRequestResult"
})
@XmlRootElement(name = "ServiceRequestResponse")
public class ServiceRequestResponse {

    @XmlElement(name = "ServiceRequestResult")
    protected ServiceRequestResponse2 serviceRequestResult;

    /**
     * Gets the value of the serviceRequestResult property.
     * 
     * @return
     *     possible object is
     *     {@link ServiceRequestResponse2 }
     *     
     */
    public ServiceRequestResponse2 getServiceRequestResult() {
        return serviceRequestResult;
    }

    /**
     * Sets the value of the serviceRequestResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ServiceRequestResponse2 }
     *     
     */
    public void setServiceRequestResult(ServiceRequestResponse2 value) {
        this.serviceRequestResult = value;
    }

}
