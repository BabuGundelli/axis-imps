
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GiftRedemptionInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GiftRedemptionInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="RedeemedGifts" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfGiftDetails" minOccurs="0"/>
 *         &lt;element name="AvailableGifts" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfGiftDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GiftRedemptionInquiryResponse", propOrder = {
    "redeemedGifts",
    "availableGifts"
})
public class GiftRedemptionInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "RedeemedGifts")
    protected ArrayOfGiftDetails redeemedGifts;
    @XmlElement(name = "AvailableGifts")
    protected ArrayOfGiftDetails availableGifts;

    /**
     * Gets the value of the redeemedGifts property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfGiftDetails }
     *     
     */
    public ArrayOfGiftDetails getRedeemedGifts() {
        return redeemedGifts;
    }

    /**
     * Sets the value of the redeemedGifts property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfGiftDetails }
     *     
     */
    public void setRedeemedGifts(ArrayOfGiftDetails value) {
        this.redeemedGifts = value;
    }

    /**
     * Gets the value of the availableGifts property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfGiftDetails }
     *     
     */
    public ArrayOfGiftDetails getAvailableGifts() {
        return availableGifts;
    }

    /**
     * Sets the value of the availableGifts property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfGiftDetails }
     *     
     */
    public void setAvailableGifts(ArrayOfGiftDetails value) {
        this.availableGifts = value;
    }

}
