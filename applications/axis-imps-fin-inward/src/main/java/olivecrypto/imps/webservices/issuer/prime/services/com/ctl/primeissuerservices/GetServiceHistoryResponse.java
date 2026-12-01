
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
 *         &lt;element name="GetServiceHistoryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GetServiceHistoryResponse" minOccurs="0"/>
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
    "getServiceHistoryResult"
})
@XmlRootElement(name = "GetServiceHistoryResponse")
public class GetServiceHistoryResponse {

    @XmlElement(name = "GetServiceHistoryResult")
    protected GetServiceHistoryResponse2 getServiceHistoryResult;

    /**
     * Gets the value of the getServiceHistoryResult property.
     * 
     * @return
     *     possible object is
     *     {@link GetServiceHistoryResponse2 }
     *     
     */
    public GetServiceHistoryResponse2 getGetServiceHistoryResult() {
        return getServiceHistoryResult;
    }

    /**
     * Sets the value of the getServiceHistoryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetServiceHistoryResponse2 }
     *     
     */
    public void setGetServiceHistoryResult(GetServiceHistoryResponse2 value) {
        this.getServiceHistoryResult = value;
    }

}
