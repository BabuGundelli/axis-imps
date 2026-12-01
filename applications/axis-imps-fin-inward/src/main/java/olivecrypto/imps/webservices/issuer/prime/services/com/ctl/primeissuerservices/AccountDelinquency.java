
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AccountDelinquency complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AccountDelinquency">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AccountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TotalMinimumAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalOverdueAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="LastMinAmountWaive" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="LastMinAmountWaiveDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NextMinAmountWaiveDateFrom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DelinquencyBreakdown" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfDelinquencyDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AccountDelinquency", propOrder = {
    "accountNumber",
    "totalMinimumAmount",
    "totalOverdueAmount",
    "lastMinAmountWaive",
    "lastMinAmountWaiveDate",
    "nextMinAmountWaiveDateFrom",
    "delinquencyBreakdown"
})
public class AccountDelinquency {

    @XmlElement(name = "AccountNumber")
    protected String accountNumber;
    @XmlElement(name = "TotalMinimumAmount", required = true)
    protected BigDecimal totalMinimumAmount;
    @XmlElement(name = "TotalOverdueAmount", required = true)
    protected BigDecimal totalOverdueAmount;
    @XmlElement(name = "LastMinAmountWaive", required = true)
    protected BigDecimal lastMinAmountWaive;
    @XmlElement(name = "LastMinAmountWaiveDate")
    protected String lastMinAmountWaiveDate;
    @XmlElement(name = "NextMinAmountWaiveDateFrom")
    protected String nextMinAmountWaiveDateFrom;
    @XmlElement(name = "DelinquencyBreakdown")
    protected ArrayOfDelinquencyDetails delinquencyBreakdown;

    /**
     * Gets the value of the accountNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Sets the value of the accountNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountNumber(String value) {
        this.accountNumber = value;
    }

    /**
     * Gets the value of the totalMinimumAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalMinimumAmount() {
        return totalMinimumAmount;
    }

    /**
     * Sets the value of the totalMinimumAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalMinimumAmount(BigDecimal value) {
        this.totalMinimumAmount = value;
    }

    /**
     * Gets the value of the totalOverdueAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalOverdueAmount() {
        return totalOverdueAmount;
    }

    /**
     * Sets the value of the totalOverdueAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalOverdueAmount(BigDecimal value) {
        this.totalOverdueAmount = value;
    }

    /**
     * Gets the value of the lastMinAmountWaive property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLastMinAmountWaive() {
        return lastMinAmountWaive;
    }

    /**
     * Sets the value of the lastMinAmountWaive property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLastMinAmountWaive(BigDecimal value) {
        this.lastMinAmountWaive = value;
    }

    /**
     * Gets the value of the lastMinAmountWaiveDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastMinAmountWaiveDate() {
        return lastMinAmountWaiveDate;
    }

    /**
     * Sets the value of the lastMinAmountWaiveDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastMinAmountWaiveDate(String value) {
        this.lastMinAmountWaiveDate = value;
    }

    /**
     * Gets the value of the nextMinAmountWaiveDateFrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNextMinAmountWaiveDateFrom() {
        return nextMinAmountWaiveDateFrom;
    }

    /**
     * Sets the value of the nextMinAmountWaiveDateFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNextMinAmountWaiveDateFrom(String value) {
        this.nextMinAmountWaiveDateFrom = value;
    }

    /**
     * Gets the value of the delinquencyBreakdown property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfDelinquencyDetails }
     *     
     */
    public ArrayOfDelinquencyDetails getDelinquencyBreakdown() {
        return delinquencyBreakdown;
    }

    /**
     * Sets the value of the delinquencyBreakdown property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfDelinquencyDetails }
     *     
     */
    public void setDelinquencyBreakdown(ArrayOfDelinquencyDetails value) {
        this.delinquencyBreakdown = value;
    }

}
