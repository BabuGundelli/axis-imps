
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AccountDataEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AccountDataEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ProductName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LocalizedProduct" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CreditLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StGeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Balance" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LastTrxnDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CurrentMinimumAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AccountType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CreateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SpendingLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DirectDebit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProductSerno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProductShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CloseDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StFinanacial" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StAuthorization" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PaymentFreeMonth" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PaymentFreeMonthExpiryDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BankSortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BankAccount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="GracePeriod" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CutOffGracePeriod" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="BillingMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NextStatementDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MinimumToPayData" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}MinimumToPay" minOccurs="0"/>
 *         &lt;element name="ExcludeFromProbe" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="BankAccountName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BankDirectDebitData" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}MinimumToPay" minOccurs="0"/>
 *         &lt;element name="ChargeOffAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="ChargeOffDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PaymentBehavior" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InstalmentBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AccountDataEntity", propOrder = {
    "productName",
    "localizedProduct",
    "creditLimit",
    "stGeneral",
    "currency",
    "balance",
    "lastTrxnDate",
    "currentMinimumAmount",
    "accountType",
    "createDate",
    "spendingLimit",
    "directDebit",
    "productSerno",
    "productShortCode",
    "closeDate",
    "stFinanacial",
    "stAuthorization",
    "paymentFreeMonth",
    "paymentFreeMonthExpiryDate",
    "paymentMethod",
    "bankSortCode",
    "bankAccount",
    "gracePeriod",
    "cutOffGracePeriod",
    "billingMethod",
    "nextStatementDate",
    "minimumToPayData",
    "excludeFromProbe",
    "dataVersion",
    "bankAccountName",
    "bankDirectDebitData",
    "chargeOffAmount",
    "chargeOffDate",
    "paymentBehavior",
    "instalmentBalance"
})
public class AccountDataEntity {

