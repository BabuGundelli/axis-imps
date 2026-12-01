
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
 *         &lt;element name="SetTermsInformationResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}SetTermsInformationResponse" minOccurs="0"/>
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
    "setTermsInformationResult"
})
@XmlRootElement(name = "SetTermsInformationResponse")
public class SetTermsInformationResponse {

    @XmlElement(name = "SetTermsInformationResult")
    protected SetTermsInformationResponse2 setTermsInformationResult;

    /**
     * Gets the value of the setTermsInformationResult property.
     * 
     * @return
     *     possible object is
     *     {@link SetTermsInformationResponse2 }
     *     
     */
    public SetTermsInformationResponse2 getSetTermsInformationResult() {
        return setTermsInformationResult;
    }

    /**
     * Sets the value of the setTermsInformationResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link SetTermsInformationResponse2 }
     *     
     */
    public void setSetTermsInformationResult(SetTermsInformationResponse2 value) {
        this.setTermsInformationResult = value;
    }

}
