
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AdditionalRiskDomainDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AdditionalRiskDomainDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="MakeAuthGroups" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthCurrency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthShadowExtraLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthLimitPeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthAllTrxn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthAllTrxnPeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthUsageCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthCashTrxn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthDeclinePeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthDeclineLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthDeclineTrxn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpBonus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTEBonus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthCashPeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthCashLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthShadowExtraCashLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthTmpBonusDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpBonusTrxns" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpCashBonus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpCashBonusDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpCashBonusTrxns" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExtraAuthLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Auth1TrxnLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthBlockedLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthAccountType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RiskDomainName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RiskDomainNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CAProfile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NumericAuthCurrency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ShadowAuthLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="ShadowAuthCashLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="AuthUsageMode" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="AuthTmpBonusStartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpCashBonusStartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PrimaryEntityNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AdditionalRiskDomainDetails", propOrder = {
    "makeAuthGroups",
    "authCurrency",
    "authLimit",
    "authShadowExtraLimit",
    "authLimitPeriod",
    "authAllTrxn",
    "authAllTrxnPeriod",
    "authUsageCode",
    "authCashTrxn",
    "authDeclinePeriod",
    "authDeclineLimit",
    "authDeclineTrxn",
    "authTmpBonus",
    "authTEBonus",
    "authCashPeriod",
    "authCashLimit",
    "authShadowExtraCashLimit",
    "authTmpBonusDate",
    "authTmpBonusTrxns",
    "authTmpCashBonus",
    "authTmpCashBonusDate",
    "authTmpCashBonusTrxns",
    "extraAuthLimit",
    "auth1TrxnLimit",
    "authBlockedLimit",
    "authAccountType",
    "riskDomainName",
    "riskDomainNumber",
    "caProfile",
    "numericAuthCurrency",
    "shadowAuthLimit",
    "shadowAuthCashLimit",
    "dataVersion",
    "authUsageMode",
    "authTmpBonusStartDate",
    "authTmpCashBonusStartDate",
    "primaryEntityNumber"
})
public class AdditionalRiskDomainDetails {

