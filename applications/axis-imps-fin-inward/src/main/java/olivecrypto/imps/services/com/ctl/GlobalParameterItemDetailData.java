
package olivecrypto.imps.services.com.ctl;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GlobalParameterItemDetailData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GlobalParameterItemDetailData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InstitutionId" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="InstitutionName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ProductSerno" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="ProductName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ApplicationId" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Section" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Category" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Subcategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Item" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DataTypeId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="DataSubtypeSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="LookupSerno" type="{CTL.COM.Services}NullableInt64"/>
 *         &lt;element name="FixedLookup" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="InputMask" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DefaultValue" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Scale" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="TypePrecision" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Length" type="{CTL.COM.Services}NullableInt32"/>
 *         &lt;element name="Serno" type="{CTL.COM.Services}NullableInt64"/>
 *         &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ValueStringId" type="{CTL.COM.Services}NullableInt64"/>
 *         &lt;element name="ValueLevel" type="{CTL.COM.Services}NullableDecimal"/>
 *         &lt;element name="EditReason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Isvaluelocalizable" type="{CTL.COM.Services}NullableInt16"/>
 *         &lt;element name="Allowedvaluelevel" type="{CTL.COM.Services}NullableInt16"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GlobalParameterItemDetailData", propOrder = {
    "institutionId",
    "institutionName",
    "productSerno",
    "productName",
    "description",
    "applicationId",
    "section",
    "category",
    "subcategory",
    "item",
    "dataTypeId",
    "dataSubtypeSerno",
    "lookupSerno",
    "fixedLookup",
    "inputMask",
    "defaultValue",
    "scale",
    "typePrecision",
    "length",
    "serno",
    "value",
    "valueStringId",
    "valueLevel",
    "editReason",
    "isvaluelocalizable",
    "allowedvaluelevel"
})
public class GlobalParameterItemDetailData {

