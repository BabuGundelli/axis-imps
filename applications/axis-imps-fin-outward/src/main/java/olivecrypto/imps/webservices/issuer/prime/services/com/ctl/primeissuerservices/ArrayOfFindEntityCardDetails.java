
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfFindEntityCardDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfFindEntityCardDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="FindEntityCardDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}FindEntityCardDetails" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfFindEntityCardDetails", propOrder = {
    "findEntityCardDetails"
})
public class ArrayOfFindEntityCardDetails {

    @XmlElement(name = "FindEntityCardDetails", nillable = true)
    protected List<FindEntityCardDetails> findEntityCardDetails;

    /**
     * Gets the value of the findEntityCardDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the findEntityCardDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFindEntityCardDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FindEntityCardDetails }
     * 
     * 
     */
    public List<FindEntityCardDetails> getFindEntityCardDetails() {
        if (findEntityCardDetails == null) {
            findEntityCardDetails = new ArrayList<FindEntityCardDetails>();
        }
        return this.findEntityCardDetails;
    }

}
