
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for StatementEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="StatementEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="GenerateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OpeningBalance" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ClosingBalance" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MinDue" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PrintDueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PointsAdded" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PointsRedeemed" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PointsAdjustedDebit" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PointsAdjustedCredit" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PointsExpired" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="ClosingRewardPoints" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="OpeningRewardPoints" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="StatementDeliveryOption" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "StatementEntity", propOrder = {
    "generateDate",
    "openingBalance",
    "closingBalance",
    "minDue",
    "dueDate",
    "printDueDate",
    "pointsAdded",
    "pointsRedeemed",
    "pointsAdjustedDebit",
    "pointsAdjustedCredit",
    "pointsExpired",
    "closingRewardPoints",
    "openingRewardPoints",
    "statementDeliveryOption"
})
public class StatementEntity {

    @XmlElement(name = "GenerateDate")
    protected String generateDate;
    @XmlElement(name = "OpeningBalance")
    protected String openingBalance;
    @XmlElement(name = "ClosingBalance")
    protected String closingBalance;
    @XmlElement(name = "MinDue")
    protected String minDue;
    @XmlElement(name = "DueDate")
    protected String dueDate;
    @XmlElement(name = "PrintDueDate")
    protected String printDueDate;
    @XmlElement(name = "PointsAdded", required = true)
    protected BigDecimal pointsAdded;
    @XmlElement(name = "PointsRedeemed", required = true)
    protected BigDecimal pointsRedeemed;
    @XmlElement(name = "PointsAdjustedDebit", required = true)
    protected BigDecimal pointsAdjustedDebit;
    @XmlElement(name = "PointsAdjustedCredit", required = true)
    protected BigDecimal pointsAdjustedCredit;
    @XmlElement(name = "PointsExpired", required = true)
    protected BigDecimal pointsExpired;
    @XmlElement(name = "ClosingRewardPoints", required = true)
    protected BigDecimal closingRewardPoints;
    @XmlElement(name = "OpeningRewardPoints", required = true)
    protected BigDecimal openingRewardPoints;
    @XmlElement(name = "StatementDeliveryOption")
    protected int statementDeliveryOption;

    /**
     * Gets the value of the generateDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGenerateDate() {
        return generateDate;
    }

    /**
     * Sets the value of the generateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGenerateDate(String value) {
        this.generateDate = value;
    }

    /**
     * Gets the value of the openingBalance property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOpeningBalance() {
        return openingBalance;
    }

    /**
     * Sets the value of the openingBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOpeningBalance(String value) {
        this.openingBalance = value;
    }

    /**
     * Gets the value of the closingBalance property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClosingBalance() {
        return closingBalance;
    }

    /**
     * Sets the value of the closingBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClosingBalance(String value) {
        this.closingBalance = value;
    }

    /**
     * Gets the value of the minDue property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMinDue() {
        return minDue;
    }

    /**
     * Sets the value of the minDue property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMinDue(String value) {
        this.minDue = value;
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
     * Gets the value of the statementDeliveryOption property.
     * 
     */
    public int getStatementDeliveryOption() {
        return statementDeliveryOption;
    }

    /**
     * Sets the value of the statementDeliveryOption property.
     * 
     */
    public void setStatementDeliveryOption(int value) {
        this.statementDeliveryOption = value;
    }

}
