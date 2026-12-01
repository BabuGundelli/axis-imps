
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="InstalmentDataList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfIssuerInstalmentData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentInquiryResponse", propOrder = {
    "instalmentDataList"
})
public class InstalmentInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "InstalmentDataList")
    protected ArrayOfIssuerInstalmentData instalmentDataList;

    /**
     * Gets the value of the instalmentDataList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfIssuerInstalmentData }
     *     
     */
    public ArrayOfIssuerInstalmentData getInstalmentDataList() {
        return instalmentDataList;
    }

    /**
     * Sets the value of the instalmentDataList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfIssuerInstalmentData }
     *     
     */
    public void setInstalmentDataList(ArrayOfIssuerInstalmentData value) {
        this.instalmentDataList = value;
    }

}
