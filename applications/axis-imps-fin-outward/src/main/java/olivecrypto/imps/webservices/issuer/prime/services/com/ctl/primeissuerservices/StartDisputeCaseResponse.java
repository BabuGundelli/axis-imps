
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
 *         &lt;element name="StartDisputeCaseResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}StartDisputeCaseResponse" minOccurs="0"/>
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
    "startDisputeCaseResult"
})
@XmlRootElement(name = "StartDisputeCaseResponse")
public class StartDisputeCaseResponse {

    @XmlElement(name = "StartDisputeCaseResult")
    protected StartDisputeCaseResponse2 startDisputeCaseResult;

    /**
     * Gets the value of the startDisputeCaseResult property.
     * 
     * @return
     *     possible object is
     *     {@link StartDisputeCaseResponse2 }
     *     
     */
    public StartDisputeCaseResponse2 getStartDisputeCaseResult() {
        return startDisputeCaseResult;
    }

    /**
     * Sets the value of the startDisputeCaseResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link StartDisputeCaseResponse2 }
     *     
     */
    public void setStartDisputeCaseResult(StartDisputeCaseResponse2 value) {
        this.startDisputeCaseResult = value;
    }

}
