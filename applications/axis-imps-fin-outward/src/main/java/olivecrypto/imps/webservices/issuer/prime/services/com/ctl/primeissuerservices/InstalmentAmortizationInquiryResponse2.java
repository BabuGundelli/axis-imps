
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentAmortizationInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentAmortizationInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="InstalmentAmortizationDatalist" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfInstalmentAmortizationData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentAmortizationInquiryResponse", propOrder = {
    "instalmentAmortizationDatalist"
})
public class InstalmentAmortizationInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "InstalmentAmortizationDatalist")
    protected ArrayOfInstalmentAmortizationData instalmentAmortizationDatalist;

    /**
     * Gets the value of the instalmentAmortizationDatalist property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfInstalmentAmortizationData }
     *     
     */
    public ArrayOfInstalmentAmortizationData getInstalmentAmortizationDatalist() {
        return instalmentAmortizationDatalist;
    }

    /**
     * Sets the value of the instalmentAmortizationDatalist property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfInstalmentAmortizationData }
     *     
     */
    public void setInstalmentAmortizationDatalist(ArrayOfInstalmentAmortizationData value) {
        this.instalmentAmortizationDatalist = value;
    }

}
