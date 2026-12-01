
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for EntityInquiryRequestBase complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="EntityInquiryRequestBase">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Paging" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}Paging" minOccurs="0"/>
 *         &lt;element name="Entity" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}EntityType"/>
 *         &lt;element name="IncludeReplacedCards" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="RecalculateExtensions" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RecalculateExtensions" minOccurs="0"/>
 *         &lt;element name="ExtensionFieldsCategoryFilter" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfString" minOccurs="0"/>
 *         &lt;element name="IncludeRouting" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RoutingType"/>
 *         &lt;element name="IncludeAddresses" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AddressOption"/>
 *         &lt;element name="IncludeRiskDomains" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="IncludeFees" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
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
@XmlType(name = "EntityInquiryRequestBase", propOrder = {
    "paging",
    "entity",
    "includeReplacedCards",
    "recalculateExtensions",
    "extensionFieldsCategoryFilter",
    "includeRouting",
    "includeAddresses",
    "includeRiskDomains",
    "includeFees",
    "excludeInactiveAccounts"
})
@XmlSeeAlso({
    EntityInquiryByExtensionFieldsRequest.class,
    EntityInquiryRequest.class
})
public class EntityInquiryRequestBase
    extends APIArguments
{

    @XmlElement(name = "Paging")
    protected Paging paging;
    @XmlElement(name = "Entity", required = true)
    @XmlSchemaType(name = "string")
    protected EntityType entity;
    @XmlElement(name = "IncludeReplacedCards")
    protected boolean includeReplacedCards;
    @XmlElement(name = "RecalculateExtensions")
    protected RecalculateExtensions recalculateExtensions;
    @XmlElement(name = "ExtensionFieldsCategoryFilter")
    protected ArrayOfString extensionFieldsCategoryFilter;
    @XmlElement(name = "IncludeRouting", required = true)
    @XmlSchemaType(name = "string")
    protected RoutingType includeRouting;
    @XmlElement(name = "IncludeAddresses", required = true)
    @XmlSchemaType(name = "string")
    protected AddressOption includeAddresses;
    @XmlElement(name = "IncludeRiskDomains")
    protected boolean includeRiskDomains;
    @XmlElement(name = "IncludeFees")
    protected boolean includeFees;
    @XmlElement(name = "ExcludeInactiveAccounts")
    protected boolean excludeInactiveAccounts;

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
     * Gets the value of the entity property.
     * 
     * @return
     *     possible object is
     *     {@link EntityType }
     *     
     */
    public EntityType getEntity() {
        return entity;
    }

    /**
     * Sets the value of the entity property.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityType }
     *     
     */
    public void setEntity(EntityType value) {
        this.entity = value;
    }

    /**
     * Gets the value of the includeReplacedCards property.
     * 
     */
    public boolean isIncludeReplacedCards() {
        return includeReplacedCards;
    }

    /**
     * Sets the value of the includeReplacedCards property.
     * 
     */
    public void setIncludeReplacedCards(boolean value) {
        this.includeReplacedCards = value;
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
     * Gets the value of the includeRouting property.
     * 
     * @return
     *     possible object is
     *     {@link RoutingType }
     *     
     */
    public RoutingType getIncludeRouting() {
        return includeRouting;
    }

    /**
     * Sets the value of the includeRouting property.
     * 
     * @param value
     *     allowed object is
     *     {@link RoutingType }
     *     
     */
    public void setIncludeRouting(RoutingType value) {
        this.includeRouting = value;
    }

    /**
     * Gets the value of the includeAddresses property.
     * 
     * @return
     *     possible object is
     *     {@link AddressOption }
     *     
     */
    public AddressOption getIncludeAddresses() {
        return includeAddresses;
    }

    /**
     * Sets the value of the includeAddresses property.
     * 
     * @param value
     *     allowed object is
     *     {@link AddressOption }
     *     
     */
    public void setIncludeAddresses(AddressOption value) {
        this.includeAddresses = value;
    }

    /**
     * Gets the value of the includeRiskDomains property.
     * 
     */
    public boolean isIncludeRiskDomains() {
        return includeRiskDomains;
    }

    /**
     * Sets the value of the includeRiskDomains property.
     * 
     */
    public void setIncludeRiskDomains(boolean value) {
        this.includeRiskDomains = value;
    }

    /**
     * Gets the value of the includeFees property.
     * 
     */
    public boolean isIncludeFees() {
        return includeFees;
    }

    /**
     * Sets the value of the includeFees property.
     * 
     */
    public void setIncludeFees(boolean value) {
        this.includeFees = value;
    }

    /**
     * Gets the value of the excludeInactiveAccounts property.
     * 
     */
    public boolean isExcludeInactiveAccounts() {
        return excludeInactiveAccounts;
    }

    /**
     * Sets the value of the excludeInactiveAccounts property.
     * 
     */
    public void setExcludeInactiveAccounts(boolean value) {
        this.excludeInactiveAccounts = value;
    }

}
