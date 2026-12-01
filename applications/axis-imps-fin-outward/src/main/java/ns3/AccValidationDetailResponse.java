
package ns3;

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
 *         &lt;element name="AccValidationDetailRecord" type="{NS3}AccValidationDetailRecord" minOccurs="0"/>
 *         &lt;element name="errCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="errDesc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "accValidationDetailRecord",
    "errCode",
    "errDesc"
})
@XmlRootElement(name = "AccValidationDetailResponse")
public class AccValidationDetailResponse {

    @XmlElement(name = "AccValidationDetailRecord", namespace = "NS3")
    protected AccValidationDetailRecord accValidationDetailRecord;
    @XmlElement(name = "errCode", namespace = "NS3")
    protected String errCode;
    @XmlElement(name = "errDesc", namespace = "NS3")
    protected String errDesc;

    /**
     * Gets the value of the accValidationDetailRecord property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link AccValidationDetailRecord }{@code >}
     *     
     */
    public AccValidationDetailRecord getAccValidationDetailRecord() {
        return accValidationDetailRecord;
    }

    /**
     * Sets the value of the accValidationDetailRecord property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link AccValidationDetailRecord }{@code >}
     *     
     */
    public void setAccValidationDetailRecord(AccValidationDetailRecord value) {
        this.accValidationDetailRecord =  value;
    }

    /**
     * Gets the value of the errCode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getErrCode() {
        return errCode;
    }

    /**
     * Sets the value of the errCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setErrCode(String value) {
        this.errCode = value;
    }

    /**
     * Gets the value of the errDesc property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getErrDesc() {
        return errDesc;
    }

    /**
     * Sets the value of the errDesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setErrDesc(String value) {
        this.errDesc = value;
    }

}
