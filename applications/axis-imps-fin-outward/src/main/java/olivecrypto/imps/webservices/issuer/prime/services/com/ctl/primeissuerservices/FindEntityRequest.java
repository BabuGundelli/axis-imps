
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FindEntityRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="FindEntityRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Paging" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Paging" minOccurs="0"/>
 *         &lt;element name="SearchType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}SearchTypeEnum"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FirstName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DOB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ZipCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Address1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Tel1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Mobile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Email" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="City" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProductName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LiabilityType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}LiabilityTypeEnum"/>
 *         &lt;element name="IncludeLinkedCards" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="IncludeLinkedAccounts" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="IncludeLinkedCustomers" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="IncludeLinkedLevels" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="ExcludeInactiveAccounts" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FindEntityRequest", propOrder = {
    "paging",
    "searchType",
    "number",
    "lastName",
    "firstName",
    "dob",
    "zipCode",
    "address1",
    "tel1",
    "mobile",
    "email",
    "city",
    "productName",
    "liabilityType",
    "includeLinkedCards",
    "includeLinkedAccounts",
    "includeLinkedCustomers",
    "includeLinkedLevels",
    "excludeInactiveAccounts"
})
public class FindEntityRequest
    extends APIArguments
{

    @XmlElement(name = "Paging")
    protected Paging paging;
    @XmlElement(name = "SearchType", required = true)
    @XmlSchemaType(name = "string")
    protected SearchTypeEnum searchType;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "LastName")
    protected String lastName;
    @XmlElement(name = "FirstName")
    protected String firstName;
    @XmlElement(name = "DOB")
    protected String dob;
    @XmlElement(name = "ZipCode")
    protected String zipCode;
    @XmlElement(name = "Address1")
    protected String address1;
    @XmlElement(name = "Tel1")
    protected String tel1;
    @XmlElement(name = "Mobile")
    protected String mobile;
    @XmlElement(name = "Email")
    protected String email;
    @XmlElement(name = "City")
    protected String city;
    @XmlElement(name = "ProductName")
    protected String productName;
    @XmlElement(name = "LiabilityType", required = true)
    @XmlSchemaType(name = "string")
    protected LiabilityTypeEnum liabilityType;
    @XmlElement(name = "IncludeLinkedCards")
    protected boolean includeLinkedCards;
    @XmlElement(name = "IncludeLinkedAccounts")
    protected boolean includeLinkedAccounts;
    @XmlElement(name = "IncludeLinkedCustomers")
    protected boolean includeLinkedCustomers;
    @XmlElement(name = "IncludeLinkedLevels")
    protected boolean includeLinkedLevels;
    @XmlElement(name = "ExcludeInactiveAccounts")
    protected boolean excludeInactiveAccounts;

    /**
     * Gets the value of the paging property.
     * 
     * @return
     *     possible object is
     *     {@link Paging }
     *     
     */
    public Paging getPaging() {
        return paging;
    }

    /**
     * Sets the value of the paging property.
     * 
     * @param value
     *     allowed object is
     *     {@link Paging }
     *     
     */
    public void setPaging(Paging value) {
        this.paging = value;
    }

    /**
     * Gets the value of the searchType property.
     * 
     * @return
     *     possible object is
     *     {@link SearchTypeEnum }
     *     
     */
    public SearchTypeEnum getSearchType() {
        return searchType;
    }

    /**
     * Sets the value of the searchType property.
     * 
     * @param value
     *     allowed object is
     *     {@link SearchTypeEnum }
     *     
     */
    public void setSearchType(SearchTypeEnum value) {
        this.searchType = value;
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
     * Gets the value of the lastName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the value of the lastName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastName(String value) {
        this.lastName = value;
    }

    /**
     * Gets the value of the firstName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the value of the firstName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFirstName(String value) {
        this.firstName = value;
    }

    /**
     * Gets the value of the dob property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDOB() {
        return dob;
    }

    /**
     * Sets the value of the dob property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDOB(String value) {
        this.dob = value;
    }

    /**
     * Gets the value of the zipCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZipCode() {
        return zipCode;
    }

    /**
     * Sets the value of the zipCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZipCode(String value) {
        this.zipCode = value;
    }

    /**
     * Gets the value of the address1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAddress1() {
        return address1;
    }

    /**
     * Sets the value of the address1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAddress1(String value) {
        this.address1 = value;
    }

    /**
     * Gets the value of the tel1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTel1() {
        return tel1;
    }

    /**
     * Sets the value of the tel1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTel1(String value) {
        this.tel1 = value;
    }

    /**
     * Gets the value of the mobile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMobile() {
        return mobile;
    }

    /**
     * Sets the value of the mobile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMobile(String value) {
        this.mobile = value;
    }

    /**
     * Gets the value of the email property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the value of the email property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEmail(String value) {
        this.email = value;
    }

    /**
     * Gets the value of the city property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the value of the city property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCity(String value) {
        this.city = value;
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
     * Gets the value of the liabilityType property.
     * 
     * @return
     *     possible object is
     *     {@link LiabilityTypeEnum }
     *     
     */
    public LiabilityTypeEnum getLiabilityType() {
        return liabilityType;
    }

    /**
     * Sets the value of the liabilityType property.
     * 
     * @param value
     *     allowed object is
     *     {@link LiabilityTypeEnum }
     *     
     */
    public void setLiabilityType(LiabilityTypeEnum value) {
        this.liabilityType = value;
    }

    /**
     * Gets the value of the includeLinkedCards property.
     * 
     */
    public boolean isIncludeLinkedCards() {
        return includeLinkedCards;
    }

    /**
     * Sets the value of the includeLinkedCards property.
     * 
     */
    public void setIncludeLinkedCards(boolean value) {
        this.includeLinkedCards = value;
    }

    /**
     * Gets the value of the includeLinkedAccounts property.
     * 
     */
    public boolean isIncludeLinkedAccounts() {
        return includeLinkedAccounts;
    }

    /**
     * Sets the value of the includeLinkedAccounts property.
     * 
     */
    public void setIncludeLinkedAccounts(boolean value) {
        this.includeLinkedAccounts = value;
    }

    /**
     * Gets the value of the includeLinkedCustomers property.
     * 
     */
    public boolean isIncludeLinkedCustomers() {
        return includeLinkedCustomers;
    }

    /**
     * Sets the value of the includeLinkedCustomers property.
     * 
     */
    public void setIncludeLinkedCustomers(boolean value) {
        this.includeLinkedCustomers = value;
    }

    /**
     * Gets the value of the includeLinkedLevels property.
     * 
     */
    public boolean isIncludeLinkedLevels() {
        return includeLinkedLevels;
    }

    /**
     * Sets the value of the includeLinkedLevels property.
     * 
     */
    public void setIncludeLinkedLevels(boolean value) {
        this.includeLinkedLevels = value;
    }

    /**
     * Gets the value of the excludeInactiveAccounts property.
     * 
     */
    public boolean isExcludeInactiveAccounts() {
        return excludeInactiveAccounts;
    }

    /**
     * Sets the value of the excludeInactiveAccounts property.
     * 
     */
    public void setExcludeInactiveAccounts(boolean value) {
        this.excludeInactiveAccounts = value;
    }

}
