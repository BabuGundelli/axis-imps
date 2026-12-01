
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
 *         &lt;element name="InstalmentPlanInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentPlanResponse" minOccurs="0"/>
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
    "instalmentPlanInquiryResult"
})
@XmlRootElement(name = "InstalmentPlanInquiryResponse")
public class InstalmentPlanInquiryResponse {

    @XmlElement(name = "InstalmentPlanInquiryResult")
    protected InstalmentPlanResponse instalmentPlanInquiryResult;

    /**
     * Gets the value of the instalmentPlanInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentPlanResponse }
     *     
     */
    public InstalmentPlanResponse getInstalmentPlanInquiryResult() {
        return instalmentPlanInquiryResult;
    }

    /**
     * Sets the value of the instalmentPlanInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentPlanResponse }
     *     
     */
    public void setInstalmentPlanInquiryResult(InstalmentPlanResponse value) {
        this.instalmentPlanInquiryResult = value;
    }

}
