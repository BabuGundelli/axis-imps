
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for StatementDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="StatementDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="GeneratedDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OpeningBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="ClosingBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MinDueAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="OverdueAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="WishToPayAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PrintDueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BillingDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StatementSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="PartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="ExtensionFields" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionField" minOccurs="0"/>
 *         &lt;element name="AccountNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LevelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LevelDepth" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="PayInFullAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinAmountWaived" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalDebits" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalCredits" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalPayments" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="ReturnedPayments" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="BackdatedDebits" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="BackdatedCredits" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="BackdatedPayments" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="BackdatedReturnedPayments" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="OverdueCycles" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="PaymentIndicator" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "StatementDetails", propOrder = {
    "generatedDate",
    "openingBalance",
    "closingBalance",
    "currency",
    "minDueAmount",
    "overdueAmount",
    "wishToPayAmount",
    "dueDate",
    "printDueDate",
    "billingDate",
    "statementSerno",
    "partitionKey",
    "extensionFields",
    "accountNumber",
    "levelID",
    "levelDepth",
    "payInFullAmount",
    "minAmountWaived",
    "totalDebits",
    "totalCredits",
    "totalPayments",
    "returnedPayments",
    "backdatedDebits",
    "backdatedCredits",
    "backdatedPayments",
    "backdatedReturnedPayments",
    "overdueCycles",
    "paymentIndicator"
})
public class StatementDetails {

    @XmlElement(name = "GeneratedDate")
    protected String generatedDate;
    @XmlElement(name = "OpeningBalance", required = true)
    protected BigDecimal openingBalance;
    @XmlElement(name = "ClosingBalance", required = true)
    protected BigDecimal closingBalance;
    @XmlElement(name = "Currency")
    protected String currency;
    @XmlElement(name = "MinDueAmount", required = true)
    protected BigDecimal minDueAmount;
    @XmlElement(name = "OverdueAmount", required = true)
    protected BigDecimal overdueAmount;
    @XmlElement(name = "WishToPayAmount", required = true)
    protected BigDecimal wishToPayAmount;
    @XmlElement(name = "DueDate")
    protected String dueDate;
    @XmlElement(name = "PrintDueDate")
    protected String printDueDate;
    @XmlElement(name = "BillingDate")
    protected String billingDate;
    @XmlElement(name = "StatementSerno")
    protected long statementSerno;
    @XmlElement(name = "PartitionKey")
    protected long partitionKey;
    @XmlElement(name = "ExtensionFields")
    protected ArrayOfExtensionField extensionFields;
    @XmlElement(name = "AccountNumber")
    protected String accountNumber;
    @XmlElement(name = "LevelID")
    protected String levelID;
    @XmlElement(name = "LevelDepth")
    protected int levelDepth;
    @XmlElement(name = "PayInFullAmount", required = true)
    protected BigDecimal payInFullAmount;
    @XmlElement(name = "MinAmountWaived", required = true)
    protected BigDecimal minAmountWaived;
    @XmlElement(name = "TotalDebits", required = true)
    protected BigDecimal totalDebits;
    @XmlElement(name = "TotalCredits", required = true)
    protected BigDecimal totalCredits;
    @XmlElement(name = "TotalPayments", required = true)
    protected BigDecimal totalPayments;
    @XmlElement(name = "ReturnedPayments", required = true)
    protected BigDecimal returnedPayments;
    @XmlElement(name = "BackdatedDebits", required = true)
    protected BigDecimal backdatedDebits;
    @XmlElement(name = "BackdatedCredits", required = true)
    protected BigDecimal backdatedCredits;
    @XmlElement(name = "BackdatedPayments", required = true)
    protected BigDecimal backdatedPayments;
    @XmlElement(name = "BackdatedReturnedPayments", required = true)
    protected BigDecimal backdatedReturnedPayments;
    @XmlElement(name = "OverdueCycles")
    protected int overdueCycles;
    @XmlElement(name = "PaymentIndicator")
    protected int paymentIndicator;

    /**
     * Gets the value of the generatedDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeneratedDate() {
        return generatedDate;
    }

    /**
     * Sets the value of the generatedDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeneratedDate(String value) {
        this.generatedDate = value;
    }

    /**
     * Gets the value of the openingBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOpeningBalance() {
        return openingBalance;
    }

    /**
     * Sets the value of the openingBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOpeningBalance(BigDecimal value) {
        this.openingBalance = value;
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
     * Gets the value of the minDueAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinDueAmount() {
        return minDueAmount;
    }

    /**
     * Sets the value of the minDueAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinDueAmount(BigDecimal value) {
        this.minDueAmount = value;
    }

    /**
     * Gets the value of the overdueAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOverdueAmount() {
        return overdueAmount;
    }

    /**
     * Sets the value of the overdueAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOverdueAmount(BigDecimal value) {
        this.overdueAmount = value;
    }

    /**
     * Gets the value of the wishToPayAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getWishToPayAmount() {
        return wishToPayAmount;
    }

    /**
     * Sets the value of the wishToPayAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setWishToPayAmount(BigDecimal value) {
        this.wishToPayAmount = value;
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
     * Gets the value of the statementSerno property.
     * 
     */
    public long getStatementSerno() {
        return statementSerno;
    }

