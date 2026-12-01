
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
 *         &lt;element name="CustomerAlertsInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CustomerAlertsInquiryResponse" minOccurs="0"/>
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
    "customerAlertsInquiryResult"
})
@XmlRootElement(name = "CustomerAlertsInquiryResponse")
public class CustomerAlertsInquiryResponse {

    @XmlElement(name = "CustomerAlertsInquiryResult")
    protected CustomerAlertsInquiryResponse2 customerAlertsInquiryResult;

    /**
     * Gets the value of the customerAlertsInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link CustomerAlertsInquiryResponse2 }
     *     
     */
    public CustomerAlertsInquiryResponse2 getCustomerAlertsInquiryResult() {
        return customerAlertsInquiryResult;
    }

    /**
     * Sets the value of the customerAlertsInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link CustomerAlertsInquiryResponse2 }
     *     
     */
    public void setCustomerAlertsInquiryResult(CustomerAlertsInquiryResponse2 value) {
        this.customerAlertsInquiryResult = value;
    }

}
