
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for BankAccountMaintenanceRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="BankAccountMaintenanceRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Action" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}BankAccountAction"/>
 *         &lt;element name="CardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="CustIdNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BankAccDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}BankAccountDetails" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BankAccountMaintenanceRequest", propOrder = {
    "action",
    "cardNumber",
    "cardSerno",
    "custIdNumber",
    "bankAccDetails"
})
public class BankAccountMaintenanceRequest
    extends APIArguments
{

    @XmlElement(name = "Action", required = true)
    @XmlSchemaType(name = "string")
    protected BankAccountAction action;
    @XmlElement(name = "CardNumber")
    protected String cardNumber;
    @XmlElement(name = "CardSerno")
    protected long cardSerno;
    @XmlElement(name = "CustIdNumber")
    protected String custIdNumber;
    @XmlElement(name = "BankAccDetails")
    protected BankAccountDetails bankAccDetails;

    /**
     * Gets the value of the action property.
     * 
     * @return
     *     possible object is
     *     {@link BankAccountAction }
     *     
     */
    public BankAccountAction getAction() {
        return action;
    }

    /**
     * Sets the value of the action property.
     * 
     * @param value
     *     allowed object is
     *     {@link BankAccountAction }
     *     
     */
    public void setAction(BankAccountAction value) {
        this.action = value;
    }

    /**
     * Gets the value of the cardNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardNumber() {
        return cardNumber;
    }

    /**
     * Sets the value of the cardNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardNumber(String value) {
        this.cardNumber = value;
    }

    /**
     * Gets the value of the cardSerno property.
     * 
     */
    public long getCardSerno() {
        return cardSerno;
    }

    /**
     * Sets the value of the cardSerno property.
     * 
     */
    public void setCardSerno(long value) {
        this.cardSerno = value;
    }

    /**
     * Gets the value of the custIdNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustIdNumber() {
        return custIdNumber;
    }

    /**
     * Sets the value of the custIdNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustIdNumber(String value) {
        this.custIdNumber = value;
    }

    /**
     * Gets the value of the bankAccDetails property.
     * 
     * @return
     *     possible object is
     *     {@link BankAccountDetails }
     *     
     */
    public BankAccountDetails getBankAccDetails() {
        return bankAccDetails;
    }

    /**
     * Sets the value of the bankAccDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link BankAccountDetails }
     *     
     */
    public void setBankAccDetails(BankAccountDetails value) {
        this.bankAccDetails = value;
    }

}
