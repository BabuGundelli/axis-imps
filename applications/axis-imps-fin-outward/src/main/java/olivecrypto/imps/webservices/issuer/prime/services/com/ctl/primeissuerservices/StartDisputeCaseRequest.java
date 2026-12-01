
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for StartDisputeCaseRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="StartDisputeCaseRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="TransactionSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="PartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Comments" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Reason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Priority" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="SyncRequest" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Fraud" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ReportedDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ReportedMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "StartDisputeCaseRequest", propOrder = {
    "transactionSerno",
    "partitionKey",
    "comments",
    "reason",
    "priority",
    "syncRequest",
    "amount",
    "fraud",
    "reportedDate",
    "reportedMethod"
})
public class StartDisputeCaseRequest
    extends APIArguments
{

    @XmlElement(name = "TransactionSerno")
    protected long transactionSerno;
    @XmlElement(name = "PartitionKey")
    protected long partitionKey;
    @XmlElement(name = "Comments")
    protected String comments;
    @XmlElement(name = "Reason")
    protected String reason;
    @XmlElement(name = "Priority")
    protected int priority;
    @XmlElement(name = "SyncRequest")
    protected int syncRequest;
    @XmlElement(name = "Amount", required = true)
    protected BigDecimal amount;
    @XmlElement(name = "Fraud")
    protected int fraud;
    @XmlElement(name = "ReportedDate")
    protected String reportedDate;
    @XmlElement(name = "ReportedMethod")
    protected String reportedMethod;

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
     * Gets the value of the partitionKey property.
     * 
     */
    public long getPartitionKey() {
        return partitionKey;
    }

    /**
     * Sets the value of the partitionKey property.
     * 
     */
    public void setPartitionKey(long value) {
        this.partitionKey = value;
    }

    /**
     * Gets the value of the comments property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComments() {
        return comments;
    }

    /**
     * Sets the value of the comments property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComments(String value) {
        this.comments = value;
    }

    /**
     * Gets the value of the reason property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReason() {
        return reason;
    }

    /**
     * Sets the value of the reason property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReason(String value) {
        this.reason = value;
    }

    /**
     * Gets the value of the priority property.
     * 
     */
    public int getPriority() {
        return priority;
    }

    /**
     * Sets the value of the priority property.
     * 
     */
    public void setPriority(int value) {
        this.priority = value;
    }

    /**
     * Gets the value of the syncRequest property.
     * 
     */
    public int getSyncRequest() {
        return syncRequest;
    }

    /**
     * Sets the value of the syncRequest property.
     * 
     */
    public void setSyncRequest(int value) {
        this.syncRequest = value;
    }

    /**
     * Gets the value of the amount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAmount() {
        return amount;
    }

    /**
     * Sets the value of the amount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAmount(BigDecimal value) {
        this.amount = value;
    }

    /**
     * Gets the value of the fraud property.
     * 
     */
    public int getFraud() {
        return fraud;
    }

    /**
     * Sets the value of the fraud property.
     * 
     */
    public void setFraud(int value) {
        this.fraud = value;
    }

    /**
     * Gets the value of the reportedDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReportedDate() {
        return reportedDate;
    }

    /**
     * Sets the value of the reportedDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReportedDate(String value) {
        this.reportedDate = value;
    }

    /**
     * Gets the value of the reportedMethod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReportedMethod() {
        return reportedMethod;
    }

    /**
     * Sets the value of the reportedMethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReportedMethod(String value) {
        this.reportedMethod = value;
    }

}
