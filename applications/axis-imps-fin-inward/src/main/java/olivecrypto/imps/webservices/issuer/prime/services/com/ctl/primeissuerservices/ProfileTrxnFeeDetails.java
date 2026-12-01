
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProfileTrxnFeeDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProfileTrxnFeeDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TrxnFeeSerno" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Sign" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FlatAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PercentAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MaxAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Combination" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SeparateTrxn" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="FeeCurrency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExcludeCommission" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ExcludeTip" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProfileTrxnFeeDetails", propOrder = {
    "trxnFeeSerno",
    "description",
    "trxnType",
    "sign",
    "flatAmount",
    "percentAmount",
    "minAmount",
    "maxAmount",
    "combination",
    "separateTrxn",
    "feeCurrency",
    "excludeCommission",
    "excludeTip"
})
public class ProfileTrxnFeeDetails {

    @XmlElement(name = "TrxnFeeSerno")
    protected int trxnFeeSerno;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "TrxnType")
    protected String trxnType;
    @XmlElement(name = "Sign")
    protected String sign;
    @XmlElement(name = "FlatAmount", required = true)
    protected BigDecimal flatAmount;
    @XmlElement(name = "PercentAmount", required = true)
    protected BigDecimal percentAmount;
    @XmlElement(name = "MinAmount", required = true)
    protected BigDecimal minAmount;
    @XmlElement(name = "MaxAmount", required = true)
    protected BigDecimal maxAmount;
    @XmlElement(name = "Combination")
    protected String combination;
    @XmlElement(name = "SeparateTrxn")
    protected int separateTrxn;
    @XmlElement(name = "FeeCurrency")
    protected String feeCurrency;
    @XmlElement(name = "ExcludeCommission")
    protected int excludeCommission;
    @XmlElement(name = "ExcludeTip")
    protected int excludeTip;

    /**
     * Gets the value of the trxnFeeSerno property.
     * 
     */
    public int getTrxnFeeSerno() {
        return trxnFeeSerno;
    }

    /**
     * Sets the value of the trxnFeeSerno property.
     * 
     */
    public void setTrxnFeeSerno(int value) {
        this.trxnFeeSerno = value;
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
     * Gets the value of the separateTrxn property.
     * 
     */
    public int getSeparateTrxn() {
        return separateTrxn;
    }

    /**
     * Sets the value of the separateTrxn property.
     * 
     */
    public void setSeparateTrxn(int value) {
        this.separateTrxn = value;
    }

    /**
     * Gets the value of the feeCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFeeCurrency() {
        return feeCurrency;
    }

    /**
     * Sets the value of the feeCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFeeCurrency(String value) {
        this.feeCurrency = value;
    }

    /**
     * Gets the value of the excludeCommission property.
     * 
     */
    public int getExcludeCommission() {
        return excludeCommission;
    }

    /**
     * Sets the value of the excludeCommission property.
     * 
     */
    public void setExcludeCommission(int value) {
        this.excludeCommission = value;
    }

    /**
     * Gets the value of the excludeTip property.
     * 
     */
    public int getExcludeTip() {
        return excludeTip;
    }

    /**
     * Sets the value of the excludeTip property.
     * 
     */
    public void setExcludeTip(int value) {
        this.excludeTip = value;
    }

}
