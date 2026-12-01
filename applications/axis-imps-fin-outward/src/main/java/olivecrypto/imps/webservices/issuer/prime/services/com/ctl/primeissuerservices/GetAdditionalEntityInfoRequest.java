
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GetAdditionalEntityInfoRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GetAdditionalEntityInfoRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Entity" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalInfoEntity"/>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AdditionalInfoReference"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IncludeReplacedCards" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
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
@XmlType(name = "GetAdditionalEntityInfoRequest", propOrder = {
    "entity",
    "reference",
    "number",
    "includeReplacedCards",
    "excludeInactiveAccounts"
})
public class GetAdditionalEntityInfoRequest
    extends APIArguments
{

    @XmlElement(name = "Entity", required = true)
    @XmlSchemaType(name = "string")
    protected AdditionalInfoEntity entity;
    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected AdditionalInfoReference reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "IncludeReplacedCards")
    protected boolean includeReplacedCards;
    @XmlElement(name = "ExcludeInactiveAccounts")
    protected boolean excludeInactiveAccounts;

    /**
     * Gets the value of the entity property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalInfoEntity }
     *     
     */
    public AdditionalInfoEntity getEntity() {
        return entity;
    }

    /**
     * Sets the value of the entity property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalInfoEntity }
     *     
     */
    public void setEntity(AdditionalInfoEntity value) {
        this.entity = value;
    }

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalInfoReference }
     *     
     */
    public AdditionalInfoReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalInfoReference }
     *     
     */
    public void setReference(AdditionalInfoReference value) {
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
