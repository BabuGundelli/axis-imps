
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
 *         &lt;element name="GetCardSecurityDataResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GetCardSecurityDataResponse" minOccurs="0"/>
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
    "getCardSecurityDataResult"
})
@XmlRootElement(name = "GetCardSecurityDataResponse")
public class GetCardSecurityDataResponse {

    @XmlElement(name = "GetCardSecurityDataResult")
    protected GetCardSecurityDataResponse2 getCardSecurityDataResult;

    /**
     * Gets the value of the getCardSecurityDataResult property.
     * 
     * @return
     *     possible object is
     *     {@link GetCardSecurityDataResponse2 }
     *     
     */
    public GetCardSecurityDataResponse2 getGetCardSecurityDataResult() {
        return getCardSecurityDataResult;
    }

    /**
     * Sets the value of the getCardSecurityDataResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetCardSecurityDataResponse2 }
     *     
     */
    public void setGetCardSecurityDataResult(GetCardSecurityDataResponse2 value) {
        this.getCardSecurityDataResult = value;
    }

}
