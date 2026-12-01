
package olivecrypto.imps.axisbank.efkon;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ProcessDataCIResult complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ProcessDataCIResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BANK_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CHANNEL_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LOCALE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TRANSMISSION_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="STAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TXN_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TXN_TIME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RESP_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RESP_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TXN_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ADDITIONAL_DATA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="API_VERSION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "bankid",
    "channelid",
    "localeid",
    "transmissiondate",
    "stan",
    "txndate",
    "txntime",
    "respcode",
    "respdesc",
    "txnrefno",
    "additionaldata",
    "apiversion"
})
@XmlRootElement(namespace="ProcessDataCIResultIMPS",name="ProcessDataCIResult")
public class ProcessDataCIResult {

    @XmlElement(name = "BANK_ID")
    protected String bankid;
    @XmlElement(name = "CHANNEL_ID")
    protected String channelid;
    @XmlElement(name = "LOCALE_ID")
    protected String localeid;
    @XmlElement(name = "TRANSMISSION_DATE")
    protected String transmissiondate;
    @XmlElement(name = "STAN")
    protected String stan;
    @XmlElement(name = "TXN_DATE")
    protected String txndate;
    @XmlElement(name = "TXN_TIME")
    protected String txntime;
    @XmlElement(name = "RESP_CODE")
    protected String respcode;
    @XmlElement(name = "RESP_DESC")
    protected String respdesc;
    @XmlElement(name = "TXN_REF_NO")
    protected String txnrefno;
    @XmlElement(name = "ADDITIONAL_DATA")
    protected String additionaldata;
    @XmlElement(name = "API_VERSION")
    protected String apiversion;

    /**
     * Gets the value of the additionaldata property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getADDITIONALDATA() {
        return additionaldata;
    }

    /**
     * Gets the value of the apiversion property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getAPIVERSION() {
        return apiversion;
    }

    /**
     * Gets the value of the bankid property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getBANKID() {
        return bankid;
    }

    /**
     * Gets the value of the channelid property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getCHANNELID() {
        return channelid;
    }

    /**
     * Gets the value of the localeid property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getLOCALEID() {
        return localeid;
    }

    /**
     * Gets the value of the respcode property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getRESPCODE() {
        return respcode;
    }

    /**
     * Gets the value of the respdesc property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getRESPDESC() {
        return respdesc;
    }

    /**
     * Gets the value of the stan property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getSTAN() {
        return stan;
    }

    /**
     * Gets the value of the transmissiondate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getTRANSMISSIONDATE() {
        return transmissiondate;
    }

    /**
     * Gets the value of the txndate property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getTXNDATE() {
        return txndate;
    }

    /**
     * Gets the value of the txnrefno property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getTXNREFNO() {
        return txnrefno;
    }

    /**
     * Gets the value of the txntime property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public String getTXNTIME() {
        return txntime;
    }

    /**
     * Sets the value of the additionaldata property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setADDITIONALDATA(String value) {
        this.additionaldata =  value;
    }

    /**
     * Sets the value of the apiversion property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setAPIVERSION(String value) {
        this.apiversion =  value;
    }

    /**
     * Sets the value of the bankid property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setBANKID(String value) {
        this.bankid =  value;
    }

    /**
     * Sets the value of the channelid property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCHANNELID(String value) {
        this.channelid =  value;
    }

    /**
     * Sets the value of the localeid property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setLOCALEID(String value) {
        this.localeid =  value;
    }

    /**
     * Sets the value of the respcode property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRESPCODE(String value) {
        this.respcode =  value;
    }

    /**
     * Sets the value of the respdesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRESPDESC(String value) {
        this.respdesc =  value;
    }

    /**
     * Sets the value of the stan property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setSTAN(String value) {
        this.stan =  value;
    }

    /**
     * Sets the value of the transmissiondate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTRANSMISSIONDATE(String value) {
        this.transmissiondate =  value;
    }

    /**
     * Sets the value of the txndate property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTXNDATE(String value) {
        this.txndate =  value;
    }

    /**
     * Sets the value of the txnrefno property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTXNREFNO(String value) {
        this.txnrefno =  value;
    }

    /**
     * Sets the value of the txntime property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTXNTIME(String value) {
        this.txntime =  value;
    }

}
