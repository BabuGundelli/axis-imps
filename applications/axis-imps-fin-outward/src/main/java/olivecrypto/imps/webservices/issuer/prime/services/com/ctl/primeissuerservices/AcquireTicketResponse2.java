
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AcquireTicketResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AcquireTicketResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="Ticket" type="{http://www.w3.org/2001/XMLSchema}base64Binary" minOccurs="0"/>
 *         &lt;element name="InstitutionID" type="{http://www.w3.org/2001/XMLSchema}short"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AcquireTicketResponse", propOrder = {
    "ticket",
    "institutionID"
})
public class AcquireTicketResponse2
    extends APIResponse
{

    @XmlElement(name = "Ticket")
    protected byte[] ticket;
    @XmlElement(name = "InstitutionID")
    protected short institutionID;

    /**
     * Gets the value of the ticket property.
     * 
     * @return
     *     possible object is
     *     byte[]
     */
    public byte[] getTicket() {
        return ticket;
    }

    /**
     * Sets the value of the ticket property.
     * 
     * @param value
     *     allowed object is
     *     byte[]
     */
    public void setTicket(byte[] value) {
        this.ticket = value;
    }

    /**
     * Gets the value of the institutionID property.
     * 
     */
    public short getInstitutionID() {
        return institutionID;
    }

    /**
     * Sets the value of the institutionID property.
     * 
     */
    public void setInstitutionID(short value) {
        this.institutionID = value;
    }

}
