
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
 *         &lt;element name="MoveAccountToCustomerResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}MoveAccountToCustomerResponse" minOccurs="0"/>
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
    "moveAccountToCustomerResult"
})
@XmlRootElement(name = "MoveAccountToCustomerResponse")
public class MoveAccountToCustomerResponse {

    @XmlElement(name = "MoveAccountToCustomerResult")
    protected MoveAccountToCustomerResponse2 moveAccountToCustomerResult;

    /**
     * Gets the value of the moveAccountToCustomerResult property.
     * 
     * @return
     *     possible object is
     *     {@link MoveAccountToCustomerResponse2 }
     *     
     */
    public MoveAccountToCustomerResponse2 getMoveAccountToCustomerResult() {
        return moveAccountToCustomerResult;
    }

    /**
     * Sets the value of the moveAccountToCustomerResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link MoveAccountToCustomerResponse2 }
     *     
     */
    public void setMoveAccountToCustomerResult(MoveAccountToCustomerResponse2 value) {
        this.moveAccountToCustomerResult = value;
    }

}
