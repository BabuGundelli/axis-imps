
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for StatementCyclingDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="StatementCyclingDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="StmtDateIncrement" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CycleAfterBalanceTrigger" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CycleType"/>
 *         &lt;element name="PeriodType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}CyclePeriod"/>
 *         &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="EndOfMonth" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "StatementCyclingDetails", propOrder = {
    "stmtDateIncrement",
    "cycleAfterBalanceTrigger",
    "periodType",
    "value",
    "endOfMonth"
})
public class StatementCyclingDetails {

    @XmlElement(name = "StmtDateIncrement")
    protected int stmtDateIncrement;
    @XmlElement(name = "CycleAfterBalanceTrigger", required = true)
    @XmlSchemaType(name = "string")
    protected CycleType cycleAfterBalanceTrigger;
    @XmlElement(name = "PeriodType", required = true)
    @XmlSchemaType(name = "string")
    protected CyclePeriod periodType;
    @XmlElement(name = "Value")
    protected int value;
    @XmlElement(name = "EndOfMonth")
    protected boolean endOfMonth;

    /**
     * Gets the value of the cycleAfterBalanceTrigger property.
     * 
     * @return
     *     possible object is
     *     {@link CycleType }
     *     
     */
    public CycleType getCycleAfterBalanceTrigger() {
        return cycleAfterBalanceTrigger;
    }

    /**
     * Gets the value of the periodType property.
     * 
     * @return
     *     possible object is
     *     {@link CyclePeriod }
     *     
     */
    public CyclePeriod getPeriodType() {
        return periodType;
    }

    /**
     * Gets the value of the stmtDateIncrement property.
     * 
     */
    public int getStmtDateIncrement() {
        return stmtDateIncrement;
    }

    /**
     * Gets the value of the value property.
     * 
     */
    public int getValue() {
        return value;
    }

    /**
     * Gets the value of the endOfMonth property.
     * 
     */
    public boolean isEndOfMonth() {
        return endOfMonth;
    }

    /**
     * Sets the value of the cycleAfterBalanceTrigger property.
     * 
     * @param value
     *     allowed object is
     *     {@link CycleType }
     *     
     */
    public void setCycleAfterBalanceTrigger(CycleType value) {
        this.cycleAfterBalanceTrigger = value;
    }

    /**
     * Sets the value of the endOfMonth property.
     * 
     */
    public void setEndOfMonth(boolean value) {
        this.endOfMonth = value;
    }

    /**
     * Sets the value of the periodType property.
     * 
     * @param value
     *     allowed object is
     *     {@link CyclePeriod }
     *     
     */
    public void setPeriodType(CyclePeriod value) {
        this.periodType = value;
    }

    /**
     * Sets the value of the stmtDateIncrement property.
     * 
     */
    public void setStmtDateIncrement(int value) {
        this.stmtDateIncrement = value;
    }

    /**
     * Sets the value of the value property.
     * 
     */
    public void setValue(int value) {
        this.value = value;
    }

}
