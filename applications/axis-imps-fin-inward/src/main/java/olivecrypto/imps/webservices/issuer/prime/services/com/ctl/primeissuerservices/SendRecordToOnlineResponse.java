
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
 *         &lt;element name="SendRecordToOnlineResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}SendRecordToOnlineResponse" minOccurs="0"/>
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
    "sendRecordToOnlineResult"
})
@XmlRootElement(name = "SendRecordToOnlineResponse")
public class SendRecordToOnlineResponse {

    @XmlElement(name = "SendRecordToOnlineResult")
    protected SendRecordToOnlineResponse2 sendRecordToOnlineResult;

    /**
     * Gets the value of the sendRecordToOnlineResult property.
     * 
     * @return
     *     possible object is
     *     {@link SendRecordToOnlineResponse2 }
     *     
     */
    public SendRecordToOnlineResponse2 getSendRecordToOnlineResult() {
        return sendRecordToOnlineResult;
    }

    /**
     * Sets the value of the sendRecordToOnlineResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link SendRecordToOnlineResponse2 }
     *     
     */
    public void setSendRecordToOnlineResult(SendRecordToOnlineResponse2 value) {
        this.sendRecordToOnlineResult = value;
    }

}
