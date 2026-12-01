
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TransactionDetailsEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TransactionDetailsEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TrxnSerno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PartitionKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardSerno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StatementId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="PostingDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="OrigMsgType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MsgType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProcCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TransactionCurrency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TrxnDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MCC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MerName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MerCountry" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TransactionDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ValueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BillCurrency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BillAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MerCity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnGroupId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="TrxnGroupText" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StGeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MccDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MccGroup" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MccGroupDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AcqRefNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AuthCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="POSEntryMode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InvoiceNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InvoiceDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="VAT" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="ExchangeRate" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="SingleMessage" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="AcquirerID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="GLCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardEmbossingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Extensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionField" minOccurs="0"/>
 *         &lt;element name="TotalPoints" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalRebates" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TransactionDetailsEntity", propOrder = {
    "trxnSerno",
    "partitionKey",
    "cardSerno",
    "statementId",
    "postingDate",
    "amount",
    "origMsgType",
    "msgType",
    "procCode",
    "transactionCurrency",
    "trxnAmount",
    "trxnDate",
    "reasonCode",
    "mcc",
    "merNumber",
    "merName",
    "merCountry",
    "transactionDescription",
    "valueDate",
    "billCurrency",
    "billAmount",
    "merCity",
    "trxnGroupId",
    "trxnGroupText",
    "stGeneral",
    "mccDescription",
    "mccGroup",
    "mccGroupDescription",
    "acqRefNo",
    "authCode",
    "posEntryMode",
    "invoiceNumber",
    "invoiceDate",
    "vat",
    "exchangeRate",
    "singleMessage",
    "acquirerID",
    "glCategory",
    "cardEmbossingName",
    "extensions",
    "totalPoints",
    "totalRebates"
})
public class TransactionDetailsEntity {

    @XmlElement(name = "TrxnSerno")
    protected String trxnSerno;
    @XmlElement(name = "PartitionKey")
    protected String partitionKey;
    @XmlElement(name = "CardSerno")
    protected String cardSerno;
    @XmlElement(name = "StatementId")
    protected int statementId;
    @XmlElement(name = "PostingDate")
    protected String postingDate;
    @XmlElement(name = "Amount", required = true)
    protected BigDecimal amount;
    @XmlElement(name = "OrigMsgType")
    protected String origMsgType;
    @XmlElement(name = "MsgType")
    protected String msgType;
    @XmlElement(name = "ProcCode")
    protected String procCode;
    @XmlElement(name = "TransactionCurrency")
    protected String transactionCurrency;
    @XmlElement(name = "TrxnAmount", required = true)
    protected BigDecimal trxnAmount;
    @XmlElement(name = "TrxnDate")
    protected String trxnDate;
    @XmlElement(name = "ReasonCode")
    protected String reasonCode;
    @XmlElement(name = "MCC")
    protected String mcc;
    @XmlElement(name = "MerNumber")
    protected String merNumber;
    @XmlElement(name = "MerName")
    protected String merName;
    @XmlElement(name = "MerCountry")
    protected String merCountry;
    @XmlElement(name = "TransactionDescription")
    protected String transactionDescription;
    @XmlElement(name = "ValueDate")
    protected String valueDate;
    @XmlElement(name = "BillCurrency")
    protected String billCurrency;
    @XmlElement(name = "BillAmount", required = true)
    protected BigDecimal billAmount;
    @XmlElement(name = "MerCity")
    protected String merCity;
    @XmlElement(name = "TrxnGroupId")
    protected int trxnGroupId;
    @XmlElement(name = "TrxnGroupText")
    protected String trxnGroupText;
    @XmlElement(name = "StGeneral")
    protected String stGeneral;
    @XmlElement(name = "MccDescription")
    protected String mccDescription;
    @XmlElement(name = "MccGroup")
    protected String mccGroup;
    @XmlElement(name = "MccGroupDescription")
    protected String mccGroupDescription;
    @XmlElement(name = "AcqRefNo")
    protected String acqRefNo;
    @XmlElement(name = "AuthCode")
    protected String authCode;
    @XmlElement(name = "POSEntryMode")
    protected String posEntryMode;
    @XmlElement(name = "InvoiceNumber")
    protected String invoiceNumber;
    @XmlElement(name = "InvoiceDate")
    protected String invoiceDate;
    @XmlElement(name = "VAT", required = true)
    protected BigDecimal vat;
    @XmlElement(name = "ExchangeRate", required = true)
    protected BigDecimal exchangeRate;
    @XmlElement(name = "SingleMessage")
    protected int singleMessage;
    @XmlElement(name = "AcquirerID")
    protected String acquirerID;
    @XmlElement(name = "GLCategory")
    protected String glCategory;
    @XmlElement(name = "CardEmbossingName")
    protected String cardEmbossingName;
    @XmlElement(name = "Extensions")
    protected ArrayOfExtensionField extensions;
    @XmlElement(name = "TotalPoints", required = true)
    protected BigDecimal totalPoints;
    @XmlElement(name = "TotalRebates", required = true)
    protected BigDecimal totalRebates;

