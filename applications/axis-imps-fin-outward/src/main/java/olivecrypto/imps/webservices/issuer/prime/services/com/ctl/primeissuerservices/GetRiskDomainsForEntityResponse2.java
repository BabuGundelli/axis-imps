
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetRiskDomainsForEntityResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GetRiskDomainsForEntityResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="RiskDomainList" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfRiskDomainDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetRiskDomainsForEntityResponse", propOrder = {
    "riskDomainList"
})
public class GetRiskDomainsForEntityResponse2
    extends APIResponse
{

    @XmlElement(name = "RiskDomainList")
    protected ArrayOfRiskDomainDetails riskDomainList;

    /**
     * Gets the value of the riskDomainList property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfRiskDomainDetails }
     *     
     */
    public ArrayOfRiskDomainDetails getRiskDomainList() {
        return riskDomainList;
    }

    /**
     * Sets the value of the riskDomainList property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfRiskDomainDetails }
     *     
     */
    public void setRiskDomainList(ArrayOfRiskDomainDetails value) {
        this.riskDomainList = value;
    }

}
