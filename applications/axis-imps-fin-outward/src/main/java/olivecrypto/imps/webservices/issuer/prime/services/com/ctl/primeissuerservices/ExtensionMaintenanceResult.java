
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ExtensionMaintenanceResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ExtensionMaintenanceResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Type" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ResultAction" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExtensionField" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ExtensionField" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ExtensionMaintenanceResult", propOrder = {
    "number",
    "type",
    "resultAction",
    "extensionField"
})
public class ExtensionMaintenanceResult {

    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "Type")
    protected String type;
    @XmlElement(name = "ResultAction")
    protected String resultAction;
    @XmlElement(name = "ExtensionField")
    protected ExtensionField extensionField;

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
     * Gets the value of the resultAction property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResultAction() {
        return resultAction;
    }

    /**
     * Sets the value of the resultAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResultAction(String value) {
        this.resultAction = value;
    }

    /**
     * Gets the value of the extensionField property.
     * 
     * @return
     *     possible object is
     *     {@link ExtensionField }
     *     
     */
    public ExtensionField getExtensionField() {
        return extensionField;
    }

    /**
     * Sets the value of the extensionField property.
     * 
     * @param value
     *     allowed object is
     *     {@link ExtensionField }
     *     
     */
    public void setExtensionField(ExtensionField value) {
        this.extensionField = value;
    }

}
