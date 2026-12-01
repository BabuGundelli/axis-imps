
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AccountDelinquencyResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AccountDelinquencyResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="AccountDelinquencyData" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAccountDelinquency" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AccountDelinquencyResponse", propOrder = {
    "accountDelinquencyData"
})
public class AccountDelinquencyResponse
    extends APIResponse
{

    @XmlElement(name = "AccountDelinquencyData")
    protected ArrayOfAccountDelinquency accountDelinquencyData;

    /**
     * Gets the value of the accountDelinquencyData property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAccountDelinquency }
     *     
     */
    public ArrayOfAccountDelinquency getAccountDelinquencyData() {
        return accountDelinquencyData;
    }

    /**
     * Sets the value of the accountDelinquencyData property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAccountDelinquency }
     *     
     */
    public void setAccountDelinquencyData(ArrayOfAccountDelinquency value) {
        this.accountDelinquencyData = value;
    }

}
