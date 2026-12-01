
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
 *         &lt;element name="StatementsListResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}StatementsListResponse" minOccurs="0"/>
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
    "statementsListResult"
})
@XmlRootElement(name = "StatementsListResponse")
public class StatementsListResponse {

    @XmlElement(name = "StatementsListResult")
    protected StatementsListResponse2 statementsListResult;

    /**
     * Gets the value of the statementsListResult property.
     * 
     * @return
     *     possible object is
     *     {@link StatementsListResponse2 }
     *     
     */
    public StatementsListResponse2 getStatementsListResult() {
        return statementsListResult;
    }

    /**
     * Sets the value of the statementsListResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link StatementsListResponse2 }
     *     
     */
    public void setStatementsListResult(StatementsListResponse2 value) {
        this.statementsListResult = value;
    }

}
