
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CorporateEntityInquiryRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CorporateEntityInquiryRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CorporateReference"/>
 *         &lt;element name="Identifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CompanyDetailLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DetailLevel"/>
 *         &lt;element name="AgreementDetailLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DetailLevel"/>
 *         &lt;element name="DepartmentDetailLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DetailLevel"/>
 *         &lt;element name="CardDetailLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DetailLevel"/>
 *         &lt;element name="CardEntityDetailLevel" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DetailLevel"/>
 *         &lt;element name="ExtensionFieldsCategoryFilter" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfString" minOccurs="0"/>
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
@XmlType(name = "CorporateEntityInquiryRequest", propOrder = {
    "reference",
    "identifier",
    "customerNumber",
    "companyDetailLevel",
    "agreementDetailLevel",
    "departmentDetailLevel",
    "cardDetailLevel",
    "cardEntityDetailLevel",
    "extensionFieldsCategoryFilter",
    "recalculateExtensions"
})
public class CorporateEntityInquiryRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected CorporateReference reference;
    @XmlElement(name = "Identifier")
    protected String identifier;
    @XmlElement(name = "CustomerNumber")
    protected String customerNumber;
    @XmlElement(name = "CompanyDetailLevel", required = true)
    @XmlSchemaType(name = "string")
    protected DetailLevel companyDetailLevel;
    @XmlElement(name = "AgreementDetailLevel", required = true)
    @XmlSchemaType(name = "string")
    protected DetailLevel agreementDetailLevel;
    @XmlElement(name = "DepartmentDetailLevel", required = true)
    @XmlSchemaType(name = "string")
    protected DetailLevel departmentDetailLevel;
    @XmlElement(name = "CardDetailLevel", required = true)
    @XmlSchemaType(name = "string")
    protected DetailLevel cardDetailLevel;
    @XmlElement(name = "CardEntityDetailLevel", required = true)
    @XmlSchemaType(name = "string")
    protected DetailLevel cardEntityDetailLevel;
    @XmlElement(name = "ExtensionFieldsCategoryFilter")
    protected ArrayOfString extensionFieldsCategoryFilter;
    @XmlElement(name = "RecalculateExtensions")
    protected RecalculateExtensions recalculateExtensions;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link CorporateReference }
     *     
     */
    public CorporateReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link CorporateReference }
     *     
     */
    public void setReference(CorporateReference value) {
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
     * Gets the value of the companyDetailLevel property.
     * 
     * @return
     *     possible object is
     *     {@link DetailLevel }
     *     
     */
    public DetailLevel getCompanyDetailLevel() {
        return companyDetailLevel;
    }

    /**
     * Sets the value of the companyDetailLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link DetailLevel }
     *     
     */
    public void setCompanyDetailLevel(DetailLevel value) {
        this.companyDetailLevel = value;
    }

    /**
     * Gets the value of the agreementDetailLevel property.
     * 
     * @return
     *     possible object is
     *     {@link DetailLevel }
     *     
     */
    public DetailLevel getAgreementDetailLevel() {
        return agreementDetailLevel;
    }

    /**
     * Sets the value of the agreementDetailLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link DetailLevel }
     *     
     */
    public void setAgreementDetailLevel(DetailLevel value) {
        this.agreementDetailLevel = value;
    }

    /**
     * Gets the value of the departmentDetailLevel property.
     * 
     * @return
     *     possible object is
     *     {@link DetailLevel }
     *     
     */
    public DetailLevel getDepartmentDetailLevel() {
        return departmentDetailLevel;
    }

    /**
     * Sets the value of the departmentDetailLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link DetailLevel }
     *     
     */
    public void setDepartmentDetailLevel(DetailLevel value) {
        this.departmentDetailLevel = value;
    }

    /**
     * Gets the value of the cardDetailLevel property.
     * 
     * @return
     *     possible object is
     *     {@link DetailLevel }
     *     
     */
    public DetailLevel getCardDetailLevel() {
        return cardDetailLevel;
    }

    /**
     * Sets the value of the cardDetailLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link DetailLevel }
     *     
     */
    public void setCardDetailLevel(DetailLevel value) {
        this.cardDetailLevel = value;
    }

    /**
     * Gets the value of the cardEntityDetailLevel property.
     * 
     * @return
     *     possible object is
     *     {@link DetailLevel }
     *     
     */
    public DetailLevel getCardEntityDetailLevel() {
        return cardEntityDetailLevel;
    }

    /**
     * Sets the value of the cardEntityDetailLevel property.
     * 
     * @param value
     *     allowed object is
     *     {@link DetailLevel }
     *     
     */
    public void setCardEntityDetailLevel(DetailLevel value) {
        this.cardEntityDetailLevel = value;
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
