
package olivecrypto.imps.axisbank.efkon;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElementRef;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ProcessEEPHResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "processEEPHResult"
})
@XmlRootElement(name = "ProcessEEPHResponse")
public class ProcessEEPHResponse {

    @XmlElementRef(name = "ProcessEEPHResult", namespace = "http://tempuri.org/", type = JAXBElement.class)
    protected JAXBElement<String> processEEPHResult;

    /**
     * Gets the value of the processEEPHResult property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getProcessEEPHResult() {
        return processEEPHResult;
    }

    /**
     * Sets the value of the processEEPHResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setProcessEEPHResult(JAXBElement<String> value) {
        this.processEEPHResult = ((JAXBElement<String> ) value);
    }

}
