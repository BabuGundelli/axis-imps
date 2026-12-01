
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FeeOverrideData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="FeeOverrideData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="OverridableFlag" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="FeeDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CurrentlyActive" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="ActiveFrom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ActiveUntil" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="WaiveFee" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="FlatAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PercentAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OverrideFlatAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OverridePercentAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TransactionType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ServiceType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ServiceAction" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TransactionReasonCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FeeOverrideData", propOrder = {
    "overridableFlag",
    "feeDescription",
    "currentlyActive",
    "activeFrom",
    "activeUntil",
    "waiveFee",
    "flatAmount",
    "percentAmount",
    "overrideFlatAmount",
    "overridePercentAmount",
    "transactionType",
    "serviceType",
    "serviceAction",
    "transactionReasonCode",
    "dataVersion"
})
public class FeeOverrideData {

    @XmlElement(name = "OverridableFlag")
    protected boolean overridableFlag;
    @XmlElement(name = "FeeDescription")
    protected String feeDescription;
    @XmlElement(name = "CurrentlyActive")
    protected boolean currentlyActive;
    @XmlElement(name = "ActiveFrom")
    protected String activeFrom;
    @XmlElement(name = "ActiveUntil")
    protected String activeUntil;
    @XmlElement(name = "WaiveFee")
    protected boolean waiveFee;
    @XmlElement(name = "FlatAmount")
    protected String flatAmount;
    @XmlElement(name = "PercentAmount")
    protected String percentAmount;
    @XmlElement(name = "OverrideFlatAmount")
    protected String overrideFlatAmount;
    @XmlElement(name = "OverridePercentAmount")
    protected String overridePercentAmount;
    @XmlElement(name = "TransactionType")
    protected String transactionType;
    @XmlElement(name = "ServiceType")
    protected String serviceType;
    @XmlElement(name = "ServiceAction")
    protected String serviceAction;
    @XmlElement(name = "TransactionReasonCode")
    protected String transactionReasonCode;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;

    /**
     * Gets the value of the overridableFlag property.
     * 
     */
    public boolean isOverridableFlag() {
        return overridableFlag;
    }

    /**
     * Sets the value of the overridableFlag property.
     * 
     */
    public void setOverridableFlag(boolean value) {
        this.overridableFlag = value;
    }

    /**
     * Gets the value of the feeDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFeeDescription() {
        return feeDescription;
    }

    /**
     * Sets the value of the feeDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFeeDescription(String value) {
        this.feeDescription = value;
    }

    /**
     * Gets the value of the currentlyActive property.
     * 
     */
    public boolean isCurrentlyActive() {
        return currentlyActive;
    }

    /**
     * Sets the value of the currentlyActive property.
     * 
     */
    public void setCurrentlyActive(boolean value) {
        this.currentlyActive = value;
    }

    /**
     * Gets the value of the activeFrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActiveFrom() {
        return activeFrom;
    }

    /**
     * Sets the value of the activeFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActiveFrom(String value) {
        this.activeFrom = value;
    }

    /**
     * Gets the value of the activeUntil property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActiveUntil() {
        return activeUntil;
    }

    /**
     * Sets the value of the activeUntil property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActiveUntil(String value) {
        this.activeUntil = value;
    }

    /**
     * Gets the value of the waiveFee property.
     * 
     */
    public boolean isWaiveFee() {
        return waiveFee;
    }

    /**
     * Sets the value of the waiveFee property.
     * 
     */
    public void setWaiveFee(boolean value) {
        this.waiveFee = value;
    }

    /**
     * Gets the value of the flatAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFlatAmount() {
        return flatAmount;
    }

    /**
     * Sets the value of the flatAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFlatAmount(String value) {
        this.flatAmount = value;
    }

    /**
     * Gets the value of the percentAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPercentAmount() {
        return percentAmount;
    }

    /**
     * Sets the value of the percentAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPercentAmount(String value) {
        this.percentAmount = value;
    }

    /**
     * Gets the value of the overrideFlatAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOverrideFlatAmount() {
        return overrideFlatAmount;
    }

    /**
     * Sets the value of the overrideFlatAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOverrideFlatAmount(String value) {
        this.overrideFlatAmount = value;
    }

    /**
     * Gets the value of the overridePercentAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOverridePercentAmount() {
        return overridePercentAmount;
    }

    /**
     * Sets the value of the overridePercentAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOverridePercentAmount(String value) {
        this.overridePercentAmount = value;
    }

    /**
     * Gets the value of the transactionType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionType() {
        return transactionType;
    }

    /**
     * Sets the value of the transactionType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionType(String value) {
        this.transactionType = value;
    }

    /**
     * Gets the value of the serviceType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getServiceType() {
        return serviceType;
    }

    /**
     * Sets the value of the serviceType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setServiceType(String value) {
        this.serviceType = value;
    }

    /**
     * Gets the value of the serviceAction property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getServiceAction() {
        return serviceAction;
    }

    /**
     * Sets the value of the serviceAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setServiceAction(String value) {
        this.serviceAction = value;
    }

    /**
     * Gets the value of the transactionReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransactionReasonCode() {
        return transactionReasonCode;
    }

    /**
     * Sets the value of the transactionReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransactionReasonCode(String value) {
        this.transactionReasonCode = value;
    }

    /**
     * Gets the value of the dataVersion property.
     * 
     */
    public int getDataVersion() {
        return dataVersion;
    }

    /**
     * Sets the value of the dataVersion property.
     * 
     */
    public void setDataVersion(int value) {
        this.dataVersion = value;
    }

}
