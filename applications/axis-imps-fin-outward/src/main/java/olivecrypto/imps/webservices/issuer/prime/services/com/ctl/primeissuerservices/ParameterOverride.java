
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ParameterOverride complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ParameterOverride">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ParameterAction" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ParameterActions"/>
 *         &lt;element name="ParameterID" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ValueType" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ValueTypes"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ParameterOverride", propOrder = {
    "parameterAction",
    "parameterID",
    "value",
    "valueType"
})
public class ParameterOverride {

    @XmlElement(name = "ParameterAction", required = true)
    @XmlSchemaType(name = "string")
    protected ParameterActions parameterAction;
    @XmlElement(name = "ParameterID")
    protected int parameterID;
    @XmlElement(name = "Value")
    protected String value;
    @XmlElement(name = "ValueType", required = true)
    @XmlSchemaType(name = "string")
    protected ValueTypes valueType;

    /**
     * Gets the value of the parameterAction property.
     * 
     * @return
     *     possible object is
     *     {@link ParameterActions }
     *     
     */
    public ParameterActions getParameterAction() {
        return parameterAction;
    }

    /**
     * Gets the value of the parameterID property.
     * 
     */
    public int getParameterID() {
        return parameterID;
    }

    /**
     * Gets the value of the value property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValue() {
        return value;
    }

    /**
     * Gets the value of the valueType property.
     * 
     * @return
     *     possible object is
     *     {@link ValueTypes }
     *     
     */
    public ValueTypes getValueType() {
        return valueType;
    }

    /**
     * Sets the value of the parameterAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link ParameterActions }
     *     
     */
    public void setParameterAction(ParameterActions value) {
        this.parameterAction = value;
    }

    /**
     * Sets the value of the parameterID property.
     * 
     */
    public void setParameterID(int value) {
        this.parameterID = value;
    }

    /**
     * Sets the value of the value property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * Sets the value of the valueType property.
     * 
     * @param value
     *     allowed object is
     *     {@link ValueTypes }
     *     
     */
    public void setValueType(ValueTypes value) {
        this.valueType = value;
    }

}
