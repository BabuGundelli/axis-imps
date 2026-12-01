
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RepaymentPlanInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RepaymentPlanInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="RepaymentPlans" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfRepaymentPlan" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RepaymentPlanInquiryResponse", propOrder = {
    "repaymentPlans"
})
public class RepaymentPlanInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "RepaymentPlans")
    protected ArrayOfRepaymentPlan repaymentPlans;

    /**
     * Gets the value of the repaymentPlans property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfRepaymentPlan }
     *     
     */
    public ArrayOfRepaymentPlan getRepaymentPlans() {
        return repaymentPlans;
    }

    /**
     * Sets the value of the repaymentPlans property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfRepaymentPlan }
     *     
     */
    public void setRepaymentPlans(ArrayOfRepaymentPlan value) {
        this.repaymentPlans = value;
    }

}
