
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
 *         &lt;element name="RepaymentPlanInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RepaymentPlanInquiryResponse" minOccurs="0"/>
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
    "repaymentPlanInquiryResult"
})
@XmlRootElement(name = "RepaymentPlanInquiryResponse")
public class RepaymentPlanInquiryResponse {

    @XmlElement(name = "RepaymentPlanInquiryResult")
    protected RepaymentPlanInquiryResponse2 repaymentPlanInquiryResult;

    /**
     * Gets the value of the repaymentPlanInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link RepaymentPlanInquiryResponse2 }
     *     
     */
    public RepaymentPlanInquiryResponse2 getRepaymentPlanInquiryResult() {
        return repaymentPlanInquiryResult;
    }

    /**
     * Sets the value of the repaymentPlanInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link RepaymentPlanInquiryResponse2 }
     *     
     */
    public void setRepaymentPlanInquiryResult(RepaymentPlanInquiryResponse2 value) {
        this.repaymentPlanInquiryResult = value;
    }

}
