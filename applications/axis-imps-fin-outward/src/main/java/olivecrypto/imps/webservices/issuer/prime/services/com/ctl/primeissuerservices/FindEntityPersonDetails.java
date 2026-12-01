
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FindEntityPersonDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="FindEntityPersonDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PersonSerno" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CustID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SSN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MiddleName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FirstName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DOB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Resident" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Addresses" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfFindEntityAddressDetails" minOccurs="0"/>
 *         &lt;element name="CardDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfFindEntityCardDetails" minOccurs="0"/>
 *         &lt;element name="AccountDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfFindEntityAccountDetails" minOccurs="0"/>
 *         &lt;element name="CustomerDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfFindEntityCustomerDetails" minOccurs="0"/>
 *         &lt;element name="Extensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionField1" minOccurs="0"/>
 *         &lt;element name="LevelDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfFindEntityLevelDetails" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ExternalReference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NationalIDNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FindEntityPersonDetails", propOrder = {
    "personSerno",
    "custID",
    "ssn",
    "lastName",
    "middleName",
    "firstName",
    "dob",
    "resident",
    "addresses",
    "cardDetails",
    "accountDetails",
    "customerDetails",
    "extensions",
    "levelDetails",
    "dataVersion",
    "externalReference",
    "nationalIDNumber"
})
public class FindEntityPersonDetails {

    @XmlElement(name = "PersonSerno")
    protected int personSerno;
    @XmlElement(name = "CustID")
    protected String custID;
    @XmlElement(name = "SSN")
    protected String ssn;
    @XmlElement(name = "LastName")
    protected String lastName;
    @XmlElement(name = "MiddleName")
    protected String middleName;
    @XmlElement(name = "FirstName")
    protected String firstName;
    @XmlElement(name = "DOB")
    protected String dob;
    @XmlElement(name = "Resident")
    protected String resident;
    @XmlElement(name = "Addresses")
    protected ArrayOfFindEntityAddressDetails addresses;
    @XmlElement(name = "CardDetails")
    protected ArrayOfFindEntityCardDetails cardDetails;
    @XmlElement(name = "AccountDetails")
    protected ArrayOfFindEntityAccountDetails accountDetails;
    @XmlElement(name = "CustomerDetails")
    protected ArrayOfFindEntityCustomerDetails customerDetails;
    @XmlElement(name = "Extensions")
    protected ArrayOfExtensionField1 extensions;
    @XmlElement(name = "LevelDetails")
    protected ArrayOfFindEntityLevelDetails levelDetails;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "ExternalReference")
    protected String externalReference;
    @XmlElement(name = "NationalIDNumber")
    protected String nationalIDNumber;

    /**
     * Gets the value of the personSerno property.
     * 
     */
    public int getPersonSerno() {
        return personSerno;
    }

    /**
     * Sets the value of the personSerno property.
     * 
     */
    public void setPersonSerno(int value) {
        this.personSerno = value;
    }

    /**
     * Gets the value of the custID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustID() {
        return custID;
    }

    /**
     * Sets the value of the custID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustID(String value) {
        this.custID = value;
    }

    /**
     * Gets the value of the ssn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSSN() {
        return ssn;
    }

    /**
     * Sets the value of the ssn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSSN(String value) {
        this.ssn = value;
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
     * Gets the value of the middleName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMiddleName() {
        return middleName;
    }

    /**
     * Sets the value of the middleName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMiddleName(String value) {
        this.middleName = value;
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
     * Gets the value of the resident property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResident() {
        return resident;
    }

    /**
     * Sets the value of the resident property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResident(String value) {
        this.resident = value;
    }

    /**
     * Gets the value of the addresses property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfFindEntityAddressDetails }
     *     
     */
    public ArrayOfFindEntityAddressDetails getAddresses() {
        return addresses;
    }

    /**
     * Sets the value of the addresses property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfFindEntityAddressDetails }
     *     
     */
    public void setAddresses(ArrayOfFindEntityAddressDetails value) {
        this.addresses = value;
    }

    /**
     * Gets the value of the cardDetails property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfFindEntityCardDetails }
     *     
     */
    public ArrayOfFindEntityCardDetails getCardDetails() {
        return cardDetails;
    }

    /**
     * Sets the value of the cardDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfFindEntityCardDetails }
     *     
     */
    public void setCardDetails(ArrayOfFindEntityCardDetails value) {
        this.cardDetails = value;
    }

    /**
     * Gets the value of the accountDetails property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfFindEntityAccountDetails }
     *     
     */
    public ArrayOfFindEntityAccountDetails getAccountDetails() {
        return accountDetails;
    }

    /**
     * Sets the value of the accountDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfFindEntityAccountDetails }
     *     
     */
    public void setAccountDetails(ArrayOfFindEntityAccountDetails value) {
        this.accountDetails = value;
    }

    /**
     * Gets the value of the customerDetails property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfFindEntityCustomerDetails }
     *     
     */
    public ArrayOfFindEntityCustomerDetails getCustomerDetails() {
        return customerDetails;
    }

    /**
     * Sets the value of the customerDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfFindEntityCustomerDetails }
     *     
     */
    public void setCustomerDetails(ArrayOfFindEntityCustomerDetails value) {
        this.customerDetails = value;
    }

    /**
     * Gets the value of the extensions property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfExtensionField1 }
     *     
     */
    public ArrayOfExtensionField1 getExtensions() {
        return extensions;
    }

    /**
     * Sets the value of the extensions property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfExtensionField1 }
     *     
     */
    public void setExtensions(ArrayOfExtensionField1 value) {
        this.extensions = value;
    }

    /**
     * Gets the value of the levelDetails property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfFindEntityLevelDetails }
     *     
     */
    public ArrayOfFindEntityLevelDetails getLevelDetails() {
        return levelDetails;
    }

    /**
     * Sets the value of the levelDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfFindEntityLevelDetails }
     *     
     */
    public void setLevelDetails(ArrayOfFindEntityLevelDetails value) {
        this.levelDetails = value;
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

    /**
     * Gets the value of the externalReference property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExternalReference() {
        return externalReference;
    }

    /**
     * Sets the value of the externalReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExternalReference(String value) {
        this.externalReference = value;
    }

    /**
     * Gets the value of the nationalIDNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNationalIDNumber() {
        return nationalIDNumber;
    }

    /**
     * Sets the value of the nationalIDNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNationalIDNumber(String value) {
        this.nationalIDNumber = value;
    }

}
