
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
 *         &lt;element name="RetrieveMemosResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RetrieveMemosResponse" minOccurs="0"/>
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
    "retrieveMemosResult"
})
@XmlRootElement(name = "RetrieveMemosResponse")
public class RetrieveMemosResponse {

    @XmlElement(name = "RetrieveMemosResult")
    protected RetrieveMemosResponse2 retrieveMemosResult;

    /**
     * Gets the value of the retrieveMemosResult property.
     * 
     * @return
     *     possible object is
     *     {@link RetrieveMemosResponse2 }
     *     
     */
    public RetrieveMemosResponse2 getRetrieveMemosResult() {
        return retrieveMemosResult;
    }

    /**
     * Sets the value of the retrieveMemosResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link RetrieveMemosResponse2 }
     *     
     */
    public void setRetrieveMemosResult(RetrieveMemosResponse2 value) {
        this.retrieveMemosResult = value;
    }

}
