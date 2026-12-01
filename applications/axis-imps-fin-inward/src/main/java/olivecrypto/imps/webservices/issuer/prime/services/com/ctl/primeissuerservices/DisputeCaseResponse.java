
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DisputeCaseResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="DisputeCaseResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="DisputeCaseList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfDisputeCase" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DisputeCaseResponse", propOrder = {
    "disputeCaseList"
})
public class DisputeCaseResponse
    extends APIResponse
{

    @XmlElement(name = "DisputeCaseList")
    protected ArrayOfDisputeCase disputeCaseList;

    /**
     * Gets the value of the disputeCaseList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfDisputeCase }
     *     
     */
    public ArrayOfDisputeCase getDisputeCaseList() {
        return disputeCaseList;
    }

    /**
     * Sets the value of the disputeCaseList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfDisputeCase }
     *     
     */
    public void setDisputeCaseList(ArrayOfDisputeCase value) {
        this.disputeCaseList = value;
    }

}
