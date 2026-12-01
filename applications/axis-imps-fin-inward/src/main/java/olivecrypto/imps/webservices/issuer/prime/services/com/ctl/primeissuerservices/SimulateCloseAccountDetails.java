
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for SimulateCloseAccountDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SimulateCloseAccountDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TotalBalance" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalFees" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalInterest" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="TotalRefunds" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SimulateCloseAccountDetails", propOrder = {
    "totalBalance",
    "totalFees",
    "totalInterest",
    "totalRefunds"
})
public class SimulateCloseAccountDetails {

    @XmlElement(name = "TotalBalance", required = true)
    protected BigDecimal totalBalance;
    @XmlElement(name = "TotalFees", required = true)
    protected BigDecimal totalFees;
    @XmlElement(name = "TotalInterest", required = true)
    protected BigDecimal totalInterest;
    @XmlElement(name = "TotalRefunds", required = true)
    protected BigDecimal totalRefunds;

    /**
     * Gets the value of the totalBalance property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalBalance() {
        return totalBalance;
    }

    /**
     * Sets the value of the totalBalance property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalBalance(BigDecimal value) {
        this.totalBalance = value;
    }

    /**
     * Gets the value of the totalFees property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalFees() {
        return totalFees;
    }

    /**
     * Sets the value of the totalFees property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalFees(BigDecimal value) {
        this.totalFees = value;
    }

    /**
     * Gets the value of the totalInterest property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalInterest() {
        return totalInterest;
    }

    /**
     * Sets the value of the totalInterest property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalInterest(BigDecimal value) {
        this.totalInterest = value;
    }

    /**
     * Gets the value of the totalRefunds property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotalRefunds() {
        return totalRefunds;
    }

    /**
     * Sets the value of the totalRefunds property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotalRefunds(BigDecimal value) {
        this.totalRefunds = value;
    }

}
