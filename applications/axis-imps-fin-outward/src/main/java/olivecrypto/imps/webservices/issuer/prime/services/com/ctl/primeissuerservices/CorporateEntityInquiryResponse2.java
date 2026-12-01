
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CorporateEntityInquiryResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CorporateEntityInquiryResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIResponse">
 *       &lt;sequence>
 *         &lt;element name="HierarchyTypeCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Company" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}LevelDetails" minOccurs="0"/>
 *         &lt;element name="Agreement" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}LevelDetails" minOccurs="0"/>
 *         &lt;element name="Department" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}LevelDetails" minOccurs="0"/>
 *         &lt;element name="Card" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}LevelDetails" minOccurs="0"/>
 *         &lt;element name="CardEntity" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CardEntityDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CorporateEntityInquiryResponse", propOrder = {
    "hierarchyTypeCategory",
    "company",
    "agreement",
    "department",
    "card",
    "cardEntity"
})
public class CorporateEntityInquiryResponse2
    extends APIResponse
{

    @XmlElement(name = "HierarchyTypeCategory")
    protected String hierarchyTypeCategory;
    @XmlElement(name = "Company")
    protected LevelDetails company;
    @XmlElement(name = "Agreement")
    protected LevelDetails agreement;
    @XmlElement(name = "Department")
    protected LevelDetails department;
    @XmlElement(name = "Card")
    protected LevelDetails card;
    @XmlElement(name = "CardEntity")
    protected CardEntityDetails cardEntity;

    /**
     * Gets the value of the agreement property.
     * 
     * @return
     *     possible object is
     *     {@link LevelDetails }
     *     
     */
    public LevelDetails getAgreement() {
        return agreement;
    }

    /**
     * Gets the value of the card property.
     * 
     * @return
     *     possible object is
     *     {@link LevelDetails }
     *     
     */
    public LevelDetails getCard() {
        return card;
    }

    /**
     * Gets the value of the cardEntity property.
     * 
     * @return
     *     possible object is
     *     {@link CardEntityDetails }
     *     
     */
    public CardEntityDetails getCardEntity() {
        return cardEntity;
    }

    /**
     * Gets the value of the company property.
     * 
     * @return
     *     possible object is
     *     {@link LevelDetails }
     *     
     */
    public LevelDetails getCompany() {
        return company;
    }

    /**
     * Gets the value of the department property.
     * 
     * @return
     *     possible object is
     *     {@link LevelDetails }
     *     
     */
    public LevelDetails getDepartment() {
        return department;
    }

    /**
     * Gets the value of the hierarchyTypeCategory property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHierarchyTypeCategory() {
        return hierarchyTypeCategory;
    }

    /**
     * Sets the value of the agreement property.
     * 
     * @param value
     *     allowed object is
     *     {@link LevelDetails }
     *     
     */
    public void setAgreement(LevelDetails value) {
        this.agreement = value;
    }

    /**
     * Sets the value of the card property.
     * 
     * @param value
     *     allowed object is
     *     {@link LevelDetails }
     *     
     */
    public void setCard(LevelDetails value) {
        this.card = value;
    }

    /**
     * Sets the value of the cardEntity property.
     * 
     * @param value
     *     allowed object is
     *     {@link CardEntityDetails }
     *     
     */
    public void setCardEntity(CardEntityDetails value) {
        this.cardEntity = value;
    }

    /**
     * Sets the value of the company property.
     * 
     * @param value
     *     allowed object is
     *     {@link LevelDetails }
     *     
     */
    public void setCompany(LevelDetails value) {
        this.company = value;
    }

    /**
     * Sets the value of the department property.
     * 
     * @param value
     *     allowed object is
     *     {@link LevelDetails }
     *     
     */
    public void setDepartment(LevelDetails value) {
        this.department = value;
    }

    /**
     * Sets the value of the hierarchyTypeCategory property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHierarchyTypeCategory(String value) {
        this.hierarchyTypeCategory = value;
    }

}
