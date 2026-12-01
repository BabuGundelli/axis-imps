
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for OTPActivitiesRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="OTPActivitiesRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="OTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardOwnerDOB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CVV2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Activities" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Activities" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OTPActivitiesRequest", propOrder = {
    "otp",
    "cardOwnerDOB",
    "cvv2",
    "activities"
})
public class OTPActivitiesRequest
    extends APIArguments
{

    @XmlElement(name = "OTP")
    protected String otp;
    @XmlElement(name = "CardOwnerDOB")
    protected String cardOwnerDOB;
    @XmlElement(name = "CVV2")
    protected String cvv2;
    @XmlElement(name = "Activities")
    protected Activities activities;

    /**
     * Gets the value of the otp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOTP() {
        return otp;
    }

    /**
     * Sets the value of the otp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOTP(String value) {
        this.otp = value;
    }

    /**
     * Gets the value of the cardOwnerDOB property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardOwnerDOB() {
        return cardOwnerDOB;
    }

    /**
     * Sets the value of the cardOwnerDOB property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardOwnerDOB(String value) {
        this.cardOwnerDOB = value;
    }

    /**
     * Gets the value of the cvv2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCVV2() {
        return cvv2;
    }

    /**
     * Sets the value of the cvv2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCVV2(String value) {
        this.cvv2 = value;
    }

    /**
     * Gets the value of the activities property.
     * 
     * @return
     *     possible object is
     *     {@link Activities }
     *     
     */
    public Activities getActivities() {
        return activities;
    }

    /**
     * Sets the value of the activities property.
     * 
     * @param value
     *     allowed object is
     *     {@link Activities }
     *     
     */
    public void setActivities(Activities value) {
        this.activities = value;
    }

}
