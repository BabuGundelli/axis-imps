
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
 *         &lt;element name="PeopleLinksMaintenanceResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PeopleLinksMaintenanceResponse" minOccurs="0"/>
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
    "peopleLinksMaintenanceResult"
})
@XmlRootElement(name = "PeopleLinksMaintenanceResponse")
public class PeopleLinksMaintenanceResponse {

    @XmlElement(name = "PeopleLinksMaintenanceResult")
    protected PeopleLinksMaintenanceResponse2 peopleLinksMaintenanceResult;

    /**
     * Gets the value of the peopleLinksMaintenanceResult property.
     * 
     * @return
     *     possible object is
     *     {@link PeopleLinksMaintenanceResponse2 }
     *     
     */
    public PeopleLinksMaintenanceResponse2 getPeopleLinksMaintenanceResult() {
        return peopleLinksMaintenanceResult;
    }

    /**
     * Sets the value of the peopleLinksMaintenanceResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link PeopleLinksMaintenanceResponse2 }
     *     
     */
    public void setPeopleLinksMaintenanceResult(PeopleLinksMaintenanceResponse2 value) {
        this.peopleLinksMaintenanceResult = value;
    }

}