    /**
     * Gets the value of the trxnSerno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnSerno() {
        return trxnSerno;
    }

    /**
     * Sets the value of the trxnSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnSerno(String value) {
        this.trxnSerno = value;
    }

    /**
     * Gets the value of the partitionKey property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPartitionKey() {
        return partitionKey;
    }

    /**
     * Sets the value of the partitionKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPartitionKey(String value) {
        this.partitionKey = value;
    }

    /**
     * Gets the value of the cardSerno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardSerno() {
        return cardSerno;
    }

    /**
     * Sets the value of the cardSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardSerno(String value) {
        this.cardSerno = value;
    }

    /**
     * Gets the value of the statementId property.
     * 
     */
    public int getStatementId() {
        return statementId;
    }

    /**
     * Sets the value of the statementId property.
     * 
     */
    public void setStatementId(int value) {
        this.statementId = value;
    }

    /**
     * Gets the value of the postingDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPostingDate() {
        return postingDate;
    }

    /**
     * Sets the value of the postingDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPostingDate(String value) {
        this.postingDate = value;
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
     * Gets the value of the origMsgType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOrigMsgType() {
        return origMsgType;
    }

    /**
     * Sets the value of the origMsgType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOrigMsgType(String value) {
        this.origMsgType = value;
    }

    /**
     * Gets the value of the msgType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMsgType() {
        return msgType;
    }

    /**
     * Sets the value of the msgType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMsgType(String value) {
        this.msgType = value;
    }

    /**
     * Gets the value of the procCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProcCode() {
        return procCode;
    }

    /**
     * Sets the value of the procCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProcCode(String value) {
        this.procCode = value;
    }

    /**
     * Gets the value of the transactionCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionCurrency() {
        return transactionCurrency;
    }

    /**
     * Sets the value of the transactionCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionCurrency(String value) {
        this.transactionCurrency = value;
    }

    /**
     * Gets the value of the trxnAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTrxnAmount() {
        return trxnAmount;
    }

    /**
     * Sets the value of the trxnAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTrxnAmount(BigDecimal value) {
        this.trxnAmount = value;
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
     * Gets the value of the reasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReasonCode() {
        return reasonCode;
    }

    /**
     * Sets the value of the reasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReasonCode(String value) {
        this.reasonCode = value;
    }

    /**
     * Gets the value of the mcc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMCC() {
        return mcc;
    }

    /**
     * Sets the value of the mcc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMCC(String value) {
        this.mcc = value;
    }

    /**
     * Gets the value of the merNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMerNumber() {
        return merNumber;
    }

    /**
     * Sets the value of the merNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMerNumber(String value) {
        this.merNumber = value;
    }

    /**
     * Gets the value of the merName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMerName() {
        return merName;
    }

    /**
     * Sets the value of the merName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMerName(String value) {
        this.merName = value;
    }

    /**
     * Gets the value of the merCountry property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMerCountry() {
        return merCountry;
    }

    /**
     * Sets the value of the merCountry property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMerCountry(String value) {
        this.merCountry = value;
    }

    /**
     * Gets the value of the transactionDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionDescription() {
        return transactionDescription;
    }

    /**
     * Sets the value of the transactionDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionDescription(String value) {
        this.transactionDescription = value;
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
     * Gets the value of the billCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillCurrency() {
        return billCurrency;
    }

    /**
     * Sets the value of the billCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillCurrency(String value) {
        this.billCurrency = value;
    }

    /**
     * Gets the value of the billAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBillAmount() {
        return billAmount;
    }

    /**
     * Sets the value of the billAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBillAmount(BigDecimal value) {
        this.billAmount = value;
    }

    /**
     * Gets the value of the merCity property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMerCity() {
        return merCity;
    }

    /**
     * Sets the value of the merCity property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMerCity(String value) {
        this.merCity = value;
    }

    /**
     * Gets the value of the trxnGroupId property.
     * 
     */
    public int getTrxnGroupId() {
        return trxnGroupId;
    }

