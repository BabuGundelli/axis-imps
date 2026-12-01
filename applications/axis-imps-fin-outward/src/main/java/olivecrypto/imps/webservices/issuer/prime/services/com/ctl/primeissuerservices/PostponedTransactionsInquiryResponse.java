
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
 *         &lt;element name="PostponedTransactionsInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PostponedTransactionsInquiryResponse" minOccurs="0"/>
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
    "postponedTransactionsInquiryResult"
})
@XmlRootElement(name = "PostponedTransactionsInquiryResponse")
public class PostponedTransactionsInquiryResponse {

    @XmlElement(name = "PostponedTransactionsInquiryResult")
    protected PostponedTransactionsInquiryResponse2 postponedTransactionsInquiryResult;

    /**
     * Gets the value of the postponedTransactionsInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link PostponedTransactionsInquiryResponse2 }
     *     
     */
    public PostponedTransactionsInquiryResponse2 getPostponedTransactionsInquiryResult() {
        return postponedTransactionsInquiryResult;
    }

    /**
     * Sets the value of the postponedTransactionsInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link PostponedTransactionsInquiryResponse2 }
     *     
     */
    public void setPostponedTransactionsInquiryResult(PostponedTransactionsInquiryResponse2 value) {
        this.postponedTransactionsInquiryResult = value;
    }

}
