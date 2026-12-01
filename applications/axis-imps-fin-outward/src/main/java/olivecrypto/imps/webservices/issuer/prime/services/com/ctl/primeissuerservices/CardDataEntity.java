
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CardDataEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CardDataEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ProductName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LocalizedProduct" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EmbossingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EmbNameFromPerson" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExpDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StGeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NewCardSerno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PrimaryCard" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProductSerno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Virtual" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Activated" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProductShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BlockedDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExternalReference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StFinancial" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StAuthorization" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StEmbossing" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PreviousExpiryDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PreviousActivation" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CreateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CloseDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EmbossingCompany" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LastReissueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LastRenewDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PreviousCardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DefaultAccountType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="AuthLimitExtensionEnabled" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExternalScore" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ACSEnrollmentStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProductConfigurationID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TokenEligibility" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="UseWalletRecommendation" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ApproveIssuerInitiated" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EmbossingValidFrom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LogAction" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LogActionEmbossing" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CardDataEntity", propOrder = {
    "productName",
    "localizedProduct",
    "embossingName",
    "embNameFromPerson",
    "expDate",
    "stGeneral",
    "newCardSerno",
    "primaryCard",
    "productSerno",
    "virtual",
    "activated",
    "cardType",
    "productShortCode",
    "blockedDate",
    "externalReference",
    "stFinancial",
    "stAuthorization",
    "stEmbossing",
    "previousExpiryDate",
    "previousActivation",
    "createDate",
    "closeDate",
    "embossingCompany",
    "lastReissueDate",
    "lastRenewDate",
    "previousCardNumber",
    "defaultAccountType",
    "dataVersion",
    "authLimitExtensionEnabled",
    "externalScore",
    "acsEnrollmentStatus",
    "productConfigurationID",
    "tokenEligibility",
    "useWalletRecommendation",
    "approveIssuerInitiated",
    "embossingValidFrom",
    "logAction",
    "logActionEmbossing"
})
public class CardDataEntity {

