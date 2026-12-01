
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AcquireTicketResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AcquireTicketResponse" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "acquireTicketResult"
})
@XmlRootElement(name = "AcquireTicketResponse")
public class AcquireTicketResponse {

    @XmlElement(name = "AcquireTicketResult")
    protected AcquireTicketResponse2 acquireTicketResult;

    /**
     * Gets the value of the acquireTicketResult property.
     * 
     * @return
     *     possible object is
     *     {@link AcquireTicketResponse2 }
     *     
     */
    public AcquireTicketResponse2 getAcquireTicketResult() {
        return acquireTicketResult;
    }

    /**
     * Sets the value of the acquireTicketResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link AcquireTicketResponse2 }
     *     
     */
    public void setAcquireTicketResult(AcquireTicketResponse2 value) {
        this.acquireTicketResult = value;
    }

}
