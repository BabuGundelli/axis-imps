
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProductTemplateDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProductTemplateDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Product" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProductSerno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LocalizedProduct" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ValidFrom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ValidUntil" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AllocProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FeeProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnFeeProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthorizationFeeProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RewardProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExpiryPeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BillingMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StatementSettingsProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FleetProductProfiles" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FleetDiscountProfiles" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProductTemplateDetails", propOrder = {
    "product",
    "productSerno",
    "localizedProduct",
    "description",
    "code",
    "validFrom",
    "validUntil",
    "allocProfile",
    "feeProfile",
    "trxnFeeProfile",
    "authorizationFeeProfile",
    "rewardProfile",
    "expiryPeriod",
    "billingMethod",
    "statementSettingsProfile",
    "fleetProductProfiles",
    "fleetDiscountProfiles"
})
public class ProductTemplateDetails {

    @XmlElement(name = "Product")
    protected String product;
    @XmlElement(name = "ProductSerno")
    protected String productSerno;
    @XmlElement(name = "LocalizedProduct")
    protected String localizedProduct;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "Code")
    protected String code;
    @XmlElement(name = "ValidFrom")
    protected String validFrom;
    @XmlElement(name = "ValidUntil")
    protected String validUntil;
    @XmlElement(name = "AllocProfile")
    protected String allocProfile;
    @XmlElement(name = "FeeProfile")
    protected String feeProfile;
    @XmlElement(name = "TrxnFeeProfile")
    protected String trxnFeeProfile;
    @XmlElement(name = "AuthorizationFeeProfile")
    protected String authorizationFeeProfile;
    @XmlElement(name = "RewardProfile")
    protected String rewardProfile;
    @XmlElement(name = "ExpiryPeriod")
    protected String expiryPeriod;
    @XmlElement(name = "BillingMethod")
    protected String billingMethod;
    @XmlElement(name = "StatementSettingsProfile")
    protected String statementSettingsProfile;
    @XmlElement(name = "FleetProductProfiles")
    protected String fleetProductProfiles;
    @XmlElement(name = "FleetDiscountProfiles")
    protected String fleetDiscountProfiles;

    /**
     * Gets the value of the product property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProduct() {
        return product;
    }

    /**
     * Sets the value of the product property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProduct(String value) {
        this.product = value;
    }

    /**
     * Gets the value of the productSerno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProductSerno() {
        return productSerno;
    }

    /**
     * Sets the value of the productSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProductSerno(String value) {
        this.productSerno = value;
    }

    /**
     * Gets the value of the localizedProduct property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLocalizedProduct() {
        return localizedProduct;
    }

    /**
     * Sets the value of the localizedProduct property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLocalizedProduct(String value) {
        this.localizedProduct = value;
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

    /**
     * Gets the value of the allocProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAllocProfile() {
        return allocProfile;
    }

    /**
     * Sets the value of the allocProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAllocProfile(String value) {
        this.allocProfile = value;
    }

    /**
     * Gets the value of the feeProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFeeProfile() {
        return feeProfile;
    }

    /**
     * Sets the value of the feeProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFeeProfile(String value) {
        this.feeProfile = value;
    }

    /**
     * Gets the value of the trxnFeeProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnFeeProfile() {
        return trxnFeeProfile;
    }

    /**
     * Sets the value of the trxnFeeProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnFeeProfile(String value) {
        this.trxnFeeProfile = value;
    }

    /**
     * Gets the value of the authorizationFeeProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthorizationFeeProfile() {
        return authorizationFeeProfile;
    }

    /**
     * Sets the value of the authorizationFeeProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthorizationFeeProfile(String value) {
        this.authorizationFeeProfile = value;
    }

    /**
     * Gets the value of the rewardProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRewardProfile() {
        return rewardProfile;
    }

    /**
     * Sets the value of the rewardProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRewardProfile(String value) {
        this.rewardProfile = value;
    }

    /**
     * Gets the value of the expiryPeriod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExpiryPeriod() {
        return expiryPeriod;
    }

    /**
     * Sets the value of the expiryPeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExpiryPeriod(String value) {
        this.expiryPeriod = value;
    }

    /**
     * Gets the value of the billingMethod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillingMethod() {
        return billingMethod;
    }

    /**
     * Sets the value of the billingMethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillingMethod(String value) {
        this.billingMethod = value;
    }

    /**
     * Gets the value of the statementSettingsProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatementSettingsProfile() {
        return statementSettingsProfile;
    }

    /**
     * Sets the value of the statementSettingsProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatementSettingsProfile(String value) {
        this.statementSettingsProfile = value;
    }

    /**
     * Gets the value of the fleetProductProfiles property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFleetProductProfiles() {
        return fleetProductProfiles;
    }

    /**
     * Sets the value of the fleetProductProfiles property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFleetProductProfiles(String value) {
        this.fleetProductProfiles = value;
    }

    /**
     * Gets the value of the fleetDiscountProfiles property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFleetDiscountProfiles() {
        return fleetDiscountProfiles;
    }

    /**
     * Sets the value of the fleetDiscountProfiles property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFleetDiscountProfiles(String value) {
        this.fleetDiscountProfiles = value;
    }

}
