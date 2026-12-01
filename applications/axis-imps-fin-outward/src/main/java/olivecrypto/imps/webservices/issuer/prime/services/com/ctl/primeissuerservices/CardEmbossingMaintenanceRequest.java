
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CardEmbossingMaintenanceRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CardEmbossingMaintenanceRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CardEmbossingReference"/>
 *         &lt;element name="Identifier" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Action" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CardEmbossingAction"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CardEmbossingMaintenanceRequest", propOrder = {
    "reference",
    "identifier",
    "action"
})
public class CardEmbossingMaintenanceRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected CardEmbossingReference reference;
    @XmlElement(name = "Identifier")
    protected String identifier;
    @XmlElement(name = "Action", required = true)
    @XmlSchemaType(name = "string")
    protected CardEmbossingAction action;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link CardEmbossingReference }
     *     
     */
    public CardEmbossingReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link CardEmbossingReference }
     *     
     */
    public void setReference(CardEmbossingReference value) {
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
     * Gets the value of the action property.
     * 
     * @return
     *     possible object is
     *     {@link CardEmbossingAction }
     *     
     */
    public CardEmbossingAction getAction() {
        return action;
    }

    /**
     * Sets the value of the action property.
     * 
     * @param value
     *     allowed object is
     *     {@link CardEmbossingAction }
     *     
     */
    public void setAction(CardEmbossingAction value) {
        this.action = value;
    }

}
