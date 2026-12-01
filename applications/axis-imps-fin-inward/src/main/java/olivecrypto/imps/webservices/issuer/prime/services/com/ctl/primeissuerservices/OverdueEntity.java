
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for OverdueEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="OverdueEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="LastOverdueAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LastOverdueCycles" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CurrentOverdueAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CurrentOverdueCycles" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OverdueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OverdueEntity", propOrder = {
    "lastOverdueAmount",
    "lastOverdueCycles",
    "currentOverdueAmount",
    "currentOverdueCycles",
    "overdueDate"
})
public class OverdueEntity {

    @XmlElement(name = "LastOverdueAmount")
    protected String lastOverdueAmount;
    @XmlElement(name = "LastOverdueCycles")
    protected String lastOverdueCycles;
    @XmlElement(name = "CurrentOverdueAmount")
    protected String currentOverdueAmount;
    @XmlElement(name = "CurrentOverdueCycles")
    protected String currentOverdueCycles;
    @XmlElement(name = "OverdueDate")
    protected String overdueDate;

    /**
     * Gets the value of the lastOverdueAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastOverdueAmount() {
        return lastOverdueAmount;
    }

    /**
     * Sets the value of the lastOverdueAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastOverdueAmount(String value) {
        this.lastOverdueAmount = value;
    }

    /**
     * Gets the value of the lastOverdueCycles property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastOverdueCycles() {
        return lastOverdueCycles;
    }

    /**
     * Sets the value of the lastOverdueCycles property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastOverdueCycles(String value) {
        this.lastOverdueCycles = value;
    }

    /**
     * Gets the value of the currentOverdueAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrentOverdueAmount() {
        return currentOverdueAmount;
    }

    /**
     * Sets the value of the currentOverdueAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrentOverdueAmount(String value) {
        this.currentOverdueAmount = value;
    }

    /**
     * Gets the value of the currentOverdueCycles property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrentOverdueCycles() {
        return currentOverdueCycles;
    }

    /**
     * Sets the value of the currentOverdueCycles property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrentOverdueCycles(String value) {
        this.currentOverdueCycles = value;
    }

    /**
     * Gets the value of the overdueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOverdueDate() {
        return overdueDate;
    }

    /**
     * Sets the value of the overdueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOverdueDate(String value) {
        this.overdueDate = value;
    }

}
