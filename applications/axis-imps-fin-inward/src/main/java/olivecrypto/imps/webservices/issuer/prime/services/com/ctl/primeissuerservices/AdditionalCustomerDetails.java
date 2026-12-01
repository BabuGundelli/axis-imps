
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AdditionalCustomerDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AdditionalCustomerDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CustomerType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Status" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalStatusDetails" minOccurs="0"/>
 *         &lt;element name="Product" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalProductDetails" minOccurs="0"/>
 *         &lt;element name="RiskDomain" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalRiskDomainDetails" minOccurs="0"/>
 *         &lt;element name="Addresses" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalAddressDetails" minOccurs="0"/>
 *         &lt;element name="AdditionalAgreements" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAgreementDetails" minOccurs="0"/>
 *         &lt;element name="Memos" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfMemoDetails" minOccurs="0"/>
 *         &lt;element name="Accounts" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalAccountDetails" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AdditionalCustomerDetails", propOrder = {
    "number",
    "customerType",
    "status",
    "product",
    "riskDomain",
    "addresses",
    "additionalAgreements",
    "memos",
    "accounts",
    "dataVersion"
})
public class AdditionalCustomerDetails {

    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "CustomerType")
    protected String customerType;
    @XmlElement(name = "Status")
    protected AdditionalStatusDetails status;
    @XmlElement(name = "Product")
    protected AdditionalProductDetails product;
    @XmlElement(name = "RiskDomain")
    protected AdditionalRiskDomainDetails riskDomain;
    @XmlElement(name = "Addresses")
    protected ArrayOfAdditionalAddressDetails addresses;
    @XmlElement(name = "AdditionalAgreements")
    protected ArrayOfAgreementDetails additionalAgreements;
    @XmlElement(name = "Memos")
    protected ArrayOfMemoDetails memos;
    @XmlElement(name = "Accounts")
    protected ArrayOfAdditionalAccountDetails accounts;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;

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
     * Gets the value of the customerType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerType() {
        return customerType;
    }

    /**
     * Sets the value of the customerType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerType(String value) {
        this.customerType = value;
    }

    /**
     * Gets the value of the status property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalStatusDetails }
     *     
     */
    public AdditionalStatusDetails getStatus() {
        return status;
    }

    /**
     * Sets the value of the status property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalStatusDetails }
     *     
     */
    public void setStatus(AdditionalStatusDetails value) {
        this.status = value;
    }

    /**
     * Gets the value of the product property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalProductDetails }
     *     
     */
    public AdditionalProductDetails getProduct() {
        return product;
    }

    /**
     * Sets the value of the product property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalProductDetails }
     *     
     */
    public void setProduct(AdditionalProductDetails value) {
        this.product = value;
    }

    /**
     * Gets the value of the riskDomain property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalRiskDomainDetails }
     *     
     */
    public AdditionalRiskDomainDetails getRiskDomain() {
        return riskDomain;
    }

    /**
     * Sets the value of the riskDomain property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalRiskDomainDetails }
     *     
     */
    public void setRiskDomain(AdditionalRiskDomainDetails value) {
        this.riskDomain = value;
    }

    /**
     * Gets the value of the addresses property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAdditionalAddressDetails }
     *     
     */
    public ArrayOfAdditionalAddressDetails getAddresses() {
        return addresses;
    }

    /**
     * Sets the value of the addresses property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAdditionalAddressDetails }
     *     
     */
    public void setAddresses(ArrayOfAdditionalAddressDetails value) {
        this.addresses = value;
    }

    /**
     * Gets the value of the additionalAgreements property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAgreementDetails }
     *     
     */
    public ArrayOfAgreementDetails getAdditionalAgreements() {
        return additionalAgreements;
    }

    /**
     * Sets the value of the additionalAgreements property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAgreementDetails }
     *     
     */
    public void setAdditionalAgreements(ArrayOfAgreementDetails value) {
        this.additionalAgreements = value;
    }

    /**
     * Gets the value of the memos property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfMemoDetails }
     *     
     */
    public ArrayOfMemoDetails getMemos() {
        return memos;
    }

    /**
     * Sets the value of the memos property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfMemoDetails }
     *     
     */
    public void setMemos(ArrayOfMemoDetails value) {
        this.memos = value;
    }

    /**
     * Gets the value of the accounts property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAdditionalAccountDetails }
     *     
     */
    public ArrayOfAdditionalAccountDetails getAccounts() {
        return accounts;
    }

    /**
     * Sets the value of the accounts property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAdditionalAccountDetails }
     *     
     */
    public void setAccounts(ArrayOfAdditionalAccountDetails value) {
        this.accounts = value;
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
