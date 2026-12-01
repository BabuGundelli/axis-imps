
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProfileServiceFeeDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProfileServiceFeeDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ServiceFeeSerno" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ServiceType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ServiceReason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Sign" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FlatAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PercentAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PercentOfWhat" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Combination" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PercentAppliesTo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MinAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MaxAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="SuppressFee" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="SuppressCondition" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ComparisonConditions"/>
 *         &lt;element name="SuppressThresholdOfWhat" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SuppressThresholdAppliesTo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SuppressThreshold" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProfileServiceFeeDetails", propOrder = {
    "serviceFeeSerno",
    "serviceType",
    "serviceReason",
    "trxnType",
    "description",
    "sign",
    "flatAmount",
    "currency",
    "percentAmount",
    "percentOfWhat",
    "combination",
    "percentAppliesTo",
    "minAmount",
    "maxAmount",
    "suppressFee",
    "suppressCondition",
    "suppressThresholdOfWhat",
    "suppressThresholdAppliesTo",
    "suppressThreshold"
})
public class ProfileServiceFeeDetails {

    @XmlElement(name = "ServiceFeeSerno")
    protected int serviceFeeSerno;
    @XmlElement(name = "ServiceType")
    protected String serviceType;
    @XmlElement(name = "ServiceReason")
    protected String serviceReason;
    @XmlElement(name = "TrxnType")
    protected String trxnType;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "Sign")
    protected String sign;
    @XmlElement(name = "FlatAmount", required = true)
    protected BigDecimal flatAmount;
    @XmlElement(name = "Currency")
    protected String currency;
    @XmlElement(name = "PercentAmount", required = true)
    protected BigDecimal percentAmount;
    @XmlElement(name = "PercentOfWhat")
    protected String percentOfWhat;
    @XmlElement(name = "Combination")
    protected String combination;
    @XmlElement(name = "PercentAppliesTo")
    protected String percentAppliesTo;
    @XmlElement(name = "MinAmount", required = true)
    protected BigDecimal minAmount;
    @XmlElement(name = "MaxAmount", required = true)
    protected BigDecimal maxAmount;
    @XmlElement(name = "SuppressFee")
    protected long suppressFee;
    @XmlElement(name = "SuppressCondition", required = true)
    @XmlSchemaType(name = "string")
    protected ComparisonConditions suppressCondition;
    @XmlElement(name = "SuppressThresholdOfWhat")
    protected String suppressThresholdOfWhat;
    @XmlElement(name = "SuppressThresholdAppliesTo")
    protected String suppressThresholdAppliesTo;
    @XmlElement(name = "SuppressThreshold", required = true)
    protected BigDecimal suppressThreshold;

    /**
     * Gets the value of the serviceFeeSerno property.
     * 
     */
    public int getServiceFeeSerno() {
        return serviceFeeSerno;
    }

    /**
     * Sets the value of the serviceFeeSerno property.
     * 
     */
    public void setServiceFeeSerno(int value) {
        this.serviceFeeSerno = value;
    }

    /**
     * Gets the value of the serviceType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getServiceType() {
        return serviceType;
    }

    /**
     * Sets the value of the serviceType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setServiceType(String value) {
        this.serviceType = value;
    }

    /**
     * Gets the value of the serviceReason property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getServiceReason() {
        return serviceReason;
    }

    /**
     * Sets the value of the serviceReason property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setServiceReason(String value) {
        this.serviceReason = value;
    }

    /**
     * Gets the value of the trxnType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnType() {
        return trxnType;
    }

    /**
     * Sets the value of the trxnType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnType(String value) {
        this.trxnType = value;
    }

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
     * Gets the value of the sign property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSign() {
        return sign;
    }

    /**
     * Sets the value of the sign property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSign(String value) {
        this.sign = value;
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
     * Gets the value of the currency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * Sets the value of the currency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrency(String value) {
        this.currency = value;
    }

    /**
     * Gets the value of the percentAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPercentAmount() {
        return percentAmount;
    }

    /**
     * Sets the value of the percentAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPercentAmount(BigDecimal value) {
        this.percentAmount = value;
    }

    /**
     * Gets the value of the percentOfWhat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPercentOfWhat() {
        return percentOfWhat;
    }

    /**
     * Sets the value of the percentOfWhat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPercentOfWhat(String value) {
        this.percentOfWhat = value;
    }

    /**
     * Gets the value of the combination property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombination() {
        return combination;
    }

    /**
     * Sets the value of the combination property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombination(String value) {
        this.combination = value;
    }

    /**
     * Gets the value of the percentAppliesTo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPercentAppliesTo() {
        return percentAppliesTo;
    }

    /**
     * Sets the value of the percentAppliesTo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPercentAppliesTo(String value) {
        this.percentAppliesTo = value;
    }

    /**
     * Gets the value of the minAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinAmount() {
        return minAmount;
    }

    /**
     * Sets the value of the minAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinAmount(BigDecimal value) {
        this.minAmount = value;
    }

    /**
     * Gets the value of the maxAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    /**
     * Sets the value of the maxAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMaxAmount(BigDecimal value) {
        this.maxAmount = value;
    }

    /**
     * Gets the value of the suppressFee property.
     * 
     */
    public long getSuppressFee() {
        return suppressFee;
    }

    /**
     * Sets the value of the suppressFee property.
     * 
     */
    public void setSuppressFee(long value) {
        this.suppressFee = value;
    }

    /**
     * Gets the value of the suppressCondition property.
     * 
     * @return
     *     possible object is
     *     {@link ComparisonConditions }
     *     
     */
    public ComparisonConditions getSuppressCondition() {
        return suppressCondition;
    }

    /**
     * Sets the value of the suppressCondition property.
     * 
     * @param value
     *     allowed object is
     *     {@link ComparisonConditions }
     *     
     */
    public void setSuppressCondition(ComparisonConditions value) {
        this.suppressCondition = value;
    }

    /**
     * Gets the value of the suppressThresholdOfWhat property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSuppressThresholdOfWhat() {
        return suppressThresholdOfWhat;
    }

    /**
     * Sets the value of the suppressThresholdOfWhat property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSuppressThresholdOfWhat(String value) {
        this.suppressThresholdOfWhat = value;
    }

    /**
     * Gets the value of the suppressThresholdAppliesTo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSuppressThresholdAppliesTo() {
        return suppressThresholdAppliesTo;
    }

    /**
     * Sets the value of the suppressThresholdAppliesTo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSuppressThresholdAppliesTo(String value) {
        this.suppressThresholdAppliesTo = value;
    }

    /**
     * Gets the value of the suppressThreshold property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSuppressThreshold() {
        return suppressThreshold;
    }

    /**
     * Sets the value of the suppressThreshold property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSuppressThreshold(BigDecimal value) {
        this.suppressThreshold = value;
    }

}
