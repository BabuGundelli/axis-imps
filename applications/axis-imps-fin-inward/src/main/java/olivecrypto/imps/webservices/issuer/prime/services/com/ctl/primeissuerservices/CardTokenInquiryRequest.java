
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CardTokenInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CardTokenInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CardTokenInquiryReference"/>
 *         &lt;element name="Identifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TokenReturnOption" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CardTokenInquiryReturnOption"/>
 *         &lt;element name="Paging" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Paging" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CardTokenInquiryRequest", propOrder = {
    "reference",
    "identifier",
    "tokenReturnOption",
    "paging"
})
public class CardTokenInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected CardTokenInquiryReference reference;
    @XmlElement(name = "Identifier")
    protected String identifier;
    @XmlElement(name = "TokenReturnOption", required = true)
    @XmlSchemaType(name = "string")
    protected CardTokenInquiryReturnOption tokenReturnOption;
    @XmlElement(name = "Paging")
    protected Paging paging;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link CardTokenInquiryReference }
     *     
     */
    public CardTokenInquiryReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link CardTokenInquiryReference }
     *     
     */
    public void setReference(CardTokenInquiryReference value) {
        this.reference = value;
    }

    /**
     * Gets the value of the identifier property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Sets the value of the identifier property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdentifier(String value) {
        this.identifier = value;
    }

    /**
     * Gets the value of the tokenReturnOption property.
     * 
     * @return
     *     possible object is
     *     {@link CardTokenInquiryReturnOption }
     *     
     */
    public CardTokenInquiryReturnOption getTokenReturnOption() {
        return tokenReturnOption;
    }

    /**
     * Sets the value of the tokenReturnOption property.
     * 
     * @param value
     *     allowed object is
     *     {@link CardTokenInquiryReturnOption }
     *     
     */
    public void setTokenReturnOption(CardTokenInquiryReturnOption value) {
        this.tokenReturnOption = value;
    }

    /**
     * Gets the value of the paging property.
     * 
     * @return
     *     possible object is
     *     {@link Paging }
     *     
     */
    public Paging getPaging() {
        return paging;
    }

    /**
     * Sets the value of the paging property.
     * 
     * @param value
     *     allowed object is
     *     {@link Paging }
     *     
     */
    public void setPaging(Paging value) {
        this.paging = value;
    }

}
