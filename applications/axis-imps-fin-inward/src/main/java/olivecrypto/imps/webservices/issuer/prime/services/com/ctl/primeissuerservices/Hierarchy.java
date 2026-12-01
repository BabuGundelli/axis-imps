
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Hierarchy complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Hierarchy">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Default" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ParentLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}IssuerHierarchyStructure" minOccurs="0"/>
 *         &lt;element name="CurrentLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}IssuerHierarchyStructure" minOccurs="0"/>
 *         &lt;element name="ChildrenLevels" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfIssuerHierarchyStructure" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Hierarchy", propOrder = {
    "_default",
    "description",
    "parentLevel",
    "currentLevel",
    "childrenLevels"
})
public class Hierarchy {

    @XmlElement(name = "Default")
    protected String _default;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "ParentLevel")
    protected IssuerHierarchyStructure parentLevel;
    @XmlElement(name = "CurrentLevel")
    protected IssuerHierarchyStructure currentLevel;
    @XmlElement(name = "ChildrenLevels")
    protected ArrayOfIssuerHierarchyStructure childrenLevels;

    /**
     * Gets the value of the default property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDefault() {
        return _default;
    }

    /**
     * Sets the value of the default property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDefault(String value) {
        this._default = value;
    }

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Gets the value of the parentLevel property.
     * 
     * @return
     *     possible object is
     *     {@link IssuerHierarchyStructure }
     *     
     */
    public IssuerHierarchyStructure getParentLevel() {
        return parentLevel;
    }

    /**
     * Sets the value of the parentLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link IssuerHierarchyStructure }
     *     
     */
    public void setParentLevel(IssuerHierarchyStructure value) {
        this.parentLevel = value;
    }

    /**
     * Gets the value of the currentLevel property.
     * 
     * @return
     *     possible object is
     *     {@link IssuerHierarchyStructure }
     *     
     */
    public IssuerHierarchyStructure getCurrentLevel() {
        return currentLevel;
    }

    /**
     * Sets the value of the currentLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link IssuerHierarchyStructure }
     *     
     */
    public void setCurrentLevel(IssuerHierarchyStructure value) {
        this.currentLevel = value;
    }

    /**
     * Gets the value of the childrenLevels property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfIssuerHierarchyStructure }
     *     
     */
    public ArrayOfIssuerHierarchyStructure getChildrenLevels() {
        return childrenLevels;
    }

    /**
     * Sets the value of the childrenLevels property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfIssuerHierarchyStructure }
     *     
     */
    public void setChildrenLevels(ArrayOfIssuerHierarchyStructure value) {
        this.childrenLevels = value;
    }

}
