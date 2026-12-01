
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfMessagePart complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfMessagePart">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="MessagePart" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}MessagePart" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfMessagePart", propOrder = {
    "messagePart"
})
public class ArrayOfMessagePart {

    @XmlElement(name = "MessagePart", nillable = true)
    protected List<MessagePart> messagePart;

    /**
     * Gets the value of the messagePart property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the messagePart property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMessagePart().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link MessagePart }
     * 
     * 
     */
    public List<MessagePart> getMessagePart() {
        if (messagePart == null) {
            messagePart = new ArrayList<MessagePart>();
        }
        return this.messagePart;
    }

}
