
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProbeCommunicationsStrategyEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProbeCommunicationsStrategyEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Lettercode1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Lettercode2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Lettercode3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Diallercode1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Diallercode2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Statementmessage1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Statementmessage2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Statementmessage3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Statementmessage4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Othermarketingcode1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Othermarketingcode2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Othermarketingcode3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Othercomminsert1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Othercomminsert2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Othercomminsert3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Othercommcode1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Othercommcode2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProbeCommunicationsStrategyEntity", propOrder = {
    "lettercode1",
    "lettercode2",
    "lettercode3",
    "diallercode1",
    "diallercode2",
    "statementmessage1",
    "statementmessage2",
    "statementmessage3",
    "statementmessage4",
    "othermarketingcode1",
    "othermarketingcode2",
    "othermarketingcode3",
    "othercomminsert1",
    "othercomminsert2",
    "othercomminsert3",
    "othercommcode1",
    "othercommcode2"
})
public class ProbeCommunicationsStrategyEntity {

    @XmlElement(name = "Lettercode1")
    protected String lettercode1;
    @XmlElement(name = "Lettercode2")
    protected String lettercode2;
    @XmlElement(name = "Lettercode3")
    protected String lettercode3;
    @XmlElement(name = "Diallercode1")
    protected String diallercode1;
    @XmlElement(name = "Diallercode2")
    protected String diallercode2;
    @XmlElement(name = "Statementmessage1")
    protected String statementmessage1;
    @XmlElement(name = "Statementmessage2")
    protected String statementmessage2;
    @XmlElement(name = "Statementmessage3")
    protected String statementmessage3;
    @XmlElement(name = "Statementmessage4")
    protected String statementmessage4;
    @XmlElement(name = "Othermarketingcode1")
    protected String othermarketingcode1;
    @XmlElement(name = "Othermarketingcode2")
    protected String othermarketingcode2;
    @XmlElement(name = "Othermarketingcode3")
    protected String othermarketingcode3;
    @XmlElement(name = "Othercomminsert1")
    protected String othercomminsert1;
    @XmlElement(name = "Othercomminsert2")
    protected String othercomminsert2;
    @XmlElement(name = "Othercomminsert3")
    protected String othercomminsert3;
    @XmlElement(name = "Othercommcode1")
    protected String othercommcode1;
    @XmlElement(name = "Othercommcode2")
    protected String othercommcode2;

    /**
     * Gets the value of the lettercode1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLettercode1() {
        return lettercode1;
    }

    /**
     * Sets the value of the lettercode1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLettercode1(String value) {
        this.lettercode1 = value;
    }

    /**
     * Gets the value of the lettercode2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLettercode2() {
        return lettercode2;
    }

    /**
     * Sets the value of the lettercode2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLettercode2(String value) {
        this.lettercode2 = value;
    }

    /**
     * Gets the value of the lettercode3 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLettercode3() {
        return lettercode3;
    }

    /**
     * Sets the value of the lettercode3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLettercode3(String value) {
        this.lettercode3 = value;
    }

    /**
     * Gets the value of the diallercode1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDiallercode1() {
        return diallercode1;
    }

    /**
     * Sets the value of the diallercode1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDiallercode1(String value) {
        this.diallercode1 = value;
    }

    /**
     * Gets the value of the diallercode2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDiallercode2() {
        return diallercode2;
    }

    /**
     * Sets the value of the diallercode2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDiallercode2(String value) {
        this.diallercode2 = value;
    }

    /**
     * Gets the value of the statementmessage1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatementmessage1() {
        return statementmessage1;
    }

    /**
     * Sets the value of the statementmessage1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatementmessage1(String value) {
        this.statementmessage1 = value;
    }

    /**
     * Gets the value of the statementmessage2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatementmessage2() {
        return statementmessage2;
    }

    /**
     * Sets the value of the statementmessage2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatementmessage2(String value) {
        this.statementmessage2 = value;
    }

    /**
     * Gets the value of the statementmessage3 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatementmessage3() {
        return statementmessage3;
    }

    /**
     * Sets the value of the statementmessage3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatementmessage3(String value) {
        this.statementmessage3 = value;
    }

    /**
     * Gets the value of the statementmessage4 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStatementmessage4() {
        return statementmessage4;
    }

    /**
     * Sets the value of the statementmessage4 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStatementmessage4(String value) {
        this.statementmessage4 = value;
    }

    /**
     * Gets the value of the othermarketingcode1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOthermarketingcode1() {
        return othermarketingcode1;
    }

    /**
     * Sets the value of the othermarketingcode1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOthermarketingcode1(String value) {
        this.othermarketingcode1 = value;
    }

    /**
     * Gets the value of the othermarketingcode2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOthermarketingcode2() {
        return othermarketingcode2;
    }

    /**
     * Sets the value of the othermarketingcode2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOthermarketingcode2(String value) {
        this.othermarketingcode2 = value;
    }

    /**
     * Gets the value of the othermarketingcode3 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOthermarketingcode3() {
        return othermarketingcode3;
    }

    /**
     * Sets the value of the othermarketingcode3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOthermarketingcode3(String value) {
        this.othermarketingcode3 = value;
    }

    /**
     * Gets the value of the othercomminsert1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOthercomminsert1() {
        return othercomminsert1;
    }

    /**
     * Sets the value of the othercomminsert1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOthercomminsert1(String value) {
        this.othercomminsert1 = value;
    }

    /**
     * Gets the value of the othercomminsert2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOthercomminsert2() {
        return othercomminsert2;
    }

    /**
     * Sets the value of the othercomminsert2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOthercomminsert2(String value) {
        this.othercomminsert2 = value;
    }

    /**
     * Gets the value of the othercomminsert3 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOthercomminsert3() {
        return othercomminsert3;
    }

    /**
     * Sets the value of the othercomminsert3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOthercomminsert3(String value) {
        this.othercomminsert3 = value;
    }

    /**
     * Gets the value of the othercommcode1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOthercommcode1() {
        return othercommcode1;
    }

    /**
     * Sets the value of the othercommcode1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOthercommcode1(String value) {
        this.othercommcode1 = value;
    }

    /**
     * Gets the value of the othercommcode2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOthercommcode2() {
        return othercommcode2;
    }

    /**
     * Sets the value of the othercommcode2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOthercommcode2(String value) {
        this.othercommcode2 = value;
    }

}
