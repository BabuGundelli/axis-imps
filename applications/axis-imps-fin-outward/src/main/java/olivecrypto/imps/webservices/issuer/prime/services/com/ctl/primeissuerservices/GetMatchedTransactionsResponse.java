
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
 *         &lt;element name="GetMatchedTransactionsResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GetMatchedTransactionsResponse" minOccurs="0"/>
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
    "getMatchedTransactionsResult"
})
@XmlRootElement(name = "GetMatchedTransactionsResponse")
public class GetMatchedTransactionsResponse {

    @XmlElement(name = "GetMatchedTransactionsResult")
    protected GetMatchedTransactionsResponse2 getMatchedTransactionsResult;

    /**
     * Gets the value of the getMatchedTransactionsResult property.
     * 
     * @return
     *     possible object is
     *     {@link GetMatchedTransactionsResponse2 }
     *     
     */
    public GetMatchedTransactionsResponse2 getGetMatchedTransactionsResult() {
        return getMatchedTransactionsResult;
    }

    /**
     * Sets the value of the getMatchedTransactionsResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetMatchedTransactionsResponse2 }
     *     
     */
    public void setGetMatchedTransactionsResult(GetMatchedTransactionsResponse2 value) {
        this.getMatchedTransactionsResult = value;
    }

}
