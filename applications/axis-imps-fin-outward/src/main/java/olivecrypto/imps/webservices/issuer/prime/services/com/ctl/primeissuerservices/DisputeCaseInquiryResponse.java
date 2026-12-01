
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
 *         &lt;element name="DisputeCaseInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DisputeCaseResponse" minOccurs="0"/>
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
    "disputeCaseInquiryResult"
})
@XmlRootElement(name = "DisputeCaseInquiryResponse")
public class DisputeCaseInquiryResponse {

    @XmlElement(name = "DisputeCaseInquiryResult")
    protected DisputeCaseResponse disputeCaseInquiryResult;

    /**
     * Gets the value of the disputeCaseInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link DisputeCaseResponse }
     *     
     */
    public DisputeCaseResponse getDisputeCaseInquiryResult() {
        return disputeCaseInquiryResult;
    }

    /**
     * Sets the value of the disputeCaseInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link DisputeCaseResponse }
     *     
     */
    public void setDisputeCaseInquiryResult(DisputeCaseResponse value) {
        this.disputeCaseInquiryResult = value;
    }

}
