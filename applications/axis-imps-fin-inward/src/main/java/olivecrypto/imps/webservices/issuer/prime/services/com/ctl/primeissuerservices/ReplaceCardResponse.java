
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
 *         &lt;element name="ReplaceCardResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ReplaceCardResponse" minOccurs="0"/>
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
    "replaceCardResult"
})
@XmlRootElement(name = "ReplaceCardResponse")
public class ReplaceCardResponse {

    @XmlElement(name = "ReplaceCardResult")
    protected ReplaceCardResponse2 replaceCardResult;

    /**
     * Gets the value of the replaceCardResult property.
     * 
     * @return
     *     possible object is
     *     {@link ReplaceCardResponse2 }
     *     
     */
    public ReplaceCardResponse2 getReplaceCardResult() {
        return replaceCardResult;
    }

    /**
     * Sets the value of the replaceCardResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ReplaceCardResponse2 }
     *     
     */
    public void setReplaceCardResult(ReplaceCardResponse2 value) {
        this.replaceCardResult = value;
    }

}
