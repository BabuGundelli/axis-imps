
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentPlanRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentPlanRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="TrxnAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="InstalmentType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}BusinessAreaType"/>
 *         &lt;element name="TransactionType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}InstalmentPlanTransactionType"/>
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FirstInstalmentDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DelayFirstPaymentBy" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="NumberOfPlans" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt32"/>
 *         &lt;element name="PlanTypeShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PlanGroupShortCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardProfileLinkAcquirerID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardProfileLinkMerchantID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentPlanRequest", propOrder = {
    "trxnAmount",
    "instalmentType",
    "transactionType",
    "currency",
    "firstInstalmentDate",
    "cardNumber",
    "delayFirstPaymentBy",
    "numberOfPlans",
    "planTypeShortCode",
    "planGroupShortCode",
    "cardProfileLinkAcquirerID",
    "cardProfileLinkMerchantID"
})
public class InstalmentPlanRequest
    extends APIArguments
{

    @XmlElement(name = "TrxnAmount", required = true)
    protected BigDecimal trxnAmount;
    @XmlElement(name = "InstalmentType", required = true)
    @XmlSchemaType(name = "string")
    protected BusinessAreaType instalmentType;
    @XmlElement(name = "TransactionType", required = true)
    @XmlSchemaType(name = "string")
    protected InstalmentPlanTransactionType transactionType;
    @XmlElement(name = "Currency")
    protected String currency;
    @XmlElement(name = "FirstInstalmentDate")
    protected String firstInstalmentDate;
    @XmlElement(name = "CardNumber")
    protected String cardNumber;
    @XmlElement(name = "DelayFirstPaymentBy")
    protected int delayFirstPaymentBy;
    @XmlElement(name = "NumberOfPlans", required = true)
    protected NullableInt32 numberOfPlans;
    @XmlElement(name = "PlanTypeShortCode")
    protected String planTypeShortCode;
    @XmlElement(name = "PlanGroupShortCode")
    protected String planGroupShortCode;
    @XmlElement(name = "CardProfileLinkAcquirerID")
    protected String cardProfileLinkAcquirerID;
    @XmlElement(name = "CardProfileLinkMerchantID")
    protected String cardProfileLinkMerchantID;

    /**
     * Gets the value of the trxnAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTrxnAmount() {
        return trxnAmount;
    }

    /**
     * Sets the value of the trxnAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTrxnAmount(BigDecimal value) {
        this.trxnAmount = value;
    }

    /**
     * Gets the value of the instalmentType property.
     * 
     * @return
     *     possible object is
     *     {@link BusinessAreaType }
     *     
     */
    public BusinessAreaType getInstalmentType() {
        return instalmentType;
    }

    /**
     * Sets the value of the instalmentType property.
     * 
     * @param value
     *     allowed object is
     *     {@link BusinessAreaType }
     *     
     */
    public void setInstalmentType(BusinessAreaType value) {
        this.instalmentType = value;
    }

    /**
     * Gets the value of the transactionType property.
     * 
     * @return
     *     possible object is
     *     {@link InstalmentPlanTransactionType }
     *     
     */
    public InstalmentPlanTransactionType getTransactionType() {
        return transactionType;
    }

    /**
     * Sets the value of the transactionType property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstalmentPlanTransactionType }
     *     
     */
    public void setTransactionType(InstalmentPlanTransactionType value) {
        this.transactionType = value;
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
     * Gets the value of the firstInstalmentDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFirstInstalmentDate() {
        return firstInstalmentDate;
    }

    /**
     * Sets the value of the firstInstalmentDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFirstInstalmentDate(String value) {
        this.firstInstalmentDate = value;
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
     * Gets the value of the delayFirstPaymentBy property.
     * 
     */
    public int getDelayFirstPaymentBy() {
        return delayFirstPaymentBy;
    }

    /**
     * Sets the value of the delayFirstPaymentBy property.
     * 
     */
    public void setDelayFirstPaymentBy(int value) {
        this.delayFirstPaymentBy = value;
    }

    /**
     * Gets the value of the numberOfPlans property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt32 }
     *     
     */
    public NullableInt32 getNumberOfPlans() {
        return numberOfPlans;
    }

    /**
     * Sets the value of the numberOfPlans property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt32 }
     *     
     */
    public void setNumberOfPlans(NullableInt32 value) {
        this.numberOfPlans = value;
    }

    /**
     * Gets the value of the planTypeShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlanTypeShortCode() {
        return planTypeShortCode;
    }

    /**
     * Sets the value of the planTypeShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlanTypeShortCode(String value) {
        this.planTypeShortCode = value;
    }

    /**
     * Gets the value of the planGroupShortCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlanGroupShortCode() {
        return planGroupShortCode;
    }

    /**
     * Sets the value of the planGroupShortCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlanGroupShortCode(String value) {
        this.planGroupShortCode = value;
    }

    /**
     * Gets the value of the cardProfileLinkAcquirerID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardProfileLinkAcquirerID() {
        return cardProfileLinkAcquirerID;
    }

    /**
     * Sets the value of the cardProfileLinkAcquirerID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardProfileLinkAcquirerID(String value) {
        this.cardProfileLinkAcquirerID = value;
    }

    /**
     * Gets the value of the cardProfileLinkMerchantID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardProfileLinkMerchantID() {
        return cardProfileLinkMerchantID;
    }

    /**
     * Sets the value of the cardProfileLinkMerchantID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardProfileLinkMerchantID(String value) {
        this.cardProfileLinkMerchantID = value;
    }

}
