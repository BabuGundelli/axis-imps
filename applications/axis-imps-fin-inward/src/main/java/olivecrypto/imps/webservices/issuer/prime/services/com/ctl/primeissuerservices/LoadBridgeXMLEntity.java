
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LoadBridgeXMLEntity complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="LoadBridgeXMLEntity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Numbers" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}GeneratedNumbersEntity" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="Errors" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}LoadBridgeXmlErrorsEntity" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="ApplicationCreateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LoadBridgeXMLEntity", propOrder = {
    "numbers",
    "errors",
    "applicationCreateDate"
})
public class LoadBridgeXMLEntity {

    @XmlElement(name = "Numbers")
    protected List<GeneratedNumbersEntity> numbers;
    @XmlElement(name = "Errors")
    protected List<LoadBridgeXmlErrorsEntity> errors;
    @XmlElement(name = "ApplicationCreateDate")
    protected String applicationCreateDate;

    /**
     * Gets the value of the numbers property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the numbers property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getNumbers().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GeneratedNumbersEntity }
     * 
     * 
     */
    public List<GeneratedNumbersEntity> getNumbers() {
        if (numbers == null) {
            numbers = new ArrayList<GeneratedNumbersEntity>();
        }
        return this.numbers;
    }

    /**
     * Gets the value of the errors property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the errors property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getErrors().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LoadBridgeXmlErrorsEntity }
     * 
     * 
     */
    public List<LoadBridgeXmlErrorsEntity> getErrors() {
        if (errors == null) {
            errors = new ArrayList<LoadBridgeXmlErrorsEntity>();
        }
        return this.errors;
    }

    /**
     * Gets the value of the applicationCreateDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getApplicationCreateDate() {
        return applicationCreateDate;
    }

    /**
     * Sets the value of the applicationCreateDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setApplicationCreateDate(String value) {
        this.applicationCreateDate = value;
    }

}
