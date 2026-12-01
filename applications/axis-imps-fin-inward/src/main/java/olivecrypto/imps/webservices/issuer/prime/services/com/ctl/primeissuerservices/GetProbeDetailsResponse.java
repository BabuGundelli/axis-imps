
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
 *         &lt;element name="GetProbeDetailsResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GetProbeDetailsResponse" minOccurs="0"/>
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
    "getProbeDetailsResult"
})
@XmlRootElement(name = "GetProbeDetailsResponse")
public class GetProbeDetailsResponse {

    @XmlElement(name = "GetProbeDetailsResult")
    protected GetProbeDetailsResponse2 getProbeDetailsResult;

    /**
     * Gets the value of the getProbeDetailsResult property.
     * 
     * @return
     *     possible object is
     *     {@link GetProbeDetailsResponse2 }
     *     
     */
    public GetProbeDetailsResponse2 getGetProbeDetailsResult() {
        return getProbeDetailsResult;
    }

    /**
     * Sets the value of the getProbeDetailsResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetProbeDetailsResponse2 }
     *     
     */
    public void setGetProbeDetailsResult(GetProbeDetailsResponse2 value) {
        this.getProbeDetailsResult = value;
    }

}
