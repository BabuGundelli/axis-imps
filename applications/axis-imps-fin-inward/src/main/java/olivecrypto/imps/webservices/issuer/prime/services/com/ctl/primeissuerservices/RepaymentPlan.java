
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RepaymentPlan complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RepaymentPlan">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}RepaymentPlanData">
 *       &lt;sequence>
 *         &lt;element name="Serno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="PartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Type" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CurrentCycle" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CycleNextDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OriginalStGeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InstalmentSerno" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="InstalmentPartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="TotalCycles" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RepaymentPlan", propOrder = {
    "serno",
    "partitionKey",
    "type",
    "status",
    "currentCycle",
    "cycleNextDate",
    "originalStGeneral",
    "instalmentSerno",
    "instalmentPartitionKey",
    "totalCycles"
})
public class RepaymentPlan
    extends RepaymentPlanData
{

    @XmlElement(name = "Serno")
    protected long serno;
    @XmlElement(name = "PartitionKey")
    protected long partitionKey;
    @XmlElement(name = "Type")
    protected String type;
    @XmlElement(name = "Status")
    protected String status;
    @XmlElement(name = "CurrentCycle")
    protected int currentCycle;
    @XmlElement(name = "CycleNextDate")
    protected String cycleNextDate;
    @XmlElement(name = "OriginalStGeneral")
    protected String originalStGeneral;
    @XmlElement(name = "InstalmentSerno", required = true, type = Long.class, nillable = true)
    protected Long instalmentSerno;
    @XmlElement(name = "InstalmentPartitionKey", required = true, type = Long.class, nillable = true)
    protected Long instalmentPartitionKey;
    @XmlElement(name = "TotalCycles")
    protected int totalCycles;

    /**
     * Gets the value of the serno property.
     * 
     */
    public long getSerno() {
        return serno;
    }

    /**
     * Sets the value of the serno property.
     * 
     */
    public void setSerno(long value) {
        this.serno = value;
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
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
    }

    /**
     * Gets the value of the status property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets the value of the status property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatus(String value) {
        this.status = value;
    }

    /**
     * Gets the value of the currentCycle property.
     * 
     */
    public int getCurrentCycle() {
        return currentCycle;
    }

    /**
     * Sets the value of the currentCycle property.
     * 
     */
    public void setCurrentCycle(int value) {
        this.currentCycle = value;
    }

    /**
     * Gets the value of the cycleNextDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCycleNextDate() {
        return cycleNextDate;
    }

    /**
     * Sets the value of the cycleNextDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCycleNextDate(String value) {
        this.cycleNextDate = value;
    }

    /**
     * Gets the value of the originalStGeneral property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOriginalStGeneral() {
        return originalStGeneral;
    }

    /**
     * Sets the value of the originalStGeneral property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOriginalStGeneral(String value) {
        this.originalStGeneral = value;
    }

    /**
     * Gets the value of the instalmentSerno property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getInstalmentSerno() {
        return instalmentSerno;
    }

    /**
     * Sets the value of the instalmentSerno property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setInstalmentSerno(Long value) {
        this.instalmentSerno = value;
    }

    /**
     * Gets the value of the instalmentPartitionKey property.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getInstalmentPartitionKey() {
        return instalmentPartitionKey;
    }

    /**
     * Sets the value of the instalmentPartitionKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setInstalmentPartitionKey(Long value) {
        this.instalmentPartitionKey = value;
    }

    /**
     * Gets the value of the totalCycles property.
     * 
     */
    public int getTotalCycles() {
        return totalCycles;
    }

    /**
     * Sets the value of the totalCycles property.
     * 
     */
    public void setTotalCycles(int value) {
        this.totalCycles = value;
    }

}
