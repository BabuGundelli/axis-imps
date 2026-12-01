
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for HierarchyInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="HierarchyInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Identifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LevelOption" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}HierarchyLevelScope"/>
 *         &lt;element name="LevelDepth" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="HierarchyType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DetailLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}HierarchyLevelContent"/>
 *         &lt;element name="CustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RecalculateExtensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RecalculateExtensions" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "HierarchyInquiryRequest", propOrder = {
    "reference",
    "identifier",
    "levelOption",
    "levelDepth",
    "hierarchyType",
    "detailLevel",
    "customerNumber",
    "recalculateExtensions"
})
public class HierarchyInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "Reference")
    protected String reference;
    @XmlElement(name = "Identifier")
    protected String identifier;
    @XmlElement(name = "LevelOption", required = true)
    @XmlSchemaType(name = "string")
    protected HierarchyLevelScope levelOption;
    @XmlElement(name = "LevelDepth")
    protected int levelDepth;
    @XmlElement(name = "HierarchyType")
    protected String hierarchyType;
    @XmlElement(name = "DetailLevel", required = true)
    @XmlSchemaType(name = "string")
    protected HierarchyLevelContent detailLevel;
    @XmlElement(name = "CustomerNumber")
    protected String customerNumber;
    @XmlElement(name = "RecalculateExtensions")
    protected RecalculateExtensions recalculateExtensions;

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
     * Gets the value of the levelOption property.
     * 
     * @return
     *     possible object is
     *     {@link HierarchyLevelScope }
     *     
     */
    public HierarchyLevelScope getLevelOption() {
        return levelOption;
    }

    /**
     * Sets the value of the levelOption property.
     * 
     * @param value
     *     allowed object is
     *     {@link HierarchyLevelScope }
     *     
     */
    public void setLevelOption(HierarchyLevelScope value) {
        this.levelOption = value;
    }

    /**
     * Gets the value of the levelDepth property.
     * 
     */
    public int getLevelDepth() {
        return levelDepth;
    }

    /**
     * Sets the value of the levelDepth property.
     * 
     */
    public void setLevelDepth(int value) {
        this.levelDepth = value;
    }

    /**
     * Gets the value of the hierarchyType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHierarchyType() {
        return hierarchyType;
    }

    /**
     * Sets the value of the hierarchyType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHierarchyType(String value) {
        this.hierarchyType = value;
    }

    /**
     * Gets the value of the detailLevel property.
     * 
     * @return
     *     possible object is
     *     {@link HierarchyLevelContent }
     *     
     */
    public HierarchyLevelContent getDetailLevel() {
        return detailLevel;
    }

    /**
     * Sets the value of the detailLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link HierarchyLevelContent }
     *     
     */
    public void setDetailLevel(HierarchyLevelContent value) {
        this.detailLevel = value;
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

    /**
     * Gets the value of the recalculateExtensions property.
     * 
     * @return
     *     possible object is
     *     {@link RecalculateExtensions }
     *     
     */
    public RecalculateExtensions getRecalculateExtensions() {
        return recalculateExtensions;
    }

    /**
     * Sets the value of the recalculateExtensions property.
     * 
     * @param value
     *     allowed object is
     *     {@link RecalculateExtensions }
     *     
     */
    public void setRecalculateExtensions(RecalculateExtensions value) {
        this.recalculateExtensions = value;
    }

}
