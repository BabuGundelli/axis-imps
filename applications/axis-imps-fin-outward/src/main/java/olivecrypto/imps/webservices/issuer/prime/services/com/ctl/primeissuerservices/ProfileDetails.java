
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProfileDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProfileDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AllocationProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FeeProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TransactionProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthorizationFeeProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RewardProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CAProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StatementSettingsProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InstalmentProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProfileDetails", propOrder = {
    "allocationProfile",
    "feeProfile",
    "transactionProfile",
    "authorizationFeeProfile",
    "rewardProfile",
    "caProfile",
    "statementSettingsProfile",
    "instalmentProfile"
})
public class ProfileDetails {

    @XmlElement(name = "AllocationProfile")
    protected String allocationProfile;
    @XmlElement(name = "FeeProfile")
    protected String feeProfile;
    @XmlElement(name = "TransactionProfile")
    protected String transactionProfile;
    @XmlElement(name = "AuthorizationFeeProfile")
    protected String authorizationFeeProfile;
    @XmlElement(name = "RewardProfile")
    protected String rewardProfile;
    @XmlElement(name = "CAProfile")
    protected String caProfile;
    @XmlElement(name = "StatementSettingsProfile")
    protected String statementSettingsProfile;
    @XmlElement(name = "InstalmentProfile")
    protected String instalmentProfile;

    /**
     * Gets the value of the allocationProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAllocationProfile() {
        return allocationProfile;
    }

    /**
     * Sets the value of the allocationProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAllocationProfile(String value) {
        this.allocationProfile = value;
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
     * Gets the value of the transactionProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionProfile() {
        return transactionProfile;
    }

    /**
     * Sets the value of the transactionProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionProfile(String value) {
        this.transactionProfile = value;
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
     * Gets the value of the caProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCAProfile() {
        return caProfile;
    }

    /**
     * Sets the value of the caProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCAProfile(String value) {
        this.caProfile = value;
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
     * Gets the value of the instalmentProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstalmentProfile() {
        return instalmentProfile;
    }

    /**
     * Sets the value of the instalmentProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstalmentProfile(String value) {
        this.instalmentProfile = value;
    }

}
