
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DebitOrderUpdateRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="DebitOrderUpdateRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}TransactionReferenceType"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CorporateCustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BankDDflatAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Percentage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Combination" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BillingMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BankSortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BankAccNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BankAccName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EnabledDD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StatementCycle" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StatementNextDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MinPayAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MinPayPercentage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MinPayCombination" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TriggerBalance" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StmtMinDBBal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StmtMinCRBal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MinActivity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="GracePeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CutOffGracePeriod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DebitOrderUpdateRequest", propOrder = {
    "reference",
    "number",
    "corporateCustomerNumber",
    "bankDDflatAmount",
    "percentage",
    "combination",
    "billingMethod",
    "paymentMethod",
    "bankSortCode",
    "bankAccNumber",
    "bankAccName",
    "enabledDD",
    "statementCycle",
    "statementNextDate",
    "minPayAmount",
    "minPayPercentage",
    "minPayCombination",
    "triggerBalance",
    "stmtMinDBBal",
    "stmtMinCRBal",
    "minActivity",
    "gracePeriod",
    "cutOffGracePeriod",
    "dataVersion"
})
public class DebitOrderUpdateRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected TransactionReferenceType reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "CorporateCustomerNumber")
    protected String corporateCustomerNumber;
    @XmlElement(name = "BankDDflatAmount")
    protected String bankDDflatAmount;
    @XmlElement(name = "Percentage")
    protected String percentage;
    @XmlElement(name = "Combination")
    protected String combination;
    @XmlElement(name = "BillingMethod")
    protected String billingMethod;
    @XmlElement(name = "PaymentMethod")
    protected String paymentMethod;
    @XmlElement(name = "BankSortCode")
    protected String bankSortCode;
    @XmlElement(name = "BankAccNumber")
    protected String bankAccNumber;
    @XmlElement(name = "BankAccName")
    protected String bankAccName;
    @XmlElement(name = "EnabledDD")
    protected String enabledDD;
    @XmlElement(name = "StatementCycle")
    protected String statementCycle;
    @XmlElement(name = "StatementNextDate")
    protected String statementNextDate;
    @XmlElement(name = "MinPayAmount")
    protected String minPayAmount;
    @XmlElement(name = "MinPayPercentage")
    protected String minPayPercentage;
    @XmlElement(name = "MinPayCombination")
    protected String minPayCombination;
    @XmlElement(name = "TriggerBalance")
    protected String triggerBalance;
    @XmlElement(name = "StmtMinDBBal")
    protected String stmtMinDBBal;
    @XmlElement(name = "StmtMinCRBal")
    protected String stmtMinCRBal;
    @XmlElement(name = "MinActivity")
    protected String minActivity;
    @XmlElement(name = "GracePeriod")
    protected String gracePeriod;
    @XmlElement(name = "CutOffGracePeriod")
    protected String cutOffGracePeriod;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;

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
     * Gets the value of the bankDDflatAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBankDDflatAmount() {
        return bankDDflatAmount;
    }

    /**
     * Sets the value of the bankDDflatAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBankDDflatAmount(String value) {
        this.bankDDflatAmount = value;
    }

    /**
     * Gets the value of the percentage property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPercentage() {
        return percentage;
    }

    /**
     * Sets the value of the percentage property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPercentage(String value) {
        this.percentage = value;
    }

    /**
     * Gets the value of the combination property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCombination() {
        return combination;
    }

    /**
     * Sets the value of the combination property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCombination(String value) {
        this.combination = value;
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
     * Gets the value of the bankAccNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBankAccNumber() {
        return bankAccNumber;
    }

    /**
     * Sets the value of the bankAccNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBankAccNumber(String value) {
        this.bankAccNumber = value;
    }

    /**
     * Gets the value of the bankAccName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBankAccName() {
        return bankAccName;
    }

    /**
     * Sets the value of the bankAccName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBankAccName(String value) {
        this.bankAccName = value;
    }

    /**
     * Gets the value of the enabledDD property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEnabledDD() {
        return enabledDD;
    }

    /**
     * Sets the value of the enabledDD property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEnabledDD(String value) {
        this.enabledDD = value;
    }

    /**
     * Gets the value of the statementCycle property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatementCycle() {
        return statementCycle;
    }

    /**
     * Sets the value of the statementCycle property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatementCycle(String value) {
        this.statementCycle = value;
    }

    /**
     * Gets the value of the statementNextDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatementNextDate() {
        return statementNextDate;
    }

    /**
     * Sets the value of the statementNextDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatementNextDate(String value) {
        this.statementNextDate = value;
    }

    /**
     * Gets the value of the minPayAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMinPayAmount() {
        return minPayAmount;
    }

    /**
     * Sets the value of the minPayAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMinPayAmount(String value) {
        this.minPayAmount = value;
    }

    /**
     * Gets the value of the minPayPercentage property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMinPayPercentage() {
        return minPayPercentage;
    }

    /**
     * Sets the value of the minPayPercentage property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMinPayPercentage(String value) {
        this.minPayPercentage = value;
    }

    /**
     * Gets the value of the minPayCombination property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMinPayCombination() {
        return minPayCombination;
    }

    /**
     * Sets the value of the minPayCombination property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMinPayCombination(String value) {
        this.minPayCombination = value;
    }

    /**
     * Gets the value of the triggerBalance property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTriggerBalance() {
        return triggerBalance;
    }

    /**
     * Sets the value of the triggerBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTriggerBalance(String value) {
        this.triggerBalance = value;
    }

    /**
     * Gets the value of the stmtMinDBBal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStmtMinDBBal() {
        return stmtMinDBBal;
    }

    /**
     * Sets the value of the stmtMinDBBal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStmtMinDBBal(String value) {
        this.stmtMinDBBal = value;
    }

    /**
     * Gets the value of the stmtMinCRBal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStmtMinCRBal() {
        return stmtMinCRBal;
    }

    /**
     * Sets the value of the stmtMinCRBal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStmtMinCRBal(String value) {
        this.stmtMinCRBal = value;
    }

    /**
     * Gets the value of the minActivity property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMinActivity() {
        return minActivity;
    }

    /**
     * Sets the value of the minActivity property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMinActivity(String value) {
        this.minActivity = value;
    }

    /**
     * Gets the value of the gracePeriod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGracePeriod() {
        return gracePeriod;
    }

    /**
     * Sets the value of the gracePeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGracePeriod(String value) {
        this.gracePeriod = value;
    }

    /**
     * Gets the value of the cutOffGracePeriod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCutOffGracePeriod() {
        return cutOffGracePeriod;
    }

    /**
     * Sets the value of the cutOffGracePeriod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCutOffGracePeriod(String value) {
        this.cutOffGracePeriod = value;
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
