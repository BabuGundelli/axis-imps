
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
 *         &lt;element name="GetCardTokenAuthenticationValueResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GetCardTokenAuthentValueResponse" minOccurs="0"/>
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
    "getCardTokenAuthenticationValueResult"
})
@XmlRootElement(name = "GetCardTokenAuthenticationValueResponse")
public class GetCardTokenAuthenticationValueResponse {

    @XmlElement(name = "GetCardTokenAuthenticationValueResult")
    protected GetCardTokenAuthentValueResponse getCardTokenAuthenticationValueResult;

    /**
     * Gets the value of the getCardTokenAuthenticationValueResult property.
     * 
     * @return
     *     possible object is
     *     {@link GetCardTokenAuthentValueResponse }
     *     
     */
    public GetCardTokenAuthentValueResponse getGetCardTokenAuthenticationValueResult() {
        return getCardTokenAuthenticationValueResult;
    }

    /**
     * Sets the value of the getCardTokenAuthenticationValueResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetCardTokenAuthentValueResponse }
     *     
     */
    public void setGetCardTokenAuthenticationValueResult(GetCardTokenAuthentValueResponse value) {
        this.getCardTokenAuthenticationValueResult = value;
    }

}
