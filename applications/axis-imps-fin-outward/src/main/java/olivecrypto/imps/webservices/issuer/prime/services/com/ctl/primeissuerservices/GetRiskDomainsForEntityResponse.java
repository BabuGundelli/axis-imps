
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
 *         &lt;element name="GetRiskDomainsForEntityResult" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GetRiskDomainsForEntityResponse" minOccurs="0"/>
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
    "getRiskDomainsForEntityResult"
})
@XmlRootElement(name = "GetRiskDomainsForEntityResponse")
public class GetRiskDomainsForEntityResponse {

    @XmlElement(name = "GetRiskDomainsForEntityResult")
    protected GetRiskDomainsForEntityResponse2 getRiskDomainsForEntityResult;

    /**
     * Gets the value of the getRiskDomainsForEntityResult property.
     * 
     * @return
     *     possible object is
     *     {@link GetRiskDomainsForEntityResponse2 }
     *     
     */
    public GetRiskDomainsForEntityResponse2 getGetRiskDomainsForEntityResult() {
        return getRiskDomainsForEntityResult;
    }

    /**
     * Sets the value of the getRiskDomainsForEntityResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetRiskDomainsForEntityResponse2 }
     *     
     */
    public void setGetRiskDomainsForEntityResult(GetRiskDomainsForEntityResponse2 value) {
        this.getRiskDomainsForEntityResult = value;
    }

}
