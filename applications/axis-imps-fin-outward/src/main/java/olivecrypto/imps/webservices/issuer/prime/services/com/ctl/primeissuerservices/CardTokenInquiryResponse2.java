
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CardTokenInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CardTokenInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="CardTokens" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfCardTokenInquiryData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CardTokenInquiryResponse", propOrder = {
    "cardTokens"
})
public class CardTokenInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "CardTokens")
    protected ArrayOfCardTokenInquiryData cardTokens;

    /**
     * Gets the value of the cardTokens property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCardTokenInquiryData }
     *     
     */
    public ArrayOfCardTokenInquiryData getCardTokens() {
        return cardTokens;
    }

    /**
     * Sets the value of the cardTokens property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCardTokenInquiryData }
     *     
     */
    public void setCardTokens(ArrayOfCardTokenInquiryData value) {
        this.cardTokens = value;
    }

}