    @XmlElement(name = "ProductName")
    protected String productName;
    @XmlElement(name = "LocalizedProduct")
    protected String localizedProduct;
    @XmlElement(name = "EmbossingName")
    protected String embossingName;
    @XmlElement(name = "EmbNameFromPerson")
    protected String embNameFromPerson;
    @XmlElement(name = "ExpDate")
    protected String expDate;
    @XmlElement(name = "StGeneral")
    protected String stGeneral;
    @XmlElement(name = "NewCardSerno")
    protected String newCardSerno;
    @XmlElement(name = "PrimaryCard")
    protected String primaryCard;
    @XmlElement(name = "ProductSerno")
    protected String productSerno;
    @XmlElement(name = "Virtual")
    protected String virtual;
    @XmlElement(name = "Activated")
    protected String activated;
    @XmlElement(name = "CardType")
    protected String cardType;
    @XmlElement(name = "ProductShortCode")
    protected String productShortCode;
    @XmlElement(name = "BlockedDate")
    protected String blockedDate;
    @XmlElement(name = "ExternalReference")
    protected String externalReference;
    @XmlElement(name = "StFinancial")
    protected String stFinancial;
    @XmlElement(name = "StAuthorization")
    protected String stAuthorization;
    @XmlElement(name = "StEmbossing")
    protected String stEmbossing;
    @XmlElement(name = "PreviousExpiryDate")
    protected String previousExpiryDate;
    @XmlElement(name = "PreviousActivation")
    protected String previousActivation;
    @XmlElement(name = "CreateDate")
    protected String createDate;
    @XmlElement(name = "CloseDate")
    protected String closeDate;
    @XmlElement(name = "EmbossingCompany")
    protected String embossingCompany;
    @XmlElement(name = "LastReissueDate")
    protected String lastReissueDate;
    @XmlElement(name = "LastRenewDate")
    protected String lastRenewDate;
    @XmlElement(name = "PreviousCardNumber")
    protected String previousCardNumber;
    @XmlElement(name = "DefaultAccountType")
    protected String defaultAccountType;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "AuthLimitExtensionEnabled")
    protected String authLimitExtensionEnabled;
    @XmlElement(name = "ExternalScore")
    protected String externalScore;
    @XmlElement(name = "ACSEnrollmentStatus")
    protected String acsEnrollmentStatus;
    @XmlElement(name = "ProductConfigurationID")
    protected String productConfigurationID;
    @XmlElement(name = "TokenEligibility")
    protected String tokenEligibility;
    @XmlElement(name = "UseWalletRecommendation")
    protected String useWalletRecommendation;
    @XmlElement(name = "ApproveIssuerInitiated")
    protected String approveIssuerInitiated;
    @XmlElement(name = "EmbossingValidFrom")
    protected String embossingValidFrom;
    @XmlElement(name = "LogAction")
    protected String logAction;
    @XmlElement(name = "LogActionEmbossing")
    protected String logActionEmbossing;

    /**
     * Gets the value of the productName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Sets the value of the productName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProductName(String value) {
        this.productName = value;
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
     * Gets the value of the embossingName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEmbossingName() {
        return embossingName;
    }

    /**
     * Sets the value of the embossingName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEmbossingName(String value) {
        this.embossingName = value;
    }

    /**
     * Gets the value of the embNameFromPerson property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEmbNameFromPerson() {
        return embNameFromPerson;
    }

    /**
     * Sets the value of the embNameFromPerson property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEmbNameFromPerson(String value) {
        this.embNameFromPerson = value;
    }

    /**
     * Gets the value of the expDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExpDate() {
        return expDate;
    }

    /**
     * Sets the value of the expDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExpDate(String value) {
        this.expDate = value;
    }

    /**
     * Gets the value of the stGeneral property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStGeneral() {
        return stGeneral;
    }

    /**
     * Sets the value of the stGeneral property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStGeneral(String value) {
        this.stGeneral = value;
    }

    /**
     * Gets the value of the newCardSerno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewCardSerno() {
        return newCardSerno;
    }

    /**
     * Sets the value of the newCardSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewCardSerno(String value) {
        this.newCardSerno = value;
    }

    /**
     * Gets the value of the primaryCard property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrimaryCard() {
        return primaryCard;
    }

    /**
     * Sets the value of the primaryCard property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrimaryCard(String value) {
        this.primaryCard = value;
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
     * Gets the value of the virtual property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVirtual() {
        return virtual;
    }

    /**
     * Sets the value of the virtual property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVirtual(String value) {
        this.virtual = value;
    }

    /**
     * Gets the value of the activated property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActivated() {
        return activated;
    }

    /**
     * Sets the value of the activated property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActivated(String value) {
        this.activated = value;
    }

    /**
     * Gets the value of the cardType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardType() {
        return cardType;
    }

    /**
     * Sets the value of the cardType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardType(String value) {
        this.cardType = value;
    }

    /**
     * Gets the value of the productShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProductShortCode() {
        return productShortCode;
    }

    /**
     * Sets the value of the productShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProductShortCode(String value) {
        this.productShortCode = value;
    }

    /**
     * Gets the value of the blockedDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBlockedDate() {
        return blockedDate;
    }

    /**
     * Sets the value of the blockedDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBlockedDate(String value) {
        this.blockedDate = value;
    }

    /**
     * Gets the value of the externalReference property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExternalReference() {
        return externalReference;
    }

    /**
     * Sets the value of the externalReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExternalReference(String value) {
        this.externalReference = value;
    }

    /**
     * Gets the value of the stFinancial property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStFinancial() {
        return stFinancial;
    }

    /**
     * Sets the value of the stFinancial property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStFinancial(String value) {
        this.stFinancial = value;
    }

    /**
     * Gets the value of the stAuthorization property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStAuthorization() {
        return stAuthorization;
    }

    /**
     * Sets the value of the stAuthorization property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStAuthorization(String value) {
        this.stAuthorization = value;
    }

    /**
     * Gets the value of the stEmbossing property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStEmbossing() {
        return stEmbossing;
    }

    /**
     * Sets the value of the stEmbossing property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStEmbossing(String value) {
        this.stEmbossing = value;
    }

    /**
     * Gets the value of the previousExpiryDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPreviousExpiryDate() {
        return previousExpiryDate;
    }

    /**
     * Sets the value of the previousExpiryDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPreviousExpiryDate(String value) {
        this.previousExpiryDate = value;
    }

    /**
     * Gets the value of the previousActivation property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPreviousActivation() {
        return previousActivation;
    }

    /**
     * Sets the value of the previousActivation property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPreviousActivation(String value) {
        this.previousActivation = value;
    }

    /**
     * Gets the value of the createDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreateDate() {
        return createDate;
    }

    /**
     * Sets the value of the createDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreateDate(String value) {
        this.createDate = value;
    }

    /**
     * Gets the value of the closeDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCloseDate() {
        return closeDate;
    }

    /**
     * Sets the value of the closeDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCloseDate(String value) {
        this.closeDate = value;
    }

    /**
     * Gets the value of the embossingCompany property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEmbossingCompany() {
        return embossingCompany;
    }

    /**
     * Sets the value of the embossingCompany property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEmbossingCompany(String value) {
        this.embossingCompany = value;
    }

    /**
     * Gets the value of the lastReissueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastReissueDate() {
        return lastReissueDate;
    }

    /**
     * Sets the value of the lastReissueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastReissueDate(String value) {
        this.lastReissueDate = value;
    }

    /**
     * Gets the value of the lastRenewDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastRenewDate() {
        return lastRenewDate;
    }

    /**
     * Sets the value of the lastRenewDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastRenewDate(String value) {
        this.lastRenewDate = value;
    }

    /**
     * Gets the value of the previousCardNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPreviousCardNumber() {
        return previousCardNumber;
    }

    /**
     * Sets the value of the previousCardNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPreviousCardNumber(String value) {
        this.previousCardNumber = value;
    }

    /**
     * Gets the value of the defaultAccountType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDefaultAccountType() {
        return defaultAccountType;
    }

    /**
     * Sets the value of the defaultAccountType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDefaultAccountType(String value) {
        this.defaultAccountType = value;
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
     * Gets the value of the authLimitExtensionEnabled property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthLimitExtensionEnabled() {
        return authLimitExtensionEnabled;
    }

    /**
     * Sets the value of the authLimitExtensionEnabled property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthLimitExtensionEnabled(String value) {
        this.authLimitExtensionEnabled = value;
    }

    /**
     * Gets the value of the externalScore property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExternalScore() {
        return externalScore;
    }

    /**
     * Sets the value of the externalScore property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExternalScore(String value) {
        this.externalScore = value;
    }

    /**
     * Gets the value of the acsEnrollmentStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACSEnrollmentStatus() {
        return acsEnrollmentStatus;
    }

    /**
     * Sets the value of the acsEnrollmentStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACSEnrollmentStatus(String value) {
        this.acsEnrollmentStatus = value;
    }

    /**
     * Gets the value of the productConfigurationID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProductConfigurationID() {
        return productConfigurationID;
    }

    /**
     * Sets the value of the productConfigurationID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProductConfigurationID(String value) {
        this.productConfigurationID = value;
    }

    /**
     * Gets the value of the tokenEligibility property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTokenEligibility() {
        return tokenEligibility;
    }

    /**
     * Sets the value of the tokenEligibility property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTokenEligibility(String value) {
        this.tokenEligibility = value;
    }

    /**
     * Gets the value of the useWalletRecommendation property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUseWalletRecommendation() {
        return useWalletRecommendation;
    }

    /**
     * Sets the value of the useWalletRecommendation property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUseWalletRecommendation(String value) {
        this.useWalletRecommendation = value;
    }

    /**
     * Gets the value of the approveIssuerInitiated property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getApproveIssuerInitiated() {
        return approveIssuerInitiated;
    }

    /**
     * Sets the value of the approveIssuerInitiated property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setApproveIssuerInitiated(String value) {
        this.approveIssuerInitiated = value;
    }

    /**
     * Gets the value of the embossingValidFrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEmbossingValidFrom() {
        return embossingValidFrom;
    }

    /**
     * Sets the value of the embossingValidFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEmbossingValidFrom(String value) {
        this.embossingValidFrom = value;
    }

    /**
     * Gets the value of the logAction property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLogAction() {
        return logAction;
    }

    /**
     * Sets the value of the logAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLogAction(String value) {
        this.logAction = value;
    }

    /**
     * Gets the value of the logActionEmbossing property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLogActionEmbossing() {
        return logActionEmbossing;
    }

    /**
     * Sets the value of the logActionEmbossing property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLogActionEmbossing(String value) {
        this.logActionEmbossing = value;
    }

}
