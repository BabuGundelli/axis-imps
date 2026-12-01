
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FeeOverrideMaintenanceRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="FeeOverrideMaintenanceRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="EntityType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}FeeOverrideMaintenanceEntityType"/>
 *         &lt;element name="EntityReference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ActionType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}FeeOverrideMaintenanceActionType"/>
 *         &lt;element name="FeeType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}MaintenanceFeeType"/>
 *         &lt;element name="ServiceAction" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ServiceType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TransactionType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FeeDescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CurrentlyActive" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="ActiveFrom" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ActiveUntil" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="WaiveFee" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="FlatAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="PercentAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="DataVersion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Comment" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FeeOverrideMaintenanceRequest", propOrder = {
    "entityType",
    "entityReference",
    "actionType",
    "feeType",
    "serviceAction",
    "serviceType",
    "transactionType",
    "feeDescription",
    "currentlyActive",
    "activeFrom",
    "activeUntil",
    "waiveFee",
    "flatAmount",
    "percentAmount",
    "dataVersion",
    "comment"
})
public class FeeOverrideMaintenanceRequest
    extends APIArguments
{

    @XmlElement(name = "EntityType", required = true)
    @XmlSchemaType(name = "string")
    protected FeeOverrideMaintenanceEntityType entityType;
    @XmlElement(name = "EntityReference")
    protected String entityReference;
    @XmlElement(name = "ActionType", required = true)
    @XmlSchemaType(name = "string")
    protected FeeOverrideMaintenanceActionType actionType;
    @XmlElement(name = "FeeType", required = true)
    @XmlSchemaType(name = "string")
    protected MaintenanceFeeType feeType;
    @XmlElement(name = "ServiceAction")
    protected String serviceAction;
    @XmlElement(name = "ServiceType")
    protected String serviceType;
    @XmlElement(name = "TransactionType")
    protected String transactionType;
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
    @XmlElement(name = "FlatAmount", required = true)
    protected BigDecimal flatAmount;
    @XmlElement(name = "PercentAmount", required = true)
    protected BigDecimal percentAmount;
    @XmlElement(name = "DataVersion")
    protected int dataVersion;
    @XmlElement(name = "Comment")
    protected String comment;

    /**
     * Gets the value of the entityType property.
     * 
     * @return
     *     possible object is
     *     {@link FeeOverrideMaintenanceEntityType }
     *     
     */
    public FeeOverrideMaintenanceEntityType getEntityType() {
        return entityType;
    }

    /**
     * Sets the value of the entityType property.
     * 
     * @param value
     *     allowed object is
     *     {@link FeeOverrideMaintenanceEntityType }
     *     
     */
    public void setEntityType(FeeOverrideMaintenanceEntityType value) {
        this.entityType = value;
    }

    /**
     * Gets the value of the entityReference property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntityReference() {
        return entityReference;
    }

    /**
     * Sets the value of the entityReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntityReference(String value) {
        this.entityReference = value;
    }

    /**
     * Gets the value of the actionType property.
     * 
     * @return
     *     possible object is
     *     {@link FeeOverrideMaintenanceActionType }
     *     
     */
    public FeeOverrideMaintenanceActionType getActionType() {
        return actionType;
    }

    /**
     * Sets the value of the actionType property.
     * 
     * @param value
     *     allowed object is
     *     {@link FeeOverrideMaintenanceActionType }
     *     
     */
    public void setActionType(FeeOverrideMaintenanceActionType value) {
        this.actionType = value;
    }

    /**
     * Gets the value of the feeType property.
     * 
     * @return
     *     possible object is
     *     {@link MaintenanceFeeType }
     *     
     */
    public MaintenanceFeeType getFeeType() {
        return feeType;
    }

    /**
     * Sets the value of the feeType property.
     * 
     * @param value
     *     allowed object is
     *     {@link MaintenanceFeeType }
     *     
     */
    public void setFeeType(MaintenanceFeeType value) {
        this.feeType = value;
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
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getFlatAmount() {
        return flatAmount;
    }

    /**
     * Sets the value of the flatAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setFlatAmount(BigDecimal value) {
        this.flatAmount = value;
    }

    /**
     * Gets the value of the percentAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getPercentAmount() {
        return percentAmount;
    }

    /**
     * Sets the value of the percentAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setPercentAmount(BigDecimal value) {
        this.percentAmount = value;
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

    /**
     * Gets the value of the comment property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComment() {
        return comment;
    }

    /**
     * Sets the value of the comment property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComment(String value) {
        this.comment = value;
    }

}
