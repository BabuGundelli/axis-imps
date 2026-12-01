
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
 *         &lt;element name="PostponeTransactionResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PostponeTransactionResponse" minOccurs="0"/>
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
    "postponeTransactionResult"
})
@XmlRootElement(name = "PostponeTransactionResponse")
public class PostponeTransactionResponse {

    @XmlElement(name = "PostponeTransactionResult")
    protected PostponeTransactionResponse2 postponeTransactionResult;

    /**
     * Gets the value of the postponeTransactionResult property.
     * 
     * @return
     *     possible object is
     *     {@link PostponeTransactionResponse2 }
     *     
     */
    public PostponeTransactionResponse2 getPostponeTransactionResult() {
        return postponeTransactionResult;
    }

    /**
     * Sets the value of the postponeTransactionResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link PostponeTransactionResponse2 }
     *     
     */
    public void setPostponeTransactionResult(PostponeTransactionResponse2 value) {
        this.postponeTransactionResult = value;
    }

}