    @XmlElement(name = "ProductName")
    protected String productName;
    @XmlElement(name = "LocalizedProduct")
    protected String localizedProduct;
    @XmlElement(name = "CreditLimit")
    protected String creditLimit;
    @XmlElement(name = "StGeneral")
    protected String stGeneral;
    @XmlElement(name = "Currency")
    protected String currency;
    @XmlElement(name = "Balance")
    protected String balance;
    @XmlElement(name = "LastTrxnDate")
    protected String lastTrxnDate;
    @XmlElement(name = "CurrentMinimumAmount")
    protected String currentMinimumAmount;
    @XmlElement(name = "AccountType")
    protected String accountType;
    @XmlElement(name = "CreateDate")
    protected String createDate;
    @XmlElement(name = "SpendingLimit")
    protected String spendingLimit;
    @XmlElement(name = "DirectDebit")
    protected String directDebit;
    @XmlElement(name = "ProductSerno")
    protected String productSerno;
    @XmlElement(name = "ProductShortCode")
    protected String productShortCode;
    @XmlElement(name = "CloseDate")
    protected String closeDate;
    @XmlElement(name = "StFinanacial")
    protected String stFinanacial;
    @XmlElement(name = "StAuthorization")
    protected String stAuthorization;
    @XmlElement(name = "PaymentFreeMonth")
    protected String paymentFreeMonth;
    @XmlElement(name = "PaymentFreeMonthExpiryDate")
    protected String paymentFreeMonthExpiryDate;
    @XmlElement(name = "PaymentMethod")
    protected String paymentMethod;
    @XmlElement(name = "BankSortCode")
    protected String bankSortCode;
    @XmlElement(name = "BankAccount")
    protected String bankAccount;
    @XmlElement(name = "GracePeriod")
    protected int gracePeriod;
    @XmlElement(name = "CutOffGracePeriod")
    protected int cutOffGracePeriod;
    @XmlElement(name = "BillingMethod")
    protected String billingMethod;
    @XmlElement(name = "NextStatementDate")
    protected String nextStatementDate;
    @XmlElement(name = "MinimumToPayData")
    protected MinimumToPay minimumToPayData;
    @XmlElement(name = "ExcludeFromProbe")
    protected String excludeFromProbe;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "BankAccountName")
    protected String bankAccountName;
    @XmlElement(name = "BankDirectDebitData")
    protected MinimumToPay bankDirectDebitData;
    @XmlElement(name = "ChargeOffAmount", required = true)
    protected BigDecimal chargeOffAmount;
    @XmlElement(name = "ChargeOffDate")
    protected String chargeOffDate;
    @XmlElement(name = "PaymentBehavior")
    protected String paymentBehavior;
    @XmlElement(name = "InstalmentBalance", required = true)
    protected BigDecimal instalmentBalance;

    /**
     * Gets the value of the accountType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountType() {
        return accountType;
    }

    /**
     * Gets the value of the balance property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBalance() {
        return balance;
    }

    /**
     * Gets the value of the bankAccount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBankAccount() {
        return bankAccount;
    }

    /**
     * Gets the value of the bankAccountName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBankAccountName() {
        return bankAccountName;
    }

    /**
     * Gets the value of the bankDirectDebitData property.
     * 
     * @return
     *     possible object is
     *     {@link MinimumToPay }
     *     
     */
    public MinimumToPay getBankDirectDebitData() {
        return bankDirectDebitData;
    }

    /**
     * Gets the value of the bankSortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBankSortCode() {
        return bankSortCode;
    }

    /**
     * Gets the value of the billingMethod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillingMethod() {
        return billingMethod;
    }

    /**
     * Gets the value of the chargeOffAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getChargeOffAmount() {
        return chargeOffAmount;
    }

    /**
     * Gets the value of the chargeOffDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChargeOffDate() {
        return chargeOffDate;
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
     * Gets the value of the currentMinimumAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrentMinimumAmount() {
        return currentMinimumAmount;
    }

    /**
     * Gets the value of the cutOffGracePeriod property.
     * 
     */
    public int getCutOffGracePeriod() {
        return cutOffGracePeriod;
    }

    /**
     * Gets the value of the dataVersion property.
     * 
     */
    public int getDataVersion() {
        return dataVersion;
    }

    /**
     * Gets the value of the directDebit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirectDebit() {
        return directDebit;
    }

    /**
     * Gets the value of the excludeFromProbe property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExcludeFromProbe() {
        return excludeFromProbe;
    }

    /**
     * Gets the value of the gracePeriod property.
     * 
     */
    public int getGracePeriod() {
        return gracePeriod;
    }

    /**
     * Gets the value of the instalmentBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getInstalmentBalance() {
        return instalmentBalance;
    }

    /**
     * Gets the value of the lastTrxnDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastTrxnDate() {
        return lastTrxnDate;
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
     * Gets the value of the minimumToPayData property.
     * 
     * @return
     *     possible object is
     *     {@link MinimumToPay }
     *     
     */
    public MinimumToPay getMinimumToPayData() {
        return minimumToPayData;
    }

    /**
     * Gets the value of the nextStatementDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNextStatementDate() {
        return nextStatementDate;
    }

    /**
     * Gets the value of the paymentBehavior property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentBehavior() {
        return paymentBehavior;
    }

    /**
     * Gets the value of the paymentFreeMonth property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentFreeMonth() {
        return paymentFreeMonth;
    }

    /**
     * Gets the value of the paymentFreeMonthExpiryDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentFreeMonthExpiryDate() {
        return paymentFreeMonthExpiryDate;
    }

    /**
     * Gets the value of the paymentMethod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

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
     * Gets the value of the spendingLimit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSpendingLimit() {
        return spendingLimit;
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
     * Gets the value of the stFinanacial property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStFinanacial() {
        return stFinanacial;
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
     * Sets the value of the accountType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountType(String value) {
        this.accountType = value;
    }

    /**
     * Sets the value of the balance property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBalance(String value) {
        this.balance = value;
    }

    /**
     * Sets the value of the bankAccount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBankAccount(String value) {
        this.bankAccount = value;
    }

    /**
     * Sets the value of the bankAccountName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBankAccountName(String value) {
        this.bankAccountName = value;
    }

    /**
     * Sets the value of the bankDirectDebitData property.
     * 
     * @param value
     *     allowed object is
     *     {@link MinimumToPay }
     *     
     */
    public void setBankDirectDebitData(MinimumToPay value) {
        this.bankDirectDebitData = value;
    }

    /**
     * Sets the value of the bankSortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBankSortCode(String value) {
        this.bankSortCode = value;
    }

    /**
     * Sets the value of the billingMethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillingMethod(String value) {
        this.billingMethod = value;
    }

    /**
     * Sets the value of the chargeOffAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setChargeOffAmount(BigDecimal value) {
        this.chargeOffAmount = value;
    }

    /**
     * Sets the value of the chargeOffDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChargeOffDate(String value) {
        this.chargeOffDate = value;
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
     * Sets the value of the currentMinimumAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrentMinimumAmount(String value) {
        this.currentMinimumAmount = value;
    }

    /**
     * Sets the value of the cutOffGracePeriod property.
     * 
     */
    public void setCutOffGracePeriod(int value) {
        this.cutOffGracePeriod = value;
    }

    /**
     * Sets the value of the dataVersion property.
     * 
     */
    public void setDataVersion(int value) {
        this.dataVersion = value;
    }

    /**
     * Sets the value of the directDebit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirectDebit(String value) {
        this.directDebit = value;
    }

    /**
     * Sets the value of the excludeFromProbe property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExcludeFromProbe(String value) {
        this.excludeFromProbe = value;
    }

    /**
     * Sets the value of the gracePeriod property.
     * 
     */
    public void setGracePeriod(int value) {
        this.gracePeriod = value;
    }

    /**
     * Sets the value of the instalmentBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setInstalmentBalance(BigDecimal value) {
        this.instalmentBalance = value;
    }

    /**
     * Sets the value of the lastTrxnDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastTrxnDate(String value) {
        this.lastTrxnDate = value;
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
     * Sets the value of the minimumToPayData property.
     * 
     * @param value
     *     allowed object is
     *     {@link MinimumToPay }
     *     
     */
    public void setMinimumToPayData(MinimumToPay value) {
        this.minimumToPayData = value;
    }

    /**
     * Sets the value of the nextStatementDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNextStatementDate(String value) {
        this.nextStatementDate = value;
    }

    /**
     * Sets the value of the paymentBehavior property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentBehavior(String value) {
        this.paymentBehavior = value;
    }

    /**
     * Sets the value of the paymentFreeMonth property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentFreeMonth(String value) {
        this.paymentFreeMonth = value;
    }

    /**
     * Sets the value of the paymentFreeMonthExpiryDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentFreeMonthExpiryDate(String value) {
        this.paymentFreeMonthExpiryDate = value;
    }

    /**
     * Sets the value of the paymentMethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentMethod(String value) {
        this.paymentMethod = value;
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
     * Sets the value of the spendingLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSpendingLimit(String value) {
        this.spendingLimit = value;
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
     * Sets the value of the stFinanacial property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStFinanacial(String value) {
        this.stFinanacial = value;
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

}
