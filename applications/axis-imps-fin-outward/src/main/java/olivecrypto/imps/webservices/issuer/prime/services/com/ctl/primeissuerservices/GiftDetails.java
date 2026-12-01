
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GiftDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GiftDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProviderID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PointsValue" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="ExternalPointsValue" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PointsFinancialValue" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinPointsRequired" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinMoneyRequired" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="AlternativeRedemptionPoints" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="AlternativeRedemptionMoney" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="DaysForDelivery" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Extensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionFieldDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GiftDetails", propOrder = {
    "code",
    "name",
    "description",
    "providerID",
    "pointsValue",
    "externalPointsValue",
    "pointsFinancialValue",
    "minPointsRequired",
    "minMoneyRequired",
    "alternativeRedemptionPoints",
    "alternativeRedemptionMoney",
    "daysForDelivery",
    "extensions"
})
public class GiftDetails {

    @XmlElement(name = "Code")
    protected String code;
    @XmlElement(name = "Name")
    protected String name;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "ProviderID")
    protected String providerID;
    @XmlElement(name = "PointsValue", required = true)
    protected BigDecimal pointsValue;
    @XmlElement(name = "ExternalPointsValue", required = true)
    protected BigDecimal externalPointsValue;
    @XmlElement(name = "PointsFinancialValue", required = true)
    protected BigDecimal pointsFinancialValue;
    @XmlElement(name = "MinPointsRequired", required = true)
    protected BigDecimal minPointsRequired;
    @XmlElement(name = "MinMoneyRequired", required = true)
    protected BigDecimal minMoneyRequired;
    @XmlElement(name = "AlternativeRedemptionPoints")
    protected long alternativeRedemptionPoints;
    @XmlElement(name = "AlternativeRedemptionMoney", required = true)
    protected BigDecimal alternativeRedemptionMoney;
    @XmlElement(name = "DaysForDelivery", required = true)
    protected BigDecimal daysForDelivery;
    @XmlElement(name = "Extensions")
    protected ArrayOfExtensionFieldDetails extensions;

    /**
     * Gets the value of the code property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the value of the code property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCode(String value) {
        this.code = value;
    }

    /**
     * Gets the value of the name property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the value of the name property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setName(String value) {
        this.name = value;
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
     * Gets the value of the providerID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProviderID() {
        return providerID;
    }

    /**
     * Sets the value of the providerID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProviderID(String value) {
        this.providerID = value;
    }

    /**
     * Gets the value of the pointsValue property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPointsValue() {
        return pointsValue;
    }

    /**
     * Sets the value of the pointsValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPointsValue(BigDecimal value) {
        this.pointsValue = value;
    }

    /**
     * Gets the value of the externalPointsValue property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getExternalPointsValue() {
        return externalPointsValue;
    }

    /**
     * Sets the value of the externalPointsValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setExternalPointsValue(BigDecimal value) {
        this.externalPointsValue = value;
    }

    /**
     * Gets the value of the pointsFinancialValue property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPointsFinancialValue() {
        return pointsFinancialValue;
    }

    /**
     * Sets the value of the pointsFinancialValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPointsFinancialValue(BigDecimal value) {
        this.pointsFinancialValue = value;
    }

    /**
     * Gets the value of the minPointsRequired property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinPointsRequired() {
        return minPointsRequired;
    }

    /**
     * Sets the value of the minPointsRequired property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinPointsRequired(BigDecimal value) {
        this.minPointsRequired = value;
    }

    /**
     * Gets the value of the minMoneyRequired property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinMoneyRequired() {
        return minMoneyRequired;
    }

    /**
     * Sets the value of the minMoneyRequired property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinMoneyRequired(BigDecimal value) {
        this.minMoneyRequired = value;
    }

    /**
     * Gets the value of the alternativeRedemptionPoints property.
     * 
     */
    public long getAlternativeRedemptionPoints() {
        return alternativeRedemptionPoints;
    }

    /**
     * Sets the value of the alternativeRedemptionPoints property.
     * 
     */
    public void setAlternativeRedemptionPoints(long value) {
        this.alternativeRedemptionPoints = value;
    }

    /**
     * Gets the value of the alternativeRedemptionMoney property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAlternativeRedemptionMoney() {
        return alternativeRedemptionMoney;
    }

    /**
     * Sets the value of the alternativeRedemptionMoney property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAlternativeRedemptionMoney(BigDecimal value) {
        this.alternativeRedemptionMoney = value;
    }

    /**
     * Gets the value of the daysForDelivery property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDaysForDelivery() {
        return daysForDelivery;
    }

    /**
     * Sets the value of the daysForDelivery property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDaysForDelivery(BigDecimal value) {
        this.daysForDelivery = value;
    }

    /**
     * Gets the value of the extensions property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfExtensionFieldDetails }
     *     
     */
    public ArrayOfExtensionFieldDetails getExtensions() {
        return extensions;
    }

    /**
     * Sets the value of the extensions property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfExtensionFieldDetails }
     *     
     */
    public void setExtensions(ArrayOfExtensionFieldDetails value) {
        this.extensions = value;
    }

}
