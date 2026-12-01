
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProfileBaseInterestDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProfileBaseInterestDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BaseInterestSerno" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ChargePrepaid" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="RateDays" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="BaseDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BaseRate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExtendToDueDate" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="MaxTrxnDays" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="NumOfPeriods" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProfileBaseInterestDetails", propOrder = {
    "baseInterestSerno",
    "description",
    "trxnType",
    "chargePrepaid",
    "rateDays",
    "baseDate",
    "baseRate",
    "extendToDueDate",
    "maxTrxnDays",
    "numOfPeriods"
})
public class ProfileBaseInterestDetails {

    @XmlElement(name = "BaseInterestSerno")
    protected int baseInterestSerno;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "TrxnType")
    protected String trxnType;
    @XmlElement(name = "ChargePrepaid")
    protected int chargePrepaid;
    @XmlElement(name = "RateDays")
    protected int rateDays;
    @XmlElement(name = "BaseDate")
    protected String baseDate;
    @XmlElement(name = "BaseRate")
    protected String baseRate;
    @XmlElement(name = "ExtendToDueDate", required = true)
    protected BigDecimal extendToDueDate;
    @XmlElement(name = "MaxTrxnDays")
    protected int maxTrxnDays;
    @XmlElement(name = "NumOfPeriods")
    protected int numOfPeriods;

    /**
     * Gets the value of the baseDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBaseDate() {
        return baseDate;
    }

    /**
     * Gets the value of the baseInterestSerno property.
     * 
     */
    public int getBaseInterestSerno() {
        return baseInterestSerno;
    }

    /**
     * Gets the value of the baseRate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBaseRate() {
        return baseRate;
    }

    /**
     * Gets the value of the chargePrepaid property.
     * 
     */
    public int getChargePrepaid() {
        return chargePrepaid;
    }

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
     * Gets the value of the extendToDueDate property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getExtendToDueDate() {
        return extendToDueDate;
    }

    /**
     * Gets the value of the maxTrxnDays property.
     * 
     */
    public int getMaxTrxnDays() {
        return maxTrxnDays;
    }

    /**
     * Gets the value of the numOfPeriods property.
     * 
     */
    public int getNumOfPeriods() {
        return numOfPeriods;
    }

    /**
     * Gets the value of the rateDays property.
     * 
     */
    public int getRateDays() {
        return rateDays;
    }

    /**
     * Gets the value of the trxnType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnType() {
        return trxnType;
    }

    /**
     * Sets the value of the baseDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBaseDate(String value) {
        this.baseDate = value;
    }

    /**
     * Sets the value of the baseInterestSerno property.
     * 
     */
    public void setBaseInterestSerno(int value) {
        this.baseInterestSerno = value;
    }

    /**
     * Sets the value of the baseRate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBaseRate(String value) {
        this.baseRate = value;
    }

    /**
     * Sets the value of the chargePrepaid property.
     * 
     */
    public void setChargePrepaid(int value) {
        this.chargePrepaid = value;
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
     * Sets the value of the extendToDueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setExtendToDueDate(BigDecimal value) {
        this.extendToDueDate = value;
    }

    /**
     * Sets the value of the maxTrxnDays property.
     * 
     */
    public void setMaxTrxnDays(int value) {
        this.maxTrxnDays = value;
    }

    /**
     * Sets the value of the numOfPeriods property.
     * 
     */
    public void setNumOfPeriods(int value) {
        this.numOfPeriods = value;
    }

    /**
     * Sets the value of the rateDays property.
     * 
     */
    public void setRateDays(int value) {
        this.rateDays = value;
    }

    /**
     * Sets the value of the trxnType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnType(String value) {
        this.trxnType = value;
    }

}
