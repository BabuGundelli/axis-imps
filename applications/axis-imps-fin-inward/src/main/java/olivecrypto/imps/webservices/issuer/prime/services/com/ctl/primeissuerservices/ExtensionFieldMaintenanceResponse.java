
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
 *         &lt;element name="ExtensionFieldMaintenanceResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ExtensionFieldMaintenanceResponse" minOccurs="0"/>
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
    "extensionFieldMaintenanceResult"
})
@XmlRootElement(name = "ExtensionFieldMaintenanceResponse")
public class ExtensionFieldMaintenanceResponse {

    @XmlElement(name = "ExtensionFieldMaintenanceResult")
    protected ExtensionFieldMaintenanceResponse2 extensionFieldMaintenanceResult;

    /**
     * Gets the value of the extensionFieldMaintenanceResult property.
     * 
     * @return
     *     possible object is
     *     {@link ExtensionFieldMaintenanceResponse2 }
     *     
     */
    public ExtensionFieldMaintenanceResponse2 getExtensionFieldMaintenanceResult() {
        return extensionFieldMaintenanceResult;
    }

    /**
     * Sets the value of the extensionFieldMaintenanceResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ExtensionFieldMaintenanceResponse2 }
     *     
     */
    public void setExtensionFieldMaintenanceResult(ExtensionFieldMaintenanceResponse2 value) {
        this.extensionFieldMaintenanceResult = value;
    }

}
