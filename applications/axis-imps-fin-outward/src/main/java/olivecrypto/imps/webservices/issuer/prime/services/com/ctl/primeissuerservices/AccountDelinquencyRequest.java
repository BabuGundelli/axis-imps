
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AccountDelinquencyRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AccountDelinquencyRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AccountDelinquencyReference"/>
 *         &lt;element name="Identifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "AccountDelinquencyRequest", propOrder = {
    "reference",
    "identifier",
    "excludeInactiveAccounts"
})
public class AccountDelinquencyRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected AccountDelinquencyReference reference;
    @XmlElement(name = "Identifier")
    protected String identifier;
    @XmlElement(name = "ExcludeInactiveAccounts")
    protected boolean excludeInactiveAccounts;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link AccountDelinquencyReference }
     *     
     */
    public AccountDelinquencyReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountDelinquencyReference }
     *     
     */
    public void setReference(AccountDelinquencyReference value) {
        this.reference = value;
    }

    /**
     * Gets the value of the identifier property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Sets the value of the identifier property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdentifier(String value) {
        this.identifier = value;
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
