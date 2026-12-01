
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
 *         &lt;element name="ConvertBalanceToInstalmentResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ConvertBalanceToInstalmentResponse" minOccurs="0"/>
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
    "convertBalanceToInstalmentResult"
})
@XmlRootElement(name = "ConvertBalanceToInstalmentResponse")
public class ConvertBalanceToInstalmentResponse {

    @XmlElement(name = "ConvertBalanceToInstalmentResult")
    protected ConvertBalanceToInstalmentResponse2 convertBalanceToInstalmentResult;

    /**
     * Gets the value of the convertBalanceToInstalmentResult property.
     * 
     * @return
     *     possible object is
     *     {@link ConvertBalanceToInstalmentResponse2 }
     *     
     */
    public ConvertBalanceToInstalmentResponse2 getConvertBalanceToInstalmentResult() {
        return convertBalanceToInstalmentResult;
    }

    /**
     * Sets the value of the convertBalanceToInstalmentResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ConvertBalanceToInstalmentResponse2 }
     *     
     */
    public void setConvertBalanceToInstalmentResult(ConvertBalanceToInstalmentResponse2 value) {
        this.convertBalanceToInstalmentResult = value;
    }

}
