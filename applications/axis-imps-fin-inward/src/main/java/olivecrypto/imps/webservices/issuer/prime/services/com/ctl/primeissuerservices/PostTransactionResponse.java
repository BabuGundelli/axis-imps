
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
 *         &lt;element name="PostTransactionResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PostTransactionResponse" minOccurs="0"/>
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
    "postTransactionResult"
})
@XmlRootElement(name = "PostTransactionResponse")
public class PostTransactionResponse {

    @XmlElement(name = "PostTransactionResult")
    protected PostTransactionResponse2 postTransactionResult;

    /**
     * Gets the value of the postTransactionResult property.
     * 
     * @return
     *     possible object is
     *     {@link PostTransactionResponse2 }
     *     
     */
    public PostTransactionResponse2 getPostTransactionResult() {
        return postTransactionResult;
    }

    /**
     * Sets the value of the postTransactionResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link PostTransactionResponse2 }
     *     
     */
    public void setPostTransactionResult(PostTransactionResponse2 value) {
        this.postTransactionResult = value;
    }

}
