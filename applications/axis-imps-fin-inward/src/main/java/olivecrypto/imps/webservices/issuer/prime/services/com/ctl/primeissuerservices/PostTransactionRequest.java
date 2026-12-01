
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PostTransactionRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="PostTransactionRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}TransactionReferenceType"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CorporateCustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PostTo" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PostTo"/>
 *         &lt;element name="OriginalTrxnSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="OriginalTrxnPartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="TrxnDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ValueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Type" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Reason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Text" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MerchantType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AcquirerCountryCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PosEntryMode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PosConditionMode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AcquirerID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RetrievalReferenceNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthorisationID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ResponseCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PosID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MerchantID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MerchantName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MerchantCity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MerchantCountry" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RewardBalanceReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="GetOnlineAuthorization" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="TransactionExtensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionField" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PostTransactionRequest", propOrder = {
    "reference",
    "number",
    "corporateCustomerNumber",
    "postTo",
    "originalTrxnSerno",
    "originalTrxnPartitionKey",
    "trxnDate",
    "valueDate",
    "currency",
    "amount",
    "type",
    "reason",
    "text",
    "merchantType",
    "acquirerCountryCode",
    "posEntryMode",
    "posConditionMode",
    "acquirerID",
    "retrievalReferenceNo",
    "authorisationID",
    "responseCode",
    "posID",
    "merchantID",
    "merchantName",
    "merchantCity",
    "merchantCountry",
    "rewardBalanceReasonCode",
    "getOnlineAuthorization",
    "transactionExtensions"
})
public class PostTransactionRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected TransactionReferenceType reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "CorporateCustomerNumber")
    protected String corporateCustomerNumber;
    @XmlElement(name = "PostTo", required = true)
    @XmlSchemaType(name = "string")
    protected PostTo postTo;
    @XmlElement(name = "OriginalTrxnSerno")
    protected long originalTrxnSerno;
    @XmlElement(name = "OriginalTrxnPartitionKey")
    protected long originalTrxnPartitionKey;
    @XmlElement(name = "TrxnDate")
    protected String trxnDate;
    @XmlElement(name = "ValueDate")
    protected String valueDate;
    @XmlElement(name = "Currency")
    protected String currency;
    @XmlElement(name = "Amount", required = true)
    protected BigDecimal amount;
    @XmlElement(name = "Type")
    protected String type;
    @XmlElement(name = "Reason")
    protected String reason;
    @XmlElement(name = "Text")
    protected String text;
    @XmlElement(name = "MerchantType")
    protected String merchantType;
    @XmlElement(name = "AcquirerCountryCode")
    protected String acquirerCountryCode;
    @XmlElement(name = "PosEntryMode")
    protected String posEntryMode;
    @XmlElement(name = "PosConditionMode")
    protected String posConditionMode;
    @XmlElement(name = "AcquirerID")
    protected String acquirerID;
    @XmlElement(name = "RetrievalReferenceNo")
    protected String retrievalReferenceNo;
    @XmlElement(name = "AuthorisationID")
    protected String authorisationID;
    @XmlElement(name = "ResponseCode")
    protected String responseCode;
    @XmlElement(name = "PosID")
    protected String posID;
    @XmlElement(name = "MerchantID")
    protected String merchantID;
    @XmlElement(name = "MerchantName")
    protected String merchantName;
    @XmlElement(name = "MerchantCity")
    protected String merchantCity;
    @XmlElement(name = "MerchantCountry")
    protected String merchantCountry;
    @XmlElement(name = "RewardBalanceReasonCode")
    protected String rewardBalanceReasonCode;
    @XmlElement(name = "GetOnlineAuthorization")
    protected boolean getOnlineAuthorization;
    @XmlElement(name = "TransactionExtensions")
    protected ArrayOfExtensionField transactionExtensions;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link TransactionReferenceType }
     *     
     */
    public TransactionReferenceType getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link TransactionReferenceType }
     *     
     */
    public void setReference(TransactionReferenceType value) {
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
     * Gets the value of the postTo property.
     * 
     * @return
     *     possible object is
     *     {@link PostTo }
     *     
     */
    public PostTo getPostTo() {
        return postTo;
    }

    /**
     * Sets the value of the postTo property.
     * 
     * @param value
     *     allowed object is
     *     {@link PostTo }
     *     
     */
    public void setPostTo(PostTo value) {
        this.postTo = value;
    }

    /**
     * Gets the value of the originalTrxnSerno property.
     * 
     */
    public long getOriginalTrxnSerno() {
        return originalTrxnSerno;
    }

    /**
     * Sets the value of the originalTrxnSerno property.
     * 
     */
    public void setOriginalTrxnSerno(long value) {
        this.originalTrxnSerno = value;
    }

    /**
     * Gets the value of the originalTrxnPartitionKey property.
     * 
     */
    public long getOriginalTrxnPartitionKey() {
        return originalTrxnPartitionKey;
    }

    /**
     * Sets the value of the originalTrxnPartitionKey property.
     * 
     */
    public void setOriginalTrxnPartitionKey(long value) {
        this.originalTrxnPartitionKey = value;
    }

    /**
     * Gets the value of the trxnDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnDate() {
        return trxnDate;
    }

    /**
     * Sets the value of the trxnDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnDate(String value) {
        this.trxnDate = value;
    }

    /**
     * Gets the value of the valueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValueDate() {
        return valueDate;
    }

    /**
     * Sets the value of the valueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValueDate(String value) {
        this.valueDate = value;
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
     * Gets the value of the amount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAmount() {
        return amount;
    }

    /**
     * Sets the value of the amount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAmount(BigDecimal value) {
        this.amount = value;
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
     * Gets the value of the text property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getText() {
        return text;
    }

    /**
     * Sets the value of the text property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setText(String value) {
        this.text = value;
    }

    /**
     * Gets the value of the merchantType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMerchantType() {
        return merchantType;
    }

    /**
     * Sets the value of the merchantType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMerchantType(String value) {
        this.merchantType = value;
    }

    /**
     * Gets the value of the acquirerCountryCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAcquirerCountryCode() {
        return acquirerCountryCode;
    }

    /**
     * Sets the value of the acquirerCountryCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAcquirerCountryCode(String value) {
        this.acquirerCountryCode = value;
    }

    /**
     * Gets the value of the posEntryMode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPosEntryMode() {
        return posEntryMode;
    }

    /**
     * Sets the value of the posEntryMode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPosEntryMode(String value) {
        this.posEntryMode = value;
    }

    /**
     * Gets the value of the posConditionMode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPosConditionMode() {
        return posConditionMode;
    }

    /**
     * Sets the value of the posConditionMode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPosConditionMode(String value) {
        this.posConditionMode = value;
    }

    /**
     * Gets the value of the acquirerID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAcquirerID() {
        return acquirerID;
    }

    /**
     * Sets the value of the acquirerID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAcquirerID(String value) {
        this.acquirerID = value;
    }

    /**
     * Gets the value of the retrievalReferenceNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRetrievalReferenceNo() {
        return retrievalReferenceNo;
    }

    /**
     * Sets the value of the retrievalReferenceNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRetrievalReferenceNo(String value) {
        this.retrievalReferenceNo = value;
    }

    /**
     * Gets the value of the authorisationID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAuthorisationID() {
        return authorisationID;
    }

    /**
     * Sets the value of the authorisationID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAuthorisationID(String value) {
        this.authorisationID = value;
    }

    /**
     * Gets the value of the responseCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResponseCode() {
        return responseCode;
    }

    /**
     * Sets the value of the responseCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResponseCode(String value) {
        this.responseCode = value;
    }

    /**
     * Gets the value of the posID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPosID() {
        return posID;
    }

    /**
     * Sets the value of the posID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPosID(String value) {
        this.posID = value;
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
     * Gets the value of the merchantCity property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMerchantCity() {
        return merchantCity;
    }

    /**
     * Sets the value of the merchantCity property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMerchantCity(String value) {
        this.merchantCity = value;
    }

    /**
     * Gets the value of the merchantCountry property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMerchantCountry() {
        return merchantCountry;
    }

    /**
     * Sets the value of the merchantCountry property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMerchantCountry(String value) {
        this.merchantCountry = value;
    }

    /**
     * Gets the value of the rewardBalanceReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRewardBalanceReasonCode() {
        return rewardBalanceReasonCode;
    }

    /**
     * Sets the value of the rewardBalanceReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRewardBalanceReasonCode(String value) {
        this.rewardBalanceReasonCode = value;
    }

    /**
     * Gets the value of the getOnlineAuthorization property.
     * 
     */
    public boolean isGetOnlineAuthorization() {
        return getOnlineAuthorization;
    }

    /**
     * Sets the value of the getOnlineAuthorization property.
     * 
     */
    public void setGetOnlineAuthorization(boolean value) {
        this.getOnlineAuthorization = value;
    }

    /**
     * Gets the value of the transactionExtensions property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public ArrayOfExtensionField getTransactionExtensions() {
        return transactionExtensions;
    }

    /**
     * Sets the value of the transactionExtensions property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public void setTransactionExtensions(ArrayOfExtensionField value) {
        this.transactionExtensions = value;
    }

}
