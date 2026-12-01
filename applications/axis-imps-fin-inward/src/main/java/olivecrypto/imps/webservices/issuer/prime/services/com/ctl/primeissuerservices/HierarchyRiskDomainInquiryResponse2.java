
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for HierarchyRiskDomainInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="HierarchyRiskDomainInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="HierarchyLevelRiskDomain" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}IssuerHierarchyLevelRiskDomain" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "HierarchyRiskDomainInquiryResponse", propOrder = {
    "hierarchyLevelRiskDomain"
})
public class HierarchyRiskDomainInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "HierarchyLevelRiskDomain")
    protected IssuerHierarchyLevelRiskDomain hierarchyLevelRiskDomain;

    /**
     * Gets the value of the hierarchyLevelRiskDomain property.
     * 
     * @return
     *     possible object is
     *     {@link IssuerHierarchyLevelRiskDomain }
     *     
     */
    public IssuerHierarchyLevelRiskDomain getHierarchyLevelRiskDomain() {
        return hierarchyLevelRiskDomain;
    }

    /**
     * Sets the value of the hierarchyLevelRiskDomain property.
     * 
     * @param value
     *     allowed object is
     *     {@link IssuerHierarchyLevelRiskDomain }
     *     
     */
    public void setHierarchyLevelRiskDomain(IssuerHierarchyLevelRiskDomain value) {
        this.hierarchyLevelRiskDomain = value;
    }

}
