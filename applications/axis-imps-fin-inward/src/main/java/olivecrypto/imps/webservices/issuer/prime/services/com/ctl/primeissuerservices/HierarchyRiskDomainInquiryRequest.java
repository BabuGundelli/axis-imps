
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for HierarchyRiskDomainInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="HierarchyRiskDomainInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Identifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="HierarchyLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}HierarchyLevelScope"/>
 *         &lt;element name="RiskDomainLink" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RiskDomainLinkMode"/>
 *         &lt;element name="HierarchyDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "HierarchyRiskDomainInquiryRequest", propOrder = {
    "reference",
    "identifier",
    "hierarchyLevel",
    "riskDomainLink",
    "hierarchyDescription",
    "customerNumber"
})
public class HierarchyRiskDomainInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "Reference")
    protected String reference;
    @XmlElement(name = "Identifier")
    protected String identifier;
    @XmlElement(name = "HierarchyLevel", required = true)
    @XmlSchemaType(name = "string")
    protected HierarchyLevelScope hierarchyLevel;
    @XmlElement(name = "RiskDomainLink", required = true)
    @XmlSchemaType(name = "string")
    protected RiskDomainLinkMode riskDomainLink;
    @XmlElement(name = "HierarchyDescription")
    protected String hierarchyDescription;
    @XmlElement(name = "CustomerNumber")
    protected String customerNumber;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReference(String value) {
        this.reference = value;
    }

    /**
     * Gets the value of the identifier property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Sets the value of the identifier property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdentifier(String value) {
        this.identifier = value;
    }

    /**
     * Gets the value of the hierarchyLevel property.
     * 
     * @return
     *     possible object is
     *     {@link HierarchyLevelScope }
     *     
     */
    public HierarchyLevelScope getHierarchyLevel() {
        return hierarchyLevel;
    }

    /**
     * Sets the value of the hierarchyLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link HierarchyLevelScope }
     *     
     */
    public void setHierarchyLevel(HierarchyLevelScope value) {
        this.hierarchyLevel = value;
    }

    /**
     * Gets the value of the riskDomainLink property.
     * 
     * @return
     *     possible object is
     *     {@link RiskDomainLinkMode }
     *     
     */
    public RiskDomainLinkMode getRiskDomainLink() {
        return riskDomainLink;
    }

    /**
     * Sets the value of the riskDomainLink property.
     * 
     * @param value
     *     allowed object is
     *     {@link RiskDomainLinkMode }
     *     
     */
    public void setRiskDomainLink(RiskDomainLinkMode value) {
        this.riskDomainLink = value;
    }

    /**
     * Gets the value of the hierarchyDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHierarchyDescription() {
        return hierarchyDescription;
    }

    /**
     * Sets the value of the hierarchyDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHierarchyDescription(String value) {
        this.hierarchyDescription = value;
    }

    /**
     * Gets the value of the customerNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerNumber() {
        return customerNumber;
    }

    /**
     * Sets the value of the customerNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerNumber(String value) {
        this.customerNumber = value;
    }

}
