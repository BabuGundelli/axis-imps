
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfCardRange complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfCardRange">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CardRange" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CardRange" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfCardRange", propOrder = {
    "cardRange"
})
public class ArrayOfCardRange {

    @XmlElement(name = "CardRange", nillable = true)
    protected List<CardRange> cardRange;

    /**
     * Gets the value of the cardRange property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the cardRange property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCardRange().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CardRange }
     * 
     * 
     */
    public List<CardRange> getCardRange() {
        if (cardRange == null) {
            cardRange = new ArrayList<CardRange>();
        }
        return this.cardRange;
    }

}
