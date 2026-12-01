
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
 *         &lt;element name="GetPostCodesResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GetPostCodesResponse" minOccurs="0"/>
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
    "getPostCodesResult"
})
@XmlRootElement(name = "GetPostCodesResponse")
public class GetPostCodesResponse {

    @XmlElement(name = "GetPostCodesResult")
    protected GetPostCodesResponse2 getPostCodesResult;

    /**
     * Gets the value of the getPostCodesResult property.
     * 
     * @return
     *     possible object is
     *     {@link GetPostCodesResponse2 }
     *     
     */
    public GetPostCodesResponse2 getGetPostCodesResult() {
        return getPostCodesResult;
    }

    /**
     * Sets the value of the getPostCodesResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetPostCodesResponse2 }
     *     
     */
    public void setGetPostCodesResult(GetPostCodesResponse2 value) {
        this.getPostCodesResult = value;
    }

}
