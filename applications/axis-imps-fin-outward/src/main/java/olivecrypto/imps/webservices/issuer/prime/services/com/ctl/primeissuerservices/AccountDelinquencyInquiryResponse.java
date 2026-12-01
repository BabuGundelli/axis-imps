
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
 *         &lt;element name="AccountDelinquencyInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AccountDelinquencyResponse" minOccurs="0"/>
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
    "accountDelinquencyInquiryResult"
})
@XmlRootElement(name = "AccountDelinquencyInquiryResponse")
public class AccountDelinquencyInquiryResponse {

    @XmlElement(name = "AccountDelinquencyInquiryResult")
    protected AccountDelinquencyResponse accountDelinquencyInquiryResult;

    /**
     * Gets the value of the accountDelinquencyInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link AccountDelinquencyResponse }
     *     
     */
    public AccountDelinquencyResponse getAccountDelinquencyInquiryResult() {
        return accountDelinquencyInquiryResult;
    }

    /**
     * Sets the value of the accountDelinquencyInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountDelinquencyResponse }
     *     
     */
    public void setAccountDelinquencyInquiryResult(AccountDelinquencyResponse value) {
        this.accountDelinquencyInquiryResult = value;
    }

}
