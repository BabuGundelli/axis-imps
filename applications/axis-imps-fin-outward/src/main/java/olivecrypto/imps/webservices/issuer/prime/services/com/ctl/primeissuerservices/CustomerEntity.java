
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CustomerEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CustomerEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CustSerno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CreditLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProductName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LocalizedProduct" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProductSerno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StGeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CustomerType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExcludeFromProbe" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FiscalYearEnd" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Extensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Extensions" minOccurs="0"/>
 *         &lt;element name="Account" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AccountEntity" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="Addresses" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalAddressDetails" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="RiskDomain" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalRiskDomainDetails" minOccurs="0"/>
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
@XmlType(name = "CustomerEntity", propOrder = {
    "number",
    "custSerno",
    "creditLimit",
    "productName",
    "localizedProduct",
    "productSerno",
    "stGeneral",
    "customerType",
    "excludeFromProbe",
    "fiscalYearEnd",
    "extensions",
    "account",
    "addresses",
    "riskDomain",
    "dataVersion"
})
public class CustomerEntity {

    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "CustSerno")
    protected String custSerno;
    @XmlElement(name = "CreditLimit")
    protected String creditLimit;
    @XmlElement(name = "ProductName")
    protected String productName;
    @XmlElement(name = "LocalizedProduct")
    protected String localizedProduct;
    @XmlElement(name = "ProductSerno")
    protected String productSerno;
    @XmlElement(name = "StGeneral")
    protected String stGeneral;
    @XmlElement(name = "CustomerType")
    protected String customerType;
    @XmlElement(name = "ExcludeFromProbe")
    protected String excludeFromProbe;
    @XmlElement(name = "FiscalYearEnd")
    protected String fiscalYearEnd;
    @XmlElement(name = "Extensions")
    protected Extensions extensions;
    @XmlElement(name = "Account")
    protected List<AccountEntity> account;
    @XmlElement(name = "Addresses")
    protected List<AdditionalAddressDetails> addresses;
    @XmlElement(name = "RiskDomain")
    protected AdditionalRiskDomainDetails riskDomain;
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
     * Gets the value of the custSerno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustSerno() {
        return custSerno;
    }

    /**
     * Sets the value of the custSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustSerno(String value) {
        this.custSerno = value;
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
     * Gets the value of the fiscalYearEnd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFiscalYearEnd() {
        return fiscalYearEnd;
    }

    /**
     * Sets the value of the fiscalYearEnd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFiscalYearEnd(String value) {
        this.fiscalYearEnd = value;
    }

    /**
     * Gets the value of the extensions property.
     * 
     * @return
     *     possible object is
     *     {@link Extensions }
     *     
     */
    public Extensions getExtensions() {
        return extensions;
    }

    /**
     * Sets the value of the extensions property.
     * 
     * @param value
     *     allowed object is
     *     {@link Extensions }
     *     
     */
    public void setExtensions(Extensions value) {
        this.extensions = value;
    }

    /**
     * Gets the value of the account property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the account property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAccount().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AccountEntity }
     * 
     * 
     */
    public List<AccountEntity> getAccount() {
        if (account == null) {
            account = new ArrayList<AccountEntity>();
        }
        return this.account;
    }

    /**
     * Gets the value of the addresses property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the addresses property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAddresses().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AdditionalAddressDetails }
     * 
     * 
     */
    public List<AdditionalAddressDetails> getAddresses() {
        if (addresses == null) {
            addresses = new ArrayList<AdditionalAddressDetails>();
        }
        return this.addresses;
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
