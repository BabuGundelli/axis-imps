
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
 *         &lt;element name="StatementInquiryResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}StatementInquiryResponse" minOccurs="0"/>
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
    "statementInquiryResult"
})
@XmlRootElement(name = "StatementInquiryResponse")
public class StatementInquiryResponse {

    @XmlElement(name = "StatementInquiryResult")
    protected StatementInquiryResponse2 statementInquiryResult;

    /**
     * Gets the value of the statementInquiryResult property.
     * 
     * @return
     *     possible object is
     *     {@link StatementInquiryResponse2 }
     *     
     */
    public StatementInquiryResponse2 getStatementInquiryResult() {
        return statementInquiryResult;
    }

    /**
     * Sets the value of the statementInquiryResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link StatementInquiryResponse2 }
     *     
     */
    public void setStatementInquiryResult(StatementInquiryResponse2 value) {
        this.statementInquiryResult = value;
    }

}
