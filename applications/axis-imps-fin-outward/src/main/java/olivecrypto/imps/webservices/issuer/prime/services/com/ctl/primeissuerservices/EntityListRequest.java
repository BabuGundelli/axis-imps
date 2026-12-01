
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityListRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="EntityListRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityListReference"/>
 *         &lt;element name="Identifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CorporateCustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ListType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityListType"/>
 *         &lt;element name="ListMode" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityListMode"/>
 *         &lt;element name="LinkType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityListLinkType"/>
 *         &lt;element name="LinkScope" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityListLinkScope"/>
 *         &lt;element name="ExtensionFieldsCategoryFilter" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfString" minOccurs="0"/>
 *         &lt;element name="RecalculateExtensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RecalculateExtensions" minOccurs="0"/>
 *         &lt;element name="Paging" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Paging" minOccurs="0"/>
 *         &lt;element name="ExcludeInactiveAccounts" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EntityListRequest", propOrder = {
    "reference",
    "identifier",
    "corporateCustomerNumber",
    "listType",
    "listMode",
    "linkType",
    "linkScope",
    "extensionFieldsCategoryFilter",
    "recalculateExtensions",
    "paging",
    "excludeInactiveAccounts"
})
public class EntityListRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected EntityListReference reference;
    @XmlElement(name = "Identifier")
    protected String identifier;
    @XmlElement(name = "CorporateCustomerNumber")
    protected String corporateCustomerNumber;
    @XmlElement(name = "ListType", required = true)
    @XmlSchemaType(name = "string")
    protected EntityListType listType;
    @XmlElement(name = "ListMode", required = true)
    @XmlSchemaType(name = "string")
    protected EntityListMode listMode;
    @XmlElement(name = "LinkType", required = true)
    @XmlSchemaType(name = "string")
    protected EntityListLinkType linkType;
    @XmlElement(name = "LinkScope", required = true)
    @XmlSchemaType(name = "string")
    protected EntityListLinkScope linkScope;
    @XmlElement(name = "ExtensionFieldsCategoryFilter")
    protected ArrayOfString extensionFieldsCategoryFilter;
    @XmlElement(name = "RecalculateExtensions")
    protected RecalculateExtensions recalculateExtensions;
    @XmlElement(name = "Paging")
    protected Paging paging;
    @XmlElement(name = "ExcludeInactiveAccounts")
    protected boolean excludeInactiveAccounts;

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
     * Gets the value of the extensionFieldsCategoryFilter property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfString }
     *     
     */
    public ArrayOfString getExtensionFieldsCategoryFilter() {
        return extensionFieldsCategoryFilter;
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
     * Gets the value of the linkScope property.
     * 
     * @return
     *     possible object is
     *     {@link EntityListLinkScope }
     *     
     */
    public EntityListLinkScope getLinkScope() {
        return linkScope;
    }

    /**
     * Gets the value of the linkType property.
     * 
     * @return
     *     possible object is
     *     {@link EntityListLinkType }
     *     
     */
    public EntityListLinkType getLinkType() {
        return linkType;
    }

    /**
     * Gets the value of the listMode property.
     * 
     * @return
     *     possible object is
     *     {@link EntityListMode }
     *     
     */
    public EntityListMode getListMode() {
        return listMode;
    }

    /**
     * Gets the value of the listType property.
     * 
     * @return
     *     possible object is
     *     {@link EntityListType }
     *     
     */
    public EntityListType getListType() {
        return listType;
    }

    /**
     * Gets the value of the paging property.
     * 
     * @return
     *     possible object is
     *     {@link Paging }
     *     
     */
    public Paging getPaging() {
        return paging;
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
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link EntityListReference }
     *     
     */
    public EntityListReference getReference() {
        return reference;
    }

    /**
     * Gets the value of the excludeInactiveAccounts property.
     * 
     */
    public boolean isExcludeInactiveAccounts() {
        return excludeInactiveAccounts;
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

    /**
     * Sets the value of the excludeInactiveAccounts property.
     * 
     */
    public void setExcludeInactiveAccounts(boolean value) {
        this.excludeInactiveAccounts = value;
    }

    /**
     * Sets the value of the extensionFieldsCategoryFilter property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfString }
     *     
     */
    public void setExtensionFieldsCategoryFilter(ArrayOfString value) {
        this.extensionFieldsCategoryFilter = value;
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
     * Sets the value of the linkScope property.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityListLinkScope }
     *     
     */
    public void setLinkScope(EntityListLinkScope value) {
        this.linkScope = value;
    }

    /**
     * Sets the value of the linkType property.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityListLinkType }
     *     
     */
    public void setLinkType(EntityListLinkType value) {
        this.linkType = value;
    }

    /**
     * Sets the value of the listMode property.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityListMode }
     *     
     */
    public void setListMode(EntityListMode value) {
        this.listMode = value;
    }

    /**
     * Sets the value of the listType property.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityListType }
     *     
     */
    public void setListType(EntityListType value) {
        this.listType = value;
    }

    /**
     * Sets the value of the paging property.
     * 
     * @param value
     *     allowed object is
     *     {@link Paging }
     *     
     */
    public void setPaging(Paging value) {
        this.paging = value;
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
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityListReference }
     *     
     */
    public void setReference(EntityListReference value) {
        this.reference = value;
    }

}
