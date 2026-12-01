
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
 *         &lt;element name="CreditInformationMaintenanceResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CreditInformationMaintenanceResponse" minOccurs="0"/>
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
    "creditInformationMaintenanceResult"
})
@XmlRootElement(name = "CreditInformationMaintenanceResponse")
public class CreditInformationMaintenanceResponse {

    @XmlElement(name = "CreditInformationMaintenanceResult")
    protected CreditInformationMaintenanceResponse2 creditInformationMaintenanceResult;

    /**
     * Gets the value of the creditInformationMaintenanceResult property.
     * 
     * @return
     *     possible object is
     *     {@link CreditInformationMaintenanceResponse2 }
     *     
     */
    public CreditInformationMaintenanceResponse2 getCreditInformationMaintenanceResult() {
        return creditInformationMaintenanceResult;
    }

    /**
     * Sets the value of the creditInformationMaintenanceResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link CreditInformationMaintenanceResponse2 }
     *     
     */
    public void setCreditInformationMaintenanceResult(CreditInformationMaintenanceResponse2 value) {
        this.creditInformationMaintenanceResult = value;
    }

}
