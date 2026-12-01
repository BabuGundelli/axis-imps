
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
 *         &lt;element name="ExecutionTrackingResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ExecutionTrackingResponse" minOccurs="0"/>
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
    "executionTrackingResult"
})
@XmlRootElement(name = "ExecutionTrackingResponse")
public class ExecutionTrackingResponse {

    @XmlElement(name = "ExecutionTrackingResult")
    protected ExecutionTrackingResponse2 executionTrackingResult;

    /**
     * Gets the value of the executionTrackingResult property.
     * 
     * @return
     *     possible object is
     *     {@link ExecutionTrackingResponse2 }
     *     
     */
    public ExecutionTrackingResponse2 getExecutionTrackingResult() {
        return executionTrackingResult;
    }

    /**
     * Sets the value of the executionTrackingResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ExecutionTrackingResponse2 }
     *     
     */
    public void setExecutionTrackingResult(ExecutionTrackingResponse2 value) {
        this.executionTrackingResult = value;
    }

}
