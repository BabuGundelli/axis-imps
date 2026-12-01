
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GiftRedemptionInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GiftRedemptionInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GiftRedemptionInquiryReference"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Paging" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Paging" minOccurs="0"/>
 *         &lt;element name="GiftsRequested" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GiftStatuses"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GiftRedemptionInquiryRequest", propOrder = {
    "reference",
    "number",
    "paging",
    "giftsRequested"
})
public class GiftRedemptionInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected GiftRedemptionInquiryReference reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "Paging")
    protected Paging paging;
    @XmlElement(name = "GiftsRequested", required = true)
    @XmlSchemaType(name = "string")
    protected GiftStatuses giftsRequested;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link GiftRedemptionInquiryReference }
     *     
     */
    public GiftRedemptionInquiryReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link GiftRedemptionInquiryReference }
     *     
     */
    public void setReference(GiftRedemptionInquiryReference value) {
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

    /**
     * Gets the value of the giftsRequested property.
     * 
     * @return
     *     possible object is
     *     {@link GiftStatuses }
     *     
     */
    public GiftStatuses getGiftsRequested() {
        return giftsRequested;
    }

    /**
     * Sets the value of the giftsRequested property.
     * 
     * @param value
     *     allowed object is
     *     {@link GiftStatuses }
     *     
     */
    public void setGiftsRequested(GiftStatuses value) {
        this.giftsRequested = value;
    }

}
