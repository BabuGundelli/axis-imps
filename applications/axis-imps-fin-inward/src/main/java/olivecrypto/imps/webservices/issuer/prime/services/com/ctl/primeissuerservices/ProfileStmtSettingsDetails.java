
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProfileStmtSettingsDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProfileStmtSettingsDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="MinimumPayment" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinimumPayPercentage" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinimumPayCombination" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="StatementCycle" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}StatementCyclingDetails" minOccurs="0"/>
 *         &lt;element name="TriggerBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinimumDebitBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinimumCreditBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinimumActivity" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="BaseDateIndicator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="GracePeriod" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="GracePeriodRevolver" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="GracePeriodTransactor" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="CutOffGracePeriod" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProfileStmtSettingsDetails", propOrder = {
    "minimumPayment",
    "minimumPayPercentage",
    "minimumPayCombination",
    "statementCycle",
    "triggerBalance",
    "minimumDebitBalance",
    "minimumCreditBalance",
    "minimumActivity",
    "baseDateIndicator",
    "gracePeriod",
    "gracePeriodRevolver",
    "gracePeriodTransactor",
    "cutOffGracePeriod"
})
public class ProfileStmtSettingsDetails {

    @XmlElement(name = "MinimumPayment", required = true)
    protected BigDecimal minimumPayment;
    @XmlElement(name = "MinimumPayPercentage", required = true)
    protected BigDecimal minimumPayPercentage;
    @XmlElement(name = "MinimumPayCombination")
    protected int minimumPayCombination;
    @XmlElement(name = "StatementCycle")
    protected StatementCyclingDetails statementCycle;
    @XmlElement(name = "TriggerBalance", required = true)
    protected BigDecimal triggerBalance;
    @XmlElement(name = "MinimumDebitBalance", required = true)
    protected BigDecimal minimumDebitBalance;
    @XmlElement(name = "MinimumCreditBalance", required = true)
    protected BigDecimal minimumCreditBalance;
    @XmlElement(name = "MinimumActivity", required = true)
    protected BigDecimal minimumActivity;
    @XmlElement(name = "BaseDateIndicator")
    protected String baseDateIndicator;
    @XmlElement(name = "GracePeriod")
    protected int gracePeriod;
    @XmlElement(name = "GracePeriodRevolver", required = true)
    protected NullableInt32 gracePeriodRevolver;
    @XmlElement(name = "GracePeriodTransactor", required = true)
    protected NullableInt32 gracePeriodTransactor;
    @XmlElement(name = "CutOffGracePeriod")
    protected int cutOffGracePeriod;

    /**
     * Gets the value of the minimumPayment property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinimumPayment() {
        return minimumPayment;
    }

    /**
     * Sets the value of the minimumPayment property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinimumPayment(BigDecimal value) {
        this.minimumPayment = value;
    }

    /**
     * Gets the value of the minimumPayPercentage property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinimumPayPercentage() {
        return minimumPayPercentage;
    }

    /**
     * Sets the value of the minimumPayPercentage property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinimumPayPercentage(BigDecimal value) {
        this.minimumPayPercentage = value;
    }

    /**
     * Gets the value of the minimumPayCombination property.
     * 
     */
    public int getMinimumPayCombination() {
        return minimumPayCombination;
    }

    /**
     * Sets the value of the minimumPayCombination property.
     * 
     */
    public void setMinimumPayCombination(int value) {
        this.minimumPayCombination = value;
    }

    /**
     * Gets the value of the statementCycle property.
     * 
     * @return
     *     possible object is
     *     {@link StatementCyclingDetails }
     *     
     */
    public StatementCyclingDetails getStatementCycle() {
        return statementCycle;
    }

    /**
     * Sets the value of the statementCycle property.
     * 
     * @param value
     *     allowed object is
     *     {@link StatementCyclingDetails }
     *     
     */
    public void setStatementCycle(StatementCyclingDetails value) {
        this.statementCycle = value;
    }

    /**
     * Gets the value of the triggerBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTriggerBalance() {
        return triggerBalance;
    }

    /**
     * Sets the value of the triggerBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTriggerBalance(BigDecimal value) {
        this.triggerBalance = value;
    }

    /**
     * Gets the value of the minimumDebitBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinimumDebitBalance() {
        return minimumDebitBalance;
    }

    /**
     * Sets the value of the minimumDebitBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinimumDebitBalance(BigDecimal value) {
        this.minimumDebitBalance = value;
    }

    /**
     * Gets the value of the minimumCreditBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinimumCreditBalance() {
        return minimumCreditBalance;
    }

    /**
     * Sets the value of the minimumCreditBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinimumCreditBalance(BigDecimal value) {
        this.minimumCreditBalance = value;
    }

    /**
     * Gets the value of the minimumActivity property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinimumActivity() {
        return minimumActivity;
    }

    /**
     * Sets the value of the minimumActivity property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinimumActivity(BigDecimal value) {
        this.minimumActivity = value;
    }

    /**
     * Gets the value of the baseDateIndicator property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBaseDateIndicator() {
        return baseDateIndicator;
    }

    /**
     * Sets the value of the baseDateIndicator property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBaseDateIndicator(String value) {
        this.baseDateIndicator = value;
    }

    /**
     * Gets the value of the gracePeriod property.
     * 
     */
    public int getGracePeriod() {
        return gracePeriod;
    }

    /**
     * Sets the value of the gracePeriod property.
     * 
     */
    public void setGracePeriod(int value) {
        this.gracePeriod = value;
    }

    /**
     * Gets the value of the gracePeriodRevolver property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getGracePeriodRevolver() {
        return gracePeriodRevolver;
    }

    /**
     * Sets the value of the gracePeriodRevolver property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setGracePeriodRevolver(NullableInt32 value) {
        this.gracePeriodRevolver = value;
    }

    /**
     * Gets the value of the gracePeriodTransactor property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getGracePeriodTransactor() {
        return gracePeriodTransactor;
    }

    /**
     * Sets the value of the gracePeriodTransactor property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setGracePeriodTransactor(NullableInt32 value) {
        this.gracePeriodTransactor = value;
    }

    /**
     * Gets the value of the cutOffGracePeriod property.
     * 
     */
    public int getCutOffGracePeriod() {
        return cutOffGracePeriod;
    }

    /**
     * Sets the value of the cutOffGracePeriod property.
     * 
     */
    public void setCutOffGracePeriod(int value) {
        this.cutOffGracePeriod = value;
    }

}
