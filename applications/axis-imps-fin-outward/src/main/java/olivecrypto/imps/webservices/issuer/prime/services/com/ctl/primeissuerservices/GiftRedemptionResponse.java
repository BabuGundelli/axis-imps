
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
 *         &lt;element name="GiftRedemptionResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GiftRedemptionResponse" minOccurs="0"/>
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
    "giftRedemptionResult"
})
@XmlRootElement(name = "GiftRedemptionResponse")
public class GiftRedemptionResponse {

    @XmlElement(name = "GiftRedemptionResult")
    protected GiftRedemptionResponse2 giftRedemptionResult;

    /**
     * Gets the value of the giftRedemptionResult property.
     * 
     * @return
     *     possible object is
     *     {@link GiftRedemptionResponse2 }
     *     
     */
    public GiftRedemptionResponse2 getGiftRedemptionResult() {
        return giftRedemptionResult;
    }

    /**
     * Sets the value of the giftRedemptionResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GiftRedemptionResponse2 }
     *     
     */
    public void setGiftRedemptionResult(GiftRedemptionResponse2 value) {
        this.giftRedemptionResult = value;
    }

}
