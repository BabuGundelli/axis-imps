
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for SetTermsInformationRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SetTermsInformationRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}TermsReferenceEnum"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CorporateCustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InterestProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FeeProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnFeeProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthorizationFeeProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RewardProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StatementSettingsProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="FleetProductProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FleetDiscountProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SetTermsInformationRequest", propOrder = {
    "reference",
    "number",
    "corporateCustomerNumber",
    "interestProfile",
    "feeProfile",
    "trxnFeeProfile",
    "authorizationFeeProfile",
    "rewardProfile",
    "statementSettingsProfile",
    "dataVersion",
    "fleetProductProfile",
    "fleetDiscountProfile"
})
public class SetTermsInformationRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected TermsReferenceEnum reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "CorporateCustomerNumber")
    protected String corporateCustomerNumber;
    @XmlElement(name = "InterestProfile")
    protected String interestProfile;
    @XmlElement(name = "FeeProfile")
    protected String feeProfile;
    @XmlElement(name = "TrxnFeeProfile")
    protected String trxnFeeProfile;
    @XmlElement(name = "AuthorizationFeeProfile")
    protected String authorizationFeeProfile;
    @XmlElement(name = "RewardProfile")
    protected String rewardProfile;
    @XmlElement(name = "StatementSettingsProfile")
    protected String statementSettingsProfile;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "FleetProductProfile")
    protected String fleetProductProfile;
    @XmlElement(name = "FleetDiscountProfile")
    protected String fleetDiscountProfile;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link TermsReferenceEnum }
     *     
     */
    public TermsReferenceEnum getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link TermsReferenceEnum }
     *     
     */
    public void setReference(TermsReferenceEnum value) {
        this.reference = value;
    }

    /**
     * Gets the value of the number property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the value of the number property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumber(String value) {
        this.number = value;
    }

    /**
     * Gets the value of the corporateCustomerNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCorporateCustomerNumber() {
        return corporateCustomerNumber;
    }

    /**
     * Sets the value of the corporateCustomerNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCorporateCustomerNumber(String value) {
        this.corporateCustomerNumber = value;
    }

    /**
     * Gets the value of the interestProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInterestProfile() {
        return interestProfile;
    }

    /**
     * Sets the value of the interestProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInterestProfile(String value) {
        this.interestProfile = value;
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
     * Gets the value of the dataVersion property.
     * 
     */
    public int getDataVersion() {
        return dataVersion;
    }

    /**
     * Sets the value of the dataVersion property.
     * 
     */
    public void setDataVersion(int value) {
        this.dataVersion = value;
    }

    /**
     * Gets the value of the fleetProductProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFleetProductProfile() {
        return fleetProductProfile;
    }

    /**
     * Sets the value of the fleetProductProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFleetProductProfile(String value) {
        this.fleetProductProfile = value;
    }

    /**
     * Gets the value of the fleetDiscountProfile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFleetDiscountProfile() {
        return fleetDiscountProfile;
    }

    /**
     * Sets the value of the fleetDiscountProfile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFleetDiscountProfile(String value) {
        this.fleetDiscountProfile = value;
    }

}
