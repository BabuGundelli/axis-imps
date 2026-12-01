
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
 *         &lt;element name="APIPingResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIPingResponse" minOccurs="0"/>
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
    "apiPingResult"
})
@XmlRootElement(name = "APIPingResponse")
public class APIPingResponse {

    @XmlElement(name = "APIPingResult")
    protected APIPingResponse2 apiPingResult;

    /**
     * Gets the value of the apiPingResult property.
     * 
     * @return
     *     possible object is
     *     {@link APIPingResponse2 }
     *     
     */
    public APIPingResponse2 getAPIPingResult() {
        return apiPingResult;
    }

    /**
     * Sets the value of the apiPingResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link APIPingResponse2 }
     *     
     */
    public void setAPIPingResult(APIPingResponse2 value) {
        this.apiPingResult = value;
    }

}
