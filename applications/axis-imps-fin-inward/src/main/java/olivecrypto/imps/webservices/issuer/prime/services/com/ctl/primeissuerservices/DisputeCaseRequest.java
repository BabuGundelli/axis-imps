
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DisputeCaseRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="DisputeCaseRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DisputeCaseReference"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DisputeCaseOption" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DisputeCaseOption"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DisputeCaseRequest", propOrder = {
    "reference",
    "number",
    "disputeCaseOption"
})
public class DisputeCaseRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected DisputeCaseReference reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "DisputeCaseOption", required = true)
    @XmlSchemaType(name = "string")
    protected DisputeCaseOption disputeCaseOption;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link DisputeCaseReference }
     *     
     */
    public DisputeCaseReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link DisputeCaseReference }
     *     
     */
    public void setReference(DisputeCaseReference value) {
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
     * Gets the value of the disputeCaseOption property.
     * 
     * @return
     *     possible object is
     *     {@link DisputeCaseOption }
     *     
     */
    public DisputeCaseOption getDisputeCaseOption() {
        return disputeCaseOption;
    }

    /**
     * Sets the value of the disputeCaseOption property.
     * 
     * @param value
     *     allowed object is
     *     {@link DisputeCaseOption }
     *     
     */
    public void setDisputeCaseOption(DisputeCaseOption value) {
        this.disputeCaseOption = value;
    }

}
