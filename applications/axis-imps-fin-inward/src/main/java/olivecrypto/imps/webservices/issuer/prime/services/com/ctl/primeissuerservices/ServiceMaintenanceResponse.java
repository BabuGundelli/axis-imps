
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
 *         &lt;element name="ServiceMaintenanceResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ServiceMaintenanceResponse" minOccurs="0"/>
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
    "serviceMaintenanceResult"
})
@XmlRootElement(name = "ServiceMaintenanceResponse")
public class ServiceMaintenanceResponse {

    @XmlElement(name = "ServiceMaintenanceResult")
    protected ServiceMaintenanceResponse2 serviceMaintenanceResult;

    /**
     * Gets the value of the serviceMaintenanceResult property.
     * 
     * @return
     *     possible object is
     *     {@link ServiceMaintenanceResponse2 }
     *     
     */
    public ServiceMaintenanceResponse2 getServiceMaintenanceResult() {
        return serviceMaintenanceResult;
    }

    /**
     * Sets the value of the serviceMaintenanceResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ServiceMaintenanceResponse2 }
     *     
     */
    public void setServiceMaintenanceResult(ServiceMaintenanceResponse2 value) {
        this.serviceMaintenanceResult = value;
    }

}
