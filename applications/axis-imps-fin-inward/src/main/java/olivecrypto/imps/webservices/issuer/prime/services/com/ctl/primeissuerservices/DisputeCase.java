
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DisputeCase complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="DisputeCase">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CaseID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CaseStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ResolutionCode1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DisputeStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Phase" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OriginalTransactionAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="FirstChargebackAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="SecondChargebackAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="CardholderAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="OutstandingAmount" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="DisputeInitiationDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ClosingDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OriginalTransactionDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OriginalTransactionCurrency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DisputeCase", propOrder = {
    "caseID",
    "caseStatus",
    "resolutionCode1",
    "disputeStatus",
    "phase",
    "originalTransactionAmount",
    "firstChargebackAmount",
    "secondChargebackAmount",
    "cardholderAmount",
    "outstandingAmount",
    "disputeInitiationDate",
    "closingDate",
    "originalTransactionDate",
    "originalTransactionCurrency"
})
public class DisputeCase {

    @XmlElement(name = "CaseID")
    protected String caseID;
    @XmlElement(name = "CaseStatus")
    protected String caseStatus;
    @XmlElement(name = "ResolutionCode1")
    protected String resolutionCode1;
    @XmlElement(name = "DisputeStatus")
    protected String disputeStatus;
    @XmlElement(name = "Phase")
    protected String phase;
    @XmlElement(name = "OriginalTransactionAmount", required = true)
    protected NullableDecimal originalTransactionAmount;
    @XmlElement(name = "FirstChargebackAmount", required = true)
    protected NullableDecimal firstChargebackAmount;
    @XmlElement(name = "SecondChargebackAmount", required = true)
    protected NullableDecimal secondChargebackAmount;
    @XmlElement(name = "CardholderAmount", required = true)
    protected NullableDecimal cardholderAmount;
    @XmlElement(name = "OutstandingAmount", required = true)
    protected NullableDecimal outstandingAmount;
    @XmlElement(name = "DisputeInitiationDate")
    protected String disputeInitiationDate;
    @XmlElement(name = "ClosingDate")
    protected String closingDate;
    @XmlElement(name = "OriginalTransactionDate")
    protected String originalTransactionDate;
    @XmlElement(name = "OriginalTransactionCurrency")
    protected String originalTransactionCurrency;

    /**
     * Gets the value of the caseID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCaseID() {
        return caseID;
    }

    /**
     * Sets the value of the caseID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCaseID(String value) {
        this.caseID = value;
    }

    /**
     * Gets the value of the caseStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCaseStatus() {
        return caseStatus;
    }

    /**
     * Sets the value of the caseStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCaseStatus(String value) {
        this.caseStatus = value;
    }

    /**
     * Gets the value of the resolutionCode1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResolutionCode1() {
        return resolutionCode1;
    }

    /**
     * Sets the value of the resolutionCode1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResolutionCode1(String value) {
        this.resolutionCode1 = value;
    }

    /**
     * Gets the value of the disputeStatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDisputeStatus() {
        return disputeStatus;
    }

    /**
     * Sets the value of the disputeStatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDisputeStatus(String value) {
        this.disputeStatus = value;
    }

    /**
     * Gets the value of the phase property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPhase() {
        return phase;
    }

    /**
     * Sets the value of the phase property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPhase(String value) {
        this.phase = value;
    }

    /**
     * Gets the value of the originalTransactionAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getOriginalTransactionAmount() {
        return originalTransactionAmount;
    }

    /**
     * Sets the value of the originalTransactionAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setOriginalTransactionAmount(NullableDecimal value) {
        this.originalTransactionAmount = value;
    }

    /**
     * Gets the value of the firstChargebackAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getFirstChargebackAmount() {
        return firstChargebackAmount;
    }

    /**
     * Sets the value of the firstChargebackAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setFirstChargebackAmount(NullableDecimal value) {
        this.firstChargebackAmount = value;
    }

    /**
     * Gets the value of the secondChargebackAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getSecondChargebackAmount() {
        return secondChargebackAmount;
    }

    /**
     * Sets the value of the secondChargebackAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setSecondChargebackAmount(NullableDecimal value) {
        this.secondChargebackAmount = value;
    }

    /**
     * Gets the value of the cardholderAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getCardholderAmount() {
        return cardholderAmount;
    }

    /**
     * Sets the value of the cardholderAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setCardholderAmount(NullableDecimal value) {
        this.cardholderAmount = value;
    }

    /**
     * Gets the value of the outstandingAmount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getOutstandingAmount() {
        return outstandingAmount;
    }

    /**
     * Sets the value of the outstandingAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setOutstandingAmount(NullableDecimal value) {
        this.outstandingAmount = value;
    }

    /**
     * Gets the value of the disputeInitiationDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDisputeInitiationDate() {
        return disputeInitiationDate;
    }

    /**
     * Sets the value of the disputeInitiationDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDisputeInitiationDate(String value) {
        this.disputeInitiationDate = value;
    }

    /**
     * Gets the value of the closingDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClosingDate() {
        return closingDate;
    }

    /**
     * Sets the value of the closingDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClosingDate(String value) {
        this.closingDate = value;
    }

    /**
     * Gets the value of the originalTransactionDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOriginalTransactionDate() {
        return originalTransactionDate;
    }

    /**
     * Sets the value of the originalTransactionDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOriginalTransactionDate(String value) {
        this.originalTransactionDate = value;
    }

    /**
     * Gets the value of the originalTransactionCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOriginalTransactionCurrency() {
        return originalTransactionCurrency;
    }

    /**
     * Sets the value of the originalTransactionCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOriginalTransactionCurrency(String value) {
        this.originalTransactionCurrency = value;
    }

}
