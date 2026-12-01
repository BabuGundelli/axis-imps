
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
 *         &lt;element name="DebitOrderUpdateResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DebitOrderUpdateResponse" minOccurs="0"/>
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
    "debitOrderUpdateResult"
})
@XmlRootElement(name = "DebitOrderUpdateResponse")
public class DebitOrderUpdateResponse {

    @XmlElement(name = "DebitOrderUpdateResult")
    protected DebitOrderUpdateResponse2 debitOrderUpdateResult;

    /**
     * Gets the value of the debitOrderUpdateResult property.
     * 
     * @return
     *     possible object is
     *     {@link DebitOrderUpdateResponse2 }
     *     
     */
    public DebitOrderUpdateResponse2 getDebitOrderUpdateResult() {
        return debitOrderUpdateResult;
    }

    /**
     * Sets the value of the debitOrderUpdateResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link DebitOrderUpdateResponse2 }
     *     
     */
    public void setDebitOrderUpdateResult(DebitOrderUpdateResponse2 value) {
        this.debitOrderUpdateResult = value;
    }

}
