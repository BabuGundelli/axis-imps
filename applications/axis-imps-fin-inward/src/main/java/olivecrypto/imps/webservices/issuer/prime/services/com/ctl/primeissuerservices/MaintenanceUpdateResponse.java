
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
 *         &lt;element name="MaintenanceUpdateResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}MaintenanceUpdateResponse" minOccurs="0"/>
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
    "maintenanceUpdateResult"
})
@XmlRootElement(name = "MaintenanceUpdateResponse")
public class MaintenanceUpdateResponse {

    @XmlElement(name = "MaintenanceUpdateResult")
    protected MaintenanceUpdateResponse2 maintenanceUpdateResult;

    /**
     * Gets the value of the maintenanceUpdateResult property.
     * 
     * @return
     *     possible object is
     *     {@link MaintenanceUpdateResponse2 }
     *     
     */
    public MaintenanceUpdateResponse2 getMaintenanceUpdateResult() {
        return maintenanceUpdateResult;
    }

    /**
     * Sets the value of the maintenanceUpdateResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link MaintenanceUpdateResponse2 }
     *     
     */
    public void setMaintenanceUpdateResult(MaintenanceUpdateResponse2 value) {
        this.maintenanceUpdateResult = value;
    }

}
