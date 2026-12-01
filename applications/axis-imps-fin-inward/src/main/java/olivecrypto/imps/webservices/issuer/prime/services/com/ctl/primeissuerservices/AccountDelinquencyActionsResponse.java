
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
 *         &lt;element name="AccountDelinquencyActionsResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DelinquencyActionsResponse" minOccurs="0"/>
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
    "accountDelinquencyActionsResult"
})
@XmlRootElement(name = "AccountDelinquencyActionsResponse")
public class AccountDelinquencyActionsResponse {

    @XmlElement(name = "AccountDelinquencyActionsResult")
    protected DelinquencyActionsResponse accountDelinquencyActionsResult;

    /**
     * Gets the value of the accountDelinquencyActionsResult property.
     * 
     * @return
     *     possible object is
     *     {@link DelinquencyActionsResponse }
     *     
     */
    public DelinquencyActionsResponse getAccountDelinquencyActionsResult() {
        return accountDelinquencyActionsResult;
    }

    /**
     * Sets the value of the accountDelinquencyActionsResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link DelinquencyActionsResponse }
     *     
     */
    public void setAccountDelinquencyActionsResult(DelinquencyActionsResponse value) {
        this.accountDelinquencyActionsResult = value;
    }

}
