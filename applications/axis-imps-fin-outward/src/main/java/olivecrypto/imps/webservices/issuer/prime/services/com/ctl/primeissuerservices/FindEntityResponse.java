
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
 *         &lt;element name="FindEntityResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}FindEntityResponse" minOccurs="0"/>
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
    "findEntityResult"
})
@XmlRootElement(name = "FindEntityResponse")
public class FindEntityResponse {

    @XmlElement(name = "FindEntityResult")
    protected FindEntityResponse2 findEntityResult;

    /**
     * Gets the value of the findEntityResult property.
     * 
     * @return
     *     possible object is
     *     {@link FindEntityResponse2 }
     *     
     */
    public FindEntityResponse2 getFindEntityResult() {
        return findEntityResult;
    }

    /**
     * Sets the value of the findEntityResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link FindEntityResponse2 }
     *     
     */
    public void setFindEntityResult(FindEntityResponse2 value) {
        this.findEntityResult = value;
    }

}
