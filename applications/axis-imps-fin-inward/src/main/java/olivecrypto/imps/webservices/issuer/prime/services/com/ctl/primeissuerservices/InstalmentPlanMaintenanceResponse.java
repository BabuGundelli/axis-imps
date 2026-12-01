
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
 *         &lt;element name="InstalmentPlanMaintenanceResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentPlanMaintenanceResponse" minOccurs="0"/>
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
    "instalmentPlanMaintenanceResult"
})
@XmlRootElement(name = "InstalmentPlanMaintenanceResponse")
public class InstalmentPlanMaintenanceResponse {

    @XmlElement(name = "InstalmentPlanMaintenanceResult")
    protected InstalmentPlanMaintenanceResponse2 instalmentPlanMaintenanceResult;

    /**
     * Gets the value of the instalmentPlanMaintenanceResult property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentPlanMaintenanceResponse2 }
     *     
     */
    public InstalmentPlanMaintenanceResponse2 getInstalmentPlanMaintenanceResult() {
        return instalmentPlanMaintenanceResult;
    }

    /**
     * Sets the value of the instalmentPlanMaintenanceResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentPlanMaintenanceResponse2 }
     *     
     */
    public void setInstalmentPlanMaintenanceResult(InstalmentPlanMaintenanceResponse2 value) {
        this.instalmentPlanMaintenanceResult = value;
    }

}