    /**
     * Sets the value of the statementSerno property.
     * 
     */
    public void setStatementSerno(long value) {
        this.statementSerno = value;
    }

    /**
     * Gets the value of the partitionKey property.
     * 
     */
    public long getPartitionKey() {
        return partitionKey;
    }

    /**
     * Sets the value of the partitionKey property.
     * 
     */
    public void setPartitionKey(long value) {
        this.partitionKey = value;
    }

    /**
     * Gets the value of the extensionFields property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public ArrayOfExtensionField getExtensionFields() {
        return extensionFields;
    }

    /**
     * Sets the value of the extensionFields property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public void setExtensionFields(ArrayOfExtensionField value) {
        this.extensionFields = value;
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
     * Gets the value of the levelDepth property.
     * 
     */
    public int getLevelDepth() {
        return levelDepth;
    }

    /**
     * Sets the value of the levelDepth property.
     * 
     */
    public void setLevelDepth(int value) {
        this.levelDepth = value;
    }

    /**
     * Gets the value of the payInFullAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPayInFullAmount() {
        return payInFullAmount;
    }

    /**
     * Sets the value of the payInFullAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPayInFullAmount(BigDecimal value) {
        this.payInFullAmount = value;
    }

    /**
     * Gets the value of the minAmountWaived property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinAmountWaived() {
        return minAmountWaived;
    }

    /**
     * Sets the value of the minAmountWaived property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinAmountWaived(BigDecimal value) {
        this.minAmountWaived = value;
    }

    /**
     * Gets the value of the totalDebits property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalDebits() {
        return totalDebits;
    }

    /**
     * Sets the value of the totalDebits property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalDebits(BigDecimal value) {
        this.totalDebits = value;
    }

    /**
     * Gets the value of the totalCredits property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalCredits() {
        return totalCredits;
    }

    /**
     * Sets the value of the totalCredits property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalCredits(BigDecimal value) {
        this.totalCredits = value;
    }

    /**
     * Gets the value of the totalPayments property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalPayments() {
        return totalPayments;
    }

    /**
     * Sets the value of the totalPayments property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalPayments(BigDecimal value) {
        this.totalPayments = value;
    }

    /**
     * Gets the value of the returnedPayments property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getReturnedPayments() {
        return returnedPayments;
    }

    /**
     * Sets the value of the returnedPayments property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setReturnedPayments(BigDecimal value) {
        this.returnedPayments = value;
    }

    /**
     * Gets the value of the backdatedDebits property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBackdatedDebits() {
        return backdatedDebits;
    }

    /**
     * Sets the value of the backdatedDebits property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBackdatedDebits(BigDecimal value) {
        this.backdatedDebits = value;
    }

    /**
     * Gets the value of the backdatedCredits property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBackdatedCredits() {
        return backdatedCredits;
    }

    /**
     * Sets the value of the backdatedCredits property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBackdatedCredits(BigDecimal value) {
        this.backdatedCredits = value;
    }

    /**
     * Gets the value of the backdatedPayments property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBackdatedPayments() {
        return backdatedPayments;
    }

    /**
     * Sets the value of the backdatedPayments property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBackdatedPayments(BigDecimal value) {
        this.backdatedPayments = value;
    }

    /**
     * Gets the value of the backdatedReturnedPayments property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBackdatedReturnedPayments() {
        return backdatedReturnedPayments;
    }

    /**
     * Sets the value of the backdatedReturnedPayments property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBackdatedReturnedPayments(BigDecimal value) {
        this.backdatedReturnedPayments = value;
    }

    /**
     * Gets the value of the overdueCycles property.
     * 
     */
    public int getOverdueCycles() {
        return overdueCycles;
    }

    /**
     * Sets the value of the overdueCycles property.
     * 
     */
    public void setOverdueCycles(int value) {
        this.overdueCycles = value;
    }

    /**
     * Gets the value of the paymentIndicator property.
     * 
     */
    public int getPaymentIndicator() {
        return paymentIndicator;
    }

    /**
     * Sets the value of the paymentIndicator property.
     * 
     */
    public void setPaymentIndicator(int value) {
        this.paymentIndicator = value;
    }

}
