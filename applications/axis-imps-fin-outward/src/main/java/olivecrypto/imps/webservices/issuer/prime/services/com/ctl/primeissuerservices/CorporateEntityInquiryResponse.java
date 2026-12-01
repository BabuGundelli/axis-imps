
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
 *         &lt;element name="CorporateEntityInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CorporateEntityInquiryResponse" minOccurs="0"/>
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
    "corporateEntityInquiryResult"
})
@XmlRootElement(name = "CorporateEntityInquiryResponse")
public class CorporateEntityInquiryResponse {

    @XmlElement(name = "CorporateEntityInquiryResult")
    protected CorporateEntityInquiryResponse2 corporateEntityInquiryResult;

    /**
     * Gets the value of the corporateEntityInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link CorporateEntityInquiryResponse2 }
     *     
     */
    public CorporateEntityInquiryResponse2 getCorporateEntityInquiryResult() {
        return corporateEntityInquiryResult;
    }

    /**
     * Sets the value of the corporateEntityInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link CorporateEntityInquiryResponse2 }
     *     
     */
    public void setCorporateEntityInquiryResult(CorporateEntityInquiryResponse2 value) {
        this.corporateEntityInquiryResult = value;
    }

}
