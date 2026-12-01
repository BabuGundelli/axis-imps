
package http.com_tcs_bancs.mo_inp_vrtl_acnt_dtl;

import java.math.BigDecimal;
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
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}VRTL_ACNT_NUM" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}BANKREF" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}INSTRUMENT_ID" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}ACNT_REF" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}AMT" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}EXEC_DATE" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}UNIQ_REQ_IDENTIFIER" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}BEN_NM" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}SNDR_ACNT" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}RSRVD_STR1" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}RSRVD_STR2" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}RSRVD_STR3" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}RSRVD_NUM1" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}RSRVD_NUM2" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}RSRVD_NUM3" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}RSRVD_DATE1" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}RSRVD_DATE2" minOccurs="0"/>
 *         &lt;element ref="{urn:http://com.tcs.bancs/MO_INP_VRTL_ACNT_DTL}RSRVD_DATE3" minOccurs="0"/>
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
    "vrtlacntnum",
    "bankref",
    "instrumentid",
    "acntref",
    "amt",
    "execdate",
    "uniqreqidentifier",
    "bennm",
    "sndracnt",
    "rsrvdstr1",
    "rsrvdstr2",
    "rsrvdstr3",
    "rsrvdnum1",
    "rsrvdnum2",
    "rsrvdnum3",
    "rsrvddate1",
    "rsrvddate2",
    "rsrvddate3"
})
@XmlRootElement(name = "MO_INP_VRTL_ACNT_DTL")
public class MOINPVRTLACNTDTL {

    @XmlElement(name = "VRTL_ACNT_NUM")
    protected String vrtlacntnum;
    @XmlElement(name = "BANKREF")
    protected String bankref;
    @XmlElement(name = "INSTRUMENT_ID")
    protected BigInteger instrumentid;
    @XmlElement(name = "ACNT_REF")
    protected String acntref;
    @XmlElement(name = "AMT")
    protected BigDecimal amt;
    @XmlElement(name = "EXEC_DATE")
    protected String execdate;
    @XmlElement(name = "UNIQ_REQ_IDENTIFIER")
    protected String uniqreqidentifier;
    @XmlElement(name = "BEN_NM")
    protected String bennm;
    @XmlElement(name = "SNDR_ACNT")
    protected String sndracnt;
    @XmlElement(name = "RSRVD_STR1")
    protected String rsrvdstr1;
    @XmlElement(name = "RSRVD_STR2")
    protected String rsrvdstr2;
    @XmlElement(name = "RSRVD_STR3")
    protected String rsrvdstr3;
    @XmlElement(name = "RSRVD_NUM1")
    protected BigInteger rsrvdnum1;
    @XmlElement(name = "RSRVD_NUM2")
    protected BigInteger rsrvdnum2;
    @XmlElement(name = "RSRVD_NUM3")
    protected BigInteger rsrvdnum3;
    @XmlElement(name = "RSRVD_DATE1")
    protected String rsrvddate1;
    @XmlElement(name = "RSRVD_DATE2")
    protected String rsrvddate2;
    @XmlElement(name = "RSRVD_DATE3")
    protected String rsrvddate3;

    /**
     * Gets the value of the vrtlacntnum property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVRTLACNTNUM() {
        return vrtlacntnum;
    }

    /**
     * Sets the value of the vrtlacntnum property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVRTLACNTNUM(String value) {
        this.vrtlacntnum = value;
    }

    /**
     * Gets the value of the bankref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBANKREF() {
        return bankref;
    }

    /**
     * Sets the value of the bankref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBANKREF(String value) {
        this.bankref = value;
    }

    /**
     * Gets the value of the instrumentid property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getINSTRUMENTID() {
        return instrumentid;
    }

    /**
     * Sets the value of the instrumentid property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setINSTRUMENTID(BigInteger value) {
        this.instrumentid = value;
    }

    /**
     * Gets the value of the acntref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACNTREF() {
        return acntref;
    }

    /**
     * Sets the value of the acntref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACNTREF(String value) {
        this.acntref = value;
    }

    /**
     * Gets the value of the amt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMT() {
        return amt;
    }

    /**
     * Sets the value of the amt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMT(BigDecimal value) {
        this.amt = value;
    }

    /**
     * Gets the value of the execdate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEXECDATE() {
        return execdate;
    }

    /**
     * Sets the value of the execdate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEXECDATE(String value) {
        this.execdate = value;
    }

    /**
     * Gets the value of the uniqreqidentifier property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUNIQREQIDENTIFIER() {
        return uniqreqidentifier;
    }

    /**
     * Sets the value of the uniqreqidentifier property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUNIQREQIDENTIFIER(String value) {
        this.uniqreqidentifier = value;
    }

    /**
     * Gets the value of the bennm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENNM() {
        return bennm;
    }

    /**
     * Sets the value of the bennm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENNM(String value) {
        this.bennm = value;
    }

    /**
     * Gets the value of the sndracnt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSNDRACNT() {
        return sndracnt;
    }

    /**
     * Sets the value of the sndracnt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSNDRACNT(String value) {
        this.sndracnt = value;
    }

    /**
     * Gets the value of the rsrvdstr1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRSRVDSTR1() {
        return rsrvdstr1;
    }

    /**
     * Sets the value of the rsrvdstr1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRSRVDSTR1(String value) {
        this.rsrvdstr1 = value;
    }

    /**
     * Gets the value of the rsrvdstr2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRSRVDSTR2() {
        return rsrvdstr2;
    }

    /**
     * Sets the value of the rsrvdstr2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRSRVDSTR2(String value) {
        this.rsrvdstr2 = value;
    }

    /**
     * Gets the value of the rsrvdstr3 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRSRVDSTR3() {
        return rsrvdstr3;
    }

    /**
     * Sets the value of the rsrvdstr3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRSRVDSTR3(String value) {
        this.rsrvdstr3 = value;
    }

    /**
     * Gets the value of the rsrvdnum1 property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getRSRVDNUM1() {
        return rsrvdnum1;
    }

    /**
     * Sets the value of the rsrvdnum1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setRSRVDNUM1(BigInteger value) {
        this.rsrvdnum1 = value;
    }

    /**
     * Gets the value of the rsrvdnum2 property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getRSRVDNUM2() {
        return rsrvdnum2;
    }

    /**
     * Sets the value of the rsrvdnum2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setRSRVDNUM2(BigInteger value) {
        this.rsrvdnum2 = value;
    }

    /**
     * Gets the value of the rsrvdnum3 property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getRSRVDNUM3() {
        return rsrvdnum3;
    }

    /**
     * Sets the value of the rsrvdnum3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setRSRVDNUM3(BigInteger value) {
        this.rsrvdnum3 = value;
    }

    /**
     * Gets the value of the rsrvddate1 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRSRVDDATE1() {
        return rsrvddate1;
    }

    /**
     * Sets the value of the rsrvddate1 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRSRVDDATE1(String value) {
        this.rsrvddate1 = value;
    }

    /**
     * Gets the value of the rsrvddate2 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRSRVDDATE2() {
        return rsrvddate2;
    }

    /**
     * Sets the value of the rsrvddate2 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRSRVDDATE2(String value) {
        this.rsrvddate2 = value;
    }

    /**
     * Gets the value of the rsrvddate3 property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRSRVDDATE3() {
        return rsrvddate3;
    }

    /**
     * Sets the value of the rsrvddate3 property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRSRVDDATE3(String value) {
        this.rsrvddate3 = value;
    }

}
