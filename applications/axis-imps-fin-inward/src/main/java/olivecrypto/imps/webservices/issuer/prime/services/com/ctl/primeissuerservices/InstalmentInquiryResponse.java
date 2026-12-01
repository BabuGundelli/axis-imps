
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
 *         &lt;element name="InstalmentInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentInquiryResponse" minOccurs="0"/>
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
    "instalmentInquiryResult"
})
@XmlRootElement(name = "InstalmentInquiryResponse")
public class InstalmentInquiryResponse {

    @XmlElement(name = "InstalmentInquiryResult")
    protected InstalmentInquiryResponse2 instalmentInquiryResult;

    /**
     * Gets the value of the instalmentInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentInquiryResponse2 }
     *     
     */
    public InstalmentInquiryResponse2 getInstalmentInquiryResult() {
        return instalmentInquiryResult;
    }

    /**
     * Sets the value of the instalmentInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentInquiryResponse2 }
     *     
     */
    public void setInstalmentInquiryResult(InstalmentInquiryResponse2 value) {
        this.instalmentInquiryResult = value;
    }

}
