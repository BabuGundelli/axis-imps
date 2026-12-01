
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetCardSecurityDataResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GetCardSecurityDataResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="CardSecurityData" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CardSecurityData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetCardSecurityDataResponse", propOrder = {
    "cardSecurityData"
})
public class GetCardSecurityDataResponse2
    extends APIResponse
{

    @XmlElement(name = "CardSecurityData")
    protected CardSecurityData cardSecurityData;

    /**
     * Gets the value of the cardSecurityData property.
     * 
     * @return
     *     possible object is
     *     {@link CardSecurityData }
     *     
     */
    public CardSecurityData getCardSecurityData() {
        return cardSecurityData;
    }

    /**
     * Sets the value of the cardSecurityData property.
     * 
     * @param value
     *     allowed object is
     *     {@link CardSecurityData }
     *     
     */
    public void setCardSecurityData(CardSecurityData value) {
        this.cardSecurityData = value;
    }

}
