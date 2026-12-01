
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProbeCreditLimitStrategyEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProbeCreditLimitStrategyEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Recentupdate" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Maximumrecommendedlimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Excludedfromstrategy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="Newcreditlimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Newcashlimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Newinstalmentlimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Sparelimit1" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Shadowlimit1" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Sparelimit2" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Shadowlimit2" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Sparelimit3" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Shadowlimit3" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Sparelimit4" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Shadowlimit4" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Sparelimit5" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Shadowlimit5" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Sparelimit6" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Shadowlimit6" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="Statementmessagecode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Lettercode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProbeCreditLimitStrategyEntity", propOrder = {
    "recentupdate",
    "maximumrecommendedlimit",
    "excludedfromstrategy",
    "newcreditlimit",
    "newcashlimit",
    "newinstalmentlimit",
    "sparelimit1",
    "shadowlimit1",
    "sparelimit2",
    "shadowlimit2",
    "sparelimit3",
    "shadowlimit3",
    "sparelimit4",
    "shadowlimit4",
    "sparelimit5",
    "shadowlimit5",
    "sparelimit6",
    "shadowlimit6",
    "statementmessagecode",
    "lettercode"
})
public class ProbeCreditLimitStrategyEntity {

    @XmlElement(name = "Recentupdate", required = true)
    protected NullableInt16 recentupdate;
    @XmlElement(name = "Maximumrecommendedlimit", required = true)
    protected NullableInt64 maximumrecommendedlimit;
    @XmlElement(name = "Excludedfromstrategy", required = true)
    protected NullableInt16 excludedfromstrategy;
    @XmlElement(name = "Newcreditlimit", required = true)
    protected NullableInt64 newcreditlimit;
    @XmlElement(name = "Newcashlimit", required = true)
    protected NullableInt64 newcashlimit;
    @XmlElement(name = "Newinstalmentlimit", required = true)
    protected NullableInt64 newinstalmentlimit;
    @XmlElement(name = "Sparelimit1", required = true)
    protected NullableInt64 sparelimit1;
    @XmlElement(name = "Shadowlimit1", required = true)
    protected NullableInt64 shadowlimit1;
    @XmlElement(name = "Sparelimit2", required = true)
    protected NullableInt64 sparelimit2;
    @XmlElement(name = "Shadowlimit2", required = true)
    protected NullableInt64 shadowlimit2;
    @XmlElement(name = "Sparelimit3", required = true)
    protected NullableInt64 sparelimit3;
    @XmlElement(name = "Shadowlimit3", required = true)
    protected NullableInt64 shadowlimit3;
    @XmlElement(name = "Sparelimit4", required = true)
    protected NullableInt64 sparelimit4;
    @XmlElement(name = "Shadowlimit4", required = true)
    protected NullableInt64 shadowlimit4;
    @XmlElement(name = "Sparelimit5", required = true)
    protected NullableInt64 sparelimit5;
    @XmlElement(name = "Shadowlimit5", required = true)
    protected NullableInt64 shadowlimit5;
    @XmlElement(name = "Sparelimit6", required = true)
    protected NullableInt64 sparelimit6;
    @XmlElement(name = "Shadowlimit6", required = true)
    protected NullableInt64 shadowlimit6;
    @XmlElement(name = "Statementmessagecode")
    protected String statementmessagecode;
    @XmlElement(name = "Lettercode")
    protected String lettercode;

