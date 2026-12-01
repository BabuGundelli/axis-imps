
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetAdditionalEntityInfoResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GetAdditionalEntityInfoResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="Customers" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalCustomerDetails" minOccurs="0"/>
 *         &lt;element name="People" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalPersonDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetAdditionalEntityInfoResponse", propOrder = {
    "customers",
    "people"
})
public class GetAdditionalEntityInfoResponse2
    extends APIResponse
{

    @XmlElement(name = "Customers")
    protected ArrayOfAdditionalCustomerDetails customers;
    @XmlElement(name = "People")
    protected ArrayOfAdditionalPersonDetails people;

    /**
     * Gets the value of the customers property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAdditionalCustomerDetails }
     *     
     */
    public ArrayOfAdditionalCustomerDetails getCustomers() {
        return customers;
    }

    /**
     * Gets the value of the people property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAdditionalPersonDetails }
     *     
     */
    public ArrayOfAdditionalPersonDetails getPeople() {
        return people;
    }

    /**
     * Sets the value of the customers property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAdditionalCustomerDetails }
     *     
     */
    public void setCustomers(ArrayOfAdditionalCustomerDetails value) {
        this.customers = value;
    }

    /**
     * Sets the value of the people property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAdditionalPersonDetails }
     *     
     */
    public void setPeople(ArrayOfAdditionalPersonDetails value) {
        this.people = value;
    }

}
