
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Interest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Interest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InterestCalculationMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InterestRate" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="InterestRateCoefficient" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="InterestRateDays" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="InterestCycleDays" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="InterestAnchorType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InterestAnchorType"/>
 *         &lt;element name="DelayChargeBy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Delay" minOccurs="0"/>
 *         &lt;element name="InterestFreeCycles" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Interestrefundmethodonaccl" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="InterestBaseDate" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InterestBaseDate"/>
 *         &lt;element name="InterestReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Interest", propOrder = {
    "interestCalculationMethod",
    "interestRate",
    "interestRateCoefficient",
    "interestRateDays",
    "interestCycleDays",
    "interestAnchorType",
    "delayChargeBy",
    "interestFreeCycles",
    "interestrefundmethodonaccl",
    "interestBaseDate",
    "interestReasonCode"
})
public class Interest {

    @XmlElement(name = "InterestCalculationMethod")
    protected String interestCalculationMethod;
    @XmlElement(name = "InterestRate", required = true)
    protected BigDecimal interestRate;
    @XmlElement(name = "InterestRateCoefficient", required = true)
    protected BigDecimal interestRateCoefficient;
    @XmlElement(name = "InterestRateDays")
    protected int interestRateDays;
    @XmlElement(name = "InterestCycleDays", required = true, type = Integer.class, nillable = true)
    protected Integer interestCycleDays;
    @XmlElement(name = "InterestAnchorType", required = true)
    @XmlSchemaType(name = "string")
    protected InterestAnchorType interestAnchorType;
    @XmlElement(name = "DelayChargeBy")
    protected Delay delayChargeBy;
    @XmlElement(name = "InterestFreeCycles")
    protected int interestFreeCycles;
    @XmlElement(name = "Interestrefundmethodonaccl")
    protected int interestrefundmethodonaccl;
    @XmlElement(name = "InterestBaseDate", required = true)
    @XmlSchemaType(name = "string")
    protected InterestBaseDate interestBaseDate;
    @XmlElement(name = "InterestReasonCode")
    protected String interestReasonCode;

    /**
     * Gets the value of the interestCalculationMethod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInterestCalculationMethod() {
        return interestCalculationMethod;
    }

    /**
     * Sets the value of the interestCalculationMethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInterestCalculationMethod(String value) {
        this.interestCalculationMethod = value;
    }

    /**
     * Gets the value of the interestRate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getInterestRate() {
        return interestRate;
    }

    /**
     * Sets the value of the interestRate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setInterestRate(BigDecimal value) {
        this.interestRate = value;
    }

    /**
     * Gets the value of the interestRateCoefficient property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getInterestRateCoefficient() {
        return interestRateCoefficient;
    }

    /**
     * Sets the value of the interestRateCoefficient property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setInterestRateCoefficient(BigDecimal value) {
        this.interestRateCoefficient = value;
    }

    /**
     * Gets the value of the interestRateDays property.
     * 
     */
    public int getInterestRateDays() {
        return interestRateDays;
    }

    /**
     * Sets the value of the interestRateDays property.
     * 
     */
    public void setInterestRateDays(int value) {
        this.interestRateDays = value;
    }

    /**
     * Gets the value of the interestCycleDays property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getInterestCycleDays() {
        return interestCycleDays;
    }

    /**
     * Sets the value of the interestCycleDays property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setInterestCycleDays(Integer value) {
        this.interestCycleDays = value;
    }

    /**
     * Gets the value of the interestAnchorType property.
     * 
     * @return
     *     possible object is
     *     {@link InterestAnchorType }
     *     
     */
    public InterestAnchorType getInterestAnchorType() {
        return interestAnchorType;
    }

    /**
     * Sets the value of the interestAnchorType property.
     * 
     * @param value
     *     allowed object is
     *     {@link InterestAnchorType }
     *     
     */
    public void setInterestAnchorType(InterestAnchorType value) {
        this.interestAnchorType = value;
    }

    /**
     * Gets the value of the delayChargeBy property.
     * 
     * @return
     *     possible object is
     *     {@link Delay }
     *     
     */
    public Delay getDelayChargeBy() {
        return delayChargeBy;
    }

    /**
     * Sets the value of the delayChargeBy property.
     * 
     * @param value
     *     allowed object is
     *     {@link Delay }
     *     
     */
    public void setDelayChargeBy(Delay value) {
        this.delayChargeBy = value;
    }

    /**
     * Gets the value of the interestFreeCycles property.
     * 
     */
    public int getInterestFreeCycles() {
        return interestFreeCycles;
    }

    /**
     * Sets the value of the interestFreeCycles property.
     * 
     */
    public void setInterestFreeCycles(int value) {
        this.interestFreeCycles = value;
    }

    /**
     * Gets the value of the interestrefundmethodonaccl property.
     * 
     */
    public int getInterestrefundmethodonaccl() {
        return interestrefundmethodonaccl;
    }

    /**
     * Sets the value of the interestrefundmethodonaccl property.
     * 
     */
    public void setInterestrefundmethodonaccl(int value) {
        this.interestrefundmethodonaccl = value;
    }

    /**
     * Gets the value of the interestBaseDate property.
     * 
     * @return
     *     possible object is
     *     {@link InterestBaseDate }
     *     
     */
    public InterestBaseDate getInterestBaseDate() {
        return interestBaseDate;
    }

    /**
     * Sets the value of the interestBaseDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link InterestBaseDate }
     *     
     */
    public void setInterestBaseDate(InterestBaseDate value) {
        this.interestBaseDate = value;
    }

    /**
     * Gets the value of the interestReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInterestReasonCode() {
        return interestReasonCode;
    }

    /**
     * Sets the value of the interestReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInterestReasonCode(String value) {
        this.interestReasonCode = value;
    }

}
