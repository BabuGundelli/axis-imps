
package http.com_tcs_bancs.mo_response;

import java.math.BigInteger;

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
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}TXN_POS_TYP" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}TXN_POS_NUM" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}SQNC_NUM" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}ERROR_ID" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}ERROR_DESC" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}EXT_REF_NUM" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}INT_REF_NUM" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}STRING1" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}DATE1" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}NUM1" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}STRING2" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}DATE2" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}NUM2" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}SOURCE_REF_NUM" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}EXCTN_DT" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_RESPONSE}CHKSUM" minOccurs="0"/>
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
    "txnpostyp",
    "txnposnum",
    "sqncnum",
    "errorid",
    "errordesc",
    "extrefnum",
    "intrefnum",
    "string1",
    "date1",
    "num1",
    "string2",
    "date2",
    "num2",
    "sourcerefnum",
    "exctndt",
    "chksum"
})
@XmlRootElement(name = "MO_RESPONSE")
public class MORESPONSE {

    @XmlElement(name = "TXN_POS_TYP")
    protected BigInteger txnpostyp;
    @XmlElement(name = "TXN_POS_NUM")
    protected BigInteger txnposnum;
    @XmlElement(name = "SQNC_NUM")
    protected BigInteger sqncnum;
    @XmlElement(name = "ERROR_ID")
    protected String errorid;
    @XmlElement(name = "ERROR_DESC")
    protected String errordesc;
    @XmlElement(name = "EXT_REF_NUM")
    protected String extrefnum;
    @XmlElement(name = "INT_REF_NUM")
    protected String intrefnum;
    @XmlElement(name = "STRING1")
    protected String string1;
    @XmlElement(name = "DATE1")
    protected String date1;
    @XmlElement(name = "NUM1")
    protected BigInteger num1;
    @XmlElement(name = "STRING2")
    protected String string2;
    @XmlElement(name = "DATE2")
    protected String date2;
    @XmlElement(name = "NUM2")
    protected BigInteger num2;
    @XmlElement(name = "SOURCE_REF_NUM")
    protected String sourcerefnum;
    @XmlElement(name = "EXCTN_DT")
    protected String exctndt;
    @XmlElement(name = "CHKSUM")
    protected String chksum;

    /**
     * Gets the value of the txnpostyp property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getTXNPOSTYP() {
        return txnpostyp;
    }

    /**
     * Sets the value of the txnpostyp property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setTXNPOSTYP(BigInteger value) {
        this.txnpostyp = value;
    }

    /**
     * Gets the value of the txnposnum property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getTXNPOSNUM() {
        return txnposnum;
    }

    /**
     * Sets the value of the txnposnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setTXNPOSNUM(BigInteger value) {
        this.txnposnum = value;
    }

    /**
     * Gets the value of the sqncnum property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getSQNCNUM() {
        return sqncnum;
    }

    /**
     * Sets the value of the sqncnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setSQNCNUM(BigInteger value) {
        this.sqncnum = value;
    }

    /**
     * Gets the value of the errorid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getERRORID() {
        return errorid;
    }

    /**
     * Sets the value of the errorid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setERRORID(String value) {
        this.errorid = value;
    }

    /**
     * Gets the value of the errordesc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getERRORDESC() {
        return errordesc;
    }

    /**
     * Sets the value of the errordesc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setERRORDESC(String value) {
        this.errordesc = value;
    }

    /**
     * Gets the value of the extrefnum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXTREFNUM() {
        return extrefnum;
    }

    /**
     * Sets the value of the extrefnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXTREFNUM(String value) {
        this.extrefnum = value;
    }

    /**
     * Gets the value of the intrefnum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getINTREFNUM() {
        return intrefnum;
    }

    /**
     * Sets the value of the intrefnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setINTREFNUM(String value) {
        this.intrefnum = value;
    }

    /**
     * Gets the value of the string1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTRING1() {
        return string1;
    }

    /**
     * Sets the value of the string1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTRING1(String value) {
        this.string1 = value;
    }

    /**
     * Gets the value of the date1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDATE1() {
        return date1;
    }

    /**
     * Sets the value of the date1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDATE1(String value) {
        this.date1 = value;
    }

    /**
     * Gets the value of the num1 property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getNUM1() {
        return num1;
    }

    /**
     * Sets the value of the num1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setNUM1(BigInteger value) {
        this.num1 = value;
    }

    /**
     * Gets the value of the string2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTRING2() {
        return string2;
    }

    /**
     * Sets the value of the string2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTRING2(String value) {
        this.string2 = value;
    }

    /**
     * Gets the value of the date2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDATE2() {
        return date2;
    }

    /**
     * Sets the value of the date2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDATE2(String value) {
        this.date2 = value;
    }

    /**
     * Gets the value of the num2 property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getNUM2() {
        return num2;
    }

    /**
     * Sets the value of the num2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setNUM2(BigInteger value) {
        this.num2 = value;
    }

    /**
     * Gets the value of the sourcerefnum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSOURCEREFNUM() {
        return sourcerefnum;
    }

    /**
     * Sets the value of the sourcerefnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSOURCEREFNUM(String value) {
        this.sourcerefnum = value;
    }

    /**
     * Gets the value of the exctndt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXCTNDT() {
        return exctndt;
    }

    /**
     * Sets the value of the exctndt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXCTNDT(String value) {
        this.exctndt = value;
    }

    /**
     * Gets the value of the chksum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHKSUM() {
        return chksum;
    }

    /**
     * Sets the value of the chksum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHKSUM(String value) {
        this.chksum = value;
    }

}
