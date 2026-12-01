
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.math.BigDecimal;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DelinquencyActionsRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="DelinquencyActionsRequest">
 *   &lt;complexContent>
 *     &lt;extension base="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}APIArguments">
 *       &lt;sequence>
 *         &lt;element name="Reference" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DelinquencyActionsReference"/>
 *         &lt;element name="Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RequestAction" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}DelinquencyActions"/>
 *         &lt;element name="WaiveFromCycle" type="{http://www.w3.org/2001/XMLSchema}short"/>
 *         &lt;element name="NewMinAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DelinquencyActionsRequest", propOrder = {
    "reference",
    "number",
    "requestAction",
    "waiveFromCycle",
    "newMinAmount"
})
public class DelinquencyActionsRequest
    extends APIArguments
{

    @XmlElement(name = "Reference", required = true)
    @XmlSchemaType(name = "string")
    protected DelinquencyActionsReference reference;
    @XmlElement(name = "Number")
    protected String number;
    @XmlElement(name = "RequestAction", required = true)
    @XmlSchemaType(name = "string")
    protected DelinquencyActions requestAction;
    @XmlElement(name = "WaiveFromCycle", required = true, type = Short.class, nillable = true)
    protected Short waiveFromCycle;
    @XmlElement(name = "NewMinAmount", required = true, nillable = true)
    protected BigDecimal newMinAmount;

    /**
     * Gets the value of the reference property.
     * 
     * @return
     *     possible object is
     *     {@link DelinquencyActionsReference }
     *     
     */
    public DelinquencyActionsReference getReference() {
        return reference;
    }

    /**
     * Sets the value of the reference property.
     * 
     * @param value
     *     allowed object is
     *     {@link DelinquencyActionsReference }
     *     
     */
    public void setReference(DelinquencyActionsReference value) {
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
     * Gets the value of the requestAction property.
     * 
     * @return
     *     possible object is
     *     {@link DelinquencyActions }
     *     
     */
    public DelinquencyActions getRequestAction() {
        return requestAction;
    }

    /**
     * Sets the value of the requestAction property.
     * 
     * @param value
     *     allowed object is
     *     {@link DelinquencyActions }
     *     
     */
    public void setRequestAction(DelinquencyActions value) {
        this.requestAction = value;
    }

    /**
     * Gets the value of the waiveFromCycle property.
     * 
     * @return
     *     possible object is
     *     {@link Short }
     *     
     */
    public Short getWaiveFromCycle() {
        return waiveFromCycle;
    }

    /**
     * Sets the value of the waiveFromCycle property.
     * 
     * @param value
     *     allowed object is
     *     {@link Short }
     *     
     */
    public void setWaiveFromCycle(Short value) {
        this.waiveFromCycle = value;
    }

    /**
     * Gets the value of the newMinAmount property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNewMinAmount() {
        return newMinAmount;
    }

    /**
     * Sets the value of the newMinAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNewMinAmount(BigDecimal value) {
        this.newMinAmount = value;
    }

}
