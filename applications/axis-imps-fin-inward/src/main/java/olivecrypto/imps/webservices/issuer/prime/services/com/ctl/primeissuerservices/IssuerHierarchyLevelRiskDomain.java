
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IssuerHierarchyLevelRiskDomain complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="IssuerHierarchyLevelRiskDomain">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CurrentLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}IssuerHierarchyRiskDomainsStructure" minOccurs="0"/>
 *         &lt;element name="ParentLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}IssuerHierarchyRiskDomainsStructure" minOccurs="0"/>
 *         &lt;element name="ChildrenLevels" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfIssuerHierarchyRiskDomainsStructure" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IssuerHierarchyLevelRiskDomain", propOrder = {
    "currentLevel",
    "parentLevel",
    "childrenLevels"
})
public class IssuerHierarchyLevelRiskDomain {

    @XmlElement(name = "CurrentLevel")
    protected IssuerHierarchyRiskDomainsStructure currentLevel;
    @XmlElement(name = "ParentLevel")
    protected IssuerHierarchyRiskDomainsStructure parentLevel;
    @XmlElement(name = "ChildrenLevels")
    protected ArrayOfIssuerHierarchyRiskDomainsStructure childrenLevels;

    /**
     * Gets the value of the currentLevel property.
     * 
     * @return
     *     possible object is
     *     {@link IssuerHierarchyRiskDomainsStructure }
     *     
     */
    public IssuerHierarchyRiskDomainsStructure getCurrentLevel() {
        return currentLevel;
    }

    /**
     * Sets the value of the currentLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link IssuerHierarchyRiskDomainsStructure }
     *     
     */
    public void setCurrentLevel(IssuerHierarchyRiskDomainsStructure value) {
        this.currentLevel = value;
    }

    /**
     * Gets the value of the parentLevel property.
     * 
     * @return
     *     possible object is
     *     {@link IssuerHierarchyRiskDomainsStructure }
     *     
     */
    public IssuerHierarchyRiskDomainsStructure getParentLevel() {
        return parentLevel;
    }

    /**
     * Sets the value of the parentLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link IssuerHierarchyRiskDomainsStructure }
     *     
     */
    public void setParentLevel(IssuerHierarchyRiskDomainsStructure value) {
        this.parentLevel = value;
    }

    /**
     * Gets the value of the childrenLevels property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfIssuerHierarchyRiskDomainsStructure }
     *     
     */
    public ArrayOfIssuerHierarchyRiskDomainsStructure getChildrenLevels() {
        return childrenLevels;
    }

    /**
     * Sets the value of the childrenLevels property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfIssuerHierarchyRiskDomainsStructure }
     *     
     */
    public void setChildrenLevels(ArrayOfIssuerHierarchyRiskDomainsStructure value) {
        this.childrenLevels = value;
    }

}
