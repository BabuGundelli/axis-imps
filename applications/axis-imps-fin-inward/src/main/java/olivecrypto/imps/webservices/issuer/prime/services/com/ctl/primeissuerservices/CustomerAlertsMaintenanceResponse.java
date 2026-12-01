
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
 *         &lt;element name="CustomerAlertsMaintenanceResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CustomerAlertsMaintenanceResponse" minOccurs="0"/>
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
    "customerAlertsMaintenanceResult"
})
@XmlRootElement(name = "CustomerAlertsMaintenanceResponse")
public class CustomerAlertsMaintenanceResponse {

    @XmlElement(name = "CustomerAlertsMaintenanceResult")
    protected CustomerAlertsMaintenanceResponse2 customerAlertsMaintenanceResult;

    /**
     * Gets the value of the customerAlertsMaintenanceResult property.
     * 
     * @return
     *     possible object is
     *     {@link CustomerAlertsMaintenanceResponse2 }
     *     
     */
    public CustomerAlertsMaintenanceResponse2 getCustomerAlertsMaintenanceResult() {
        return customerAlertsMaintenanceResult;
    }

    /**
     * Sets the value of the customerAlertsMaintenanceResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link CustomerAlertsMaintenanceResponse2 }
     *     
     */
    public void setCustomerAlertsMaintenanceResult(CustomerAlertsMaintenanceResponse2 value) {
        this.customerAlertsMaintenanceResult = value;
    }

}
