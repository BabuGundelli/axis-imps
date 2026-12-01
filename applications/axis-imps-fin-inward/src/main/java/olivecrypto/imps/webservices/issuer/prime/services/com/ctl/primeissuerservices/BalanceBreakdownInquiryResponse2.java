
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for BalanceBreakdownInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="BalanceBreakdownInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="BalanceBreakdown" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfBalanceBreakdownData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BalanceBreakdownInquiryResponse", propOrder = {
    "balanceBreakdown"
})
public class BalanceBreakdownInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "BalanceBreakdown")
    protected ArrayOfBalanceBreakdownData balanceBreakdown;

    /**
     * Gets the value of the balanceBreakdown property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfBalanceBreakdownData }
     *     
     */
    public ArrayOfBalanceBreakdownData getBalanceBreakdown() {
        return balanceBreakdown;
    }

    /**
     * Sets the value of the balanceBreakdown property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfBalanceBreakdownData }
     *     
     */
    public void setBalanceBreakdown(ArrayOfBalanceBreakdownData value) {
        this.balanceBreakdown = value;
    }

}
