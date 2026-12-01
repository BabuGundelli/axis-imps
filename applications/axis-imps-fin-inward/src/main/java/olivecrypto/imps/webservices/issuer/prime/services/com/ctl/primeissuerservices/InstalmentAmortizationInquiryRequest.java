
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentAmortizationInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentAmortizationInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="InstalmentSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="InstalmentPartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentAmortizationInquiryRequest", propOrder = {
    "instalmentSerno",
    "instalmentPartitionKey"
})
public class InstalmentAmortizationInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "InstalmentSerno")
    protected long instalmentSerno;
    @XmlElement(name = "InstalmentPartitionKey")
    protected long instalmentPartitionKey;

    /**
     * Gets the value of the instalmentSerno property.
     * 
     */
    public long getInstalmentSerno() {
        return instalmentSerno;
    }

    /**
     * Sets the value of the instalmentSerno property.
     * 
     */
    public void setInstalmentSerno(long value) {
        this.instalmentSerno = value;
    }

    /**
     * Gets the value of the instalmentPartitionKey property.
     * 
     */
    public long getInstalmentPartitionKey() {
        return instalmentPartitionKey;
    }

    /**
     * Sets the value of the instalmentPartitionKey property.
     * 
     */
    public void setInstalmentPartitionKey(long value) {
        this.instalmentPartitionKey = value;
    }

}
