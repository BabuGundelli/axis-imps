
package olivecrypto.imps.axisbank.efkon;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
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
 *         &lt;element name="ProcessDataCIResult" type="{}ProcessDataCIResult" minOccurs="0"/>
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
    "processDataCIResult"
})
@XmlRootElement(name = "ProcessDataCIResponse",namespace="ProcessDataCIResponseIMPS")
public class ProcessDataCIResponse {

    @XmlElement(name = "ProcessDataCIResult",namespace="ProcessDataCIResultIMPS")
    protected ProcessDataCIResult processDataCIResult;

    /**
     * Gets the value of the processDataCIResult property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link ProcessDataCIResult }{@code >}
     *     
     */
    public ProcessDataCIResult getProcessDataCIResult() {
        return processDataCIResult;
    }

    /**
     * Sets the value of the processDataCIResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link ProcessDataCIResult }{@code >}
     *     
     */
    public void setProcessDataCIResult(ProcessDataCIResult value) {
        this.processDataCIResult =  value;
    }

}
