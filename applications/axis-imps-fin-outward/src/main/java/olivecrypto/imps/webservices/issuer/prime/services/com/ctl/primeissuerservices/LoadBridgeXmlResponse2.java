
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LoadBridgeXmlResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="LoadBridgeXmlResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="ResponseData" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}LoadBridgeXMLEntity" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LoadBridgeXmlResponse", propOrder = {
    "responseData"
})
public class LoadBridgeXmlResponse2
    extends APIResponse
{

    @XmlElement(name = "ResponseData")
    protected LoadBridgeXMLEntity responseData;

    /**
     * Gets the value of the responseData property.
     * 
     * @return
     *     possible object is
     *     {@link LoadBridgeXMLEntity }
     *     
     */
    public LoadBridgeXMLEntity getResponseData() {
        return responseData;
    }

    /**
     * Sets the value of the responseData property.
     * 
     * @param value
     *     allowed object is
     *     {@link LoadBridgeXMLEntity }
     *     
     */
    public void setResponseData(LoadBridgeXMLEntity value) {
        this.responseData = value;
    }

}
