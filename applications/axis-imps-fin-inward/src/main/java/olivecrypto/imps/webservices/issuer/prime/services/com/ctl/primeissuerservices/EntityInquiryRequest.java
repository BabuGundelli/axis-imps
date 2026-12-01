
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="EntityInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityInquiryRequestBase">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://microsoft.com/wsdl/types/}char"/>
 *         &lt;element name="Numbers" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfString" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EntityInquiryRequest", propOrder = {
    "reference",
    "numbers"
})
public class EntityInquiryRequest
    extends EntityInquiryRequestBase
{

    @XmlElement(name = "Reference")
    @XmlSchemaType(name = "unsignedShort")
    protected int reference;
    @XmlElement(name = "Numbers")
    protected ArrayOfString numbers;

    /**
     * Gets the value of the reference property.
     * 
     */
    public int getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     */
    public void setReference(int value) {
        this.reference = value;
    }

    /**
     * Gets the value of the numbers property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfString }
     *     
     */
    public ArrayOfString getNumbers() {
        return numbers;
    }

    /**
     * Sets the value of the numbers property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfString }
     *     
     */
    public void setNumbers(ArrayOfString value) {
        this.numbers = value;
    }

}
