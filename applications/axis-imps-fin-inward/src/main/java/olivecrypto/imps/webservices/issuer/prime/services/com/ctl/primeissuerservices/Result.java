
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Result complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Result">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="SubCode" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ErrorDetails" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}ArrayOfErrorResult" minOccurs="0"/>
 *         &lt;element name="NextPageKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Result", propOrder = {
    "code",
    "subCode",
    "description",
    "errorDetails",
    "nextPageKey"
})
public class Result {

    @XmlElement(name = "Code")
    protected int code;
    @XmlElement(name = "SubCode")
    protected int subCode;
    @XmlElement(name = "Description")
    protected String description;
    @XmlElement(name = "ErrorDetails")
    protected ArrayOfErrorResult errorDetails;
    @XmlElement(name = "NextPageKey")
    protected String nextPageKey;

    /**
     * Gets the value of the code property.
     * 
     */
    public int getCode() {
        return code;
    }

    /**
     * Sets the value of the code property.
     * 
     */
    public void setCode(int value) {
        this.code = value;
    }

    /**
     * Gets the value of the subCode property.
     * 
     */
    public int getSubCode() {
        return subCode;
    }

    /**
     * Sets the value of the subCode property.
     * 
     */
    public void setSubCode(int value) {
        this.subCode = value;
    }

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescription(String value) {
        this.description = value;
    }

    /**
     * Gets the value of the errorDetails property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfErrorResult }
     *     
     */
    public ArrayOfErrorResult getErrorDetails() {
        return errorDetails;
    }

    /**
     * Sets the value of the errorDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfErrorResult }
     *     
     */
    public void setErrorDetails(ArrayOfErrorResult value) {
        this.errorDetails = value;
    }

    /**
     * Gets the value of the nextPageKey property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNextPageKey() {
        return nextPageKey;
    }

    /**
     * Sets the value of the nextPageKey property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNextPageKey(String value) {
        this.nextPageKey = value;
    }

}
