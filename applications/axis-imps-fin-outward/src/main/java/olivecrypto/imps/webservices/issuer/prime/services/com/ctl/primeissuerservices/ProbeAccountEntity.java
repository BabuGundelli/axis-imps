
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProbeAccountEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProbeAccountEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AccountSerno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExcludedByPrime" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="ExcludedByProbe" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="LastUpdated" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDateTime"/>
 *         &lt;element name="RandomNumber1" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="RandomNumber2" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="RandomNumber3" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="ProbeAccountStrategy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProbeAccountStrategyEntity" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProbeAccountEntity", propOrder = {
    "number",
    "accountSerno",
    "excludedByPrime",
    "excludedByProbe",
    "lastUpdated",
    "randomNumber1",
    "randomNumber2",
    "randomNumber3",
    "probeAccountStrategy"
})
public class ProbeAccountEntity {

    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "AccountSerno")
    protected String accountSerno;
    @XmlElement(name = "ExcludedByPrime")
    protected boolean excludedByPrime;
    @XmlElement(name = "ExcludedByProbe")
    protected boolean excludedByProbe;
    @XmlElement(name = "LastUpdated", required = true)
    protected NullableDateTime lastUpdated;
    @XmlElement(name = "RandomNumber1", required = true)
    protected NullableInt32 randomNumber1;
    @XmlElement(name = "RandomNumber2", required = true)
    protected NullableInt32 randomNumber2;
    @XmlElement(name = "RandomNumber3", required = true)
    protected NullableInt32 randomNumber3;
    @XmlElement(name = "ProbeAccountStrategy")
    protected ProbeAccountStrategyEntity probeAccountStrategy;

    /**
     * Gets the value of the number property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the value of the number property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumber(String value) {
        this.number = value;
    }

    /**
     * Gets the value of the accountSerno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountSerno() {
        return accountSerno;
    }

    /**
     * Sets the value of the accountSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountSerno(String value) {
        this.accountSerno = value;
    }

    /**
     * Gets the value of the excludedByPrime property.
     * 
     */
    public boolean isExcludedByPrime() {
        return excludedByPrime;
    }

    /**
     * Sets the value of the excludedByPrime property.
     * 
     */
    public void setExcludedByPrime(boolean value) {
        this.excludedByPrime = value;
    }

    /**
     * Gets the value of the excludedByProbe property.
     * 
     */
    public boolean isExcludedByProbe() {
        return excludedByProbe;
    }

    /**
     * Sets the value of the excludedByProbe property.
     * 
     */
    public void setExcludedByProbe(boolean value) {
        this.excludedByProbe = value;
    }

    /**
     * Gets the value of the lastUpdated property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDateTime }
     *     
     */
    public NullableDateTime getLastUpdated() {
        return lastUpdated;
    }

    /**
     * Sets the value of the lastUpdated property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDateTime }
     *     
     */
    public void setLastUpdated(NullableDateTime value) {
        this.lastUpdated = value;
    }

    /**
     * Gets the value of the randomNumber1 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getRandomNumber1() {
        return randomNumber1;
    }

    /**
     * Sets the value of the randomNumber1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setRandomNumber1(NullableInt32 value) {
        this.randomNumber1 = value;
    }

    /**
     * Gets the value of the randomNumber2 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getRandomNumber2() {
        return randomNumber2;
    }

    /**
     * Sets the value of the randomNumber2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setRandomNumber2(NullableInt32 value) {
        this.randomNumber2 = value;
    }

    /**
     * Gets the value of the randomNumber3 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getRandomNumber3() {
        return randomNumber3;
    }

    /**
     * Sets the value of the randomNumber3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setRandomNumber3(NullableInt32 value) {
        this.randomNumber3 = value;
    }

    /**
     * Gets the value of the probeAccountStrategy property.
     * 
     * @return
     *     possible object is
     *     {@link ProbeAccountStrategyEntity }
     *     
     */
    public ProbeAccountStrategyEntity getProbeAccountStrategy() {
        return probeAccountStrategy;
    }

    /**
     * Sets the value of the probeAccountStrategy property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProbeAccountStrategyEntity }
     *     
     */
    public void setProbeAccountStrategy(ProbeAccountStrategyEntity value) {
        this.probeAccountStrategy = value;
    }

}
