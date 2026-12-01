
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for UpdateStatusAction complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="UpdateStatusAction">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="NewValue" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CardTokenMaintenanceStatus"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "UpdateStatusAction", propOrder = {
    "newValue"
})
public class UpdateStatusAction {

    @XmlElement(name = "NewValue", required = true)
    @XmlSchemaType(name = "string")
    protected CardTokenMaintenanceStatus newValue;

    /**
     * Gets the value of the newValue property.
     * 
     * @return
     *     possible object is
     *     {@link CardTokenMaintenanceStatus }
     *     
     */
    public CardTokenMaintenanceStatus getNewValue() {
        return newValue;
    }

    /**
     * Sets the value of the newValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link CardTokenMaintenanceStatus }
     *     
     */
    public void setNewValue(CardTokenMaintenanceStatus value) {
        this.newValue = value;
    }

}
