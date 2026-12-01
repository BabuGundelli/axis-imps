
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
 *         &lt;element name="AdditionalAgreementsMaintenanceResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalAgreementsMaintenanceResponse" minOccurs="0"/>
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
    "additionalAgreementsMaintenanceResult"
})
@XmlRootElement(name = "AdditionalAgreementsMaintenanceResponse")
public class AdditionalAgreementsMaintenanceResponse {

    @XmlElement(name = "AdditionalAgreementsMaintenanceResult")
    protected AdditionalAgreementsMaintenanceResponse2 additionalAgreementsMaintenanceResult;

    /**
     * Gets the value of the additionalAgreementsMaintenanceResult property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalAgreementsMaintenanceResponse2 }
     *     
     */
    public AdditionalAgreementsMaintenanceResponse2 getAdditionalAgreementsMaintenanceResult() {
        return additionalAgreementsMaintenanceResult;
    }

    /**
     * Sets the value of the additionalAgreementsMaintenanceResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalAgreementsMaintenanceResponse2 }
     *     
     */
    public void setAdditionalAgreementsMaintenanceResult(AdditionalAgreementsMaintenanceResponse2 value) {
        this.additionalAgreementsMaintenanceResult = value;
    }

}
