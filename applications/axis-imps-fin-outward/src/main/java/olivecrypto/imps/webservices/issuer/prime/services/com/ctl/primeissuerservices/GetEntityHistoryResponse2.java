
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetEntityHistoryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GetEntityHistoryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="HistoryDataInfo" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfHistoryData" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetEntityHistoryResponse", propOrder = {
    "historyDataInfo"
})
public class GetEntityHistoryResponse2
    extends APIResponse
{

    @XmlElement(name = "HistoryDataInfo")
    protected ArrayOfHistoryData historyDataInfo;

    /**
     * Gets the value of the historyDataInfo property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfHistoryData }
     *     
     */
    public ArrayOfHistoryData getHistoryDataInfo() {
        return historyDataInfo;
    }

    /**
     * Sets the value of the historyDataInfo property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfHistoryData }
     *     
     */
    public void setHistoryDataInfo(ArrayOfHistoryData value) {
        this.historyDataInfo = value;
    }

}
