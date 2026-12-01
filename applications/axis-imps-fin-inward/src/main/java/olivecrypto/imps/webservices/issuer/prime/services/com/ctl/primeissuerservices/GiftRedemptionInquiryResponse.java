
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
 *         &lt;element name="GiftRedemptionInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GiftRedemptionInquiryResponse" minOccurs="0"/>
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
    "giftRedemptionInquiryResult"
})
@XmlRootElement(name = "GiftRedemptionInquiryResponse")
public class GiftRedemptionInquiryResponse {

    @XmlElement(name = "GiftRedemptionInquiryResult")
    protected GiftRedemptionInquiryResponse2 giftRedemptionInquiryResult;

    /**
     * Gets the value of the giftRedemptionInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link GiftRedemptionInquiryResponse2 }
     *     
     */
    public GiftRedemptionInquiryResponse2 getGiftRedemptionInquiryResult() {
        return giftRedemptionInquiryResult;
    }

    /**
     * Sets the value of the giftRedemptionInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GiftRedemptionInquiryResponse2 }
     *     
     */
    public void setGiftRedemptionInquiryResult(GiftRedemptionInquiryResponse2 value) {
        this.giftRedemptionInquiryResult = value;
    }

}
