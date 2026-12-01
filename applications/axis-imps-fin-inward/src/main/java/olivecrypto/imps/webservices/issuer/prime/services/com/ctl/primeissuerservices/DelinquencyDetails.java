
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DelinquencyDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="DelinquencyDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CycleAge" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="PrintDueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PrintDueDateDays" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DueDateDays" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CurrentAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Occurrences" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DelinquencyDetails", propOrder = {
    "description",
    "cycleAge",
    "printDueDate",
    "printDueDateDays",
    "dueDate",
    "dueDateDays",
    "currentAmount",
    "occurrences"
})
public class DelinquencyDetails {

    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "CycleAge")
    protected int cycleAge;
    @XmlElement(name = "PrintDueDate")
    protected String printDueDate;
    @XmlElement(name = "PrintDueDateDays")
    protected int printDueDateDays;
    @XmlElement(name = "DueDate")
    protected String dueDate;
    @XmlElement(name = "DueDateDays")
    protected int dueDateDays;
    @XmlElement(name = "CurrentAmount", required = true)
    protected BigDecimal currentAmount;
    @XmlElement(name = "Occurrences")
    protected int occurrences;

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Gets the value of the cycleAge property.
     * 
     */
    public int getCycleAge() {
        return cycleAge;
    }

    /**
     * Sets the value of the cycleAge property.
     * 
     */
    public void setCycleAge(int value) {
        this.cycleAge = value;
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
     * Gets the value of the printDueDateDays property.
     * 
     */
    public int getPrintDueDateDays() {
        return printDueDateDays;
    }

    /**
     * Sets the value of the printDueDateDays property.
     * 
     */
    public void setPrintDueDateDays(int value) {
        this.printDueDateDays = value;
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
     * Gets the value of the dueDateDays property.
     * 
     */
    public int getDueDateDays() {
        return dueDateDays;
    }

    /**
     * Sets the value of the dueDateDays property.
     * 
     */
    public void setDueDateDays(int value) {
        this.dueDateDays = value;
    }

    /**
     * Gets the value of the currentAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCurrentAmount() {
        return currentAmount;
    }

    /**
     * Sets the value of the currentAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCurrentAmount(BigDecimal value) {
        this.currentAmount = value;
    }

    /**
     * Gets the value of the occurrences property.
     * 
     */
    public int getOccurrences() {
        return occurrences;
    }

    /**
     * Sets the value of the occurrences property.
     * 
     */
    public void setOccurrences(int value) {
        this.occurrences = value;
    }

}
