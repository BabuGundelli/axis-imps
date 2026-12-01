
package olivecrypto.imps.services.com.ctl;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for IssuerInstalmentAmortizationData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="IssuerInstalmentAmortizationData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Seq" type="{CTL.COM.Services}NullableInt16"/>
 *         &lt;element name="Trxnmsgtype" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Trxndate" type="{CTL.COM.Services}NullableDateTime"/>
 *         &lt;element name="Trxnamount" type="{CTL.COM.Services}NullableDecimal"/>
 *         &lt;element name="Trxnreasoncode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Trxndescription" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Interestanchordate" type="{CTL.COM.Services}NullableDateTime"/>
 *         &lt;element name="Trxnstgeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrxnProcCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PostingDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IssuerInstalmentAmortizationData", propOrder = {
    "seq",
    "trxnmsgtype",
    "trxndate",
    "trxnamount",
    "trxnreasoncode",
    "trxndescription",
    "interestanchordate",
    "trxnstgeneral",
    "trxnProcCode",
    "postingDate"
})
public class IssuerInstalmentAmortizationData {

    @XmlElement(name = "Seq", required = true)
    protected NullableInt16 seq;
    @XmlElement(name = "Trxnmsgtype")
    protected String trxnmsgtype;
    @XmlElement(name = "Trxndate", required = true)
    protected NullableDateTime trxndate;
    @XmlElement(name = "Trxnamount", required = true)
    protected NullableDecimal trxnamount;
    @XmlElement(name = "Trxnreasoncode")
    protected String trxnreasoncode;
    @XmlElement(name = "Trxndescription")
    protected String trxndescription;
    @XmlElement(name = "Interestanchordate", required = true)
    protected NullableDateTime interestanchordate;
    @XmlElement(name = "Trxnstgeneral")
    protected String trxnstgeneral;
    @XmlElement(name = "TrxnProcCode")
    protected String trxnProcCode;
    @XmlElement(name = "PostingDate")
    protected String postingDate;

    /**
     * Gets the value of the seq property.
     * 
     * @return
     *     possible object is
     *     {@link NullableInt16 }
     *     
     */
    public NullableInt16 getSeq() {
        return seq;
    }

    /**
     * Sets the value of the seq property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableInt16 }
     *     
     */
    public void setSeq(NullableInt16 value) {
        this.seq = value;
    }

    /**
     * Gets the value of the trxnmsgtype property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnmsgtype() {
        return trxnmsgtype;
    }

    /**
     * Sets the value of the trxnmsgtype property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnmsgtype(String value) {
        this.trxnmsgtype = value;
    }

    /**
     * Gets the value of the trxndate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDateTime }
     *     
     */
    public NullableDateTime getTrxndate() {
        return trxndate;
    }

    /**
     * Sets the value of the trxndate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDateTime }
     *     
     */
    public void setTrxndate(NullableDateTime value) {
        this.trxndate = value;
    }

    /**
     * Gets the value of the trxnamount property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDecimal }
     *     
     */
    public NullableDecimal getTrxnamount() {
        return trxnamount;
    }

    /**
     * Sets the value of the trxnamount property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDecimal }
     *     
     */
    public void setTrxnamount(NullableDecimal value) {
        this.trxnamount = value;
    }

    /**
     * Gets the value of the trxnreasoncode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnreasoncode() {
        return trxnreasoncode;
    }

    /**
     * Sets the value of the trxnreasoncode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnreasoncode(String value) {
        this.trxnreasoncode = value;
    }

    /**
     * Gets the value of the trxndescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxndescription() {
        return trxndescription;
    }

    /**
     * Sets the value of the trxndescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxndescription(String value) {
        this.trxndescription = value;
    }

    /**
     * Gets the value of the interestanchordate property.
     * 
     * @return
     *     possible object is
     *     {@link NullableDateTime }
     *     
     */
    public NullableDateTime getInterestanchordate() {
        return interestanchordate;
    }

    /**
     * Sets the value of the interestanchordate property.
     * 
     * @param value
     *     allowed object is
     *     {@link NullableDateTime }
     *     
     */
    public void setInterestanchordate(NullableDateTime value) {
        this.interestanchordate = value;
    }

    /**
     * Gets the value of the trxnstgeneral property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnstgeneral() {
        return trxnstgeneral;
    }

    /**
     * Sets the value of the trxnstgeneral property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnstgeneral(String value) {
        this.trxnstgeneral = value;
    }

    /**
     * Gets the value of the trxnProcCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxnProcCode() {
        return trxnProcCode;
    }

    /**
     * Sets the value of the trxnProcCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxnProcCode(String value) {
        this.trxnProcCode = value;
    }

    /**
     * Gets the value of the postingDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPostingDate() {
        return postingDate;
    }

    /**
     * Sets the value of the postingDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPostingDate(String value) {
        this.postingDate = value;
    }

}
