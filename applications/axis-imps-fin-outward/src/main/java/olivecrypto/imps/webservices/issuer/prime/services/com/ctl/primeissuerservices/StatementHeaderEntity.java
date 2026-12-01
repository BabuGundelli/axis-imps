
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for StatementHeaderEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="StatementHeaderEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AccountNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Serno" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="GeneratedDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DirectDebit" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Address" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AddressEntity" minOccurs="0"/>
 *         &lt;element name="Balance" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}BalanceEntity" minOccurs="0"/>
 *         &lt;element name="Interest" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InterestEntity" minOccurs="0"/>
 *         &lt;element name="ExtensionFields" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionField" minOccurs="0"/>
 *         &lt;element name="Fees" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}FeeEntity" minOccurs="0"/>
 *         &lt;element name="CustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LevelNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LevelDepth" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "StatementHeaderEntity", propOrder = {
    "accountNo",
    "partitionKey",
    "serno",
    "generatedDate",
    "directDebit",
    "address",
    "balance",
    "interest",
    "extensionFields",
    "fees",
    "customerNumber",
    "levelNumber",
    "levelDepth"
})
public class StatementHeaderEntity {

    @XmlElement(name = "AccountNo")
    protected String accountNo;
    @XmlElement(name = "PartitionKey")
    protected long partitionKey;
    @XmlElement(name = "Serno")
    protected int serno;
    @XmlElement(name = "GeneratedDate")
    protected String generatedDate;
    @XmlElement(name = "DirectDebit")
    protected int directDebit;
    @XmlElement(name = "Address")
    protected AddressEntity address;
    @XmlElement(name = "Balance")
    protected BalanceEntity balance;
    @XmlElement(name = "Interest")
    protected InterestEntity interest;
    @XmlElement(name = "ExtensionFields")
    protected ArrayOfExtensionField extensionFields;
    @XmlElement(name = "Fees")
    protected FeeEntity fees;
    @XmlElement(name = "CustomerNumber")
    protected String customerNumber;
    @XmlElement(name = "LevelNumber")
    protected String levelNumber;
    @XmlElement(name = "LevelDepth")
    protected int levelDepth;

    /**
     * Gets the value of the accountNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountNo() {
        return accountNo;
    }

    /**
     * Sets the value of the accountNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountNo(String value) {
        this.accountNo = value;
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
     * Gets the value of the serno property.
     * 
     */
    public int getSerno() {
        return serno;
    }

    /**
     * Sets the value of the serno property.
     * 
     */
    public void setSerno(int value) {
        this.serno = value;
    }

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
     * Gets the value of the directDebit property.
     * 
     */
    public int getDirectDebit() {
        return directDebit;
    }

    /**
     * Sets the value of the directDebit property.
     * 
     */
    public void setDirectDebit(int value) {
        this.directDebit = value;
    }

    /**
     * Gets the value of the address property.
     * 
     * @return
     *     possible object is
     *     {@link AddressEntity }
     *     
     */
    public AddressEntity getAddress() {
        return address;
    }

    /**
     * Sets the value of the address property.
     * 
     * @param value
     *     allowed object is
     *     {@link AddressEntity }
     *     
     */
    public void setAddress(AddressEntity value) {
        this.address = value;
    }

    /**
     * Gets the value of the balance property.
     * 
     * @return
     *     possible object is
     *     {@link BalanceEntity }
     *     
     */
    public BalanceEntity getBalance() {
        return balance;
    }

    /**
     * Sets the value of the balance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BalanceEntity }
     *     
     */
    public void setBalance(BalanceEntity value) {
        this.balance = value;
    }

    /**
     * Gets the value of the interest property.
     * 
     * @return
     *     possible object is
     *     {@link InterestEntity }
     *     
     */
    public InterestEntity getInterest() {
        return interest;
    }

    /**
     * Sets the value of the interest property.
     * 
     * @param value
     *     allowed object is
     *     {@link InterestEntity }
     *     
     */
    public void setInterest(InterestEntity value) {
        this.interest = value;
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
     * Gets the value of the fees property.
     * 
     * @return
     *     possible object is
     *     {@link FeeEntity }
     *     
     */
    public FeeEntity getFees() {
        return fees;
    }

    /**
     * Sets the value of the fees property.
     * 
     * @param value
     *     allowed object is
     *     {@link FeeEntity }
     *     
     */
    public void setFees(FeeEntity value) {
        this.fees = value;
    }

    /**
     * Gets the value of the customerNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerNumber() {
        return customerNumber;
    }

    /**
     * Sets the value of the customerNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerNumber(String value) {
        this.customerNumber = value;
    }

    /**
     * Gets the value of the levelNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLevelNumber() {
        return levelNumber;
    }

    /**
     * Sets the value of the levelNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLevelNumber(String value) {
        this.levelNumber = value;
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

}
