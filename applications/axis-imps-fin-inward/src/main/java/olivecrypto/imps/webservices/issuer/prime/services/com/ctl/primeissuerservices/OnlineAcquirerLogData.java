
package olivecrypto.imps.webservices.issuer.prime.services.com.ctl.primeissuerservices;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for OnlineAcquirerLogData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="OnlineAcquirerLogData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InterfaceMessageID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InterfaceMsgOther" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AcquirerReasonCode" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableInt64"/>
 *         &lt;element name="i002Number" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="i004AmtTrxn" type="{http://CTL.COM.Services.Prime.Issuer.WebServices/PrimeIssuerServices}NullableDecimal"/>
 *         &lt;element name="i011TraceNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="i037RetRefNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="i038AuthID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="i039RespCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OnlineAcquirerLogData", propOrder = {
    "interfaceMessageID",
    "interfaceMsgOther",
    "acquirerReasonCode",
    "i002Number",
    "i004AmtTrxn",
    "i011TraceNum",
    "i037RetRefNum",
    "i038AuthID",
    "i039RespCD"
})
public class OnlineAcquirerLogData {

    @XmlElement(name = "InterfaceMessageID")
    protected String interfaceMessageID;
    @XmlElement(name = "InterfaceMsgOther")
    protected String interfaceMsgOther;
    @XmlElement(name = "AcquirerReasonCode", required = true)
    protected NullableInt64 acquirerReasonCode;
    protected String i002Number;
    @XmlElement(required = true)
    protected NullableDecimal i004AmtTrxn;
    protected String i011TraceNum;
    protected String i037RetRefNum;
    protected String i038AuthID;
    protected String i039RespCD;

    /**
     * Gets the value of the interfaceMessageID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInterfaceMessageID() {
        return interfaceMessageID;
    }

    /**
     * Sets the value of the interfaceMessageID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInterfaceMessageID(String value) {
        this.interfaceMessageID = value;
    }

    /**
     * Gets the value of the interfaceMsgOther property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInterfaceMsgOther() {
        return interfaceMsgOther;
    }

    /**
     * Sets the value of the interfaceMsgOther property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInterfaceMsgOther(String value) {
        this.interfaceMsgOther = value;
    }

    /**
     * Gets the value of the acquirerReasonCode property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt64 }
     *     
     */
    public NullableInt64 getAcquirerReasonCode() {
        return acquirerReasonCode;
    }

    /**
     * Sets the value of the acquirerReasonCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt64 }
     *     
     */
    public void setAcquirerReasonCode(NullableInt64 value) {
        this.acquirerReasonCode = value;
    }

    /**
     * Gets the value of the i002Number property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getI002Number() {
        return i002Number;
    }

    /**
     * Sets the value of the i002Number property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setI002Number(String value) {
        this.i002Number = value;
    }

    /**
     * Gets the value of the i004AmtTrxn property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getI004AmtTrxn() {
        return i004AmtTrxn;
    }

    /**
     * Sets the value of the i004AmtTrxn property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setI004AmtTrxn(NullableDecimal value) {
        this.i004AmtTrxn = value;
    }

    /**
     * Gets the value of the i011TraceNum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getI011TraceNum() {
        return i011TraceNum;
    }

    /**
     * Sets the value of the i011TraceNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setI011TraceNum(String value) {
        this.i011TraceNum = value;
    }

    /**
     * Gets the value of the i037RetRefNum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getI037RetRefNum() {
        return i037RetRefNum;
    }

    /**
     * Sets the value of the i037RetRefNum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setI037RetRefNum(String value) {
        this.i037RetRefNum = value;
    }

    /**
     * Gets the value of the i038AuthID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getI038AuthID() {
        return i038AuthID;
    }

    /**
     * Sets the value of the i038AuthID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setI038AuthID(String value) {
        this.i038AuthID = value;
    }

    /**
     * Gets the value of the i039RespCD property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getI039RespCD() {
        return i039RespCD;
    }

    /**
     * Sets the value of the i039RespCD property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setI039RespCD(String value) {
        this.i039RespCD = value;
    }

}
