
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for StatementInstalmentOffer complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="StatementInstalmentOffer">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InstalmentPlanShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InstalmentPlanDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NumberOfInstalments" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Reason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TotalInstalmentAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="TriggerPaymentAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="TotalFees" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="TotalInterest" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="InstalmentSerno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="InstPartitionKey" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "StatementInstalmentOffer", propOrder = {
    "instalmentPlanShortCode",
    "instalmentPlanDescription",
    "numberOfInstalments",
    "status",
    "reason",
    "totalInstalmentAmount",
    "triggerPaymentAmount",
    "totalFees",
    "totalInterest",
    "instalmentSerno",
    "instPartitionKey"
})
public class StatementInstalmentOffer {

    @XmlElement(name = "InstalmentPlanShortCode")
    protected String instalmentPlanShortCode;
    @XmlElement(name = "InstalmentPlanDescription")
    protected String instalmentPlanDescription;
    @XmlElement(name = "NumberOfInstalments", required = true)
    protected NullableInt32 numberOfInstalments;
    @XmlElement(name = "Status")
    protected String status;
    @XmlElement(name = "Reason")
    protected String reason;
    @XmlElement(name = "TotalInstalmentAmount", required = true)
    protected NullableDecimal totalInstalmentAmount;
    @XmlElement(name = "TriggerPaymentAmount", required = true)
    protected NullableDecimal triggerPaymentAmount;
    @XmlElement(name = "TotalFees", required = true)
    protected NullableDecimal totalFees;
    @XmlElement(name = "TotalInterest", required = true)
    protected NullableDecimal totalInterest;
    @XmlElement(name = "InstalmentSerno", required = true)
    protected NullableInt64 instalmentSerno;
    @XmlElement(name = "InstPartitionKey", required = true)
    protected NullableInt64 instPartitionKey;

    /**
     * Gets the value of the instalmentPlanShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstalmentPlanShortCode() {
        return instalmentPlanShortCode;
    }

    /**
     * Sets the value of the instalmentPlanShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstalmentPlanShortCode(String value) {
        this.instalmentPlanShortCode = value;
    }

    /**
     * Gets the value of the instalmentPlanDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstalmentPlanDescription() {
        return instalmentPlanDescription;
    }

    /**
     * Sets the value of the instalmentPlanDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstalmentPlanDescription(String value) {
        this.instalmentPlanDescription = value;
    }

    /**
     * Gets the value of the numberOfInstalments property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getNumberOfInstalments() {
        return numberOfInstalments;
    }

    /**
     * Sets the value of the numberOfInstalments property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setNumberOfInstalments(NullableInt32 value) {
        this.numberOfInstalments = value;
    }

    /**
     * Gets the value of the status property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the value of the status property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatus(String value) {
        this.status = value;
    }

    /**
     * Gets the value of the reason property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReason() {
        return reason;
    }

    /**
     * Sets the value of the reason property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReason(String value) {
        this.reason = value;
    }

    /**
     * Gets the value of the totalInstalmentAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getTotalInstalmentAmount() {
        return totalInstalmentAmount;
    }

    /**
     * Sets the value of the totalInstalmentAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setTotalInstalmentAmount(NullableDecimal value) {
        this.totalInstalmentAmount = value;
    }

    /**
     * Gets the value of the triggerPaymentAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getTriggerPaymentAmount() {
        return triggerPaymentAmount;
    }

    /**
     * Sets the value of the triggerPaymentAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setTriggerPaymentAmount(NullableDecimal value) {
        this.triggerPaymentAmount = value;
    }

    /**
     * Gets the value of the totalFees property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getTotalFees() {
        return totalFees;
    }

    /**
     * Sets the value of the totalFees property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setTotalFees(NullableDecimal value) {
        this.totalFees = value;
    }

    /**
     * Gets the value of the totalInterest property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getTotalInterest() {
        return totalInterest;
    }

    /**
     * Sets the value of the totalInterest property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setTotalInterest(NullableDecimal value) {
        this.totalInterest = value;
    }

    /**
     * Gets the value of the instalmentSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getInstalmentSerno() {
        return instalmentSerno;
    }

    /**
     * Sets the value of the instalmentSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setInstalmentSerno(NullableInt64 value) {
        this.instalmentSerno = value;
    }

    /**
     * Gets the value of the instPartitionKey property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getInstPartitionKey() {
        return instPartitionKey;
    }

    /**
     * Sets the value of the instPartitionKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setInstPartitionKey(NullableInt64 value) {
        this.instPartitionKey = value;
    }

}
