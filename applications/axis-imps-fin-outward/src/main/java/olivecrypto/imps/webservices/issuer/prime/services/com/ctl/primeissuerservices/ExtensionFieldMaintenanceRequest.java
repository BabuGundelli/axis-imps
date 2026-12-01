
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ExtensionFieldMaintenanceRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ExtensionFieldMaintenanceRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="CustomerNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Type" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ExtensionEntityType"/>
 *         &lt;element name="Action" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ActionType"/>
 *         &lt;element name="TrxnPartitionKey" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="Extensionfields" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionField" minOccurs="0"/>
 *         &lt;element name="ExtensionMaintenanceOperation" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfExtensionMaintenanceOperation" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ExtensionFieldMaintenanceRequest", propOrder = {
    "customerNumber",
    "number",
    "type",
    "action",
    "trxnPartitionKey",
    "extensionfields",
    "extensionMaintenanceOperation"
})
public class ExtensionFieldMaintenanceRequest
    extends APIArguments
{

    @XmlElement(name = "CustomerNumber")
    protected String customerNumber;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "Type", required = true)
    @XmlSchemaType(name = "string")
    protected ExtensionEntityType type;
    @XmlElement(name = "Action", required = true)
    @XmlSchemaType(name = "string")
    protected ActionType action;
    @XmlElement(name = "TrxnPartitionKey")
    protected long trxnPartitionKey;
    @XmlElement(name = "Extensionfields")
    protected ArrayOfExtensionField extensionfields;
    @XmlElement(name = "ExtensionMaintenanceOperation")
    protected ArrayOfExtensionMaintenanceOperation extensionMaintenanceOperation;

    /**
     * Gets the value of the customerNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustomerNumber() {
        return customerNumber;
    }

    /**
     * Sets the value of the customerNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustomerNumber(String value) {
        this.customerNumber = value;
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
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link ExtensionEntityType }
     *     
     */
    public ExtensionEntityType getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link ExtensionEntityType }
     *     
     */
    public void setType(ExtensionEntityType value) {
        this.type = value;
    }

    /**
     * Gets the value of the action property.
     * 
     * @return
     *     possible object is
     *     {@link ActionType }
     *     
     */
    public ActionType getAction() {
        return action;
    }

    /**
     * Sets the value of the action property.
     * 
     * @param value
     *     allowed object is
     *     {@link ActionType }
     *     
     */
    public void setAction(ActionType value) {
        this.action = value;
    }

    /**
     * Gets the value of the trxnPartitionKey property.
     * 
     */
    public long getTrxnPartitionKey() {
        return trxnPartitionKey;
    }

    /**
     * Sets the value of the trxnPartitionKey property.
     * 
     */
    public void setTrxnPartitionKey(long value) {
        this.trxnPartitionKey = value;
    }

    /**
     * Gets the value of the extensionfields property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public ArrayOfExtensionField getExtensionfields() {
        return extensionfields;
    }

    /**
     * Sets the value of the extensionfields property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfExtensionField }
     *     
     */
    public void setExtensionfields(ArrayOfExtensionField value) {
        this.extensionfields = value;
    }

    /**
     * Gets the value of the extensionMaintenanceOperation property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfExtensionMaintenanceOperation }
     *     
     */
    public ArrayOfExtensionMaintenanceOperation getExtensionMaintenanceOperation() {
        return extensionMaintenanceOperation;
    }

    /**
     * Sets the value of the extensionMaintenanceOperation property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfExtensionMaintenanceOperation }
     *     
     */
    public void setExtensionMaintenanceOperation(ArrayOfExtensionMaintenanceOperation value) {
        this.extensionMaintenanceOperation = value;
    }

}
