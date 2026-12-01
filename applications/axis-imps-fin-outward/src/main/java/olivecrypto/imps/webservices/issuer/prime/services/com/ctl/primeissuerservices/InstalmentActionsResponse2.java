
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentActionsResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentActionsResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="InstalmentDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentDetails" minOccurs="0"/>
 *         &lt;element name="InstalmentAmortizations" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfIssuerInstalmentAmortizationData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentActionsResponse", propOrder = {
    "instalmentDetails",
    "instalmentAmortizations"
})
public class InstalmentActionsResponse2
    extends APIResponse
{

    @XmlElement(name = "InstalmentDetails")
    protected InstalmentDetails instalmentDetails;
    @XmlElement(name = "InstalmentAmortizations")
    protected ArrayOfIssuerInstalmentAmortizationData instalmentAmortizations;

    /**
     * Gets the value of the instalmentAmortizations property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfIssuerInstalmentAmortizationData }
     *     
     */
    public ArrayOfIssuerInstalmentAmortizationData getInstalmentAmortizations() {
        return instalmentAmortizations;
    }

    /**
     * Gets the value of the instalmentDetails property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentDetails }
     *     
     */
    public InstalmentDetails getInstalmentDetails() {
        return instalmentDetails;
    }

    /**
     * Sets the value of the instalmentAmortizations property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfIssuerInstalmentAmortizationData }
     *     
     */
    public void setInstalmentAmortizations(ArrayOfIssuerInstalmentAmortizationData value) {
        this.instalmentAmortizations = value;
    }

    /**
     * Sets the value of the instalmentDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentDetails }
     *     
     */
    public void setInstalmentDetails(InstalmentDetails value) {
        this.instalmentDetails = value;
    }

}
