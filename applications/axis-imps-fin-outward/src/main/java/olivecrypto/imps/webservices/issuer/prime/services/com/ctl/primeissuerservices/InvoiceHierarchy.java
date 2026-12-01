
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InvoiceHierarchy complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InvoiceHierarchy">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InvoiceNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LevelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AccountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ClosingBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="RecalculatedClosingBalance" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CurrentBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PendingBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinimumAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="OriginalMinimumAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="RecalculatedOriginalMinimumAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ChargedInterest" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="BillingDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PrintDueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DeferredDueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OriginalDueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OriginalPrintDueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LastPaymentDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CollectionStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="STGeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LevelDepth" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Owner" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InvoiceType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OriginatorInvoiceNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InvoiceHierarchy", propOrder = {
    "invoiceNumber",
    "levelID",
    "accountNumber",
    "currency",
    "closingBalance",
    "recalculatedClosingBalance",
    "currentBalance",
    "pendingBalance",
    "minimumAmount",
    "originalMinimumAmount",
    "recalculatedOriginalMinimumAmount",
    "chargedInterest",
    "billingDate",
    "dueDate",
    "printDueDate",
    "deferredDueDate",
    "originalDueDate",
    "originalPrintDueDate",
    "lastPaymentDate",
    "cardNumber",
    "collectionStatus",
    "stGeneral",
    "levelDepth",
    "owner",
    "invoiceType",
    "originatorInvoiceNumber"
})
public class InvoiceHierarchy {

    @XmlElement(name = "InvoiceNumber")
    protected String invoiceNumber;
    @XmlElement(name = "LevelID")
    protected String levelID;
    @XmlElement(name = "AccountNumber")
    protected String accountNumber;
    @XmlElement(name = "Currency")
    protected String currency;
    @XmlElement(name = "ClosingBalance", required = true)
    protected BigDecimal closingBalance;
    @XmlElement(name = "RecalculatedClosingBalance")
    protected String recalculatedClosingBalance;
    @XmlElement(name = "CurrentBalance", required = true)
    protected BigDecimal currentBalance;
    @XmlElement(name = "PendingBalance", required = true)
    protected BigDecimal pendingBalance;
    @XmlElement(name = "MinimumAmount", required = true)
    protected BigDecimal minimumAmount;
    @XmlElement(name = "OriginalMinimumAmount", required = true)
    protected BigDecimal originalMinimumAmount;
    @XmlElement(name = "RecalculatedOriginalMinimumAmount")
    protected String recalculatedOriginalMinimumAmount;
    @XmlElement(name = "ChargedInterest", required = true)
    protected BigDecimal chargedInterest;
    @XmlElement(name = "BillingDate")
    protected String billingDate;
    @XmlElement(name = "DueDate")
    protected String dueDate;
    @XmlElement(name = "PrintDueDate")
    protected String printDueDate;
    @XmlElement(name = "DeferredDueDate")
    protected String deferredDueDate;
    @XmlElement(name = "OriginalDueDate")
    protected String originalDueDate;
    @XmlElement(name = "OriginalPrintDueDate")
    protected String originalPrintDueDate;
    @XmlElement(name = "LastPaymentDate")
    protected String lastPaymentDate;
    @XmlElement(name = "CardNumber")
    protected String cardNumber;
    @XmlElement(name = "CollectionStatus")
    protected String collectionStatus;
    @XmlElement(name = "STGeneral")
    protected String stGeneral;
    @XmlElement(name = "LevelDepth")
    protected String levelDepth;
    @XmlElement(name = "Owner")
    protected String owner;
    @XmlElement(name = "InvoiceType")
    protected String invoiceType;
    @XmlElement(name = "OriginatorInvoiceNumber")
    protected String originatorInvoiceNumber;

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
     * Gets the value of the levelID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLevelID() {
        return levelID;
    }