    /**
     * Gets the value of the excludedfromstrategy property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getExcludedfromstrategy() {
        return excludedfromstrategy;
    }

    /**
     * Gets the value of the lettercode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLettercode() {
        return lettercode;
    }

    /**
     * Gets the value of the maximumrecommendedlimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getMaximumrecommendedlimit() {
        return maximumrecommendedlimit;
    }

    /**
     * Gets the value of the newcashlimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getNewcashlimit() {
        return newcashlimit;
    }

    /**
     * Gets the value of the newcreditlimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getNewcreditlimit() {
        return newcreditlimit;
    }

    /**
     * Gets the value of the newinstalmentlimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getNewinstalmentlimit() {
        return newinstalmentlimit;
    }

    /**
     * Gets the value of the recentupdate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getRecentupdate() {
        return recentupdate;
    }

    /**
     * Gets the value of the shadowlimit1 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getShadowlimit1() {
        return shadowlimit1;
    }

    /**
     * Gets the value of the shadowlimit2 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getShadowlimit2() {
        return shadowlimit2;
    }

    /**
     * Gets the value of the shadowlimit3 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getShadowlimit3() {
        return shadowlimit3;
    }

    /**
     * Gets the value of the shadowlimit4 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getShadowlimit4() {
        return shadowlimit4;
    }

    /**
     * Gets the value of the shadowlimit5 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getShadowlimit5() {
        return shadowlimit5;
    }

    /**
     * Gets the value of the shadowlimit6 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getShadowlimit6() {
        return shadowlimit6;
    }

    /**
     * Gets the value of the sparelimit1 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getSparelimit1() {
        return sparelimit1;
    }

    /**
     * Gets the value of the sparelimit2 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getSparelimit2() {
        return sparelimit2;
    }

    /**
     * Gets the value of the sparelimit3 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getSparelimit3() {
        return sparelimit3;
    }

    /**
     * Gets the value of the sparelimit4 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getSparelimit4() {
        return sparelimit4;
    }

    /**
     * Gets the value of the sparelimit5 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getSparelimit5() {
        return sparelimit5;
    }

    /**
     * Gets the value of the sparelimit6 property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getSparelimit6() {
        return sparelimit6;
    }

    /**
     * Gets the value of the statementmessagecode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatementmessagecode() {
        return statementmessagecode;
    }

    /**
     * Sets the value of the excludedfromstrategy property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setExcludedfromstrategy(NullableInt16 value) {
        this.excludedfromstrategy = value;
    }

    /**
     * Sets the value of the lettercode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLettercode(String value) {
        this.lettercode = value;
    }

    /**
     * Sets the value of the maximumrecommendedlimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setMaximumrecommendedlimit(NullableInt64 value) {
        this.maximumrecommendedlimit = value;
    }

    /**
     * Sets the value of the newcashlimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setNewcashlimit(NullableInt64 value) {
        this.newcashlimit = value;
    }

    /**
     * Sets the value of the newcreditlimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setNewcreditlimit(NullableInt64 value) {
        this.newcreditlimit = value;
    }

    /**
     * Sets the value of the newinstalmentlimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setNewinstalmentlimit(NullableInt64 value) {
        this.newinstalmentlimit = value;
    }

    /**
     * Sets the value of the recentupdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setRecentupdate(NullableInt16 value) {
        this.recentupdate = value;
    }

    /**
     * Sets the value of the shadowlimit1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setShadowlimit1(NullableInt64 value) {
        this.shadowlimit1 = value;
    }

    /**
     * Sets the value of the shadowlimit2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setShadowlimit2(NullableInt64 value) {
        this.shadowlimit2 = value;
    }

    /**
     * Sets the value of the shadowlimit3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setShadowlimit3(NullableInt64 value) {
        this.shadowlimit3 = value;
    }

    /**
     * Sets the value of the shadowlimit4 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setShadowlimit4(NullableInt64 value) {
        this.shadowlimit4 = value;
    }

    /**
     * Sets the value of the shadowlimit5 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setShadowlimit5(NullableInt64 value) {
        this.shadowlimit5 = value;
    }

    /**
     * Sets the value of the shadowlimit6 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setShadowlimit6(NullableInt64 value) {
        this.shadowlimit6 = value;
    }

    /**
     * Sets the value of the sparelimit1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setSparelimit1(NullableInt64 value) {
        this.sparelimit1 = value;
    }

    /**
     * Sets the value of the sparelimit2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setSparelimit2(NullableInt64 value) {
        this.sparelimit2 = value;
    }

    /**
     * Sets the value of the sparelimit3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setSparelimit3(NullableInt64 value) {
        this.sparelimit3 = value;
    }

    /**
     * Sets the value of the sparelimit4 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setSparelimit4(NullableInt64 value) {
        this.sparelimit4 = value;
    }

    /**
     * Sets the value of the sparelimit5 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setSparelimit5(NullableInt64 value) {
        this.sparelimit5 = value;
    }

    /**
     * Sets the value of the sparelimit6 property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setSparelimit6(NullableInt64 value) {
        this.sparelimit6 = value;
    }

    /**
     * Sets the value of the statementmessagecode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatementmessagecode(String value) {
        this.statementmessagecode = value;
    }

}
