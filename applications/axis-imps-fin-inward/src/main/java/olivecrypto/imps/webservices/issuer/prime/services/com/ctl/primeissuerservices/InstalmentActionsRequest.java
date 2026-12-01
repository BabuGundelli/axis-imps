
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentActionsRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentActionsRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentActionReference"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="InstalmentPlanShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Action" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentActionType"/>
 *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DelayPaymentBy" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}TimeDelay" minOccurs="0"/>
 *         &lt;element name="AccelerateRepayments" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfLong" minOccurs="0"/>
 *         &lt;element name="ReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ReversalText" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SimulationTransactionType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}IssuerTransactionTypes"/>
 *         &lt;element name="ReverseInitialFee" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="RefundInterestOnAcceleration" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RefundInterestOnAcceleration"/>
 *         &lt;element name="RefundAccelerationFee" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="AccelerationRepaymentMode" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentActionAccelerationRepaymentMode"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentActionsRequest", propOrder = {
    "reference",
    "number",
    "partitionKey",
    "instalmentPlanShortCode",
    "action",
    "amount",
    "currency",
    "delayPaymentBy",
    "accelerateRepayments",
    "reasonCode",
    "reversalText",
    "simulationTransactionType",
    "reverseInitialFee",
    "refundInterestOnAcceleration",
    "refundAccelerationFee",
    "accelerationRepaymentMode"
})
public class InstalmentActionsRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected InstalmentActionReference reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "PartitionKey")
    protected long partitionKey;
    @XmlElement(name = "InstalmentPlanShortCode")
    protected String instalmentPlanShortCode;
    @XmlElement(name = "Action", required = true)
    @XmlSchemaType(name = "string")
    protected InstalmentActionType action;
    @XmlElement(name = "Amount", required = true)
    protected BigDecimal amount;
    @XmlElement(name = "Currency")
    protected String currency;
    @XmlElement(name = "DelayPaymentBy")
    protected TimeDelay delayPaymentBy;
    @XmlElement(name = "AccelerateRepayments")
    protected ArrayOfLong accelerateRepayments;
    @XmlElement(name = "ReasonCode")
    protected String reasonCode;
    @XmlElement(name = "ReversalText")
    protected String reversalText;
    @XmlElement(name = "SimulationTransactionType", required = true)
    @XmlSchemaType(name = "string")
    protected IssuerTransactionTypes simulationTransactionType;
    @XmlElement(name = "ReverseInitialFee", required = true, type = Boolean.class, nillable = true)
    protected Boolean reverseInitialFee;
    @XmlElement(name = "RefundInterestOnAcceleration", required = true)
    @XmlSchemaType(name = "string")
    protected RefundInterestOnAcceleration refundInterestOnAcceleration;
    @XmlElement(name = "RefundAccelerationFee", required = true, type = Boolean.class, nillable = true)
    protected Boolean refundAccelerationFee;
    @XmlElement(name = "AccelerationRepaymentMode", required = true)
    @XmlSchemaType(name = "string")
    protected InstalmentActionAccelerationRepaymentMode accelerationRepaymentMode;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentActionReference }
     *     
     */
    public InstalmentActionReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentActionReference }
     *     
     */
    public void setReference(InstalmentActionReference value) {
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
     * Gets the value of the instalmentPlanShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstalmentPlanShortCode() {
        return instalmentPlanShortCode;
    }

    /**
     * Sets the value of the instalmentPlanShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstalmentPlanShortCode(String value) {
        this.instalmentPlanShortCode = value;
    }

    /**
     * Gets the value of the action property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentActionType }
     *     
     */
    public InstalmentActionType getAction() {
        return action;
    }

    /**
     * Sets the value of the action property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentActionType }
     *     
     */
    public void setAction(InstalmentActionType value) {
        this.action = value;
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
     * Gets the value of the currency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * Sets the value of the currency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrency(String value) {
        this.currency = value;
    }

    /**
     * Gets the value of the delayPaymentBy property.
     * 
     * @return
     *     possible object is
     *     {@link TimeDelay }
     *     
     */
    public TimeDelay getDelayPaymentBy() {
        return delayPaymentBy;
    }

    /**
     * Sets the value of the delayPaymentBy property.
     * 
     * @param value
     *     allowed object is
     *     {@link TimeDelay }
     *     
     */
    public void setDelayPaymentBy(TimeDelay value) {
        this.delayPaymentBy = value;
    }

    /**
     * Gets the value of the accelerateRepayments property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfLong }
     *     
     */
    public ArrayOfLong getAccelerateRepayments() {
        return accelerateRepayments;
    }

    /**
     * Sets the value of the accelerateRepayments property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfLong }
     *     
     */
    public void setAccelerateRepayments(ArrayOfLong value) {
        this.accelerateRepayments = value;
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
     * Gets the value of the reversalText property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReversalText() {
        return reversalText;
    }

    /**
     * Sets the value of the reversalText property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReversalText(String value) {
        this.reversalText = value;
    }

    /**
     * Gets the value of the simulationTransactionType property.
     * 
     * @return
     *     possible object is
     *     {@link IssuerTransactionTypes }
     *     
     */
    public IssuerTransactionTypes getSimulationTransactionType() {
        return simulationTransactionType;
    }

    /**
     * Sets the value of the simulationTransactionType property.
     * 
     * @param value
     *     allowed object is
     *     {@link IssuerTransactionTypes }
     *     
     */
    public void setSimulationTransactionType(IssuerTransactionTypes value) {
        this.simulationTransactionType = value;
    }

    /**
     * Gets the value of the reverseInitialFee property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isReverseInitialFee() {
        return reverseInitialFee;
    }

    /**
     * Sets the value of the reverseInitialFee property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setReverseInitialFee(Boolean value) {
        this.reverseInitialFee = value;
    }

    /**
     * Gets the value of the refundInterestOnAcceleration property.
     * 
     * @return
     *     possible object is
     *     {@link RefundInterestOnAcceleration }
     *     
     */
    public RefundInterestOnAcceleration getRefundInterestOnAcceleration() {
        return refundInterestOnAcceleration;
    }

    /**
     * Sets the value of the refundInterestOnAcceleration property.
     * 
     * @param value
     *     allowed object is
     *     {@link RefundInterestOnAcceleration }
     *     
     */
    public void setRefundInterestOnAcceleration(RefundInterestOnAcceleration value) {
        this.refundInterestOnAcceleration = value;
    }

    /**
     * Gets the value of the refundAccelerationFee property.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isRefundAccelerationFee() {
        return refundAccelerationFee;
    }

    /**
     * Sets the value of the refundAccelerationFee property.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setRefundAccelerationFee(Boolean value) {
        this.refundAccelerationFee = value;
    }

    /**
     * Gets the value of the accelerationRepaymentMode property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentActionAccelerationRepaymentMode }
     *     
     */
    public InstalmentActionAccelerationRepaymentMode getAccelerationRepaymentMode() {
        return accelerationRepaymentMode;
    }

    /**
     * Sets the value of the accelerationRepaymentMode property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentActionAccelerationRepaymentMode }
     *     
     */
    public void setAccelerationRepaymentMode(InstalmentActionAccelerationRepaymentMode value) {
        this.accelerationRepaymentMode = value;
    }

}
