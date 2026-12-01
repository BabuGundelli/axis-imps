
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentAmortizationData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentAmortizationData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RepaymentSequence" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt16"/>
 *         &lt;element name="InitialAmortizationDate" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDateTime"/>
 *         &lt;element name="ActualAmortizationDate" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDateTime"/>
 *         &lt;element name="ReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MessageType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Amount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentAmortizationData", propOrder = {
    "repaymentSequence",
    "initialAmortizationDate",
    "actualAmortizationDate",
    "reasonCode",
    "status",
    "messageType",
    "amount",
    "description"
})
public class InstalmentAmortizationData {

    @XmlElement(name = "RepaymentSequence", required = true)
    protected NullableInt16 repaymentSequence;
    @XmlElement(name = "InitialAmortizationDate", required = true)
    protected NullableDateTime initialAmortizationDate;
    @XmlElement(name = "ActualAmortizationDate", required = true)
    protected NullableDateTime actualAmortizationDate;
    @XmlElement(name = "ReasonCode")
    protected String reasonCode;
    @XmlElement(name = "Status")
    protected String status;
    @XmlElement(name = "MessageType")
    protected String messageType;
    @XmlElement(name = "Amount", required = true)
    protected NullableDecimal amount;
    @XmlElement(name = "Description")
    protected String description;

    /**
     * Gets the value of the repaymentSequence property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getRepaymentSequence() {
        return repaymentSequence;
    }

    /**
     * Sets the value of the repaymentSequence property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setRepaymentSequence(NullableInt16 value) {
        this.repaymentSequence = value;
    }

    /**
     * Gets the value of the initialAmortizationDate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDateTime }
     *     
     */
    public NullableDateTime getInitialAmortizationDate() {
        return initialAmortizationDate;
    }

    /**
     * Sets the value of the initialAmortizationDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDateTime }
     *     
     */
    public void setInitialAmortizationDate(NullableDateTime value) {
        this.initialAmortizationDate = value;
    }

    /**
     * Gets the value of the actualAmortizationDate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDateTime }
     *     
     */
    public NullableDateTime getActualAmortizationDate() {
        return actualAmortizationDate;
    }

    /**
     * Sets the value of the actualAmortizationDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDateTime }
     *     
     */
    public void setActualAmortizationDate(NullableDateTime value) {
        this.actualAmortizationDate = value;
    }

    /**
     * Gets the value of the reasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReasonCode() {
        return reasonCode;
    }

    /**
     * Sets the value of the reasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReasonCode(String value) {
        this.reasonCode = value;
    }

    /**
     * Gets the value of the status property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the value of the status property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatus(String value) {
        this.status = value;
    }

    /**
     * Gets the value of the messageType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMessageType() {
        return messageType;
    }

    /**
     * Sets the value of the messageType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMessageType(String value) {
        this.messageType = value;
    }

    /**
     * Gets the value of the amount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getAmount() {
        return amount;
    }

    /**
     * Sets the value of the amount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setAmount(NullableDecimal value) {
        this.amount = value;
    }

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

}
