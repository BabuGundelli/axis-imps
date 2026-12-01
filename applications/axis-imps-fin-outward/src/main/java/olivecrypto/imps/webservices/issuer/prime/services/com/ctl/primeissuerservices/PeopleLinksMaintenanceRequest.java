
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PeopleLinksMaintenanceRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="PeopleLinksMaintenanceRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Action" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PeopleLinksActionEnum"/>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PeopleLinksReferenceEnum"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PersonType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}PersonTypeEnum"/>
 *         &lt;element name="PersonId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Relationship" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AgreementId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AgreementAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PeopleLinksMaintenanceRequest", propOrder = {
    "action",
    "reference",
    "number",
    "personType",
    "personId",
    "relationship",
    "agreementId",
    "agreementAmount"
})
public class PeopleLinksMaintenanceRequest
    extends APIArguments
{

    @XmlElement(name = "Action", required = true)
    @XmlSchemaType(name = "string")
    protected PeopleLinksActionEnum action;
    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected PeopleLinksReferenceEnum reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "PersonType", required = true)
    @XmlSchemaType(name = "string")
    protected PersonTypeEnum personType;
    @XmlElement(name = "PersonId")
    protected String personId;
    @XmlElement(name = "Relationship")
    protected String relationship;
    @XmlElement(name = "AgreementId")
    protected String agreementId;
    @XmlElement(name = "AgreementAmount")
    protected String agreementAmount;

    /**
     * Gets the value of the action property.
     * 
     * @return
     *     possible object is
     *     {@link PeopleLinksActionEnum }
     *     
     */
    public PeopleLinksActionEnum getAction() {
        return action;
    }

    /**
     * Sets the value of the action property.
     * 
     * @param value
     *     allowed object is
     *     {@link PeopleLinksActionEnum }
     *     
     */
    public void setAction(PeopleLinksActionEnum value) {
        this.action = value;
    }

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link PeopleLinksReferenceEnum }
     *     
     */
    public PeopleLinksReferenceEnum getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link PeopleLinksReferenceEnum }
     *     
     */
    public void setReference(PeopleLinksReferenceEnum value) {
        this.reference = value;
    }

    /**
     * Gets the value of the number property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the value of the number property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumber(String value) {
        this.number = value;
    }

    /**
     * Gets the value of the personType property.
     * 
     * @return
     *     possible object is
     *     {@link PersonTypeEnum }
     *     
     */
    public PersonTypeEnum getPersonType() {
        return personType;
    }

    /**
     * Sets the value of the personType property.
     * 
     * @param value
     *     allowed object is
     *     {@link PersonTypeEnum }
     *     
     */
    public void setPersonType(PersonTypeEnum value) {
        this.personType = value;
    }

    /**
     * Gets the value of the personId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPersonId() {
        return personId;
    }

    /**
     * Sets the value of the personId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPersonId(String value) {
        this.personId = value;
    }

    /**
     * Gets the value of the relationship property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRelationship() {
        return relationship;
    }

    /**
     * Sets the value of the relationship property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRelationship(String value) {
        this.relationship = value;
    }

    /**
     * Gets the value of the agreementId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgreementId() {
        return agreementId;
    }

    /**
     * Sets the value of the agreementId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgreementId(String value) {
        this.agreementId = value;
    }

    /**
     * Gets the value of the agreementAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgreementAmount() {
        return agreementAmount;
    }

    /**
     * Sets the value of the agreementAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgreementAmount(String value) {
        this.agreementAmount = value;
    }

}
