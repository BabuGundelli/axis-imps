
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CountryDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CountryDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AlphaCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NumCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Alpha3Code" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FraudWeight" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CountryDetails", propOrder = {
    "alphaCode",
    "name",
    "numCode",
    "alpha3Code",
    "fraudWeight"
})
public class CountryDetails {

    @XmlElement(name = "AlphaCode")
    protected String alphaCode;
    @XmlElement(name = "Name")
    protected String name;
    @XmlElement(name = "NumCode")
    protected String numCode;
    @XmlElement(name = "Alpha3Code")
    protected String alpha3Code;
    @XmlElement(name = "FraudWeight")
    protected int fraudWeight;

    /**
     * Gets the value of the alphaCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAlphaCode() {
        return alphaCode;
    }

    /**
     * Sets the value of the alphaCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAlphaCode(String value) {
        this.alphaCode = value;
    }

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
     * Gets the value of the numCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumCode() {
        return numCode;
    }

    /**
     * Sets the value of the numCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumCode(String value) {
        this.numCode = value;
    }

    /**
     * Gets the value of the alpha3Code property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAlpha3Code() {
        return alpha3Code;
    }

    /**
     * Sets the value of the alpha3Code property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAlpha3Code(String value) {
        this.alpha3Code = value;
    }

    /**
     * Gets the value of the fraudWeight property.
     * 
     */
    public int getFraudWeight() {
        return fraudWeight;
    }

    /**
     * Sets the value of the fraudWeight property.
     * 
     */
    public void setFraudWeight(int value) {
        this.fraudWeight = value;
    }

}
