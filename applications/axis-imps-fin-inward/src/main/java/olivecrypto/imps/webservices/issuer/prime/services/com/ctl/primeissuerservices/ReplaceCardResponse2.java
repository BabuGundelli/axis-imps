
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ReplaceCardResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ReplaceCardResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="NewCardSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="NewCardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ReplaceCardResponse", propOrder = {
    "newCardSerno",
    "newCardNumber"
})
public class ReplaceCardResponse2
    extends APIResponse
{

    @XmlElement(name = "NewCardSerno")
    protected long newCardSerno;
    @XmlElement(name = "NewCardNumber")
    protected String newCardNumber;

    /**
     * Gets the value of the newCardSerno property.
     * 
     */
    public long getNewCardSerno() {
        return newCardSerno;
    }

    /**
     * Sets the value of the newCardSerno property.
     * 
     */
    public void setNewCardSerno(long value) {
        this.newCardSerno = value;
    }

    /**
     * Gets the value of the newCardNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewCardNumber() {
        return newCardNumber;
    }

    /**
     * Sets the value of the newCardNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewCardNumber(String value) {
        this.newCardNumber = value;
    }

}
