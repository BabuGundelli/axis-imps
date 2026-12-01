
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ExtensionFieldMaintenanceResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ExtensionFieldMaintenanceResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="ExtensionMaintenanceResultData" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionMaintenanceResult" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ExtensionFieldMaintenanceResponse", propOrder = {
    "extensionMaintenanceResultData"
})
public class ExtensionFieldMaintenanceResponse2
    extends APIResponse
{

    @XmlElement(name = "ExtensionMaintenanceResultData")
    protected ArrayOfExtensionMaintenanceResult extensionMaintenanceResultData;

    /**
     * Gets the value of the extensionMaintenanceResultData property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfExtensionMaintenanceResult }
     *     
     */
    public ArrayOfExtensionMaintenanceResult getExtensionMaintenanceResultData() {
        return extensionMaintenanceResultData;
    }

    /**
     * Sets the value of the extensionMaintenanceResultData property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfExtensionMaintenanceResult }
     *     
     */
    public void setExtensionMaintenanceResultData(ArrayOfExtensionMaintenanceResult value) {
        this.extensionMaintenanceResultData = value;
    }

}
