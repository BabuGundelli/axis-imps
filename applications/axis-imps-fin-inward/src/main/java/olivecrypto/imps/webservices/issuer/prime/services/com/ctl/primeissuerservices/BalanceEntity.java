
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for BalanceEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="BalanceEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="OpeningBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="ClosingBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="ClosingRewardPoints" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MinDueAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="OverDueAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PrintDueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CreditLimit" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="BankAccNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PointsAdded" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PointsRedeemed" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalPoints" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="OpeningRewardPoints" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PaymentFreeMonth" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PointsAdjustedDebit" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PointsAdjustedCredit" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PointsExpired" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalDebits" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalCredits" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="WishToPayAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PayInFullAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MinAmountWaived" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalPayments" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="ReturnedPayments" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="BackdatedDebits" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="BackdatedCredits" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="BackdatedPayments" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="BackdatedReturnedPayments" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="OverdueCycles" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="PaymentIndicator" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BalanceEntity", propOrder = {
    "openingBalance",
    "closingBalance",
    "closingRewardPoints",
    "currency",
    "minDueAmount",
    "overDueAmount",
    "dueDate",
    "printDueDate",
    "creditLimit",
    "bankAccNumber",
    "pointsAdded",
    "pointsRedeemed",
    "totalPoints",
    "openingRewardPoints",
    "paymentFreeMonth",
    "pointsAdjustedDebit",
    "pointsAdjustedCredit",
    "pointsExpired",
    "totalDebits",
    "totalCredits",
    "wishToPayAmount",
    "payInFullAmount",
    "minAmountWaived",
    "totalPayments",
    "returnedPayments",
    "backdatedDebits",
    "backdatedCredits",
    "backdatedPayments",
    "backdatedReturnedPayments",
    "overdueCycles",
    "paymentIndicator"
})
public class BalanceEntity {

    @XmlElement(name = "OpeningBalance", required = true)
    protected BigDecimal openingBalance;
    @XmlElement(name = "ClosingBalance", required = true)
    protected BigDecimal closingBalance;
    @XmlElement(name = "ClosingRewardPoints", required = true)
    protected BigDecimal closingRewardPoints;
    @XmlElement(name = "Currency")
    protected String currency;
    @XmlElement(name = "MinDueAmount", required = true)
    protected BigDecimal minDueAmount;
    @XmlElement(name = "OverDueAmount", required = true)
    protected BigDecimal overDueAmount;
    @XmlElement(name = "DueDate")
    protected String dueDate;
    @XmlElement(name = "PrintDueDate")
    protected String printDueDate;
    @XmlElement(name = "CreditLimit", required = true)
    protected BigDecimal creditLimit;
    @XmlElement(name = "BankAccNumber")
    protected String bankAccNumber;
    @XmlElement(name = "PointsAdded", required = true)
    protected BigDecimal pointsAdded;
    @XmlElement(name = "PointsRedeemed", required = true)
    protected BigDecimal pointsRedeemed;
    @XmlElement(name = "TotalPoints", required = true)
    protected BigDecimal totalPoints;
    @XmlElement(name = "OpeningRewardPoints", required = true)
    protected BigDecimal openingRewardPoints;
    @XmlElement(name = "PaymentFreeMonth")
    protected String paymentFreeMonth;
    @XmlElement(name = "PointsAdjustedDebit", required = true)
    protected BigDecimal pointsAdjustedDebit;
    @XmlElement(name = "PointsAdjustedCredit", required = true)
    protected BigDecimal pointsAdjustedCredit;
    @XmlElement(name = "PointsExpired", required = true)
    protected BigDecimal pointsExpired;
    @XmlElement(name = "TotalDebits", required = true)
    protected BigDecimal totalDebits;
    @XmlElement(name = "TotalCredits", required = true)
    protected BigDecimal totalCredits;
    @XmlElement(name = "WishToPayAmount", required = true)
    protected BigDecimal wishToPayAmount;
    @XmlElement(name = "PayInFullAmount", required = true)
    protected BigDecimal payInFullAmount;
    @XmlElement(name = "MinAmountWaived", required = true)
    protected BigDecimal minAmountWaived;
    @XmlElement(name = "TotalPayments", required = true)
    protected BigDecimal totalPayments;
    @XmlElement(name = "ReturnedPayments", required = true)
    protected BigDecimal returnedPayments;
    @XmlElement(name = "BackdatedDebits", required = true)
    protected BigDecimal backdatedDebits;
    @XmlElement(name = "BackdatedCredits", required = true)
    protected BigDecimal backdatedCredits;
    @XmlElement(name = "BackdatedPayments", required = true)
    protected BigDecimal backdatedPayments;
    @XmlElement(name = "BackdatedReturnedPayments", required = true)
    protected BigDecimal backdatedReturnedPayments;
    @XmlElement(name = "OverdueCycles")
    protected int overdueCycles;
    @XmlElement(name = "PaymentIndicator")
    protected int paymentIndicator;

