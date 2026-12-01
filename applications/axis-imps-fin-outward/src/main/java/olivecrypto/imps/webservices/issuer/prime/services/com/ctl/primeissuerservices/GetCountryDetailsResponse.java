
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
 *         &lt;element name="GetCountryDetailsResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GetCountryDetailsResponse" minOccurs="0"/>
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
    "getCountryDetailsResult"
})
@XmlRootElement(name = "GetCountryDetailsResponse")
public class GetCountryDetailsResponse {

    @XmlElement(name = "GetCountryDetailsResult")
    protected GetCountryDetailsResponse2 getCountryDetailsResult;

    /**
     * Gets the value of the getCountryDetailsResult property.
     * 
     * @return
     *     possible object is
     *     {@link GetCountryDetailsResponse2 }
     *     
     */
    public GetCountryDetailsResponse2 getGetCountryDetailsResult() {
        return getCountryDetailsResult;
    }

    /**
     * Sets the value of the getCountryDetailsResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetCountryDetailsResponse2 }
     *     
     */
    public void setGetCountryDetailsResult(GetCountryDetailsResponse2 value) {
        this.getCountryDetailsResult = value;
    }

}
