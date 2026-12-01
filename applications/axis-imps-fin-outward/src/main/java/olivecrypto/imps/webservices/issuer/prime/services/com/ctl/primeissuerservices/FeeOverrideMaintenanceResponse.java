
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
 *         &lt;element name="FeeOverrideMaintenanceResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}FeeOverrideMaintenanceResponse" minOccurs="0"/>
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
    "feeOverrideMaintenanceResult"
})
@XmlRootElement(name = "FeeOverrideMaintenanceResponse")
public class FeeOverrideMaintenanceResponse {

    @XmlElement(name = "FeeOverrideMaintenanceResult")
    protected FeeOverrideMaintenanceResponse2 feeOverrideMaintenanceResult;

    /**
     * Gets the value of the feeOverrideMaintenanceResult property.
     * 
     * @return
     *     possible object is
     *     {@link FeeOverrideMaintenanceResponse2 }
     *     
     */
    public FeeOverrideMaintenanceResponse2 getFeeOverrideMaintenanceResult() {
        return feeOverrideMaintenanceResult;
    }

    /**
     * Sets the value of the feeOverrideMaintenanceResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link FeeOverrideMaintenanceResponse2 }
     *     
     */
    public void setFeeOverrideMaintenanceResult(FeeOverrideMaintenanceResponse2 value) {
        this.feeOverrideMaintenanceResult = value;
    }

}
