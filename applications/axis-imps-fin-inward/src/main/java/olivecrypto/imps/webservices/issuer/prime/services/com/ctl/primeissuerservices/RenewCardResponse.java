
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
 *         &lt;element name="RenewCardResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RenewCardResponse" minOccurs="0"/>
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
    "renewCardResult"
})
@XmlRootElement(name = "RenewCardResponse")
public class RenewCardResponse {

    @XmlElement(name = "RenewCardResult")
    protected RenewCardResponse2 renewCardResult;

    /**
     * Gets the value of the renewCardResult property.
     * 
     * @return
     *     possible object is
     *     {@link RenewCardResponse2 }
     *     
     */
    public RenewCardResponse2 getRenewCardResult() {
        return renewCardResult;
    }

    /**
     * Sets the value of the renewCardResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link RenewCardResponse2 }
     *     
     */
    public void setRenewCardResult(RenewCardResponse2 value) {
        this.renewCardResult = value;
    }

}
