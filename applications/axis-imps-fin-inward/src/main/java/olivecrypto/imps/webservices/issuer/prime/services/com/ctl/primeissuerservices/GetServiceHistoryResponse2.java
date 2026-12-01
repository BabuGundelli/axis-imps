
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetServiceHistoryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GetServiceHistoryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="ServiceHistoryList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfServiceData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetServiceHistoryResponse", propOrder = {
    "serviceHistoryList"
})
public class GetServiceHistoryResponse2
    extends APIResponse
{

    @XmlElement(name = "ServiceHistoryList")
    protected ArrayOfServiceData serviceHistoryList;

    /**
     * Gets the value of the serviceHistoryList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfServiceData }
     *     
     */
    public ArrayOfServiceData getServiceHistoryList() {
        return serviceHistoryList;
    }

    /**
     * Sets the value of the serviceHistoryList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfServiceData }
     *     
     */
    public void setServiceHistoryList(ArrayOfServiceData value) {
        this.serviceHistoryList = value;
    }

}
