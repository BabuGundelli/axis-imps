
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
 *         &lt;element name="InstalmentActionsResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentActionsResponse" minOccurs="0"/>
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
    "instalmentActionsResult"
})
@XmlRootElement(name = "InstalmentActionsResponse")
public class InstalmentActionsResponse {

    @XmlElement(name = "InstalmentActionsResult")
    protected InstalmentActionsResponse2 instalmentActionsResult;

    /**
     * Gets the value of the instalmentActionsResult property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentActionsResponse2 }
     *     
     */
    public InstalmentActionsResponse2 getInstalmentActionsResult() {
        return instalmentActionsResult;
    }

    /**
     * Sets the value of the instalmentActionsResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentActionsResponse2 }
     *     
     */
    public void setInstalmentActionsResult(InstalmentActionsResponse2 value) {
        this.instalmentActionsResult = value;
    }

}
