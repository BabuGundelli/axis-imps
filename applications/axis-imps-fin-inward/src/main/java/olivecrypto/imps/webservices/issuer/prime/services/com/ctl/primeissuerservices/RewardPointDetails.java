
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RewardPointDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RewardPointDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Priority" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="TransactionType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FlatAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PercentageAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Combination" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="RewardTransactionSign" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Rounding" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ValidFrom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ValidUntil" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RewardPointDetails", propOrder = {
    "description",
    "priority",
    "transactionType",
    "flatAmount",
    "percentageAmount",
    "combination",
    "rewardTransactionSign",
    "rounding",
    "validFrom",
    "validUntil"
})
public class RewardPointDetails {

    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "Priority")
    protected int priority;
    @XmlElement(name = "TransactionType")
    protected String transactionType;
    @XmlElement(name = "FlatAmount", required = true)
    protected BigDecimal flatAmount;
    @XmlElement(name = "PercentageAmount", required = true)
    protected NullableDecimal percentageAmount;
    @XmlElement(name = "Combination")
    protected int combination;
    @XmlElement(name = "RewardTransactionSign")
    protected String rewardTransactionSign;
    @XmlElement(name = "Rounding")
    protected int rounding;
    @XmlElement(name = "ValidFrom")
    protected String validFrom;
    @XmlElement(name = "ValidUntil")
    protected String validUntil;

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Gets the value of the priority property.
     * 
     */
    public int getPriority() {
        return priority;
    }

    /**
     * Sets the value of the priority property.
     * 
     */
    public void setPriority(int value) {
        this.priority = value;
    }

    /**
     * Gets the value of the transactionType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionType() {
        return transactionType;
    }

    /**
     * Sets the value of the transactionType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionType(String value) {
        this.transactionType = value;
    }

    /**
     * Gets the value of the flatAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFlatAmount() {
        return flatAmount;
    }

    /**
     * Sets the value of the flatAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFlatAmount(BigDecimal value) {
        this.flatAmount = value;
    }

    /**
     * Gets the value of the percentageAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getPercentageAmount() {
        return percentageAmount;
    }

    /**
     * Sets the value of the percentageAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setPercentageAmount(NullableDecimal value) {
        this.percentageAmount = value;
    }

    /**
     * Gets the value of the combination property.
     * 
     */
    public int getCombination() {
        return combination;
    }

    /**
     * Sets the value of the combination property.
     * 
     */
    public void setCombination(int value) {
        this.combination = value;
    }

    /**
     * Gets the value of the rewardTransactionSign property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRewardTransactionSign() {
        return rewardTransactionSign;
    }

    /**
     * Sets the value of the rewardTransactionSign property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRewardTransactionSign(String value) {
        this.rewardTransactionSign = value;
    }

    /**
     * Gets the value of the rounding property.
     * 
     */
    public int getRounding() {
        return rounding;
    }

    /**
     * Sets the value of the rounding property.
     * 
     */
    public void setRounding(int value) {
        this.rounding = value;
    }

    /**
     * Gets the value of the validFrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValidFrom() {
        return validFrom;
    }

    /**
     * Sets the value of the validFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValidFrom(String value) {
        this.validFrom = value;
    }

    /**
     * Gets the value of the validUntil property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValidUntil() {
        return validUntil;
    }

    /**
     * Sets the value of the validUntil property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValidUntil(String value) {
        this.validUntil = value;
    }

}
