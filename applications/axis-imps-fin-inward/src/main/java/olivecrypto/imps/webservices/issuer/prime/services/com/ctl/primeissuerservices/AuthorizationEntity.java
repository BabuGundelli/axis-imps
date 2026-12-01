
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AuthorizationEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AuthorizationEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AuthLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthCashLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpBonus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpBonusDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AuthorizationEntity", propOrder = {
    "authLimit",
    "authCashLimit",
    "authTmpBonus",
    "authTmpBonusDate"
})
public class AuthorizationEntity {

    @XmlElement(name = "AuthLimit")
    protected String authLimit;
    @XmlElement(name = "AuthCashLimit")
    protected String authCashLimit;
    @XmlElement(name = "AuthTmpBonus")
    protected String authTmpBonus;
    @XmlElement(name = "AuthTmpBonusDate")
    protected String authTmpBonusDate;

    /**
     * Gets the value of the authLimit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthLimit() {
        return authLimit;
    }

    /**
     * Sets the value of the authLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthLimit(String value) {
        this.authLimit = value;
    }

    /**
     * Gets the value of the authCashLimit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthCashLimit() {
        return authCashLimit;
    }

    /**
     * Sets the value of the authCashLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthCashLimit(String value) {
        this.authCashLimit = value;
    }

    /**
     * Gets the value of the authTmpBonus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTmpBonus() {
        return authTmpBonus;
    }

    /**
     * Sets the value of the authTmpBonus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTmpBonus(String value) {
        this.authTmpBonus = value;
    }

    /**
     * Gets the value of the authTmpBonusDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTmpBonusDate() {
        return authTmpBonusDate;
    }

    /**
     * Sets the value of the authTmpBonusDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTmpBonusDate(String value) {
        this.authTmpBonusDate = value;
    }

}
