
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfAddressSection complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfAddressSection">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AddressSection" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AddressSection" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfAddressSection", propOrder = {
    "addressSection"
})
public class ArrayOfAddressSection {

    @XmlElement(name = "AddressSection", nillable = true)
    protected List<AddressSection> addressSection;

    /**
     * Gets the value of the addressSection property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the addressSection property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAddressSection().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AddressSection }
     * 
     * 
     */
    public List<AddressSection> getAddressSection() {
        if (addressSection == null) {
            addressSection = new ArrayList<AddressSection>();
        }
        return this.addressSection;
    }

}
