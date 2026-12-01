
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AddressUsage complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AddressUsage">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CardPin" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AddressUsageOptions"/>
 *         &lt;element name="StatementInvoice" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AddressUsageOptions"/>
 *         &lt;element name="Mail" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AddressUsageOptions"/>
 *         &lt;element name="Other" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}AddressUsageOptions"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AddressUsage", propOrder = {
    "cardPin",
    "statementInvoice",
    "mail",
    "other"
})
public class AddressUsage {

    @XmlElement(name = "CardPin", required = true)
    @XmlSchemaType(name = "string")
    protected AddressUsageOptions cardPin;
    @XmlElement(name = "StatementInvoice", required = true)
    @XmlSchemaType(name = "string")
    protected AddressUsageOptions statementInvoice;
    @XmlElement(name = "Mail", required = true)
    @XmlSchemaType(name = "string")
    protected AddressUsageOptions mail;
    @XmlElement(name = "Other", required = true)
    @XmlSchemaType(name = "string")
    protected AddressUsageOptions other;

    /**
     * Gets the value of the cardPin property.
     * 
     * @return
     *     possible object is
     *     {@link AddressUsageOptions }
     *     
     */
    public AddressUsageOptions getCardPin() {
        return cardPin;
    }

    /**
     * Sets the value of the cardPin property.
     * 
     * @param value
     *     allowed object is
     *     {@link AddressUsageOptions }
     *     
     */
    public void setCardPin(AddressUsageOptions value) {
        this.cardPin = value;
    }

    /**
     * Gets the value of the statementInvoice property.
     * 
     * @return
     *     possible object is
     *     {@link AddressUsageOptions }
     *     
     */
    public AddressUsageOptions getStatementInvoice() {
        return statementInvoice;
    }

    /**
     * Sets the value of the statementInvoice property.
     * 
     * @param value
     *     allowed object is
     *     {@link AddressUsageOptions }
     *     
     */
    public void setStatementInvoice(AddressUsageOptions value) {
        this.statementInvoice = value;
    }

    /**
     * Gets the value of the mail property.
     * 
     * @return
     *     possible object is
     *     {@link AddressUsageOptions }
     *     
     */
    public AddressUsageOptions getMail() {
        return mail;
    }

    /**
     * Sets the value of the mail property.
     * 
     * @param value
     *     allowed object is
     *     {@link AddressUsageOptions }
     *     
     */
    public void setMail(AddressUsageOptions value) {
        this.mail = value;
    }

    /**
     * Gets the value of the other property.
     * 
     * @return
     *     possible object is
     *     {@link AddressUsageOptions }
     *     
     */
    public AddressUsageOptions getOther() {
        return other;
    }

    /**
     * Sets the value of the other property.
     * 
     * @param value
     *     allowed object is
     *     {@link AddressUsageOptions }
     *     
     */
    public void setOther(AddressUsageOptions value) {
        this.other = value;
    }

}
