
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RiskDomainDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RiskDomainDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="EntityType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EntityNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EntitySerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Serno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MakeAuthGroup" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="GroupNumber" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Type" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthISOCurrencyAlpha" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthISOCurrencyNum" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="AuthLimitPeriod" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="AuthAllTransactions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="AuthAllTransactionsPeriod" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="AuthUsageCode" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="AuthDeclineTransactions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="AuthDeclineLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthDeclinePeriod" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="AuthCashLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthCashTransactions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="AuthCashPeriod" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="AuthTEBonus" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthBonusAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthBonusStartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthBonusEndDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthBonusTransactions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="AuthBonusCashAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthBonusCashStartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthBonusCashEndDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthBonusCashTransactions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="ExtraAuthLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthSingleTransactionLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthAccountType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="CustomerAlertProfileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BlockedAuthLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="ShadowExtraLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="ShadowExtraCashLimit" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthUsageMode" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="PrimaryEntitySerno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RiskDomainDetails", propOrder = {
    "entityType",
    "entityNumber",
    "entitySerno",
    "serno",
    "number",
    "makeAuthGroup",
    "groupNumber",
    "name",
    "type",
    "authLimit",
    "authISOCurrencyAlpha",
    "authISOCurrencyNum",
    "authLimitPeriod",
    "authAllTransactions",
    "authAllTransactionsPeriod",
    "authUsageCode",
    "authDeclineTransactions",
    "authDeclineLimit",
    "authDeclinePeriod",
    "authCashLimit",
    "authCashTransactions",
    "authCashPeriod",
    "authTEBonus",
    "authBonusAmount",
    "authBonusStartDate",
    "authBonusEndDate",
    "authBonusTransactions",
    "authBonusCashAmount",
    "authBonusCashStartDate",
    "authBonusCashEndDate",
    "authBonusCashTransactions",
    "extraAuthLimit",
    "authSingleTransactionLimit",
    "authAccountType",
    "customerAlertProfileName",
    "blockedAuthLimit",
    "shadowExtraLimit",
    "shadowExtraCashLimit",
    "authUsageMode",
    "primaryEntitySerno",
    "dataVersion"
})
public class RiskDomainDetails {

