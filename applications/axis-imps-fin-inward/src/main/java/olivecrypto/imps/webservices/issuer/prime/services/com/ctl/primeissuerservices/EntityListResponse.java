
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
 *         &lt;element name="EntityListResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityListResponse" minOccurs="0"/>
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
    "entityListResult"
})
@XmlRootElement(name = "EntityListResponse")
public class EntityListResponse {

    @XmlElement(name = "EntityListResult")
    protected EntityListResponse2 entityListResult;

    /**
     * Gets the value of the entityListResult property.
     * 
     * @return
     *     possible object is
     *     {@link EntityListResponse2 }
     *     
     */
    public EntityListResponse2 getEntityListResult() {
        return entityListResult;
    }

    /**
     * Sets the value of the entityListResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityListResponse2 }
     *     
     */
    public void setEntityListResult(EntityListResponse2 value) {
        this.entityListResult = value;
    }

}
