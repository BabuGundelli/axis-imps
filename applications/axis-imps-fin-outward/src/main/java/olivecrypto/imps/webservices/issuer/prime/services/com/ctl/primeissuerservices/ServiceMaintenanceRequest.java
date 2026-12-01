
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ServiceMaintenanceRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ServiceMaintenanceRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Action" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ServiceAction"/>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ServiceMaintenanceReference"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CorporateCustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ServiceIndicator" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ServiceIndicator"/>
 *         &lt;element name="ServiceType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LogAction" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ActionDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Argument" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ServiceMaintenanceRequest", propOrder = {
    "action",
    "reference",
    "number",
    "corporateCustomerNumber",
    "serviceIndicator",
    "serviceType",
    "logAction",
    "actionDate",
    "argument",
    "partitionKey"
})
public class ServiceMaintenanceRequest
    extends APIArguments
{

    @XmlElement(name = "Action", required = true)
    @XmlSchemaType(name = "string")
    protected ServiceAction action;
    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected ServiceMaintenanceReference reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "CorporateCustomerNumber")
    protected String corporateCustomerNumber;
    @XmlElement(name = "ServiceIndicator", required = true)
    @XmlSchemaType(name = "string")
    protected ServiceIndicator serviceIndicator;
    @XmlElement(name = "ServiceType")
    protected String serviceType;
    @XmlElement(name = "LogAction")
    protected String logAction;
    @XmlElement(name = "ActionDate")
    protected String actionDate;
    @XmlElement(name = "Argument")
    protected String argument;
    @XmlElement(name = "PartitionKey")
    protected long partitionKey;

    /**
     * Gets the value of the action property.
     * 
     * @return
     *     possible object is
     *     {@link ServiceAction }
     *     
     */
    public ServiceAction getAction() {
        return action;
    }

    /**
     * Sets the value of the action property.
     * 
     * @param value
     *     allowed object is
     *     {@link ServiceAction }
     *     
     */
    public void setAction(ServiceAction value) {
        this.action = value;
    }

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link ServiceMaintenanceReference }
     *     
     */
    public ServiceMaintenanceReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link ServiceMaintenanceReference }
     *     
     */
    public void setReference(ServiceMaintenanceReference value) {
        this.reference = value;
    }

    /**
     * Gets the value of the number property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the value of the number property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumber(String value) {
        this.number = value;
    }

    /**
     * Gets the value of the corporateCustomerNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCorporateCustomerNumber() {
        return corporateCustomerNumber;
    }

    /**
     * Sets the value of the corporateCustomerNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCorporateCustomerNumber(String value) {
        this.corporateCustomerNumber = value;
    }

    /**
     * Gets the value of the serviceIndicator property.
     * 
     * @return
     *     possible object is
     *     {@link ServiceIndicator }
     *     
     */
    public ServiceIndicator getServiceIndicator() {
        return serviceIndicator;
    }

    /**
     * Sets the value of the serviceIndicator property.
     * 
     * @param value
     *     allowed object is
     *     {@link ServiceIndicator }
     *     
     */
    public void setServiceIndicator(ServiceIndicator value) {
        this.serviceIndicator = value;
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
     * Gets the value of the logAction property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLogAction() {
        return logAction;
    }

    /**
     * Sets the value of the logAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLogAction(String value) {
        this.logAction = value;
    }

    /**
     * Gets the value of the actionDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActionDate() {
        return actionDate;
    }

    /**
     * Sets the value of the actionDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActionDate(String value) {
        this.actionDate = value;
    }

    /**
     * Gets the value of the argument property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getArgument() {
        return argument;
    }

    /**
     * Sets the value of the argument property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setArgument(String value) {
        this.argument = value;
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

}
