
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
 *         &lt;element name="InstalmentAmortizationInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentAmortizationInquiryResponse" minOccurs="0"/>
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
    "instalmentAmortizationInquiryResult"
})
@XmlRootElement(name = "InstalmentAmortizationInquiryResponse")
public class InstalmentAmortizationInquiryResponse {

    @XmlElement(name = "InstalmentAmortizationInquiryResult")
    protected InstalmentAmortizationInquiryResponse2 instalmentAmortizationInquiryResult;

    /**
     * Gets the value of the instalmentAmortizationInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentAmortizationInquiryResponse2 }
     *     
     */
    public InstalmentAmortizationInquiryResponse2 getInstalmentAmortizationInquiryResult() {
        return instalmentAmortizationInquiryResult;
    }

    /**
     * Sets the value of the instalmentAmortizationInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentAmortizationInquiryResponse2 }
     *     
     */
    public void setInstalmentAmortizationInquiryResult(InstalmentAmortizationInquiryResponse2 value) {
        this.instalmentAmortizationInquiryResult = value;
    }

}
