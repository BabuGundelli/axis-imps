
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CISRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CISRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CISReference"/>
 *         &lt;element name="CustomerID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NewIndicator" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}YesNoIndicator"/>
 *         &lt;element name="Customer" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CustomerSection" minOccurs="0"/>
 *         &lt;element name="People" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PeopleSection" minOccurs="0"/>
 *         &lt;element name="Addresses" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAddressSection" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CISRequest", propOrder = {
    "reference",
    "customerID",
    "newIndicator",
    "customer",
    "people",
    "addresses"
})
public class CISRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected CISReference reference;
    @XmlElement(name = "CustomerID")
    protected String customerID;
    @XmlElement(name = "NewIndicator", required = true)
    @XmlSchemaType(name = "string")
    protected YesNoIndicator newIndicator;
    @XmlElement(name = "Customer")
    protected CustomerSection customer;
    @XmlElement(name = "People")
    protected PeopleSection people;
    @XmlElement(name = "Addresses")
    protected ArrayOfAddressSection addresses;

    /**
     * Gets the value of the addresses property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAddressSection }
     *     
     */
    public ArrayOfAddressSection getAddresses() {
        return addresses;
    }

    /**
     * Gets the value of the customer property.
     * 
     * @return
     *     possible object is
     *     {@link CustomerSection }
     *     
     */
    public CustomerSection getCustomer() {
        return customer;
    }

    /**
     * Gets the value of the customerID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerID() {
        return customerID;
    }

    /**
     * Gets the value of the newIndicator property.
     * 
     * @return
     *     possible object is
     *     {@link YesNoIndicator }
     *     
     */
    public YesNoIndicator getNewIndicator() {
        return newIndicator;
    }

    /**
     * Gets the value of the people property.
     * 
     * @return
     *     possible object is
     *     {@link PeopleSection }
     *     
     */
    public PeopleSection getPeople() {
        return people;
    }

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link CISReference }
     *     
     */
    public CISReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the addresses property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAddressSection }
     *     
     */
    public void setAddresses(ArrayOfAddressSection value) {
        this.addresses = value;
    }

    /**
     * Sets the value of the customer property.
     * 
     * @param value
     *     allowed object is
     *     {@link CustomerSection }
     *     
     */
    public void setCustomer(CustomerSection value) {
        this.customer = value;
    }

    /**
     * Sets the value of the customerID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerID(String value) {
        this.customerID = value;
    }

    /**
     * Sets the value of the newIndicator property.
     * 
     * @param value
     *     allowed object is
     *     {@link YesNoIndicator }
     *     
     */
    public void setNewIndicator(YesNoIndicator value) {
        this.newIndicator = value;
    }

    /**
     * Sets the value of the people property.
     * 
     * @param value
     *     allowed object is
     *     {@link PeopleSection }
     *     
     */
    public void setPeople(PeopleSection value) {
        this.people = value;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link CISReference }
     *     
     */
    public void setReference(CISReference value) {
        this.reference = value;
    }

}
