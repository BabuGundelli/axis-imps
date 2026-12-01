
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for MoveAccountToCustomerRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="MoveAccountToCustomerRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="CustomerReference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CustomerReferenceType"/>
 *         &lt;element name="CustomerIdentifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AccountReference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AccountReferenceType"/>
 *         &lt;element name="AccountIdentifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AccountDataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MoveAccountToCustomerRequest", propOrder = {
    "customerReference",
    "customerIdentifier",
    "accountReference",
    "accountIdentifier",
    "accountDataVersion"
})
public class MoveAccountToCustomerRequest
    extends APIArguments
{

    @XmlElement(name = "CustomerReference", required = true)
    @XmlSchemaType(name = "string")
    protected CustomerReferenceType customerReference;
    @XmlElement(name = "CustomerIdentifier")
    protected String customerIdentifier;
    @XmlElement(name = "AccountReference", required = true)
    @XmlSchemaType(name = "string")
    protected AccountReferenceType accountReference;
    @XmlElement(name = "AccountIdentifier")
    protected String accountIdentifier;
    @XmlElement(name = "AccountDataVersion")
    protected int accountDataVersion;

    /**
     * Gets the value of the customerReference property.
     * 
     * @return
     *     possible object is
     *     {@link CustomerReferenceType }
     *     
     */
    public CustomerReferenceType getCustomerReference() {
        return customerReference;
    }

    /**
     * Sets the value of the customerReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link CustomerReferenceType }
     *     
     */
    public void setCustomerReference(CustomerReferenceType value) {
        this.customerReference = value;
    }

    /**
     * Gets the value of the customerIdentifier property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerIdentifier() {
        return customerIdentifier;
    }

    /**
     * Sets the value of the customerIdentifier property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerIdentifier(String value) {
        this.customerIdentifier = value;
    }

    /**
     * Gets the value of the accountReference property.
     * 
     * @return
     *     possible object is
     *     {@link AccountReferenceType }
     *     
     */
    public AccountReferenceType getAccountReference() {
        return accountReference;
    }

    /**
     * Sets the value of the accountReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountReferenceType }
     *     
     */
    public void setAccountReference(AccountReferenceType value) {
        this.accountReference = value;
    }

    /**
     * Gets the value of the accountIdentifier property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountIdentifier() {
        return accountIdentifier;
    }

    /**
     * Sets the value of the accountIdentifier property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountIdentifier(String value) {
        this.accountIdentifier = value;
    }

    /**
     * Gets the value of the accountDataVersion property.
     * 
     */
    public int getAccountDataVersion() {
        return accountDataVersion;
    }

    /**
     * Sets the value of the accountDataVersion property.
     * 
     */
    public void setAccountDataVersion(int value) {
        this.accountDataVersion = value;
    }

}
