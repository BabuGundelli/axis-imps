
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for BalanceInterestData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="BalanceInterestData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BalanceSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="StartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EndDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DayCount" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Period" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Rate" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="CurrentPendingInterest" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Interest" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="ReverseInterest" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PreviousPendingInterest" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BalanceInterestData", propOrder = {
    "balanceSerno",
    "startDate",
    "endDate",
    "dayCount",
    "period",
    "rate",
    "currentPendingInterest",
    "interest",
    "reverseInterest",
    "previousPendingInterest"
})
public class BalanceInterestData {

    @XmlElement(name = "BalanceSerno")
    protected long balanceSerno;
    @XmlElement(name = "StartDate")
    protected String startDate;
    @XmlElement(name = "EndDate")
    protected String endDate;
    @XmlElement(name = "DayCount")
    protected int dayCount;
    @XmlElement(name = "Period")
    protected int period;
    @XmlElement(name = "Rate", required = true)
    protected BigDecimal rate;
    @XmlElement(name = "CurrentPendingInterest", required = true)
    protected BigDecimal currentPendingInterest;
    @XmlElement(name = "Interest", required = true)
    protected BigDecimal interest;
    @XmlElement(name = "ReverseInterest", required = true)
    protected BigDecimal reverseInterest;
    @XmlElement(name = "PreviousPendingInterest", required = true)
    protected BigDecimal previousPendingInterest;

    /**
     * Gets the value of the balanceSerno property.
     * 
     */
    public long getBalanceSerno() {
        return balanceSerno;
    }

    /**
     * Gets the value of the currentPendingInterest property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCurrentPendingInterest() {
        return currentPendingInterest;
    }

    /**
     * Gets the value of the dayCount property.
     * 
     */
    public int getDayCount() {
        return dayCount;
    }

    /**
     * Gets the value of the endDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * Gets the value of the interest property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getInterest() {
        return interest;
    }

    /**
     * Gets the value of the period property.
     * 
     */
    public int getPeriod() {
        return period;
    }

    /**
     * Gets the value of the previousPendingInterest property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPreviousPendingInterest() {
        return previousPendingInterest;
    }

    /**
     * Gets the value of the rate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getRate() {
        return rate;
    }

    /**
     * Gets the value of the reverseInterest property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getReverseInterest() {
        return reverseInterest;
    }

    /**
     * Gets the value of the startDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStartDate() {
        return startDate;
    }

    /**
     * Sets the value of the balanceSerno property.
     * 
     */
    public void setBalanceSerno(long value) {
        this.balanceSerno = value;
    }

    /**
     * Sets the value of the currentPendingInterest property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCurrentPendingInterest(BigDecimal value) {
        this.currentPendingInterest = value;
    }

    /**
     * Sets the value of the dayCount property.
     * 
     */
    public void setDayCount(int value) {
        this.dayCount = value;
    }

    /**
     * Sets the value of the endDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEndDate(String value) {
        this.endDate = value;
    }

    /**
     * Sets the value of the interest property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setInterest(BigDecimal value) {
        this.interest = value;
    }

    /**
     * Sets the value of the period property.
     * 
     */
    public void setPeriod(int value) {
        this.period = value;
    }

    /**
     * Sets the value of the previousPendingInterest property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPreviousPendingInterest(BigDecimal value) {
        this.previousPendingInterest = value;
    }

    /**
     * Sets the value of the rate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setRate(BigDecimal value) {
        this.rate = value;
    }

    /**
     * Sets the value of the reverseInterest property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setReverseInterest(BigDecimal value) {
        this.reverseInterest = value;
    }

    /**
     * Sets the value of the startDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStartDate(String value) {
        this.startDate = value;
    }

}