    /**
     * Sets the value of the trxnGroupId property.
     * 
     */
    public void setTrxnGroupId(int value) {
        this.trxnGroupId = value;
    }

    /**
     * Gets the value of the trxnGroupText property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnGroupText() {
        return trxnGroupText;
    }

    /**
     * Sets the value of the trxnGroupText property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnGroupText(String value) {
        this.trxnGroupText = value;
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
     * Gets the value of the mccDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMccDescription() {
        return mccDescription;
    }

    /**
     * Sets the value of the mccDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMccDescription(String value) {
        this.mccDescription = value;
    }

    /**
     * Gets the value of the mccGroup property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMccGroup() {
        return mccGroup;
    }

    /**
     * Sets the value of the mccGroup property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMccGroup(String value) {
        this.mccGroup = value;
    }

    /**
     * Gets the value of the mccGroupDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMccGroupDescription() {
        return mccGroupDescription;
    }

    /**
     * Sets the value of the mccGroupDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMccGroupDescription(String value) {
        this.mccGroupDescription = value;
    }

    /**
     * Gets the value of the acqRefNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAcqRefNo() {
        return acqRefNo;
    }

    /**
     * Sets the value of the acqRefNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAcqRefNo(String value) {
        this.acqRefNo = value;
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
     * Gets the value of the posEntryMode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPOSEntryMode() {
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
    public void setPOSEntryMode(String value) {
        this.posEntryMode = value;
    }

    /**
     * Gets the value of the invoiceNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    /**
     * Sets the value of the invoiceNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInvoiceNumber(String value) {
        this.invoiceNumber = value;
    }

    /**
     * Gets the value of the invoiceDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInvoiceDate() {
        return invoiceDate;
    }

    /**
     * Sets the value of the invoiceDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInvoiceDate(String value) {
        this.invoiceDate = value;
    }

    /**
     * Gets the value of the vat property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getVAT() {
        return vat;
    }

    /**
     * Sets the value of the vat property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setVAT(BigDecimal value) {
        this.vat = value;
    }

    /**
     * Gets the value of the exchangeRate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    /**
     * Sets the value of the exchangeRate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setExchangeRate(BigDecimal value) {
        this.exchangeRate = value;
    }

    /**
     * Gets the value of the singleMessage property.
     * 
     */
    public int getSingleMessage() {
        return singleMessage;
    }

    /**
     * Sets the value of the singleMessage property.
     * 
     */
    public void setSingleMessage(int value) {
        this.singleMessage = value;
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
     * Gets the value of the glCategory property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGLCategory() {
        return glCategory;
    }

    /**
     * Sets the value of the glCategory property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGLCategory(String value) {
        this.glCategory = value;
    }

    /**
     * Gets the value of the cardEmbossingName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardEmbossingName() {
        return cardEmbossingName;
    }

    /**
     * Sets the value of the cardEmbossingName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardEmbossingName(String value) {
        this.cardEmbossingName = value;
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

    /**
     * Gets the value of the totalPoints property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalPoints() {
        return totalPoints;
    }

    /**
     * Sets the value of the totalPoints property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalPoints(BigDecimal value) {
        this.totalPoints = value;
    }

    /**
     * Gets the value of the totalRebates property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalRebates() {
        return totalRebates;
    }

    /**
     * Sets the value of the totalRebates property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalRebates(BigDecimal value) {
        this.totalRebates = value;
    }

}
