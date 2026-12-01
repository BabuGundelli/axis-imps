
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
 *         &lt;element name="AcquireOTPResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AcquireOTPResponse" minOccurs="0"/>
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
    "acquireOTPResult"
})
@XmlRootElement(name = "AcquireOTPResponse")
public class AcquireOTPResponse {

    @XmlElement(name = "AcquireOTPResult")
    protected AcquireOTPResponse2 acquireOTPResult;

    /**
     * Gets the value of the acquireOTPResult property.
     * 
     * @return
     *     possible object is
     *     {@link AcquireOTPResponse2 }
     *     
     */
    public AcquireOTPResponse2 getAcquireOTPResult() {
        return acquireOTPResult;
    }

    /**
     * Sets the value of the acquireOTPResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link AcquireOTPResponse2 }
     *     
     */
    public void setAcquireOTPResult(AcquireOTPResponse2 value) {
        this.acquireOTPResult = value;
    }

}
