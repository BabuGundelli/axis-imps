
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
 *         &lt;element name="BankAccountMaintenanceResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}BankAccountMaintenanceResponse" minOccurs="0"/>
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
    "bankAccountMaintenanceResult"
})
@XmlRootElement(name = "BankAccountMaintenanceResponse")
public class BankAccountMaintenanceResponse {

    @XmlElement(name = "BankAccountMaintenanceResult")
    protected BankAccountMaintenanceResponse2 bankAccountMaintenanceResult;

    /**
     * Gets the value of the bankAccountMaintenanceResult property.
     * 
     * @return
     *     possible object is
     *     {@link BankAccountMaintenanceResponse2 }
     *     
     */
    public BankAccountMaintenanceResponse2 getBankAccountMaintenanceResult() {
        return bankAccountMaintenanceResult;
    }

    /**
     * Sets the value of the bankAccountMaintenanceResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link BankAccountMaintenanceResponse2 }
     *     
     */
    public void setBankAccountMaintenanceResult(BankAccountMaintenanceResponse2 value) {
        this.bankAccountMaintenanceResult = value;
    }

}
