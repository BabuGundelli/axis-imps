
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
 *         &lt;element name="CureAccountFromCollectionResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CureAccountFromCollectionResponse" minOccurs="0"/>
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
    "cureAccountFromCollectionResult"
})
@XmlRootElement(name = "CureAccountFromCollectionResponse")
public class CureAccountFromCollectionResponse {

    @XmlElement(name = "CureAccountFromCollectionResult")
    protected CureAccountFromCollectionResponse2 cureAccountFromCollectionResult;

    /**
     * Gets the value of the cureAccountFromCollectionResult property.
     * 
     * @return
     *     possible object is
     *     {@link CureAccountFromCollectionResponse2 }
     *     
     */
    public CureAccountFromCollectionResponse2 getCureAccountFromCollectionResult() {
        return cureAccountFromCollectionResult;
    }

    /**
     * Sets the value of the cureAccountFromCollectionResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link CureAccountFromCollectionResponse2 }
     *     
     */
    public void setCureAccountFromCollectionResult(CureAccountFromCollectionResponse2 value) {
        this.cureAccountFromCollectionResult = value;
    }

}
