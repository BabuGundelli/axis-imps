
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IssuerInstalmentData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="IssuerInstalmentData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InstitutionId" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="Serno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="PartitionKey" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="CaccSerno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="CardSerno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="BatchSerno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="PreviousInstalmentSerno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="PreviousInstalmentPartitionKey" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="InstalmentPlanSerno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="InstalmentNextDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InstalmentDateInc" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="InstalmentType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="InstalmentsNumber" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="InstalmentSequence" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="PendingInstalments" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="TotalInstalmentAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="OutstandingInstalmentAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="TotalInterestAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="TotalFeeAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="OriginalAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="OriginalTrxnSerno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="OriginalTrxnPartitionKey" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="OriginalTrxnDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthSerno" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="MerchantName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CreationDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Reason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Apr" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="InstalmentPlanShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InstalmentPlanDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Originator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EndDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="ExpirationDateString" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PaymentAllocation" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="OutstandingPrincipalAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="OutstandingInterestAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AuthAccountType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InterestRate" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="AccountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FixedPaymentAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="InterestChargedTotal" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="OverdueAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="MerchantID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InterestAnchorDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Extensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionField" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IssuerInstalmentData", propOrder = {
    "institutionId",
    "serno",
    "partitionKey",
    "caccSerno",
    "cardSerno",
    "batchSerno",
    "previousInstalmentSerno",
    "previousInstalmentPartitionKey",
    "instalmentPlanSerno",
    "instalmentNextDate",
    "instalmentDateInc",
    "instalmentType",
    "instalmentsNumber",
    "instalmentSequence",
    "pendingInstalments",
    "totalInstalmentAmount",
    "outstandingInstalmentAmount",
    "totalInterestAmount",
    "totalFeeAmount",
    "originalAmount",
    "originalTrxnSerno",
    "originalTrxnPartitionKey",
    "originalTrxnDate",
    "authCode",
    "authSerno",
    "merchantName",
    "creationDate",
    "status",
    "reason",
    "apr",
    "instalmentPlanShortCode",
    "instalmentPlanDescription",
    "cardNumber",
    "originator",
    "endDate",
    "trxnAmount",
    "expirationDateString",
    "paymentAllocation",
    "outstandingPrincipalAmount",
    "outstandingInterestAmount",
    "authAccountType",
    "interestRate",
    "accountNumber",
    "fixedPaymentAmount",
    "interestChargedTotal",
    "overdueAmount",
    "merchantID",
    "interestAnchorDate",
    "extensions"
})
public class IssuerInstalmentData {

