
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
 *         &lt;element name="GetAdditionalEntityInfoResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GetAdditionalEntityInfoResponse" minOccurs="0"/>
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
    "getAdditionalEntityInfoResult"
})
@XmlRootElement(name = "GetAdditionalEntityInfoResponse")
public class GetAdditionalEntityInfoResponse {

    @XmlElement(name = "GetAdditionalEntityInfoResult")
    protected GetAdditionalEntityInfoResponse2 getAdditionalEntityInfoResult;

    /**
     * Gets the value of the getAdditionalEntityInfoResult property.
     * 
     * @return
     *     possible object is
     *     {@link GetAdditionalEntityInfoResponse2 }
     *     
     */
    public GetAdditionalEntityInfoResponse2 getGetAdditionalEntityInfoResult() {
        return getAdditionalEntityInfoResult;
    }

    /**
     * Sets the value of the getAdditionalEntityInfoResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetAdditionalEntityInfoResponse2 }
     *     
     */
    public void setGetAdditionalEntityInfoResult(GetAdditionalEntityInfoResponse2 value) {
        this.getAdditionalEntityInfoResult = value;
    }

}