    /**
     * Sets the value of the levelID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLevelID(String value) {
        this.levelID = value;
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
     * Gets the value of the closingBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getClosingBalance() {
        return closingBalance;
    }

    /**
     * Sets the value of the closingBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setClosingBalance(BigDecimal value) {
        this.closingBalance = value;
    }

    /**
     * Gets the value of the recalculatedClosingBalance property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRecalculatedClosingBalance() {
        return recalculatedClosingBalance;
    }

    /**
     * Sets the value of the recalculatedClosingBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRecalculatedClosingBalance(String value) {
        this.recalculatedClosingBalance = value;
    }

    /**
     * Gets the value of the currentBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCurrentBalance() {
        return currentBalance;
    }

    /**
     * Sets the value of the currentBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCurrentBalance(BigDecimal value) {
        this.currentBalance = value;
    }

    /**
     * Gets the value of the pendingBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPendingBalance() {
        return pendingBalance;
    }

    /**
     * Sets the value of the pendingBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPendingBalance(BigDecimal value) {
        this.pendingBalance = value;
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
     * Gets the value of the originalMinimumAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOriginalMinimumAmount() {
        return originalMinimumAmount;
    }

    /**
     * Sets the value of the originalMinimumAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOriginalMinimumAmount(BigDecimal value) {
        this.originalMinimumAmount = value;
    }

    /**
     * Gets the value of the recalculatedOriginalMinimumAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRecalculatedOriginalMinimumAmount() {
        return recalculatedOriginalMinimumAmount;
    }

    /**
     * Sets the value of the recalculatedOriginalMinimumAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRecalculatedOriginalMinimumAmount(String value) {
        this.recalculatedOriginalMinimumAmount = value;
    }

    /**
     * Gets the value of the chargedInterest property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getChargedInterest() {
        return chargedInterest;
    }

    /**
     * Sets the value of the chargedInterest property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setChargedInterest(BigDecimal value) {
        this.chargedInterest = value;
    }

    /**
     * Gets the value of the billingDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillingDate() {
        return billingDate;
    }

    /**
     * Sets the value of the billingDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillingDate(String value) {
        this.billingDate = value;
    }

    /**
     * Gets the value of the dueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDueDate() {
        return dueDate;
    }

    /**
     * Sets the value of the dueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDueDate(String value) {
        this.dueDate = value;
    }

    /**
     * Gets the value of the printDueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrintDueDate() {
        return printDueDate;
    }

    /**
     * Sets the value of the printDueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrintDueDate(String value) {
        this.printDueDate = value;
    }

    /**
     * Gets the value of the deferredDueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeferredDueDate() {
        return deferredDueDate;
    }

    /**
     * Sets the value of the deferredDueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeferredDueDate(String value) {
        this.deferredDueDate = value;
    }

    /**
     * Gets the value of the originalDueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOriginalDueDate() {
        return originalDueDate;
    }

    /**
     * Sets the value of the originalDueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOriginalDueDate(String value) {
        this.originalDueDate = value;
    }

    /**
     * Gets the value of the originalPrintDueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOriginalPrintDueDate() {
        return originalPrintDueDate;
    }

    /**
     * Sets the value of the originalPrintDueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOriginalPrintDueDate(String value) {
        this.originalPrintDueDate = value;
    }

    /**
     * Gets the value of the lastPaymentDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastPaymentDate() {
        return lastPaymentDate;
    }

    /**
     * Sets the value of the lastPaymentDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastPaymentDate(String value) {
        this.lastPaymentDate = value;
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
     * Gets the value of the collectionStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCollectionStatus() {
        return collectionStatus;
    }

    /**
     * Sets the value of the collectionStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCollectionStatus(String value) {
        this.collectionStatus = value;
    }

    /**
     * Gets the value of the stGeneral property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTGeneral() {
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
    public void setSTGeneral(String value) {
        this.stGeneral = value;
    }

    /**
     * Gets the value of the levelDepth property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLevelDepth() {
        return levelDepth;
    }

    /**
     * Sets the value of the levelDepth property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLevelDepth(String value) {
        this.levelDepth = value;
    }

    /**
     * Gets the value of the owner property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOwner() {
        return owner;
    }

    /**
     * Sets the value of the owner property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOwner(String value) {
        this.owner = value;
    }

    /**
     * Gets the value of the invoiceType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInvoiceType() {
        return invoiceType;
    }

    /**
     * Sets the value of the invoiceType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInvoiceType(String value) {
        this.invoiceType = value;
    }

    /**
     * Gets the value of the originatorInvoiceNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOriginatorInvoiceNumber() {
        return originatorInvoiceNumber;
    }

    /**
     * Sets the value of the originatorInvoiceNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOriginatorInvoiceNumber(String value) {
        this.originatorInvoiceNumber = value;
    }

}
