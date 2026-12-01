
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
 *         &lt;element name="BalanceBreakdownInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}BalanceBreakdownInquiryResponse" minOccurs="0"/>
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
    "balanceBreakdownInquiryResult"
})
@XmlRootElement(name = "BalanceBreakdownInquiryResponse")
public class BalanceBreakdownInquiryResponse {

    @XmlElement(name = "BalanceBreakdownInquiryResult")
    protected BalanceBreakdownInquiryResponse2 balanceBreakdownInquiryResult;

    /**
     * Gets the value of the balanceBreakdownInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link BalanceBreakdownInquiryResponse2 }
     *     
     */
    public BalanceBreakdownInquiryResponse2 getBalanceBreakdownInquiryResult() {
        return balanceBreakdownInquiryResult;
    }

    /**
     * Sets the value of the balanceBreakdownInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link BalanceBreakdownInquiryResponse2 }
     *     
     */
    public void setBalanceBreakdownInquiryResult(BalanceBreakdownInquiryResponse2 value) {
        this.balanceBreakdownInquiryResult = value;
    }

}
