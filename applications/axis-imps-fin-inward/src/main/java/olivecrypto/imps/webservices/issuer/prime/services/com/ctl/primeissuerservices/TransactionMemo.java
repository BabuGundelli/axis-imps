
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TransactionMemo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TransactionMemo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TransactionSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="TransactionPartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="MemoType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CreateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InactiveDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Message" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TransactionMemo", propOrder = {
    "transactionSerno",
    "transactionPartitionKey",
    "memoType",
    "createDate",
    "inactiveDate",
    "message"
})
public class TransactionMemo {

    @XmlElement(name = "TransactionSerno")
    protected long transactionSerno;
    @XmlElement(name = "TransactionPartitionKey")
    protected long transactionPartitionKey;
    @XmlElement(name = "MemoType")
    protected String memoType;
    @XmlElement(name = "CreateDate")
    protected String createDate;
    @XmlElement(name = "InactiveDate")
    protected String inactiveDate;
    @XmlElement(name = "Message")
    protected String message;

    /**
     * Gets the value of the transactionSerno property.
     * 
     */
    public long getTransactionSerno() {
        return transactionSerno;
    }

    /**
     * Sets the value of the transactionSerno property.
     * 
     */
    public void setTransactionSerno(long value) {
        this.transactionSerno = value;
    }

    /**
     * Gets the value of the transactionPartitionKey property.
     * 
     */
    public long getTransactionPartitionKey() {
        return transactionPartitionKey;
    }

    /**
     * Sets the value of the transactionPartitionKey property.
     * 
     */
    public void setTransactionPartitionKey(long value) {
        this.transactionPartitionKey = value;
    }

    /**
     * Gets the value of the memoType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMemoType() {
        return memoType;
    }

    /**
     * Sets the value of the memoType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMemoType(String value) {
        this.memoType = value;
    }

    /**
     * Gets the value of the createDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreateDate() {
        return createDate;
    }

    /**
     * Sets the value of the createDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreateDate(String value) {
        this.createDate = value;
    }

    /**
     * Gets the value of the inactiveDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInactiveDate() {
        return inactiveDate;
    }

    /**
     * Sets the value of the inactiveDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInactiveDate(String value) {
        this.inactiveDate = value;
    }

    /**
     * Gets the value of the message property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the value of the message property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMessage(String value) {
        this.message = value;
    }

}
