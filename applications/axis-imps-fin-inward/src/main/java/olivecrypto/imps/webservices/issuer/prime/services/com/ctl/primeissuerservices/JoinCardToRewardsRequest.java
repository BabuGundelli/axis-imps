
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for JoinCardToRewardsRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="JoinCardToRewardsRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="CardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="RewardProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RewardAccountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "JoinCardToRewardsRequest", propOrder = {
    "cardNumber",
    "cardSerno",
    "rewardProfile",
    "rewardAccountNumber"
})
public class JoinCardToRewardsRequest
    extends APIArguments
{

    @XmlElement(name = "CardNumber")
    protected String cardNumber;
    @XmlElement(name = "CardSerno")
    protected long cardSerno;
    @XmlElement(name = "RewardProfile")
    protected String rewardProfile;
    @XmlElement(name = "RewardAccountNumber")
    protected String rewardAccountNumber;

    /**
     * Gets the value of the cardNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardNumber() {
        return cardNumber;
    }

    /**
     * Sets the value of the cardNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardNumber(String value) {
        this.cardNumber = value;
    }

    /**
     * Gets the value of the cardSerno property.
     * 
     */
    public long getCardSerno() {
        return cardSerno;
    }

    /**
     * Sets the value of the cardSerno property.
     * 
     */
    public void setCardSerno(long value) {
        this.cardSerno = value;
    }

    /**
     * Gets the value of the rewardProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRewardProfile() {
        return rewardProfile;
    }

    /**
     * Sets the value of the rewardProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRewardProfile(String value) {
        this.rewardProfile = value;
    }

    /**
     * Gets the value of the rewardAccountNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRewardAccountNumber() {
        return rewardAccountNumber;
    }

    /**
     * Sets the value of the rewardAccountNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRewardAccountNumber(String value) {
        this.rewardAccountNumber = value;
    }

}