    @XmlElement(name = "EntityType")
    protected String entityType;
    @XmlElement(name = "EntityNumber")
    protected String entityNumber;
    @XmlElement(name = "EntitySerno")
    protected long entitySerno;
    @XmlElement(name = "Serno")
    protected long serno;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "MakeAuthGroup")
    protected int makeAuthGroup;
    @XmlElement(name = "GroupNumber", required = true)
    protected NullableInt32 groupNumber;
    @XmlElement(name = "Name")
    protected String name;
    @XmlElement(name = "Type")
    protected String type;
    @XmlElement(name = "AuthLimit", required = true)
    protected NullableDecimal authLimit;
    @XmlElement(name = "AuthISOCurrencyAlpha")
    protected String authISOCurrencyAlpha;
    @XmlElement(name = "AuthISOCurrencyNum", required = true)
    protected NullableInt32 authISOCurrencyNum;
    @XmlElement(name = "AuthLimitPeriod", required = true)
    protected NullableInt32 authLimitPeriod;
    @XmlElement(name = "AuthAllTransactions", required = true)
    protected NullableInt32 authAllTransactions;
    @XmlElement(name = "AuthAllTransactionsPeriod", required = true)
    protected NullableInt32 authAllTransactionsPeriod;
    @XmlElement(name = "AuthUsageCode", required = true)
    protected NullableInt32 authUsageCode;
    @XmlElement(name = "AuthDeclineTransactions", required = true)
    protected NullableInt32 authDeclineTransactions;
    @XmlElement(name = "AuthDeclineLimit", required = true)
    protected NullableDecimal authDeclineLimit;
    @XmlElement(name = "AuthDeclinePeriod", required = true)
    protected NullableInt32 authDeclinePeriod;
    @XmlElement(name = "AuthCashLimit", required = true)
    protected NullableDecimal authCashLimit;
    @XmlElement(name = "AuthCashTransactions", required = true)
    protected NullableInt32 authCashTransactions;
    @XmlElement(name = "AuthCashPeriod", required = true)
    protected NullableInt32 authCashPeriod;
    @XmlElement(name = "AuthTEBonus", required = true)
    protected NullableDecimal authTEBonus;
    @XmlElement(name = "AuthBonusAmount", required = true)
    protected NullableDecimal authBonusAmount;
    @XmlElement(name = "AuthBonusStartDate")
    protected String authBonusStartDate;
    @XmlElement(name = "AuthBonusEndDate")
    protected String authBonusEndDate;
    @XmlElement(name = "AuthBonusTransactions", required = true)
    protected NullableInt32 authBonusTransactions;
    @XmlElement(name = "AuthBonusCashAmount", required = true)
    protected NullableDecimal authBonusCashAmount;
    @XmlElement(name = "AuthBonusCashStartDate")
    protected String authBonusCashStartDate;
    @XmlElement(name = "AuthBonusCashEndDate")
    protected String authBonusCashEndDate;
    @XmlElement(name = "AuthBonusCashTransactions", required = true)
    protected NullableInt32 authBonusCashTransactions;
    @XmlElement(name = "ExtraAuthLimit", required = true)
    protected NullableDecimal extraAuthLimit;
    @XmlElement(name = "AuthSingleTransactionLimit", required = true)
    protected NullableDecimal authSingleTransactionLimit;
    @XmlElement(name = "AuthAccountType", required = true)
    protected NullableInt32 authAccountType;
    @XmlElement(name = "CustomerAlertProfileName")
    protected String customerAlertProfileName;
    @XmlElement(name = "BlockedAuthLimit", required = true)
    protected NullableDecimal blockedAuthLimit;
    @XmlElement(name = "ShadowExtraLimit", required = true)
    protected NullableDecimal shadowExtraLimit;
    @XmlElement(name = "ShadowExtraCashLimit", required = true)
    protected NullableDecimal shadowExtraCashLimit;
    @XmlElement(name = "AuthUsageMode", required = true)
    protected NullableInt16 authUsageMode;
    @XmlElement(name = "PrimaryEntitySerno", required = true)
    protected NullableInt64 primaryEntitySerno;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;

    /**
     * Gets the value of the entityType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntityType() {
        return entityType;
    }

    /**
     * Sets the value of the entityType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntityType(String value) {
        this.entityType = value;
    }

    /**
     * Gets the value of the entityNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntityNumber() {
        return entityNumber;
    }

    /**
     * Sets the value of the entityNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntityNumber(String value) {
        this.entityNumber = value;
    }

    /**
     * Gets the value of the entitySerno property.
     * 
     */
    public long getEntitySerno() {
        return entitySerno;
    }

    /**
     * Sets the value of the entitySerno property.
     * 
     */
    public void setEntitySerno(long value) {
        this.entitySerno = value;
    }

    /**
     * Gets the value of the serno property.
     * 
     */
    public long getSerno() {
        return serno;
    }

    /**
     * Sets the value of the serno property.
     * 
     */
    public void setSerno(long value) {
        this.serno = value;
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
     * Gets the value of the makeAuthGroup property.
     * 
     */
    public int getMakeAuthGroup() {
        return makeAuthGroup;
    }

    /**
     * Sets the value of the makeAuthGroup property.
     * 
     */
    public void setMakeAuthGroup(int value) {
        this.makeAuthGroup = value;
    }

    /**
     * Gets the value of the groupNumber property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getGroupNumber() {
        return groupNumber;
    }

    /**
     * Sets the value of the groupNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setGroupNumber(NullableInt32 value) {
        this.groupNumber = value;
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
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
    }

    /**
     * Gets the value of the authLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getAuthLimit() {
        return authLimit;
    }

    /**
     * Sets the value of the authLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setAuthLimit(NullableDecimal value) {
        this.authLimit = value;
    }

    /**
     * Gets the value of the authISOCurrencyAlpha property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthISOCurrencyAlpha() {
        return authISOCurrencyAlpha;
    }

    /**
     * Sets the value of the authISOCurrencyAlpha property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthISOCurrencyAlpha(String value) {
        this.authISOCurrencyAlpha = value;
    }

    /**
     * Gets the value of the authISOCurrencyNum property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthISOCurrencyNum() {
        return authISOCurrencyNum;
    }

    /**
     * Sets the value of the authISOCurrencyNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthISOCurrencyNum(NullableInt32 value) {
        this.authISOCurrencyNum = value;
    }

    /**
     * Gets the value of the authLimitPeriod property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthLimitPeriod() {
        return authLimitPeriod;
    }

    /**
     * Sets the value of the authLimitPeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthLimitPeriod(NullableInt32 value) {
        this.authLimitPeriod = value;
    }

    /**
     * Gets the value of the authAllTransactions property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthAllTransactions() {
        return authAllTransactions;
    }

    /**
     * Sets the value of the authAllTransactions property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthAllTransactions(NullableInt32 value) {
        this.authAllTransactions = value;
    }

    /**
     * Gets the value of the authAllTransactionsPeriod property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthAllTransactionsPeriod() {
        return authAllTransactionsPeriod;
    }

    /**
     * Sets the value of the authAllTransactionsPeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthAllTransactionsPeriod(NullableInt32 value) {
        this.authAllTransactionsPeriod = value;
    }

    /**
     * Gets the value of the authUsageCode property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthUsageCode() {
        return authUsageCode;
    }

    /**
     * Sets the value of the authUsageCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthUsageCode(NullableInt32 value) {
        this.authUsageCode = value;
    }

    /**
     * Gets the value of the authDeclineTransactions property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthDeclineTransactions() {
        return authDeclineTransactions;
    }

    /**
     * Sets the value of the authDeclineTransactions property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthDeclineTransactions(NullableInt32 value) {
        this.authDeclineTransactions = value;
    }

    /**
     * Gets the value of the authDeclineLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getAuthDeclineLimit() {
        return authDeclineLimit;
    }

    /**
     * Sets the value of the authDeclineLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setAuthDeclineLimit(NullableDecimal value) {
        this.authDeclineLimit = value;
    }

    /**
     * Gets the value of the authDeclinePeriod property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthDeclinePeriod() {
        return authDeclinePeriod;
    }

    /**
     * Sets the value of the authDeclinePeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthDeclinePeriod(NullableInt32 value) {
        this.authDeclinePeriod = value;
    }

    /**
     * Gets the value of the authCashLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getAuthCashLimit() {
        return authCashLimit;
    }

    /**
     * Sets the value of the authCashLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setAuthCashLimit(NullableDecimal value) {
        this.authCashLimit = value;
    }

    /**
     * Gets the value of the authCashTransactions property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthCashTransactions() {
        return authCashTransactions;
    }

    /**
     * Sets the value of the authCashTransactions property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthCashTransactions(NullableInt32 value) {
        this.authCashTransactions = value;
    }

    /**
     * Gets the value of the authCashPeriod property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthCashPeriod() {
        return authCashPeriod;
    }

    /**
     * Sets the value of the authCashPeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthCashPeriod(NullableInt32 value) {
        this.authCashPeriod = value;
    }

    /**
     * Gets the value of the authTEBonus property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getAuthTEBonus() {
        return authTEBonus;
    }

    /**
     * Sets the value of the authTEBonus property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setAuthTEBonus(NullableDecimal value) {
        this.authTEBonus = value;
    }

    /**
     * Gets the value of the authBonusAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getAuthBonusAmount() {
        return authBonusAmount;
    }

    /**
     * Sets the value of the authBonusAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setAuthBonusAmount(NullableDecimal value) {
        this.authBonusAmount = value;
    }

    /**
     * Gets the value of the authBonusStartDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthBonusStartDate() {
        return authBonusStartDate;
    }

    /**
     * Sets the value of the authBonusStartDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthBonusStartDate(String value) {
        this.authBonusStartDate = value;
    }

    /**
     * Gets the value of the authBonusEndDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthBonusEndDate() {
        return authBonusEndDate;
    }

    /**
     * Sets the value of the authBonusEndDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthBonusEndDate(String value) {
        this.authBonusEndDate = value;
    }

    /**
     * Gets the value of the authBonusTransactions property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthBonusTransactions() {
        return authBonusTransactions;
    }

    /**
     * Sets the value of the authBonusTransactions property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthBonusTransactions(NullableInt32 value) {
        this.authBonusTransactions = value;
    }

    /**
     * Gets the value of the authBonusCashAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getAuthBonusCashAmount() {
        return authBonusCashAmount;
    }

    /**
     * Sets the value of the authBonusCashAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setAuthBonusCashAmount(NullableDecimal value) {
        this.authBonusCashAmount = value;
    }

    /**
     * Gets the value of the authBonusCashStartDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthBonusCashStartDate() {
        return authBonusCashStartDate;
    }

    /**
     * Sets the value of the authBonusCashStartDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthBonusCashStartDate(String value) {
        this.authBonusCashStartDate = value;
    }

    /**
     * Gets the value of the authBonusCashEndDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthBonusCashEndDate() {
        return authBonusCashEndDate;
    }

    /**
     * Sets the value of the authBonusCashEndDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthBonusCashEndDate(String value) {
        this.authBonusCashEndDate = value;
    }

    /**
     * Gets the value of the authBonusCashTransactions property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthBonusCashTransactions() {
        return authBonusCashTransactions;
    }

    /**
     * Sets the value of the authBonusCashTransactions property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthBonusCashTransactions(NullableInt32 value) {
        this.authBonusCashTransactions = value;
    }

    /**
     * Gets the value of the extraAuthLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getExtraAuthLimit() {
        return extraAuthLimit;
    }

    /**
     * Sets the value of the extraAuthLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setExtraAuthLimit(NullableDecimal value) {
        this.extraAuthLimit = value;
    }

    /**
     * Gets the value of the authSingleTransactionLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getAuthSingleTransactionLimit() {
        return authSingleTransactionLimit;
    }

    /**
     * Sets the value of the authSingleTransactionLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setAuthSingleTransactionLimit(NullableDecimal value) {
        this.authSingleTransactionLimit = value;
    }

    /**
     * Gets the value of the authAccountType property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getAuthAccountType() {
        return authAccountType;
    }

    /**
     * Sets the value of the authAccountType property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setAuthAccountType(NullableInt32 value) {
        this.authAccountType = value;
    }

    /**
     * Gets the value of the customerAlertProfileName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerAlertProfileName() {
        return customerAlertProfileName;
    }

    /**
     * Sets the value of the customerAlertProfileName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerAlertProfileName(String value) {
        this.customerAlertProfileName = value;
    }

    /**
     * Gets the value of the blockedAuthLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getBlockedAuthLimit() {
        return blockedAuthLimit;
    }

    /**
     * Sets the value of the blockedAuthLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setBlockedAuthLimit(NullableDecimal value) {
        this.blockedAuthLimit = value;
    }

    /**
     * Gets the value of the shadowExtraLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getShadowExtraLimit() {
        return shadowExtraLimit;
    }

    /**
     * Sets the value of the shadowExtraLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setShadowExtraLimit(NullableDecimal value) {
        this.shadowExtraLimit = value;
    }

    /**
     * Gets the value of the shadowExtraCashLimit property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getShadowExtraCashLimit() {
        return shadowExtraCashLimit;
    }

    /**
     * Sets the value of the shadowExtraCashLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setShadowExtraCashLimit(NullableDecimal value) {
        this.shadowExtraCashLimit = value;
    }

    /**
     * Gets the value of the authUsageMode property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getAuthUsageMode() {
        return authUsageMode;
    }

    /**
     * Sets the value of the authUsageMode property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setAuthUsageMode(NullableInt16 value) {
        this.authUsageMode = value;
    }

    /**
     * Gets the value of the primaryEntitySerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getPrimaryEntitySerno() {
        return primaryEntitySerno;
    }

    /**
     * Sets the value of the primaryEntitySerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setPrimaryEntitySerno(NullableInt64 value) {
        this.primaryEntitySerno = value;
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

}
