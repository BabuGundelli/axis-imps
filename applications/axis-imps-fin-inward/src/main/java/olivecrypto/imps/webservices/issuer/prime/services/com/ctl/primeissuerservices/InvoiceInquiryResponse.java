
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
 *         &lt;element name="InvoiceInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InvoiceInquiryResponse" minOccurs="0"/>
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
    "invoiceInquiryResult"
})
@XmlRootElement(name = "InvoiceInquiryResponse")
public class InvoiceInquiryResponse {

    @XmlElement(name = "InvoiceInquiryResult")
    protected InvoiceInquiryResponse2 invoiceInquiryResult;

    /**
     * Gets the value of the invoiceInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link InvoiceInquiryResponse2 }
     *     
     */
    public InvoiceInquiryResponse2 getInvoiceInquiryResult() {
        return invoiceInquiryResult;
    }

    /**
     * Sets the value of the invoiceInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link InvoiceInquiryResponse2 }
     *     
     */
    public void setInvoiceInquiryResult(InvoiceInquiryResponse2 value) {
        this.invoiceInquiryResult = value;
    }

}
