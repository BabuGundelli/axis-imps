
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
 *         &lt;element name="MemoMaintenanceResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}MemoMaintenanceResponse" minOccurs="0"/>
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
    "memoMaintenanceResult"
})
@XmlRootElement(name = "MemoMaintenanceResponse")
public class MemoMaintenanceResponse {

    @XmlElement(name = "MemoMaintenanceResult")
    protected MemoMaintenanceResponse2 memoMaintenanceResult;

    /**
     * Gets the value of the memoMaintenanceResult property.
     * 
     * @return
     *     possible object is
     *     {@link MemoMaintenanceResponse2 }
     *     
     */
    public MemoMaintenanceResponse2 getMemoMaintenanceResult() {
        return memoMaintenanceResult;
    }

    /**
     * Sets the value of the memoMaintenanceResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link MemoMaintenanceResponse2 }
     *     
     */
    public void setMemoMaintenanceResult(MemoMaintenanceResponse2 value) {
        this.memoMaintenanceResult = value;
    }

}
