
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InstalmentDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InstalmentDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AmountNotPosted" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="AffectedAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="FeeAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Interest" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="OtherCharges" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="InstalmentDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SystemAffected" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InstalmentDetails", propOrder = {
    "amountNotPosted",
    "affectedAmount",
    "feeAmount",
    "interest",
    "otherCharges",
    "instalmentDate",
    "reasonCode",
    "systemAffected"
})
public class InstalmentDetails {

    @XmlElement(name = "AmountNotPosted", required = true)
    protected BigDecimal amountNotPosted;
    @XmlElement(name = "AffectedAmount", required = true)
    protected BigDecimal affectedAmount;
    @XmlElement(name = "FeeAmount", required = true)
    protected BigDecimal feeAmount;
    @XmlElement(name = "Interest", required = true)
    protected BigDecimal interest;
    @XmlElement(name = "OtherCharges", required = true)
    protected BigDecimal otherCharges;
    @XmlElement(name = "InstalmentDate")
    protected String instalmentDate;
    @XmlElement(name = "ReasonCode")
    protected String reasonCode;
    @XmlElement(name = "SystemAffected")
    protected String systemAffected;

    /**
     * Gets the value of the amountNotPosted property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAmountNotPosted() {
        return amountNotPosted;
    }

    /**
     * Sets the value of the amountNotPosted property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAmountNotPosted(BigDecimal value) {
        this.amountNotPosted = value;
    }

    /**
     * Gets the value of the affectedAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAffectedAmount() {
        return affectedAmount;
    }

    /**
     * Sets the value of the affectedAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAffectedAmount(BigDecimal value) {
        this.affectedAmount = value;
    }

    /**
     * Gets the value of the feeAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFeeAmount() {
        return feeAmount;
    }

    /**
     * Sets the value of the feeAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFeeAmount(BigDecimal value) {
        this.feeAmount = value;
    }

    /**
     * Gets the value of the interest property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getInterest() {
        return interest;
    }

    /**
     * Sets the value of the interest property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setInterest(BigDecimal value) {
        this.interest = value;
    }

    /**
     * Gets the value of the otherCharges property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOtherCharges() {
        return otherCharges;
    }

    /**
     * Sets the value of the otherCharges property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOtherCharges(BigDecimal value) {
        this.otherCharges = value;
    }

    /**
     * Gets the value of the instalmentDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInstalmentDate() {
        return instalmentDate;
    }

    /**
     * Sets the value of the instalmentDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInstalmentDate(String value) {
        this.instalmentDate = value;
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
     * Gets the value of the systemAffected property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSystemAffected() {
        return systemAffected;
    }

    /**
     * Sets the value of the systemAffected property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSystemAffected(String value) {
        this.systemAffected = value;
    }

}