    /**
     * Gets the value of the openingBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOpeningBalance() {
        return openingBalance;
    }

    /**
     * Sets the value of the openingBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOpeningBalance(BigDecimal value) {
        this.openingBalance = value;
    }

    /**
     * Gets the value of the closingBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getClosingBalance() {
        return closingBalance;
    }

    /**
     * Sets the value of the closingBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setClosingBalance(BigDecimal value) {
        this.closingBalance = value;
    }

    /**
     * Gets the value of the closingRewardPoints property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getClosingRewardPoints() {
        return closingRewardPoints;
    }

    /**
     * Sets the value of the closingRewardPoints property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setClosingRewardPoints(BigDecimal value) {
        this.closingRewardPoints = value;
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
     * Gets the value of the minDueAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinDueAmount() {
        return minDueAmount;
    }

    /**
     * Sets the value of the minDueAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinDueAmount(BigDecimal value) {
        this.minDueAmount = value;
    }

    /**
     * Gets the value of the overDueAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOverDueAmount() {
        return overDueAmount;
    }

    /**
     * Sets the value of the overDueAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOverDueAmount(BigDecimal value) {
        this.overDueAmount = value;
    }

    /**
     * Gets the value of the dueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDueDate() {
        return dueDate;
    }

    /**
     * Sets the value of the dueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDueDate(String value) {
        this.dueDate = value;
    }

    /**
     * Gets the value of the printDueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrintDueDate() {
        return printDueDate;
    }

    /**
     * Sets the value of the printDueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrintDueDate(String value) {
        this.printDueDate = value;
    }

    /**
     * Gets the value of the creditLimit property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCreditLimit() {
        return creditLimit;
    }

    /**
     * Sets the value of the creditLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCreditLimit(BigDecimal value) {
        this.creditLimit = value;
    }

    /**
     * Gets the value of the bankAccNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBankAccNumber() {
        return bankAccNumber;
    }

    /**
     * Sets the value of the bankAccNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBankAccNumber(String value) {
        this.bankAccNumber = value;
    }

    /**
     * Gets the value of the pointsAdded property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPointsAdded() {
        return pointsAdded;
    }

    /**
     * Sets the value of the pointsAdded property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPointsAdded(BigDecimal value) {
        this.pointsAdded = value;
    }

    /**
     * Gets the value of the pointsRedeemed property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPointsRedeemed() {
        return pointsRedeemed;
    }

    /**
     * Sets the value of the pointsRedeemed property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPointsRedeemed(BigDecimal value) {
        this.pointsRedeemed = value;
    }

    /**
     * Gets the value of the totalPoints property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalPoints() {
        return totalPoints;
    }

    /**
     * Sets the value of the totalPoints property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalPoints(BigDecimal value) {
        this.totalPoints = value;
    }

    /**
     * Gets the value of the openingRewardPoints property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOpeningRewardPoints() {
        return openingRewardPoints;
    }

    /**
     * Sets the value of the openingRewardPoints property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOpeningRewardPoints(BigDecimal value) {
        this.openingRewardPoints = value;
    }

    /**
     * Gets the value of the paymentFreeMonth property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentFreeMonth() {
        return paymentFreeMonth;
    }

    /**
     * Sets the value of the paymentFreeMonth property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentFreeMonth(String value) {
        this.paymentFreeMonth = value;
    }

    /**
     * Gets the value of the pointsAdjustedDebit property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPointsAdjustedDebit() {
        return pointsAdjustedDebit;
    }

    /**
     * Sets the value of the pointsAdjustedDebit property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPointsAdjustedDebit(BigDecimal value) {
        this.pointsAdjustedDebit = value;
    }

    /**
     * Gets the value of the pointsAdjustedCredit property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPointsAdjustedCredit() {
        return pointsAdjustedCredit;
    }

    /**
     * Sets the value of the pointsAdjustedCredit property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPointsAdjustedCredit(BigDecimal value) {
        this.pointsAdjustedCredit = value;
    }

    /**
     * Gets the value of the pointsExpired property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPointsExpired() {
        return pointsExpired;
    }

    /**
     * Sets the value of the pointsExpired property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPointsExpired(BigDecimal value) {
        this.pointsExpired = value;
    }

    /**
     * Gets the value of the totalDebits property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalDebits() {
        return totalDebits;
    }

    /**
     * Sets the value of the totalDebits property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalDebits(BigDecimal value) {
        this.totalDebits = value;
    }

    /**
     * Gets the value of the totalCredits property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalCredits() {
        return totalCredits;
    }

    /**
     * Sets the value of the totalCredits property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalCredits(BigDecimal value) {
        this.totalCredits = value;
    }

    /**
     * Gets the value of the wishToPayAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getWishToPayAmount() {
        return wishToPayAmount;
    }

    /**
     * Sets the value of the wishToPayAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setWishToPayAmount(BigDecimal value) {
        this.wishToPayAmount = value;
    }

    /**
     * Gets the value of the payInFullAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPayInFullAmount() {
        return payInFullAmount;
    }

    /**
     * Sets the value of the payInFullAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPayInFullAmount(BigDecimal value) {
        this.payInFullAmount = value;
    }

    /**
     * Gets the value of the minAmountWaived property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinAmountWaived() {
        return minAmountWaived;
    }

    /**
     * Sets the value of the minAmountWaived property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinAmountWaived(BigDecimal value) {
        this.minAmountWaived = value;
    }

    /**
     * Gets the value of the totalPayments property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalPayments() {
        return totalPayments;
    }

    /**
     * Sets the value of the totalPayments property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalPayments(BigDecimal value) {
        this.totalPayments = value;
    }

    /**
     * Gets the value of the returnedPayments property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getReturnedPayments() {
        return returnedPayments;
    }

    /**
     * Sets the value of the returnedPayments property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setReturnedPayments(BigDecimal value) {
        this.returnedPayments = value;
    }

    /**
     * Gets the value of the backdatedDebits property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBackdatedDebits() {
        return backdatedDebits;
    }

    /**
     * Sets the value of the backdatedDebits property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBackdatedDebits(BigDecimal value) {
        this.backdatedDebits = value;
    }

    /**
     * Gets the value of the backdatedCredits property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBackdatedCredits() {
        return backdatedCredits;
    }

    /**
     * Sets the value of the backdatedCredits property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBackdatedCredits(BigDecimal value) {
        this.backdatedCredits = value;
    }

    /**
     * Gets the value of the backdatedPayments property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBackdatedPayments() {
        return backdatedPayments;
    }

    /**
     * Sets the value of the backdatedPayments property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBackdatedPayments(BigDecimal value) {
        this.backdatedPayments = value;
    }

    /**
     * Gets the value of the backdatedReturnedPayments property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getBackdatedReturnedPayments() {
        return backdatedReturnedPayments;
    }

    /**
     * Sets the value of the backdatedReturnedPayments property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setBackdatedReturnedPayments(BigDecimal value) {
        this.backdatedReturnedPayments = value;
    }

    /**
     * Gets the value of the overdueCycles property.
     * 
     */
    public int getOverdueCycles() {
        return overdueCycles;
    }

    /**
     * Sets the value of the overdueCycles property.
     * 
     */
    public void setOverdueCycles(int value) {
        this.overdueCycles = value;
    }

    /**
     * Gets the value of the paymentIndicator property.
     * 
     */
    public int getPaymentIndicator() {
        return paymentIndicator;
    }

    /**
     * Sets the value of the paymentIndicator property.
     * 
     */
    public void setPaymentIndicator(int value) {
        this.paymentIndicator = value;
    }

}
