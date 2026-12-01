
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
 *         &lt;element name="AdditionalAgreementsInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalAgreementsInquiryResponse" minOccurs="0"/>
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
    "additionalAgreementsInquiryResult"
})
@XmlRootElement(name = "AdditionalAgreementsInquiryResponse")
public class AdditionalAgreementsInquiryResponse {

    @XmlElement(name = "AdditionalAgreementsInquiryResult")
    protected AdditionalAgreementsInquiryResponse2 additionalAgreementsInquiryResult;

    /**
     * Gets the value of the additionalAgreementsInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalAgreementsInquiryResponse2 }
     *     
     */
    public AdditionalAgreementsInquiryResponse2 getAdditionalAgreementsInquiryResult() {
        return additionalAgreementsInquiryResult;
    }

    /**
     * Sets the value of the additionalAgreementsInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalAgreementsInquiryResponse2 }
     *     
     */
    public void setAdditionalAgreementsInquiryResult(AdditionalAgreementsInquiryResponse2 value) {
        this.additionalAgreementsInquiryResult = value;
    }

}
