
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="EntityReferenceNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TabIndicator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FromRow" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="ToRow" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Direction" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SortField" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InquiryLevel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IncludeInstalmentExtensions" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="ExtensionFieldCategories" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfString" minOccurs="0"/>
 *         &lt;element name="RecalculateExtensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RecalculateExtensions" minOccurs="0"/>
 *         &lt;element name="CorporateCustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentInquiryRequest", propOrder = {
    "entityReferenceNumber",
    "tabIndicator",
    "fromRow",
    "toRow",
    "direction",
    "sortField",
    "inquiryLevel",
    "status",
    "includeInstalmentExtensions",
    "extensionFieldCategories",
    "recalculateExtensions",
    "corporateCustomerNumber"
})
public class InstalmentInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "EntityReferenceNumber")
    protected String entityReferenceNumber;
    @XmlElement(name = "TabIndicator")
    protected String tabIndicator;
    @XmlElement(name = "FromRow")
    protected long fromRow;
    @XmlElement(name = "ToRow")
    protected long toRow;
    @XmlElement(name = "Direction")
    protected String direction;
    @XmlElement(name = "SortField")
    protected String sortField;
    @XmlElement(name = "InquiryLevel")
    protected String inquiryLevel;
    @XmlElement(name = "Status")
    protected String status;
    @XmlElement(name = "IncludeInstalmentExtensions")
    protected boolean includeInstalmentExtensions;
    @XmlElement(name = "ExtensionFieldCategories")
    protected ArrayOfString extensionFieldCategories;
    @XmlElement(name = "RecalculateExtensions")
    protected RecalculateExtensions recalculateExtensions;
    @XmlElement(name = "CorporateCustomerNumber")
    protected String corporateCustomerNumber;

    /**
     * Gets the value of the entityReferenceNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntityReferenceNumber() {
        return entityReferenceNumber;
    }

    /**
     * Sets the value of the entityReferenceNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntityReferenceNumber(String value) {
        this.entityReferenceNumber = value;
    }

    /**
     * Gets the value of the tabIndicator property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTabIndicator() {
        return tabIndicator;
    }

    /**
     * Sets the value of the tabIndicator property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTabIndicator(String value) {
        this.tabIndicator = value;
    }

    /**
     * Gets the value of the fromRow property.
     * 
     */
    public long getFromRow() {
        return fromRow;
    }

    /**
     * Sets the value of the fromRow property.
     * 
     */
    public void setFromRow(long value) {
        this.fromRow = value;
    }

    /**
     * Gets the value of the toRow property.
     * 
     */
    public long getToRow() {
        return toRow;
    }

    /**
     * Sets the value of the toRow property.
     * 
     */
    public void setToRow(long value) {
        this.toRow = value;
    }

    /**
     * Gets the value of the direction property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirection() {
        return direction;
    }

    /**
     * Sets the value of the direction property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirection(String value) {
        this.direction = value;
    }

    /**
     * Gets the value of the sortField property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSortField() {
        return sortField;
    }

    /**
     * Sets the value of the sortField property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSortField(String value) {
        this.sortField = value;
    }

    /**
     * Gets the value of the inquiryLevel property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInquiryLevel() {
        return inquiryLevel;
    }

    /**
     * Sets the value of the inquiryLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInquiryLevel(String value) {
        this.inquiryLevel = value;
    }

    /**
     * Gets the value of the status property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the value of the status property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatus(String value) {
        this.status = value;
    }

    /**
     * Gets the value of the includeInstalmentExtensions property.
     * 
     */
    public boolean isIncludeInstalmentExtensions() {
        return includeInstalmentExtensions;
    }

    /**
     * Sets the value of the includeInstalmentExtensions property.
     * 
     */
    public void setIncludeInstalmentExtensions(boolean value) {
        this.includeInstalmentExtensions = value;
    }

    /**
     * Gets the value of the extensionFieldCategories property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfString }
     *     
     */
    public ArrayOfString getExtensionFieldCategories() {
        return extensionFieldCategories;
    }

    /**
     * Sets the value of the extensionFieldCategories property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfString }
     *     
     */
    public void setExtensionFieldCategories(ArrayOfString value) {
        this.extensionFieldCategories = value;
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

    /**
     * Gets the value of the corporateCustomerNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCorporateCustomerNumber() {
        return corporateCustomerNumber;
    }

    /**
     * Sets the value of the corporateCustomerNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCorporateCustomerNumber(String value) {
        this.corporateCustomerNumber = value;
    }

}