    @XmlElement(name = "MakeAuthGroups")
    protected String makeAuthGroups;
    @XmlElement(name = "AuthCurrency")
    protected String authCurrency;
    @XmlElement(name = "AuthLimit")
    protected String authLimit;
    @XmlElement(name = "AuthShadowExtraLimit", required = true)
    protected NullableDecimal authShadowExtraLimit;
    @XmlElement(name = "AuthLimitPeriod")
    protected String authLimitPeriod;
    @XmlElement(name = "AuthAllTrxn")
    protected String authAllTrxn;
    @XmlElement(name = "AuthAllTrxnPeriod")
    protected String authAllTrxnPeriod;
    @XmlElement(name = "AuthUsageCode")
    protected String authUsageCode;
    @XmlElement(name = "AuthCashTrxn")
    protected String authCashTrxn;
    @XmlElement(name = "AuthDeclinePeriod")
    protected String authDeclinePeriod;
    @XmlElement(name = "AuthDeclineLimit")
    protected String authDeclineLimit;
    @XmlElement(name = "AuthDeclineTrxn")
    protected String authDeclineTrxn;
    @XmlElement(name = "AuthTmpBonus")
    protected String authTmpBonus;
    @XmlElement(name = "AuthTEBonus")
    protected String authTEBonus;
    @XmlElement(name = "AuthCashPeriod")
    protected String authCashPeriod;
    @XmlElement(name = "AuthCashLimit")
    protected String authCashLimit;
    @XmlElement(name = "AuthShadowExtraCashLimit", required = true)
    protected NullableDecimal authShadowExtraCashLimit;
    @XmlElement(name = "AuthTmpBonusDate")
    protected String authTmpBonusDate;
    @XmlElement(name = "AuthTmpBonusTrxns")
    protected String authTmpBonusTrxns;
    @XmlElement(name = "AuthTmpCashBonus")
    protected String authTmpCashBonus;
    @XmlElement(name = "AuthTmpCashBonusDate")
    protected String authTmpCashBonusDate;
    @XmlElement(name = "AuthTmpCashBonusTrxns")
    protected String authTmpCashBonusTrxns;
    @XmlElement(name = "ExtraAuthLimit")
    protected String extraAuthLimit;
    @XmlElement(name = "Auth1TrxnLimit")
    protected String auth1TrxnLimit;
    @XmlElement(name = "AuthBlockedLimit")
    protected String authBlockedLimit;
    @XmlElement(name = "AuthAccountType")
    protected String authAccountType;
    @XmlElement(name = "RiskDomainName")
    protected String riskDomainName;
    @XmlElement(name = "RiskDomainNumber")
    protected String riskDomainNumber;
    @XmlElement(name = "CAProfile")
    protected String caProfile;
    @XmlElement(name = "NumericAuthCurrency")
    protected String numericAuthCurrency;
    @XmlElement(name = "ShadowAuthLimit", required = true)
    protected NullableDecimal shadowAuthLimit;
    @XmlElement(name = "ShadowAuthCashLimit", required = true)
    protected NullableDecimal shadowAuthCashLimit;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "AuthUsageMode")
    protected int authUsageMode;
    @XmlElement(name = "AuthTmpBonusStartDate")
    protected String authTmpBonusStartDate;
    @XmlElement(name = "AuthTmpCashBonusStartDate")
    protected String authTmpCashBonusStartDate;
    @XmlElement(name = "PrimaryEntityNumber")
    protected String primaryEntityNumber;

    /**
     * Gets the value of the makeAuthGroups property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMakeAuthGroups() {
        return makeAuthGroups;
    }

    /**
     * Sets the value of the makeAuthGroups property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMakeAuthGroups(String value) {
        this.makeAuthGroups = value;
    }

    /**
     * Gets the value of the authCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthCurrency() {
        return authCurrency;
    }

    /**
     * Sets the value of the authCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthCurrency(String value) {
        this.authCurrency = value;
    }

    /**
     * Gets the value of the authLimit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthLimit() {
        return authLimit;
    }

    /**
     * Sets the value of the authLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthLimit(String value) {
        this.authLimit = value;
    }

    /**
     * Gets the value of the authShadowExtraLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getAuthShadowExtraLimit() {
        return authShadowExtraLimit;
    }

    /**
     * Sets the value of the authShadowExtraLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setAuthShadowExtraLimit(NullableDecimal value) {
        this.authShadowExtraLimit = value;
    }

    /**
     * Gets the value of the authLimitPeriod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthLimitPeriod() {
        return authLimitPeriod;
    }

    /**
     * Sets the value of the authLimitPeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthLimitPeriod(String value) {
        this.authLimitPeriod = value;
    }

    /**
     * Gets the value of the authAllTrxn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthAllTrxn() {
        return authAllTrxn;
    }

    /**
     * Sets the value of the authAllTrxn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthAllTrxn(String value) {
        this.authAllTrxn = value;
    }

    /**
     * Gets the value of the authAllTrxnPeriod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthAllTrxnPeriod() {
        return authAllTrxnPeriod;
    }

    /**
     * Sets the value of the authAllTrxnPeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthAllTrxnPeriod(String value) {
        this.authAllTrxnPeriod = value;
    }

    /**
     * Gets the value of the authUsageCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthUsageCode() {
        return authUsageCode;
    }

    /**
     * Sets the value of the authUsageCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthUsageCode(String value) {
        this.authUsageCode = value;
    }

    /**
     * Gets the value of the authCashTrxn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthCashTrxn() {
        return authCashTrxn;
    }

    /**
     * Sets the value of the authCashTrxn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthCashTrxn(String value) {
        this.authCashTrxn = value;
    }

    /**
     * Gets the value of the authDeclinePeriod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthDeclinePeriod() {
        return authDeclinePeriod;
    }

    /**
     * Sets the value of the authDeclinePeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthDeclinePeriod(String value) {
        this.authDeclinePeriod = value;
    }

    /**
     * Gets the value of the authDeclineLimit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthDeclineLimit() {
        return authDeclineLimit;
    }

    /**
     * Sets the value of the authDeclineLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthDeclineLimit(String value) {
        this.authDeclineLimit = value;
    }

    /**
     * Gets the value of the authDeclineTrxn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthDeclineTrxn() {
        return authDeclineTrxn;
    }

    /**
     * Sets the value of the authDeclineTrxn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthDeclineTrxn(String value) {
        this.authDeclineTrxn = value;
    }

    /**
     * Gets the value of the authTmpBonus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTmpBonus() {
        return authTmpBonus;
    }

    /**
     * Sets the value of the authTmpBonus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTmpBonus(String value) {
        this.authTmpBonus = value;
    }

    /**
     * Gets the value of the authTEBonus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTEBonus() {
        return authTEBonus;
    }

    /**
     * Sets the value of the authTEBonus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTEBonus(String value) {
        this.authTEBonus = value;
    }

    /**
     * Gets the value of the authCashPeriod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthCashPeriod() {
        return authCashPeriod;
    }

    /**
     * Sets the value of the authCashPeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthCashPeriod(String value) {
        this.authCashPeriod = value;
    }

    /**
     * Gets the value of the authCashLimit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthCashLimit() {
        return authCashLimit;
    }

    /**
     * Sets the value of the authCashLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthCashLimit(String value) {
        this.authCashLimit = value;
    }

    /**
     * Gets the value of the authShadowExtraCashLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getAuthShadowExtraCashLimit() {
        return authShadowExtraCashLimit;
    }

    /**
     * Sets the value of the authShadowExtraCashLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setAuthShadowExtraCashLimit(NullableDecimal value) {
        this.authShadowExtraCashLimit = value;
    }

    /**
     * Gets the value of the authTmpBonusDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTmpBonusDate() {
        return authTmpBonusDate;
    }

    /**
     * Sets the value of the authTmpBonusDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTmpBonusDate(String value) {
        this.authTmpBonusDate = value;
    }

    /**
     * Gets the value of the authTmpBonusTrxns property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTmpBonusTrxns() {
        return authTmpBonusTrxns;
    }

    /**
     * Sets the value of the authTmpBonusTrxns property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTmpBonusTrxns(String value) {
        this.authTmpBonusTrxns = value;
    }

    /**
     * Gets the value of the authTmpCashBonus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTmpCashBonus() {
        return authTmpCashBonus;
    }

    /**
     * Sets the value of the authTmpCashBonus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTmpCashBonus(String value) {
        this.authTmpCashBonus = value;
    }

    /**
     * Gets the value of the authTmpCashBonusDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTmpCashBonusDate() {
        return authTmpCashBonusDate;
    }

    /**
     * Sets the value of the authTmpCashBonusDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTmpCashBonusDate(String value) {
        this.authTmpCashBonusDate = value;
    }

    /**
     * Gets the value of the authTmpCashBonusTrxns property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTmpCashBonusTrxns() {
        return authTmpCashBonusTrxns;
    }

    /**
     * Sets the value of the authTmpCashBonusTrxns property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTmpCashBonusTrxns(String value) {
        this.authTmpCashBonusTrxns = value;
    }

    /**
     * Gets the value of the extraAuthLimit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExtraAuthLimit() {
        return extraAuthLimit;
    }

    /**
     * Sets the value of the extraAuthLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExtraAuthLimit(String value) {
        this.extraAuthLimit = value;
    }

    /**
     * Gets the value of the auth1TrxnLimit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuth1TrxnLimit() {
        return auth1TrxnLimit;
    }

    /**
     * Sets the value of the auth1TrxnLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuth1TrxnLimit(String value) {
        this.auth1TrxnLimit = value;
    }

    /**
     * Gets the value of the authBlockedLimit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthBlockedLimit() {
        return authBlockedLimit;
    }

    /**
     * Sets the value of the authBlockedLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthBlockedLimit(String value) {
        this.authBlockedLimit = value;
    }

    /**
     * Gets the value of the authAccountType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthAccountType() {
        return authAccountType;
    }

    /**
     * Sets the value of the authAccountType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthAccountType(String value) {
        this.authAccountType = value;
    }

    /**
     * Gets the value of the riskDomainName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRiskDomainName() {
        return riskDomainName;
    }

    /**
     * Sets the value of the riskDomainName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRiskDomainName(String value) {
        this.riskDomainName = value;
    }

    /**
     * Gets the value of the riskDomainNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRiskDomainNumber() {
        return riskDomainNumber;
    }

    /**
     * Sets the value of the riskDomainNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRiskDomainNumber(String value) {
        this.riskDomainNumber = value;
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
     * Gets the value of the numericAuthCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumericAuthCurrency() {
        return numericAuthCurrency;
    }

    /**
     * Sets the value of the numericAuthCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumericAuthCurrency(String value) {
        this.numericAuthCurrency = value;
    }

    /**
     * Gets the value of the shadowAuthLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getShadowAuthLimit() {
        return shadowAuthLimit;
    }

    /**
     * Sets the value of the shadowAuthLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setShadowAuthLimit(NullableDecimal value) {
        this.shadowAuthLimit = value;
    }

    /**
     * Gets the value of the shadowAuthCashLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getShadowAuthCashLimit() {
        return shadowAuthCashLimit;
    }

    /**
     * Sets the value of the shadowAuthCashLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setShadowAuthCashLimit(NullableDecimal value) {
        this.shadowAuthCashLimit = value;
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
     * Gets the value of the authUsageMode property.
     * 
     */
    public int getAuthUsageMode() {
        return authUsageMode;
    }

    /**
     * Sets the value of the authUsageMode property.
     * 
     */
    public void setAuthUsageMode(int value) {
        this.authUsageMode = value;
    }

    /**
     * Gets the value of the authTmpBonusStartDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTmpBonusStartDate() {
        return authTmpBonusStartDate;
    }

    /**
     * Sets the value of the authTmpBonusStartDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTmpBonusStartDate(String value) {
        this.authTmpBonusStartDate = value;
    }

    /**
     * Gets the value of the authTmpCashBonusStartDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTmpCashBonusStartDate() {
        return authTmpCashBonusStartDate;
    }

    /**
     * Sets the value of the authTmpCashBonusStartDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTmpCashBonusStartDate(String value) {
        this.authTmpCashBonusStartDate = value;
    }

    /**
     * Gets the value of the primaryEntityNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrimaryEntityNumber() {
        return primaryEntityNumber;
    }

    /**
     * Sets the value of the primaryEntityNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrimaryEntityNumber(String value) {
        this.primaryEntityNumber = value;
    }

}
