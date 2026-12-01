
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ServiceRequestResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ServiceRequestResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="SimulateCloseAccount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}SimulateCloseAccountDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ServiceRequestResponse", propOrder = {
    "simulateCloseAccount"
})
public class ServiceRequestResponse2
    extends APIResponse
{

    @XmlElement(name = "SimulateCloseAccount")
    protected SimulateCloseAccountDetails simulateCloseAccount;

    /**
     * Gets the value of the simulateCloseAccount property.
     * 
     * @return
     *     possible object is
     *     {@link SimulateCloseAccountDetails }
     *     
     */
    public SimulateCloseAccountDetails getSimulateCloseAccount() {
        return simulateCloseAccount;
    }

    /**
     * Sets the value of the simulateCloseAccount property.
     * 
     * @param value
     *     allowed object is
     *     {@link SimulateCloseAccountDetails }
     *     
     */
    public void setSimulateCloseAccount(SimulateCloseAccountDetails value) {
        this.simulateCloseAccount = value;
    }

}
