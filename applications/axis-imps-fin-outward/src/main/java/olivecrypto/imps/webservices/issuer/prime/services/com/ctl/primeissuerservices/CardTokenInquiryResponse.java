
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
 *         &lt;element name="CardTokenInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CardTokenInquiryResponse" minOccurs="0"/>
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
    "cardTokenInquiryResult"
})
@XmlRootElement(name = "CardTokenInquiryResponse")
public class CardTokenInquiryResponse {

    @XmlElement(name = "CardTokenInquiryResult")
    protected CardTokenInquiryResponse2 cardTokenInquiryResult;

    /**
     * Gets the value of the cardTokenInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link CardTokenInquiryResponse2 }
     *     
     */
    public CardTokenInquiryResponse2 getCardTokenInquiryResult() {
        return cardTokenInquiryResult;
    }

    /**
     * Sets the value of the cardTokenInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link CardTokenInquiryResponse2 }
     *     
     */
    public void setCardTokenInquiryResult(CardTokenInquiryResponse2 value) {
        this.cardTokenInquiryResult = value;
    }

}
