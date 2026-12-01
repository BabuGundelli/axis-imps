
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentPlanMaintenanceResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentPlanMaintenanceResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="InstalmentPlanSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentPlanMaintenanceResponse", propOrder = {
    "instalmentPlanSerno"
})
public class InstalmentPlanMaintenanceResponse2
    extends APIResponse
{

    @XmlElement(name = "InstalmentPlanSerno")
    protected long instalmentPlanSerno;

    /**
     * Gets the value of the instalmentPlanSerno property.
     * 
     */
    public long getInstalmentPlanSerno() {
        return instalmentPlanSerno;
    }

    /**
     * Sets the value of the instalmentPlanSerno property.
     * 
     */
    public void setInstalmentPlanSerno(long value) {
        this.instalmentPlanSerno = value;
    }

}
