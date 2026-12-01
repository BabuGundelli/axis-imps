
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProductInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProductInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="Templates" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfProductTemplateDetails" minOccurs="0"/>
 *         &lt;element name="AdditionalAgreements" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfProductAdditionalAgreementsDetails" minOccurs="0"/>
 *         &lt;element name="AllowedDueDays" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfInt" minOccurs="0"/>
 *         &lt;element name="InvoiceBillingAllowedDueDays" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfInt" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProductInquiryResponse", propOrder = {
    "templates",
    "additionalAgreements",
    "allowedDueDays",
    "invoiceBillingAllowedDueDays"
})
public class ProductInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "Templates")
    protected ArrayOfProductTemplateDetails templates;
    @XmlElement(name = "AdditionalAgreements")
    protected ArrayOfProductAdditionalAgreementsDetails additionalAgreements;
    @XmlElement(name = "AllowedDueDays")
    protected ArrayOfInt allowedDueDays;
    @XmlElement(name = "InvoiceBillingAllowedDueDays")
    protected ArrayOfInt invoiceBillingAllowedDueDays;

    /**
     * Gets the value of the templates property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfProductTemplateDetails }
     *     
     */
    public ArrayOfProductTemplateDetails getTemplates() {
        return templates;
    }

    /**
     * Sets the value of the templates property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfProductTemplateDetails }
     *     
     */
    public void setTemplates(ArrayOfProductTemplateDetails value) {
        this.templates = value;
    }

    /**
     * Gets the value of the additionalAgreements property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfProductAdditionalAgreementsDetails }
     *     
     */
    public ArrayOfProductAdditionalAgreementsDetails getAdditionalAgreements() {
        return additionalAgreements;
    }

    /**
     * Sets the value of the additionalAgreements property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfProductAdditionalAgreementsDetails }
     *     
     */
    public void setAdditionalAgreements(ArrayOfProductAdditionalAgreementsDetails value) {
        this.additionalAgreements = value;
    }

    /**
     * Gets the value of the allowedDueDays property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfInt }
     *     
     */
    public ArrayOfInt getAllowedDueDays() {
        return allowedDueDays;
    }

    /**
     * Sets the value of the allowedDueDays property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfInt }
     *     
     */
    public void setAllowedDueDays(ArrayOfInt value) {
        this.allowedDueDays = value;
    }

    /**
     * Gets the value of the invoiceBillingAllowedDueDays property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfInt }
     *     
     */
    public ArrayOfInt getInvoiceBillingAllowedDueDays() {
        return invoiceBillingAllowedDueDays;
    }

    /**
     * Sets the value of the invoiceBillingAllowedDueDays property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfInt }
     *     
     */
    public void setInvoiceBillingAllowedDueDays(ArrayOfInt value) {
        this.invoiceBillingAllowedDueDays = value;
    }

}
