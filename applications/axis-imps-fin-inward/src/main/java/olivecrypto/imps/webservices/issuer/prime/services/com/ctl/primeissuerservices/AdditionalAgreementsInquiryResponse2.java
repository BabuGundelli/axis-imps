
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AdditionalAgreementsInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AdditionalAgreementsInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="AdditionalAgreements" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfAdditionalAgreementDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AdditionalAgreementsInquiryResponse", propOrder = {
    "additionalAgreements"
})
public class AdditionalAgreementsInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "AdditionalAgreements")
    protected ArrayOfAdditionalAgreementDetails additionalAgreements;

    /**
     * Gets the value of the additionalAgreements property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAdditionalAgreementDetails }
     *     
     */
    public ArrayOfAdditionalAgreementDetails getAdditionalAgreements() {
        return additionalAgreements;
    }

    /**
     * Sets the value of the additionalAgreements property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAdditionalAgreementDetails }
     *     
     */
    public void setAdditionalAgreements(ArrayOfAdditionalAgreementDetails value) {
        this.additionalAgreements = value;
    }

}
