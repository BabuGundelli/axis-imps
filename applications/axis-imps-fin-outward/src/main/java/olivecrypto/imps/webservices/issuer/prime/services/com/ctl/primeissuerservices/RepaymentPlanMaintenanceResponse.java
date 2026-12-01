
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
 *         &lt;element name="RepaymentPlanMaintenanceResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RepaymentPlanMaintenanceResponse" minOccurs="0"/>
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
    "repaymentPlanMaintenanceResult"
})
@XmlRootElement(name = "RepaymentPlanMaintenanceResponse")
public class RepaymentPlanMaintenanceResponse {

    @XmlElement(name = "RepaymentPlanMaintenanceResult")
    protected RepaymentPlanMaintenanceResponse2 repaymentPlanMaintenanceResult;

    /**
     * Gets the value of the repaymentPlanMaintenanceResult property.
     * 
     * @return
     *     possible object is
     *     {@link RepaymentPlanMaintenanceResponse2 }
     *     
     */
    public RepaymentPlanMaintenanceResponse2 getRepaymentPlanMaintenanceResult() {
        return repaymentPlanMaintenanceResult;
    }

    /**
     * Sets the value of the repaymentPlanMaintenanceResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link RepaymentPlanMaintenanceResponse2 }
     *     
     */
    public void setRepaymentPlanMaintenanceResult(RepaymentPlanMaintenanceResponse2 value) {
        this.repaymentPlanMaintenanceResult = value;
    }

}
