
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CreditInformationMaintenanceRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CreditInformationMaintenanceRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="UpdateType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CreditUpdateIndicator"/>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}UpdateCreditEntityReference"/>
 *         &lt;element name="Entity" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}UpdateCreditEntity"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthCashTrxn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthCashLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthShadowExtraCashLimit" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="AuthCashPeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthShadowExtraLimit" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="AuthLimitPeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthAllTrxn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthAllTrxnPeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTEBonus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpBonus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpBonusDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpBonusTrxns" type="{http://www.w3.org/2001/XMLSchema}short"/>
 *         &lt;element name="AuthTmpCashBonusAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="AuthTmpCashBonusPurgeDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpCashBonusTrxns" type="{http://www.w3.org/2001/XMLSchema}short"/>
 *         &lt;element name="ExtraAuthLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthUsageCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthDeclineTrxn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthDeclineLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthDeclinePeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MakeAuthGroups" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CreditLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RangetoCheck" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthBlockedLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="AuthTmpCashBonusStartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthTmpBonusStartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CreditInformationMaintenanceRequest", propOrder = {
    "updateType",
    "reference",
    "entity",
    "number",
    "authCashTrxn",
    "authCashLimit",
    "authShadowExtraCashLimit",
    "authCashPeriod",
    "authLimit",
    "authShadowExtraLimit",
    "authLimitPeriod",
    "authAllTrxn",
    "authAllTrxnPeriod",
    "authTEBonus",
    "authTmpBonus",
    "authTmpBonusDate",
    "authTmpBonusTrxns",
    "authTmpCashBonusAmount",
    "authTmpCashBonusPurgeDate",
    "authTmpCashBonusTrxns",
    "extraAuthLimit",
    "authUsageCode",
    "authDeclineTrxn",
    "authDeclineLimit",
    "authDeclinePeriod",
    "makeAuthGroups",
    "creditLimit",
    "rangetoCheck",
    "authBlockedLimit",
    "dataVersion",
    "authTmpCashBonusStartDate",
    "authTmpBonusStartDate"
})
public class CreditInformationMaintenanceRequest
    extends APIArguments
{

    @XmlElement(name = "UpdateType", required = true)
    @XmlSchemaType(name = "string")
    protected CreditUpdateIndicator updateType;
    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected UpdateCreditEntityReference reference;
    @XmlElement(name = "Entity", required = true)
    @XmlSchemaType(name = "string")
    protected UpdateCreditEntity entity;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "AuthCashTrxn")
    protected String authCashTrxn;
    @XmlElement(name = "AuthCashLimit")
    protected String authCashLimit;
    @XmlElement(name = "AuthShadowExtraCashLimit", required = true, nillable = true)
    protected BigDecimal authShadowExtraCashLimit;
    @XmlElement(name = "AuthCashPeriod")
    protected String authCashPeriod;
    @XmlElement(name = "AuthLimit")
    protected String authLimit;
    @XmlElement(name = "AuthShadowExtraLimit", required = true, nillable = true)
    protected BigDecimal authShadowExtraLimit;
    @XmlElement(name = "AuthLimitPeriod")
    protected String authLimitPeriod;
    @XmlElement(name = "AuthAllTrxn")
    protected String authAllTrxn;
    @XmlElement(name = "AuthAllTrxnPeriod")
    protected String authAllTrxnPeriod;
    @XmlElement(name = "AuthTEBonus")
    protected String authTEBonus;
    @XmlElement(name = "AuthTmpBonus")
    protected String authTmpBonus;
    @XmlElement(name = "AuthTmpBonusDate")
    protected String authTmpBonusDate;
    @XmlElement(name = "AuthTmpBonusTrxns", required = true, type = Short.class, nillable = true)
    protected Short authTmpBonusTrxns;
    @XmlElement(name = "AuthTmpCashBonusAmount", required = true, nillable = true)
    protected BigDecimal authTmpCashBonusAmount;
    @XmlElement(name = "AuthTmpCashBonusPurgeDate")
    protected String authTmpCashBonusPurgeDate;
    @XmlElement(name = "AuthTmpCashBonusTrxns", required = true, type = Short.class, nillable = true)
    protected Short authTmpCashBonusTrxns;
    @XmlElement(name = "ExtraAuthLimit")
    protected String extraAuthLimit;
    @XmlElement(name = "AuthUsageCode")
    protected String authUsageCode;
    @XmlElement(name = "AuthDeclineTrxn")
    protected String authDeclineTrxn;
    @XmlElement(name = "AuthDeclineLimit")
    protected String authDeclineLimit;
    @XmlElement(name = "AuthDeclinePeriod")
    protected String authDeclinePeriod;
    @XmlElement(name = "MakeAuthGroups")
    protected String makeAuthGroups;
    @XmlElement(name = "CreditLimit")
    protected String creditLimit;
    @XmlElement(name = "RangetoCheck")
    protected String rangetoCheck;
    @XmlElement(name = "AuthBlockedLimit")
    protected String authBlockedLimit;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "AuthTmpCashBonusStartDate")
    protected String authTmpCashBonusStartDate;
    @XmlElement(name = "AuthTmpBonusStartDate")
    protected String authTmpBonusStartDate;

    /**
     * Gets the value of the updateType property.
     * 
     * @return
     *     possible object is
     *     {@link CreditUpdateIndicator }
     *     
     */
    public CreditUpdateIndicator getUpdateType() {
        return updateType;
    }

    /**
     * Sets the value of the updateType property.
     * 
     * @param value
     *     allowed object is
     *     {@link CreditUpdateIndicator }
     *     
     */
    public void setUpdateType(CreditUpdateIndicator value) {
        this.updateType = value;
    }

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link UpdateCreditEntityReference }
     *     
     */
    public UpdateCreditEntityReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link UpdateCreditEntityReference }
     *     
     */
    public void setReference(UpdateCreditEntityReference value) {
        this.reference = value;
    }

    /**
     * Gets the value of the entity property.
     * 
     * @return
     *     possible object is
     *     {@link UpdateCreditEntity }
     *     
     */
    public UpdateCreditEntity getEntity() {
        return entity;
    }

    /**
     * Sets the value of the entity property.
     * 
     * @param value
     *     allowed object is
     *     {@link UpdateCreditEntity }
     *     
     */
    public void setEntity(UpdateCreditEntity value) {
        this.entity = value;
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
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAuthShadowExtraCashLimit() {
        return authShadowExtraCashLimit;
    }

    /**
     * Sets the value of the authShadowExtraCashLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAuthShadowExtraCashLimit(BigDecimal value) {
        this.authShadowExtraCashLimit = value;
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
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAuthShadowExtraLimit() {
        return authShadowExtraLimit;
    }

    /**
     * Sets the value of the authShadowExtraLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAuthShadowExtraLimit(BigDecimal value) {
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
     *     {@link Short }
     *     
     */
    public Short getAuthTmpBonusTrxns() {
        return authTmpBonusTrxns;
    }

    /**
     * Sets the value of the authTmpBonusTrxns property.
     * 
     * @param value
     *     allowed object is
     *     {@link Short }
     *     
     */
    public void setAuthTmpBonusTrxns(Short value) {
        this.authTmpBonusTrxns = value;
    }

    /**
     * Gets the value of the authTmpCashBonusAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAuthTmpCashBonusAmount() {
        return authTmpCashBonusAmount;
    }

    /**
     * Sets the value of the authTmpCashBonusAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAuthTmpCashBonusAmount(BigDecimal value) {
        this.authTmpCashBonusAmount = value;
    }

    /**
     * Gets the value of the authTmpCashBonusPurgeDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthTmpCashBonusPurgeDate() {
        return authTmpCashBonusPurgeDate;
    }

    /**
     * Sets the value of the authTmpCashBonusPurgeDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthTmpCashBonusPurgeDate(String value) {
        this.authTmpCashBonusPurgeDate = value;
    }

    /**
     * Gets the value of the authTmpCashBonusTrxns property.
     * 
     * @return
     *     possible object is
     *     {@link Short }
     *     
     */
    public Short getAuthTmpCashBonusTrxns() {
        return authTmpCashBonusTrxns;
    }

    /**
     * Sets the value of the authTmpCashBonusTrxns property.
     * 
     * @param value
     *     allowed object is
     *     {@link Short }
     *     
     */
    public void setAuthTmpCashBonusTrxns(Short value) {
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
     * Gets the value of the creditLimit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreditLimit() {
        return creditLimit;
    }

    /**
     * Sets the value of the creditLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreditLimit(String value) {
        this.creditLimit = value;
    }

    /**
     * Gets the value of the rangetoCheck property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRangetoCheck() {
        return rangetoCheck;
    }

    /**
     * Sets the value of the rangetoCheck property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRangetoCheck(String value) {
        this.rangetoCheck = value;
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

}