    @XmlElement(name = "InstitutionId", required = true)
    protected NullableInt32 institutionId;
    @XmlElement(name = "Serno", required = true)
    protected NullableInt64 serno;
    @XmlElement(name = "PartitionKey", required = true)
    protected NullableInt64 partitionKey;
    @XmlElement(name = "CaccSerno", required = true)
    protected NullableInt64 caccSerno;
    @XmlElement(name = "CardSerno", required = true)
    protected NullableInt64 cardSerno;
    @XmlElement(name = "BatchSerno", required = true)
    protected NullableInt64 batchSerno;
    @XmlElement(name = "PreviousInstalmentSerno", required = true)
    protected NullableInt64 previousInstalmentSerno;
    @XmlElement(name = "PreviousInstalmentPartitionKey", required = true)
    protected NullableInt64 previousInstalmentPartitionKey;
    @XmlElement(name = "InstalmentPlanSerno", required = true)
    protected NullableInt64 instalmentPlanSerno;
    @XmlElement(name = "InstalmentNextDate")
    protected String instalmentNextDate;
    @XmlElement(name = "InstalmentDateInc", required = true)
    protected NullableInt32 instalmentDateInc;
    @XmlElement(name = "InstalmentType", required = true)
    protected NullableInt32 instalmentType;
    @XmlElement(name = "InstalmentsNumber", required = true)
    protected NullableInt32 instalmentsNumber;
    @XmlElement(name = "InstalmentSequence", required = true)
    protected NullableInt32 instalmentSequence;
    @XmlElement(name = "PendingInstalments", required = true)
    protected NullableInt32 pendingInstalments;
    @XmlElement(name = "TotalInstalmentAmount", required = true)
    protected NullableDecimal totalInstalmentAmount;
    @XmlElement(name = "OutstandingInstalmentAmount", required = true)
    protected NullableDecimal outstandingInstalmentAmount;
    @XmlElement(name = "TotalInterestAmount", required = true)
    protected NullableDecimal totalInterestAmount;
    @XmlElement(name = "TotalFeeAmount", required = true)
    protected NullableDecimal totalFeeAmount;
    @XmlElement(name = "OriginalAmount", required = true)
    protected NullableDecimal originalAmount;
    @XmlElement(name = "OriginalTrxnSerno", required = true)
    protected NullableInt64 originalTrxnSerno;
    @XmlElement(name = "OriginalTrxnPartitionKey", required = true)
    protected NullableInt64 originalTrxnPartitionKey;
    @XmlElement(name = "OriginalTrxnDate")
    protected String originalTrxnDate;
    @XmlElement(name = "AuthCode")
    protected String authCode;
    @XmlElement(name = "AuthSerno", required = true)
    protected NullableInt64 authSerno;
    @XmlElement(name = "MerchantName")
    protected String merchantName;
    @XmlElement(name = "CreationDate")
    protected String creationDate;
    @XmlElement(name = "Status")
    protected String status;
    @XmlElement(name = "Reason")
    protected String reason;
    @XmlElement(name = "Apr", required = true)
    protected NullableDecimal apr;
    @XmlElement(name = "InstalmentPlanShortCode")
    protected String instalmentPlanShortCode;
    @XmlElement(name = "InstalmentPlanDescription")
    protected String instalmentPlanDescription;
    @XmlElement(name = "CardNumber")
    protected String cardNumber;
    @XmlElement(name = "Originator")
    protected String originator;
    @XmlElement(name = "EndDate")
    protected String endDate;
    @XmlElement(name = "TrxnAmount", required = true)
    protected NullableDecimal trxnAmount;
    @XmlElement(name = "ExpirationDateString")
    protected String expirationDateString;
    @XmlElement(name = "PaymentAllocation", required = true)
    protected NullableInt32 paymentAllocation;
    @XmlElement(name = "OutstandingPrincipalAmount", required = true)
    protected NullableDecimal outstandingPrincipalAmount;
    @XmlElement(name = "OutstandingInterestAmount", required = true)
    protected NullableDecimal outstandingInterestAmount;
    @XmlElement(name = "AuthAccountType")
    protected String authAccountType;
    @XmlElement(name = "InterestRate", required = true)
    protected NullableDecimal interestRate;
    @XmlElement(name = "AccountNumber")
    protected String accountNumber;
    @XmlElement(name = "FixedPaymentAmount", required = true)
    protected NullableDecimal fixedPaymentAmount;
    @XmlElement(name = "InterestChargedTotal", required = true)
    protected NullableDecimal interestChargedTotal;
    @XmlElement(name = "OverdueAmount", required = true)
    protected NullableDecimal overdueAmount;
    @XmlElement(name = "MerchantID")
    protected String merchantID;
    @XmlElement(name = "InterestAnchorDate")
    protected String interestAnchorDate;
    @XmlElement(name = "Extensions")
    protected ArrayOfExtensionField extensions;

