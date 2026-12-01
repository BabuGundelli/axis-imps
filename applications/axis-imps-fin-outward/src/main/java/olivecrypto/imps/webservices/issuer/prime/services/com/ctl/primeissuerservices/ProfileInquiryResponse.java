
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
 *         &lt;element name="ProfileInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ProfileInquiryResponse" minOccurs="0"/>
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
    "profileInquiryResult"
})
@XmlRootElement(name = "ProfileInquiryResponse")
public class ProfileInquiryResponse {

    @XmlElement(name = "ProfileInquiryResult")
    protected ProfileInquiryResponse2 profileInquiryResult;

    /**
     * Gets the value of the profileInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link ProfileInquiryResponse2 }
     *     
     */
    public ProfileInquiryResponse2 getProfileInquiryResult() {
        return profileInquiryResult;
    }

    /**
     * Sets the value of the profileInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ProfileInquiryResponse2 }
     *     
     */
    public void setProfileInquiryResult(ProfileInquiryResponse2 value) {
        this.profileInquiryResult = value;
    }

}
