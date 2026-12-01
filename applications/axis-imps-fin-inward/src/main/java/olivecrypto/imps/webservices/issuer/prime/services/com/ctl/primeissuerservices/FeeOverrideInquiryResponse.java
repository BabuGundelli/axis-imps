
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
 *         &lt;element name="FeeOverrideInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}FeeOverrideInquiryResponse" minOccurs="0"/>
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
    "feeOverrideInquiryResult"
})
@XmlRootElement(name = "FeeOverrideInquiryResponse")
public class FeeOverrideInquiryResponse {

    @XmlElement(name = "FeeOverrideInquiryResult")
    protected FeeOverrideInquiryResponse2 feeOverrideInquiryResult;

    /**
     * Gets the value of the feeOverrideInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link FeeOverrideInquiryResponse2 }
     *     
     */
    public FeeOverrideInquiryResponse2 getFeeOverrideInquiryResult() {
        return feeOverrideInquiryResult;
    }

    /**
     * Sets the value of the feeOverrideInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link FeeOverrideInquiryResponse2 }
     *     
     */
    public void setFeeOverrideInquiryResult(FeeOverrideInquiryResponse2 value) {
        this.feeOverrideInquiryResult = value;
    }

}
