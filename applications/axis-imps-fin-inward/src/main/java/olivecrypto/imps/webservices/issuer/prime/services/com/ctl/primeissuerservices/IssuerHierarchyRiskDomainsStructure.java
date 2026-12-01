
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IssuerHierarchyRiskDomainsStructure complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="IssuerHierarchyRiskDomainsStructure">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="LevelDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}IssuerHierarchyLevelDetails" minOccurs="0"/>
 *         &lt;element name="LevelRiskDomains" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfIssuerHierarchyRiskDomain" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IssuerHierarchyRiskDomainsStructure", propOrder = {
    "levelDetails",
    "levelRiskDomains"
})
public class IssuerHierarchyRiskDomainsStructure {

    @XmlElement(name = "LevelDetails")
    protected IssuerHierarchyLevelDetails levelDetails;
    @XmlElement(name = "LevelRiskDomains")
    protected ArrayOfIssuerHierarchyRiskDomain levelRiskDomains;

    /**
     * Gets the value of the levelDetails property.
     * 
     * @return
     *     possible object is
     *     {@link IssuerHierarchyLevelDetails }
     *     
     */
    public IssuerHierarchyLevelDetails getLevelDetails() {
        return levelDetails;
    }

    /**
     * Sets the value of the levelDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link IssuerHierarchyLevelDetails }
     *     
     */
    public void setLevelDetails(IssuerHierarchyLevelDetails value) {
        this.levelDetails = value;
    }

    /**
     * Gets the value of the levelRiskDomains property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfIssuerHierarchyRiskDomain }
     *     
     */
    public ArrayOfIssuerHierarchyRiskDomain getLevelRiskDomains() {
        return levelRiskDomains;
    }

    /**
     * Sets the value of the levelRiskDomains property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfIssuerHierarchyRiskDomain }
     *     
     */
    public void setLevelRiskDomains(ArrayOfIssuerHierarchyRiskDomain value) {
        this.levelRiskDomains = value;
    }

}