    /**
     * Gets the value of the institutionId property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getInstitutionId() {
        return institutionId;
    }

    /**
     * Sets the value of the institutionId property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setInstitutionId(NullableInt32 value) {
        this.institutionId = value;
    }

    /**
     * Gets the value of the serno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getSerno() {
        return serno;
    }

    /**
     * Sets the value of the serno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setSerno(NullableInt64 value) {
        this.serno = value;
    }

    /**
     * Gets the value of the partitionKey property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getPartitionKey() {
        return partitionKey;
    }

    /**
     * Sets the value of the partitionKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setPartitionKey(NullableInt64 value) {
        this.partitionKey = value;
    }

    /**
     * Gets the value of the caccSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getCaccSerno() {
        return caccSerno;
    }

    /**
     * Sets the value of the caccSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setCaccSerno(NullableInt64 value) {
        this.caccSerno = value;
    }

    /**
     * Gets the value of the cardSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getCardSerno() {
        return cardSerno;
    }

    /**
     * Sets the value of the cardSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setCardSerno(NullableInt64 value) {
        this.cardSerno = value;
    }

    /**
     * Gets the value of the batchSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getBatchSerno() {
        return batchSerno;
    }

    /**
     * Sets the value of the batchSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setBatchSerno(NullableInt64 value) {
        this.batchSerno = value;
    }

    /**
     * Gets the value of the previousInstalmentSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getPreviousInstalmentSerno() {
        return previousInstalmentSerno;
    }

    /**
     * Sets the value of the previousInstalmentSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setPreviousInstalmentSerno(NullableInt64 value) {
        this.previousInstalmentSerno = value;
    }

    /**
     * Gets the value of the previousInstalmentPartitionKey property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getPreviousInstalmentPartitionKey() {
        return previousInstalmentPartitionKey;
    }

    /**
     * Sets the value of the previousInstalmentPartitionKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setPreviousInstalmentPartitionKey(NullableInt64 value) {
        this.previousInstalmentPartitionKey = value;
    }

    /**
     * Gets the value of the instalmentPlanSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getInstalmentPlanSerno() {
        return instalmentPlanSerno;
    }

    /**
     * Sets the value of the instalmentPlanSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setInstalmentPlanSerno(NullableInt64 value) {
        this.instalmentPlanSerno = value;
    }

    /**
     * Gets the value of the instalmentNextDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstalmentNextDate() {
        return instalmentNextDate;
    }

    /**
     * Sets the value of the instalmentNextDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstalmentNextDate(String value) {
        this.instalmentNextDate = value;
    }

    /**
     * Gets the value of the instalmentDateInc property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getInstalmentDateInc() {
        return instalmentDateInc;
    }

    /**
     * Sets the value of the instalmentDateInc property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setInstalmentDateInc(NullableInt32 value) {
        this.instalmentDateInc = value;
    }

    /**
     * Gets the value of the instalmentType property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getInstalmentType() {
        return instalmentType;
    }

    /**
     * Sets the value of the instalmentType property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setInstalmentType(NullableInt32 value) {
        this.instalmentType = value;
    }

    /**
     * Gets the value of the instalmentsNumber property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getInstalmentsNumber() {
        return instalmentsNumber;
    }

    /**
     * Sets the value of the instalmentsNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setInstalmentsNumber(NullableInt32 value) {
        this.instalmentsNumber = value;
    }

    /**
     * Gets the value of the instalmentSequence property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getInstalmentSequence() {
        return instalmentSequence;
    }

    /**
     * Sets the value of the instalmentSequence property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setInstalmentSequence(NullableInt32 value) {
        this.instalmentSequence = value;
    }

    /**
     * Gets the value of the pendingInstalments property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getPendingInstalments() {
        return pendingInstalments;
    }

    /**
     * Sets the value of the pendingInstalments property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setPendingInstalments(NullableInt32 value) {
        this.pendingInstalments = value;
    }

    /**
     * Gets the value of the totalInstalmentAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getTotalInstalmentAmount() {
        return totalInstalmentAmount;
    }

    /**
     * Sets the value of the totalInstalmentAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setTotalInstalmentAmount(NullableDecimal value) {
        this.totalInstalmentAmount = value;
    }

    /**
     * Gets the value of the outstandingInstalmentAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getOutstandingInstalmentAmount() {
        return outstandingInstalmentAmount;
    }

    /**
     * Sets the value of the outstandingInstalmentAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setOutstandingInstalmentAmount(NullableDecimal value) {
        this.outstandingInstalmentAmount = value;
    }

    /**
     * Gets the value of the totalInterestAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getTotalInterestAmount() {
        return totalInterestAmount;
    }

    /**
     * Sets the value of the totalInterestAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setTotalInterestAmount(NullableDecimal value) {
        this.totalInterestAmount = value;
    }

    /**
     * Gets the value of the totalFeeAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getTotalFeeAmount() {
        return totalFeeAmount;
    }

    /**
     * Sets the value of the totalFeeAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setTotalFeeAmount(NullableDecimal value) {
        this.totalFeeAmount = value;
    }

    /**
     * Gets the value of the originalAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getOriginalAmount() {
        return originalAmount;
    }

    /**
     * Sets the value of the originalAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setOriginalAmount(NullableDecimal value) {
        this.originalAmount = value;
    }

    /**
     * Gets the value of the originalTrxnSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getOriginalTrxnSerno() {
        return originalTrxnSerno;
    }

    /**
     * Sets the value of the originalTrxnSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setOriginalTrxnSerno(NullableInt64 value) {
        this.originalTrxnSerno = value;
    }

    /**
     * Gets the value of the originalTrxnPartitionKey property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getOriginalTrxnPartitionKey() {
        return originalTrxnPartitionKey;
    }

    /**
     * Sets the value of the originalTrxnPartitionKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setOriginalTrxnPartitionKey(NullableInt64 value) {
        this.originalTrxnPartitionKey = value;
    }

    /**
     * Gets the value of the originalTrxnDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOriginalTrxnDate() {
        return originalTrxnDate;
    }

    /**
     * Sets the value of the originalTrxnDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOriginalTrxnDate(String value) {
        this.originalTrxnDate = value;
    }

    /**
     * Gets the value of the authCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthCode() {
        return authCode;
    }

    /**
     * Sets the value of the authCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthCode(String value) {
        this.authCode = value;
    }

    /**
     * Gets the value of the authSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getAuthSerno() {
        return authSerno;
    }

    /**
     * Sets the value of the authSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setAuthSerno(NullableInt64 value) {
        this.authSerno = value;
    }

    /**
     * Gets the value of the merchantName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMerchantName() {
        return merchantName;
    }

    /**
     * Sets the value of the merchantName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMerchantName(String value) {
        this.merchantName = value;
    }

    /**
     * Gets the value of the creationDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreationDate() {
        return creationDate;
    }

    /**
     * Sets the value of the creationDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreationDate(String value) {
        this.creationDate = value;
    }

    /**
     * Gets the value of the status property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the value of the status property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatus(String value) {
        this.status = value;
    }

    /**
     * Gets the value of the reason property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReason() {
        return reason;
    }

    /**
     * Sets the value of the reason property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReason(String value) {
        this.reason = value;
    }

    /**
     * Gets the value of the apr property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getApr() {
        return apr;
    }

    /**
     * Sets the value of the apr property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setApr(NullableDecimal value) {
        this.apr = value;
    }

    /**
     * Gets the value of the instalmentPlanShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstalmentPlanShortCode() {
        return instalmentPlanShortCode;
    }

    /**
     * Sets the value of the instalmentPlanShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstalmentPlanShortCode(String value) {
        this.instalmentPlanShortCode = value;
    }

    /**
     * Gets the value of the instalmentPlanDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstalmentPlanDescription() {
        return instalmentPlanDescription;
    }

    /**
     * Sets the value of the instalmentPlanDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstalmentPlanDescription(String value) {
        this.instalmentPlanDescription = value;
    }

    /**
     * Gets the value of the cardNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardNumber() {
        return cardNumber;
    }

    /**
     * Sets the value of the cardNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardNumber(String value) {
        this.cardNumber = value;
    }

    /**
     * Gets the value of the originator property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOriginator() {
        return originator;
    }

    /**
     * Sets the value of the originator property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOriginator(String value) {
        this.originator = value;
    }

    /**
     * Gets the value of the endDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * Sets the value of the endDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEndDate(String value) {
        this.endDate = value;
    }

    /**
     * Gets the value of the trxnAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getTrxnAmount() {
        return trxnAmount;
    }

    /**
     * Sets the value of the trxnAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setTrxnAmount(NullableDecimal value) {
        this.trxnAmount = value;
    }

    /**
     * Gets the value of the expirationDateString property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExpirationDateString() {
        return expirationDateString;
    }

    /**
     * Sets the value of the expirationDateString property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExpirationDateString(String value) {
        this.expirationDateString = value;
    }

    /**
     * Gets the value of the paymentAllocation property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getPaymentAllocation() {
        return paymentAllocation;
    }

    /**
     * Sets the value of the paymentAllocation property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setPaymentAllocation(NullableInt32 value) {
        this.paymentAllocation = value;
    }

    /**
     * Gets the value of the outstandingPrincipalAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getOutstandingPrincipalAmount() {
        return outstandingPrincipalAmount;
    }

    /**
     * Sets the value of the outstandingPrincipalAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setOutstandingPrincipalAmount(NullableDecimal value) {
        this.outstandingPrincipalAmount = value;
    }

    /**
     * Gets the value of the outstandingInterestAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getOutstandingInterestAmount() {
        return outstandingInterestAmount;
    }

    /**
     * Sets the value of the outstandingInterestAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setOutstandingInterestAmount(NullableDecimal value) {
        this.outstandingInterestAmount = value;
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
     * Gets the value of the interestRate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getInterestRate() {
        return interestRate;
    }

    /**
     * Sets the value of the interestRate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setInterestRate(NullableDecimal value) {
        this.interestRate = value;
    }

    /**
     * Gets the value of the accountNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Sets the value of the accountNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountNumber(String value) {
        this.accountNumber = value;
    }

    /**
     * Gets the value of the fixedPaymentAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getFixedPaymentAmount() {
        return fixedPaymentAmount;
    }

    /**
     * Sets the value of the fixedPaymentAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setFixedPaymentAmount(NullableDecimal value) {
        this.fixedPaymentAmount = value;
    }

    /**
     * Gets the value of the interestChargedTotal property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getInterestChargedTotal() {
        return interestChargedTotal;
    }

    /**
     * Sets the value of the interestChargedTotal property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setInterestChargedTotal(NullableDecimal value) {
        this.interestChargedTotal = value;
    }

    /**
     * Gets the value of the overdueAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getOverdueAmount() {
        return overdueAmount;
    }

    /**
     * Sets the value of the overdueAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setOverdueAmount(NullableDecimal value) {
        this.overdueAmount = value;
    }

    /**
     * Gets the value of the merchantID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMerchantID() {
        return merchantID;
    }

    /**
     * Sets the value of the merchantID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMerchantID(String value) {
        this.merchantID = value;
    }

    /**
     * Gets the value of the interestAnchorDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInterestAnchorDate() {
        return interestAnchorDate;
    }

    /**
     * Sets the value of the interestAnchorDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInterestAnchorDate(String value) {
        this.interestAnchorDate = value;
    }

    /**
     * Gets the value of the extensions property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public ArrayOfExtensionField getExtensions() {
        return extensions;
    }

    /**
     * Sets the value of the extensions property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public void setExtensions(ArrayOfExtensionField value) {
        this.extensions = value;
    }

}