    @XmlElement(name = "InstitutionId", required = true)
    protected NullableInt32 institutionId;
    @XmlElement(name = "InstitutionName")
    protected String institutionName;
    @XmlElement(name = "ProductSerno", required = true)
    protected NullableInt32 productSerno;
    @XmlElement(name = "ProductName")
    protected String productName;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "ApplicationId", required = true)
    protected NullableInt32 applicationId;
    @XmlElement(name = "Section")
    protected String section;
    @XmlElement(name = "Category")
    protected String category;
    @XmlElement(name = "Subcategory")
    protected String subcategory;
    @XmlElement(name = "Item")
    protected String item;
    @XmlElement(name = "DataTypeId")
    protected int dataTypeId;
    @XmlElement(name = "DataSubtypeSerno")
    protected long dataSubtypeSerno;
    @XmlElement(name = "LookupSerno", required = true)
    protected NullableInt64 lookupSerno;
    @XmlElement(name = "FixedLookup")
    protected boolean fixedLookup;
    @XmlElement(name = "InputMask")
    protected String inputMask;
    @XmlElement(name = "DefaultValue")
    protected String defaultValue;
    @XmlElement(name = "Scale", required = true)
    protected NullableInt32 scale;
    @XmlElement(name = "TypePrecision", required = true)
    protected NullableInt32 typePrecision;
    @XmlElement(name = "Length", required = true)
    protected NullableInt32 length;
    @XmlElement(name = "Serno", required = true)
    protected NullableInt64 serno;
    @XmlElement(name = "Value")
    protected String value;
    @XmlElement(name = "ValueStringId", required = true)
    protected NullableInt64 valueStringId;
    @XmlElement(name = "ValueLevel", required = true)
    protected NullableDecimal valueLevel;
    @XmlElement(name = "EditReason")
    protected String editReason;
    @XmlElement(name = "Isvaluelocalizable", required = true)
    protected NullableInt16 isvaluelocalizable;
    @XmlElement(name = "Allowedvaluelevel", required = true)
    protected NullableInt16 allowedvaluelevel;

    /**
     * Gets the value of the institutionId property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getInstitutionId() {
        return institutionId;
    }

    /**
     * Sets the value of the institutionId property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setInstitutionId(NullableInt32 value) {
        this.institutionId = value;
    }

    /**
     * Gets the value of the institutionName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstitutionName() {
        return institutionName;
    }

    /**
     * Sets the value of the institutionName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstitutionName(String value) {
        this.institutionName = value;
    }

    /**
     * Gets the value of the productSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getProductSerno() {
        return productSerno;
    }

    /**
     * Sets the value of the productSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setProductSerno(NullableInt32 value) {
        this.productSerno = value;
    }

    /**
     * Gets the value of the productName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Sets the value of the productName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProductName(String value) {
        this.productName = value;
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
     * Gets the value of the applicationId property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getApplicationId() {
        return applicationId;
    }

    /**
     * Sets the value of the applicationId property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setApplicationId(NullableInt32 value) {
        this.applicationId = value;
    }

    /**
     * Gets the value of the section property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSection() {
        return section;
    }

    /**
     * Sets the value of the section property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSection(String value) {
        this.section = value;
    }

    /**
     * Gets the value of the category property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the value of the category property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCategory(String value) {
        this.category = value;
    }

    /**
     * Gets the value of the subcategory property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubcategory() {
        return subcategory;
    }

    /**
     * Sets the value of the subcategory property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubcategory(String value) {
        this.subcategory = value;
    }

    /**
     * Gets the value of the item property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getItem() {
        return item;
    }

    /**
     * Sets the value of the item property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setItem(String value) {
        this.item = value;
    }

    /**
     * Gets the value of the dataTypeId property.
     * 
     */
    public int getDataTypeId() {
        return dataTypeId;
    }

    /**
     * Sets the value of the dataTypeId property.
     * 
     */
    public void setDataTypeId(int value) {
        this.dataTypeId = value;
    }

    /**
     * Gets the value of the dataSubtypeSerno property.
     * 
     */
    public long getDataSubtypeSerno() {
        return dataSubtypeSerno;
    }

    /**
     * Sets the value of the dataSubtypeSerno property.
     * 
     */
    public void setDataSubtypeSerno(long value) {
        this.dataSubtypeSerno = value;
    }

    /**
     * Gets the value of the lookupSerno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getLookupSerno() {
        return lookupSerno;
    }

    /**
     * Sets the value of the lookupSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setLookupSerno(NullableInt64 value) {
        this.lookupSerno = value;
    }

    /**
     * Gets the value of the fixedLookup property.
     * 
     */
    public boolean isFixedLookup() {
        return fixedLookup;
    }

    /**
     * Sets the value of the fixedLookup property.
     * 
     */
    public void setFixedLookup(boolean value) {
        this.fixedLookup = value;
    }

    /**
     * Gets the value of the inputMask property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInputMask() {
        return inputMask;
    }

    /**
     * Sets the value of the inputMask property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInputMask(String value) {
        this.inputMask = value;
    }

    /**
     * Gets the value of the defaultValue property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDefaultValue() {
        return defaultValue;
    }

    /**
     * Sets the value of the defaultValue property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDefaultValue(String value) {
        this.defaultValue = value;
    }

    /**
     * Gets the value of the scale property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getScale() {
        return scale;
    }

    /**
     * Sets the value of the scale property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setScale(NullableInt32 value) {
        this.scale = value;
    }

    /**
     * Gets the value of the typePrecision property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getTypePrecision() {
        return typePrecision;
    }

    /**
     * Sets the value of the typePrecision property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setTypePrecision(NullableInt32 value) {
        this.typePrecision = value;
    }

    /**
     * Gets the value of the length property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getLength() {
        return length;
    }

    /**
     * Sets the value of the length property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setLength(NullableInt32 value) {
        this.length = value;
    }

    /**
     * Gets the value of the serno property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getSerno() {
        return serno;
    }

    /**
     * Sets the value of the serno property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setSerno(NullableInt64 value) {
        this.serno = value;
    }

    /**
     * Gets the value of the value property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValue() {
        return value;
    }

    /**
     * Sets the value of the value property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * Gets the value of the valueStringId property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getValueStringId() {
        return valueStringId;
    }

    /**
     * Sets the value of the valueStringId property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setValueStringId(NullableInt64 value) {
        this.valueStringId = value;
    }

    /**
     * Gets the value of the valueLevel property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getValueLevel() {
        return valueLevel;
    }

    /**
     * Sets the value of the valueLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setValueLevel(NullableDecimal value) {
        this.valueLevel = value;
    }

    /**
     * Gets the value of the editReason property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEditReason() {
        return editReason;
    }

    /**
     * Sets the value of the editReason property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEditReason(String value) {
        this.editReason = value;
    }

    /**
     * Gets the value of the isvaluelocalizable property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getIsvaluelocalizable() {
        return isvaluelocalizable;
    }

    /**
     * Sets the value of the isvaluelocalizable property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setIsvaluelocalizable(NullableInt16 value) {
        this.isvaluelocalizable = value;
    }

    /**
     * Gets the value of the allowedvaluelevel property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getAllowedvaluelevel() {
        return allowedvaluelevel;
    }

    /**
     * Sets the value of the allowedvaluelevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setAllowedvaluelevel(NullableInt16 value) {
        this.allowedvaluelevel = value;
    }

}
