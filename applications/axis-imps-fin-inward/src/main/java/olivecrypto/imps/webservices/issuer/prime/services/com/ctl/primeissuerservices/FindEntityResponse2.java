
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FindEntityResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="FindEntityResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="People" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfFindEntityPersonDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FindEntityResponse", propOrder = {
    "people"
})
public class FindEntityResponse2
    extends APIResponse
{

    @XmlElement(name = "People")
    protected ArrayOfFindEntityPersonDetails people;

    /**
     * Gets the value of the people property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfFindEntityPersonDetails }
     *     
     */
    public ArrayOfFindEntityPersonDetails getPeople() {
        return people;
    }

    /**
     * Sets the value of the people property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfFindEntityPersonDetails }
     *     
     */
    public void setPeople(ArrayOfFindEntityPersonDetails value) {
        this.people = value;
    }

}
