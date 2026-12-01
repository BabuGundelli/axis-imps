
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AcquireOTPRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AcquireOTPRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="CardNumberStartDigits" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardNumberEndDigits" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MobileNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OTPExpiryPeriod" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AcquireOTPRequest", propOrder = {
    "cardNumberStartDigits",
    "cardNumberEndDigits",
    "mobileNumber",
    "otpExpiryPeriod"
})
public class AcquireOTPRequest
    extends APIArguments
{

    @XmlElement(name = "CardNumberStartDigits")
    protected String cardNumberStartDigits;
    @XmlElement(name = "CardNumberEndDigits")
    protected String cardNumberEndDigits;
    @XmlElement(name = "MobileNumber")
    protected String mobileNumber;
    @XmlElement(name = "OTPExpiryPeriod")
    protected int otpExpiryPeriod;

    /**
     * Gets the value of the cardNumberStartDigits property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardNumberStartDigits() {
        return cardNumberStartDigits;
    }

    /**
     * Sets the value of the cardNumberStartDigits property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardNumberStartDigits(String value) {
        this.cardNumberStartDigits = value;
    }

    /**
     * Gets the value of the cardNumberEndDigits property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardNumberEndDigits() {
        return cardNumberEndDigits;
    }

    /**
     * Sets the value of the cardNumberEndDigits property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardNumberEndDigits(String value) {
        this.cardNumberEndDigits = value;
    }

    /**
     * Gets the value of the mobileNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMobileNumber() {
        return mobileNumber;
    }

    /**
     * Sets the value of the mobileNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMobileNumber(String value) {
        this.mobileNumber = value;
    }

    /**
     * Gets the value of the otpExpiryPeriod property.
     * 
     */
    public int getOTPExpiryPeriod() {
        return otpExpiryPeriod;
    }

    /**
     * Sets the value of the otpExpiryPeriod property.
     * 
     */
    public void setOTPExpiryPeriod(int value) {
        this.otpExpiryPeriod = value;
    }

}
