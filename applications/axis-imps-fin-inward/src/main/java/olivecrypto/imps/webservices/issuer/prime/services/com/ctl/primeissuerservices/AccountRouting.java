
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AccountRouting complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AccountRouting">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="FromCardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FromCardSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="TransactionType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AccountRouting", propOrder = {
    "fromCardNumber",
    "fromCardSerno",
    "transactionType"
})
public class AccountRouting {

    @XmlElement(name = "FromCardNumber")
    protected String fromCardNumber;
    @XmlElement(name = "FromCardSerno")
    protected long fromCardSerno;
    @XmlElement(name = "TransactionType")
    protected String transactionType;

    /**
     * Gets the value of the fromCardNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFromCardNumber() {
        return fromCardNumber;
    }

    /**
     * Sets the value of the fromCardNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFromCardNumber(String value) {
        this.fromCardNumber = value;
    }

    /**
     * Gets the value of the fromCardSerno property.
     * 
     */
    public long getFromCardSerno() {
        return fromCardSerno;
    }

    /**
     * Sets the value of the fromCardSerno property.
     * 
     */
    public void setFromCardSerno(long value) {
        this.fromCardSerno = value;
    }

    /**
     * Gets the value of the transactionType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionType() {
        return transactionType;
    }

    /**
     * Sets the value of the transactionType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionType(String value) {
        this.transactionType = value;
    }

}
