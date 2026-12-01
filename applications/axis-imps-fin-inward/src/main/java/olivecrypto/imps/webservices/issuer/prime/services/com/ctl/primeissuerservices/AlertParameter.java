
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AlertParameter complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AlertParameter">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ParameterID" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="DisplaySequence" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="UserOverride" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AlertParameter", propOrder = {
    "name",
    "parameterID",
    "displaySequence",
    "value",
    "userOverride"
})
public class AlertParameter {

    @XmlElement(name = "Name")
    protected String name;
    @XmlElement(name = "ParameterID")
    protected int parameterID;
    @XmlElement(name = "DisplaySequence")
    protected int displaySequence;
    @XmlElement(name = "Value")
    protected String value;
    @XmlElement(name = "UserOverride")
    protected boolean userOverride;

    /**
     * Gets the value of the name property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the value of the name property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setName(String value) {
        this.name = value;
    }

    /**
     * Gets the value of the parameterID property.
     * 
     */
    public int getParameterID() {
        return parameterID;
    }

    /**
     * Sets the value of the parameterID property.
     * 
     */
    public void setParameterID(int value) {
        this.parameterID = value;
    }

    /**
     * Gets the value of the displaySequence property.
     * 
     */
    public int getDisplaySequence() {
        return displaySequence;
    }

    /**
     * Sets the value of the displaySequence property.
     * 
     */
    public void setDisplaySequence(int value) {
        this.displaySequence = value;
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
     * Gets the value of the userOverride property.
     * 
     */
    public boolean isUserOverride() {
        return userOverride;
    }

    /**
     * Sets the value of the userOverride property.
     * 
     */
    public void setUserOverride(boolean value) {
        this.userOverride = value;
    }

}
