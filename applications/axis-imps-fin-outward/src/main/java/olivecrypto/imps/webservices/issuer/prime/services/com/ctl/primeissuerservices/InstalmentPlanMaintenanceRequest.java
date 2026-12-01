
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentPlanMaintenanceRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentPlanMaintenanceRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Action" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Action"/>
 *         &lt;element name="ShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LocalizedDescription" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfLocalizedString" minOccurs="0"/>
 *         &lt;element name="ValidFrom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ValidTo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Active" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="ActiveAsDraft" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="Type" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentType"/>
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Priority" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="InstalmentPeriod" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="NumberOfInstalments" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="FixedDueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="APR" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinimumAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MaximumAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinimumRepayment" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="OnUs" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="AcquirerInstalmentWins" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="CreateIndependentInstalments" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="DifferentRepaymentOption" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DifferentRepaymentOption"/>
 *         &lt;element name="DelayFirstTransferBy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Delay" minOccurs="0"/>
 *         &lt;element name="Interest" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Interest" minOccurs="0"/>
 *         &lt;element name="AllowedTransactionTypes" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LinkedFees" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfString" minOccurs="0"/>
 *         &lt;element name="MerchantOptions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}MerchantOptions" minOccurs="0"/>
 *         &lt;element name="CardRanges" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfCardRange" minOccurs="0"/>
 *         &lt;element name="Links" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfLink" minOccurs="0"/>
 *         &lt;element name="Separatetrxns" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="MultipleGLTransactions" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="OtbAffectedByPrincipalObly" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="AccelerateWithSingleRepayment" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="PaymentAllocation" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="PaymentDueOption" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="MinDueOption" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}MinDueOption"/>
 *         &lt;element name="PlanTypeShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PlanGroupShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MinimumNumberOfInstalments" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="MaximumNumberOfInstalments" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="PostOverdueIntInSeparateTrxn" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentPlanMaintenanceRequest", propOrder = {
    "action",
    "shortCode",
    "description",
    "localizedDescription",
    "validFrom",
    "validTo",
    "active",
    "activeAsDraft",
    "type",
    "currency",
    "priority",
    "instalmentPeriod",
    "numberOfInstalments",
    "fixedDueDate",
    "apr",
    "minimumAmount",
    "maximumAmount",
    "minimumRepayment",
    "onUs",
    "acquirerInstalmentWins",
    "createIndependentInstalments",
    "differentRepaymentOption",
    "delayFirstTransferBy",
    "interest",
    "allowedTransactionTypes",
    "linkedFees",
    "merchantOptions",
    "cardRanges",
    "links",
    "separatetrxns",
    "multipleGLTransactions",
    "otbAffectedByPrincipalObly",
    "accelerateWithSingleRepayment",
    "paymentAllocation",
    "paymentDueOption",
    "minDueOption",
    "planTypeShortCode",
    "planGroupShortCode",
    "minimumNumberOfInstalments",
    "maximumNumberOfInstalments",
    "postOverdueIntInSeparateTrxn"
})
public class InstalmentPlanMaintenanceRequest
    extends APIArguments
{

    @XmlElement(name = "Action", required = true)
    @XmlSchemaType(name = "string")
    protected Action action;
    @XmlElement(name = "ShortCode")
    protected String shortCode;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "LocalizedDescription")
    protected ArrayOfLocalizedString localizedDescription;
    @XmlElement(name = "ValidFrom")
    protected String validFrom;
    @XmlElement(name = "ValidTo")
    protected String validTo;
    @XmlElement(name = "Active")
    protected boolean active;
    @XmlElement(name = "ActiveAsDraft")
    protected boolean activeAsDraft;
    @XmlElement(name = "Type", required = true)
    @XmlSchemaType(name = "string")
    protected InstalmentType type;
    @XmlElement(name = "Currency")
    protected String currency;
    @XmlElement(name = "Priority")
    protected int priority;
    @XmlElement(name = "InstalmentPeriod")
    protected int instalmentPeriod;
    @XmlElement(name = "NumberOfInstalments")
    protected int numberOfInstalments;
    @XmlElement(name = "FixedDueDate")
    protected String fixedDueDate;
    @XmlElement(name = "APR", required = true)
    protected BigDecimal apr;
    @XmlElement(name = "MinimumAmount", required = true)
    protected BigDecimal minimumAmount;
    @XmlElement(name = "MaximumAmount", required = true)
    protected BigDecimal maximumAmount;
    @XmlElement(name = "MinimumRepayment", required = true)
    protected BigDecimal minimumRepayment;
    @XmlElement(name = "OnUs")
    protected boolean onUs;
    @XmlElement(name = "AcquirerInstalmentWins")
    protected boolean acquirerInstalmentWins;
    @XmlElement(name = "CreateIndependentInstalments")
    protected boolean createIndependentInstalments;
    @XmlElement(name = "DifferentRepaymentOption", required = true)
    @XmlSchemaType(name = "string")
    protected DifferentRepaymentOption differentRepaymentOption;
    @XmlElement(name = "DelayFirstTransferBy")
    protected Delay delayFirstTransferBy;
    @XmlElement(name = "Interest")
    protected Interest interest;
    @XmlElement(name = "AllowedTransactionTypes")
    protected String allowedTransactionTypes;
    @XmlElement(name = "LinkedFees")
    protected ArrayOfString linkedFees;
    @XmlElement(name = "MerchantOptions")
    protected MerchantOptions merchantOptions;
    @XmlElement(name = "CardRanges")
    protected ArrayOfCardRange cardRanges;
    @XmlElement(name = "Links")
    protected ArrayOfLink links;
    @XmlElement(name = "Separatetrxns")
    protected boolean separatetrxns;
    @XmlElement(name = "MultipleGLTransactions")
    protected boolean multipleGLTransactions;
    @XmlElement(name = "OtbAffectedByPrincipalObly")
    protected boolean otbAffectedByPrincipalObly;
    @XmlElement(name = "AccelerateWithSingleRepayment")
    protected boolean accelerateWithSingleRepayment;
    @XmlElement(name = "PaymentAllocation")
    protected boolean paymentAllocation;
    @XmlElement(name = "PaymentDueOption")
    protected boolean paymentDueOption;
    @XmlElement(name = "MinDueOption", required = true)
    @XmlSchemaType(name = "string")
    protected MinDueOption minDueOption;
    @XmlElement(name = "PlanTypeShortCode")
    protected String planTypeShortCode;
    @XmlElement(name = "PlanGroupShortCode")
    protected String planGroupShortCode;
    @XmlElement(name = "MinimumNumberOfInstalments", required = true, type = Integer.class, nillable = true)
    protected Integer minimumNumberOfInstalments;
    @XmlElement(name = "MaximumNumberOfInstalments", required = true, type = Integer.class, nillable = true)
    protected Integer maximumNumberOfInstalments;
    @XmlElement(name = "PostOverdueIntInSeparateTrxn")
    protected boolean postOverdueIntInSeparateTrxn;

    /**
     * Gets the value of the action property.
     * 
     * @return
     *     possible object is
     *     {@link Action }
     *     
     */
    public Action getAction() {
        return action;
    }

    /**
     * Gets the value of the allowedTransactionTypes property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAllowedTransactionTypes() {
        return allowedTransactionTypes;
    }

    /**
     * Gets the value of the apr property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAPR() {
        return apr;
    }

    /**
     * Gets the value of the cardRanges property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCardRange }
     *     
     */
    public ArrayOfCardRange getCardRanges() {
        return cardRanges;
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
     * Gets the value of the delayFirstTransferBy property.
     * 
     * @return
     *     possible object is
     *     {@link Delay }
     *     
     */
    public Delay getDelayFirstTransferBy() {
        return delayFirstTransferBy;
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
     * Gets the value of the differentRepaymentOption property.
     * 
     * @return
     *     possible object is
     *     {@link DifferentRepaymentOption }
     *     
     */
    public DifferentRepaymentOption getDifferentRepaymentOption() {
        return differentRepaymentOption;
    }

    /**
     * Gets the value of the fixedDueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFixedDueDate() {
        return fixedDueDate;
    }

    /**
     * Gets the value of the instalmentPeriod property.
     * 
     */
    public int getInstalmentPeriod() {
        return instalmentPeriod;
    }

    /**
     * Gets the value of the interest property.
     * 
     * @return
     *     possible object is
     *     {@link Interest }
     *     
     */
    public Interest getInterest() {
        return interest;
    }

    /**
     * Gets the value of the linkedFees property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfString }
     *     
     */
    public ArrayOfString getLinkedFees() {
        return linkedFees;
    }

    /**
     * Gets the value of the links property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfLink }
     *     
     */
    public ArrayOfLink getLinks() {
        return links;
    }

    /**
     * Gets the value of the localizedDescription property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfLocalizedString }
     *     
     */
    public ArrayOfLocalizedString getLocalizedDescription() {
        return localizedDescription;
    }

    /**
     * Gets the value of the maximumAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMaximumAmount() {
        return maximumAmount;
    }

    /**
     * Gets the value of the maximumNumberOfInstalments property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getMaximumNumberOfInstalments() {
        return maximumNumberOfInstalments;
    }

    /**
     * Gets the value of the merchantOptions property.
     * 
     * @return
     *     possible object is
     *     {@link MerchantOptions }
     *     
     */
    public MerchantOptions getMerchantOptions() {
        return merchantOptions;
    }

    /**
     * Gets the value of the minDueOption property.
     * 
     * @return
     *     possible object is
     *     {@link MinDueOption }
     *     
     */
    public MinDueOption getMinDueOption() {
        return minDueOption;
    }

    /**
     * Gets the value of the minimumAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinimumAmount() {
        return minimumAmount;
    }

    /**
     * Gets the value of the minimumNumberOfInstalments property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getMinimumNumberOfInstalments() {
        return minimumNumberOfInstalments;
    }

    /**
     * Gets the value of the minimumRepayment property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinimumRepayment() {
        return minimumRepayment;
    }

    /**
     * Gets the value of the numberOfInstalments property.
     * 
     */
    public int getNumberOfInstalments() {
        return numberOfInstalments;
    }

    /**
     * Gets the value of the planGroupShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlanGroupShortCode() {
        return planGroupShortCode;
    }

    /**
     * Gets the value of the planTypeShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlanTypeShortCode() {
        return planTypeShortCode;
    }

    /**
     * Gets the value of the priority property.
     * 
     */
    public int getPriority() {
        return priority;
    }

    /**
     * Gets the value of the shortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getShortCode() {
        return shortCode;
    }

    /**
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentType }
     *     
     */
    public InstalmentType getType() {
        return type;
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
     * Gets the value of the validTo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValidTo() {
        return validTo;
    }

    /**
     * Gets the value of the accelerateWithSingleRepayment property.
     * 
     */
    public boolean isAccelerateWithSingleRepayment() {
        return accelerateWithSingleRepayment;
    }

    /**
     * Gets the value of the acquirerInstalmentWins property.
     * 
     */
    public boolean isAcquirerInstalmentWins() {
        return acquirerInstalmentWins;
    }

    /**
     * Gets the value of the active property.
     * 
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Gets the value of the activeAsDraft property.
     * 
     */
    public boolean isActiveAsDraft() {
        return activeAsDraft;
    }

    /**
     * Gets the value of the createIndependentInstalments property.
     * 
     */
    public boolean isCreateIndependentInstalments() {
        return createIndependentInstalments;
    }

    /**
     * Gets the value of the multipleGLTransactions property.
     * 
     */
    public boolean isMultipleGLTransactions() {
        return multipleGLTransactions;
    }

    /**
     * Gets the value of the onUs property.
     * 
     */
    public boolean isOnUs() {
        return onUs;
    }

    /**
     * Gets the value of the otbAffectedByPrincipalObly property.
     * 
     */
    public boolean isOtbAffectedByPrincipalObly() {
        return otbAffectedByPrincipalObly;
    }

    /**
     * Gets the value of the paymentAllocation property.
     * 
     */
    public boolean isPaymentAllocation() {
        return paymentAllocation;
    }

    /**
     * Gets the value of the paymentDueOption property.
     * 
     */
    public boolean isPaymentDueOption() {
        return paymentDueOption;
    }

    /**
     * Gets the value of the postOverdueIntInSeparateTrxn property.
     * 
     */
    public boolean isPostOverdueIntInSeparateTrxn() {
        return postOverdueIntInSeparateTrxn;
    }

    /**
     * Gets the value of the separatetrxns property.
     * 
     */
    public boolean isSeparatetrxns() {
        return separatetrxns;
    }

    /**
     * Sets the value of the accelerateWithSingleRepayment property.
     * 
     */
    public void setAccelerateWithSingleRepayment(boolean value) {
        this.accelerateWithSingleRepayment = value;
    }

    /**
     * Sets the value of the acquirerInstalmentWins property.
     * 
     */
    public void setAcquirerInstalmentWins(boolean value) {
        this.acquirerInstalmentWins = value;
    }

    /**
     * Sets the value of the action property.
     * 
     * @param value
     *     allowed object is
     *     {@link Action }
     *     
     */
    public void setAction(Action value) {
        this.action = value;
    }

    /**
     * Sets the value of the active property.
     * 
     */
    public void setActive(boolean value) {
        this.active = value;
    }

    /**
     * Sets the value of the activeAsDraft property.
     * 
     */
    public void setActiveAsDraft(boolean value) {
        this.activeAsDraft = value;
    }

    /**
     * Sets the value of the allowedTransactionTypes property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAllowedTransactionTypes(String value) {
        this.allowedTransactionTypes = value;
    }

    /**
     * Sets the value of the apr property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAPR(BigDecimal value) {
        this.apr = value;
    }

    /**
     * Sets the value of the cardRanges property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCardRange }
     *     
     */
    public void setCardRanges(ArrayOfCardRange value) {
        this.cardRanges = value;
    }

    /**
     * Sets the value of the createIndependentInstalments property.
     * 
     */
    public void setCreateIndependentInstalments(boolean value) {
        this.createIndependentInstalments = value;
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
     * Sets the value of the delayFirstTransferBy property.
     * 
     * @param value
     *     allowed object is
     *     {@link Delay }
     *     
     */
    public void setDelayFirstTransferBy(Delay value) {
        this.delayFirstTransferBy = value;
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
     * Sets the value of the differentRepaymentOption property.
     * 
     * @param value
     *     allowed object is
     *     {@link DifferentRepaymentOption }
     *     
     */
    public void setDifferentRepaymentOption(DifferentRepaymentOption value) {
        this.differentRepaymentOption = value;
    }

    /**
     * Sets the value of the fixedDueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFixedDueDate(String value) {
        this.fixedDueDate = value;
    }

    /**
     * Sets the value of the instalmentPeriod property.
     * 
     */
    public void setInstalmentPeriod(int value) {
        this.instalmentPeriod = value;
    }

    /**
     * Sets the value of the interest property.
     * 
     * @param value
     *     allowed object is
     *     {@link Interest }
     *     
     */
    public void setInterest(Interest value) {
        this.interest = value;
    }

    /**
     * Sets the value of the linkedFees property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfString }
     *     
     */
    public void setLinkedFees(ArrayOfString value) {
        this.linkedFees = value;
    }

    /**
     * Sets the value of the links property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfLink }
     *     
     */
    public void setLinks(ArrayOfLink value) {
        this.links = value;
    }

    /**
     * Sets the value of the localizedDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfLocalizedString }
     *     
     */
    public void setLocalizedDescription(ArrayOfLocalizedString value) {
        this.localizedDescription = value;
    }

    /**
     * Sets the value of the maximumAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMaximumAmount(BigDecimal value) {
        this.maximumAmount = value;
    }

    /**
     * Sets the value of the maximumNumberOfInstalments property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setMaximumNumberOfInstalments(Integer value) {
        this.maximumNumberOfInstalments = value;
    }

    /**
     * Sets the value of the merchantOptions property.
     * 
     * @param value
     *     allowed object is
     *     {@link MerchantOptions }
     *     
     */
    public void setMerchantOptions(MerchantOptions value) {
        this.merchantOptions = value;
    }

    /**
     * Sets the value of the minDueOption property.
     * 
     * @param value
     *     allowed object is
     *     {@link MinDueOption }
     *     
     */
    public void setMinDueOption(MinDueOption value) {
        this.minDueOption = value;
    }

    /**
     * Sets the value of the minimumAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinimumAmount(BigDecimal value) {
        this.minimumAmount = value;
    }

    /**
     * Sets the value of the minimumNumberOfInstalments property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setMinimumNumberOfInstalments(Integer value) {
        this.minimumNumberOfInstalments = value;
    }

    /**
     * Sets the value of the minimumRepayment property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinimumRepayment(BigDecimal value) {
        this.minimumRepayment = value;
    }

    /**
     * Sets the value of the multipleGLTransactions property.
     * 
     */
    public void setMultipleGLTransactions(boolean value) {
        this.multipleGLTransactions = value;
    }

    /**
     * Sets the value of the numberOfInstalments property.
     * 
     */
    public void setNumberOfInstalments(int value) {
        this.numberOfInstalments = value;
    }

    /**
     * Sets the value of the onUs property.
     * 
     */
    public void setOnUs(boolean value) {
        this.onUs = value;
    }

    /**
     * Sets the value of the otbAffectedByPrincipalObly property.
     * 
     */
    public void setOtbAffectedByPrincipalObly(boolean value) {
        this.otbAffectedByPrincipalObly = value;
    }

    /**
     * Sets the value of the paymentAllocation property.
     * 
     */
    public void setPaymentAllocation(boolean value) {
        this.paymentAllocation = value;
    }

    /**
     * Sets the value of the paymentDueOption property.
     * 
     */
    public void setPaymentDueOption(boolean value) {
        this.paymentDueOption = value;
    }

    /**
     * Sets the value of the planGroupShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlanGroupShortCode(String value) {
        this.planGroupShortCode = value;
    }

    /**
     * Sets the value of the planTypeShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlanTypeShortCode(String value) {
        this.planTypeShortCode = value;
    }

    /**
     * Sets the value of the postOverdueIntInSeparateTrxn property.
     * 
     */
    public void setPostOverdueIntInSeparateTrxn(boolean value) {
        this.postOverdueIntInSeparateTrxn = value;
    }

    /**
     * Sets the value of the priority property.
     * 
     */
    public void setPriority(int value) {
        this.priority = value;
    }

    /**
     * Sets the value of the separatetrxns property.
     * 
     */
    public void setSeparatetrxns(boolean value) {
        this.separatetrxns = value;
    }

    /**
     * Sets the value of the shortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setShortCode(String value) {
        this.shortCode = value;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentType }
     *     
     */
    public void setType(InstalmentType value) {
        this.type = value;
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
     * Sets the value of the validTo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValidTo(String value) {
        this.validTo = value;
    }

}
