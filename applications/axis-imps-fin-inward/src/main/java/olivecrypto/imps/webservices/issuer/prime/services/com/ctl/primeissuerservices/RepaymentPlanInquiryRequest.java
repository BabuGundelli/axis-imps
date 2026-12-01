
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RepaymentPlanInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RepaymentPlanInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RepaymentPlanInquiryReference"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StatusList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfString" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RepaymentPlanInquiryRequest", propOrder = {
    "reference",
    "number",
    "statusList"
})
public class RepaymentPlanInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected RepaymentPlanInquiryReference reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "StatusList")
    protected ArrayOfString statusList;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link RepaymentPlanInquiryReference }
     *     
     */
    public RepaymentPlanInquiryReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link RepaymentPlanInquiryReference }
     *     
     */
    public void setReference(RepaymentPlanInquiryReference value) {
        this.reference = value;
    }

    /**
     * Gets the value of the number property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the value of the number property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumber(String value) {
        this.number = value;
    }

    /**
     * Gets the value of the statusList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfString }
     *     
     */
    public ArrayOfString getStatusList() {
        return statusList;
    }

    /**
     * Sets the value of the statusList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfString }
     *     
     */
    public void setStatusList(ArrayOfString value) {
        this.statusList = value;
    }

}
